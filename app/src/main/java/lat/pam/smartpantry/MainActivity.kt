package lat.pam.smartpantry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import lat.pam.smartpantry.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load halaman Home saat aplikasi pertama dibuka
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_pantry -> loadFragment(PantryFragment())

                // --- BAGIAN INI YANG PENTING ---
                R.id.nav_add -> {
                    // Munculkan Dialog Pilihan
                    ChooseActionDialog().show(supportFragmentManager, "ChooseActionDialog")

                    // Return false agar icon tambah tidak berubah jadi 'selected' (warna aktif)
                    // Ini menjaga user tetap di halaman sebelumnya (misal Home) sambil membuka dialog
                    false
                }
                // -------------------------------

                R.id.nav_recipe -> loadFragment(RecipeFragment())
                // Di MainActivity.kt
                R.id.nav_profile -> loadFragment(ProfileFragment())
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
        return true
    }
}
// PASTIKAN TIDAK ADA KODE LAIN DI BAWAH KURUNG KURAWAL INI