package lat.pam.smartpantry

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import lat.pam.smartpantry.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Setup ViewBinding
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            // Ambil data dari input (Contoh sederhana)
            val nama = binding.etName.text.toString()
            val email = binding.etEmailRegister.text.toString()

            if (nama.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Mohon lengkapi data", Toast.LENGTH_SHORT).show()
            } else {
                // Tampilkan pesan sukses
                Toast.makeText(this, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()

                // Pindah ke Halaman Login lagi (atau bisa langsung ke MainActivity)
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish() // Menutup halaman Register agar tidak bisa diback
            }
        }
    }
}