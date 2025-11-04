package com.example.flash_drop

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val btnComoUsar = findViewById<LinearLayout>(R.id.btnComoUsar)
        val btnSobre = findViewById<LinearLayout>(R.id.btnSobre)
        val btnLimparCache = findViewById<LinearLayout>(R.id.btnLimparCache)
        val btnSalvarCamera = findViewById<LinearLayout>(R.id.btnSalvarCamera)

        btnComoUsar.setOnClickListener {
            startActivity(Intent(this, HelpActivity::class.java))
        }

        btnSobre.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        // Limpa o cache (simulação)
        btnLimparCache.setOnClickListener {
            cacheDir.deleteRecursively()
            toast("Cache limpo com sucesso!")
        }

        // Simula salvar no rolo da câmera
        btnSalvarCamera.setOnClickListener {
            toast("Imagens serão salvas no rolo da câmera.")
        }
    }

    class AboutActivity {

    }

    class HelpActivity {

    }

    private fun toast(msg: String) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show()
    }
}
