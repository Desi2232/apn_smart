package by.desi.palmsmart

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.button.MaterialButton

class Menu : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnMandor = findViewById<MaterialButton>(R.id.btnMandor)
        val btnKapSpeksi = findViewById<MaterialButton>(R.id.btnKapSpeksi)
        val btnKcs = findViewById<MaterialButton>(R.id.btnKcs)
        val btnGantiAkun = findViewById<MaterialButton>(R.id.btnGantiAkun) // tombol baru

        // Fungsi helper untuk pindah ke FormActivity
        fun goToForm(title: String) {
            val intent = Intent(this, Data::class.java)
            intent.putExtra("TITLE_NAME", title)
            startActivity(intent)
        }

        btnMandor.setOnClickListener { goToForm("Mandor") }
        btnKapSpeksi.setOnClickListener { goToForm("KAP Speksi") }
        btnKcs.setOnClickListener { goToForm("KCS") }

        // Logout / Ganti akun
        btnGantiAkun.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish() // biar tidak bisa balik ke Menu pakai tombol back
        }
    }
}
