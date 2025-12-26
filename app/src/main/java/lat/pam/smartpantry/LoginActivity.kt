package lat.pam.smartpantry

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import lat.pam.smartpantry.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    // Binding otomatis dibuat dari layout activity_login.xml
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inisialisasi binding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            // Pindah ke MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Agar saat di-back tidak balik ke login
        }

        binding.tvGoToRegister.setOnClickListener {
            // Pastikan RegisterActivity sudah dibuat. Jika belum, baris ini akan merah.
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}