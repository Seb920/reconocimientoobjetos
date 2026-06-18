package com.example.reconocimientoobjetos

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions

class MainActivity : AppCompatActivity() {

    private lateinit var imgFoto: ImageView
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imgFoto = findViewById(R.id.imgFoto)
        txtResultado = findViewById(R.id.txtResultado)

        val btnSeleccionar =
            findViewById<Button>(R.id.btnSeleccionar)

        val launcher =
            registerForActivityResult(
                ActivityResultContracts.GetContent()
            ) { uri: Uri? ->

                if (uri != null) {

                    val bitmap: Bitmap =
                        MediaStore.Images.Media.getBitmap(
                            contentResolver,
                            uri
                        )

                    imgFoto.setImageBitmap(bitmap)

                    reconocerObjetos(bitmap)
                }
            }

        btnSeleccionar.setOnClickListener {
            launcher.launch("image/*")
        }
    }

    private fun reconocerObjetos(bitmap: Bitmap) {

        val image = InputImage.fromBitmap(bitmap, 0)

        val labeler =
            ImageLabeling.getClient(
                ImageLabelerOptions.DEFAULT_OPTIONS
            )

        labeler.process(image)
            .addOnSuccessListener { labels ->

                val resultado = StringBuilder()

                if (labels.isEmpty()) {

                    resultado.append(
                        "No se encontraron objetos."
                    )

                } else {

                    labels.forEachIndexed { index, label ->

                        resultado.append(
                            "OBJETO ${index + 1}\n"
                        )

                        resultado.append(
                            "Nombre: ${label.text}\n"
                        )

                        resultado.append(
                            "Confianza: %.2f%%\n\n"
                                .format(label.confidence * 100)
                        )
                    }
                }

                txtResultado.text =
                    resultado.toString()
            }
            .addOnFailureListener {

                txtResultado.text =
                    "Error: ${it.message}"
            }
    }
}