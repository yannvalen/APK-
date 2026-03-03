package com.example.registroclientesapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.registroclientesapp.R

class MainActivity : AppCompatActivity() {

    private val url = "http://192.168.1.99:9090/AlquilerAndamiosWeb/ClienteServlet"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellido = findViewById<EditText>(R.id.etApellido)
        val etCedula = findViewById<EditText>(R.id.etCedula)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val etDireccion = findViewById<EditText>(R.id.etDireccion)
        val etFecha = findViewById<EditText>(R.id.etFecha)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etContrasena = findViewById<EditText>(R.id.etContrasena)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {

            val request = object : StringRequest(
                Request.Method.POST,
                url,
                { response ->
                    Toast.makeText(this, "Registro exitoso", Toast.LENGTH_LONG).show()
                },
                { error ->
                    Toast.makeText(this, "Error real: ${error.toString()}", Toast.LENGTH_LONG).show()
                }
            ) {
                override fun getParams(): MutableMap<String, String> {
                    val params = HashMap<String, String>()
                    params["nombre"] = etNombre.text.toString()
                    params["apellido"] = etApellido.text.toString()
                    params["cedula"] = etCedula.text.toString()
                    params["telefono"] = etTelefono.text.toString()
                    params["direccion"] = etDireccion.text.toString()
                    params["fechaNacimiento"] = etFecha.text.toString()
                    params["correo"] = etCorreo.text.toString()
                    params["contrasena"] = etContrasena.text.toString()
                    params["rol"] = "CLIENTE"
                    return params
                }
            }

            Volley.newRequestQueue(this).add(request)
        }
    }
}