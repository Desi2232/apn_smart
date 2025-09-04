package by.desi.palmsmart

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import by.desi.palmsmart.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var currentRole: String = "Mandor" // default role

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil role dari intent
        val userRole = intent.getStringExtra("USER_ROLE")
        if (userRole != null) {
            currentRole = userRole
        }

        // Load fragment awal sesuai role
        when (currentRole) {
            "Mandor" -> replaceFragment(MandorFragment())
            "KCS" -> replaceFragment(KCSFragment())
            "KAP Speksi" -> replaceFragment(KAPSpeksiFragment())
            else -> replaceFragment(MandorFragment())
        }

        // Bottom navigation
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.Home -> {
                    when (currentRole) {
                        "Mandor" -> replaceFragment(MandorFragment())
                        "KCS" -> replaceFragment(KCSFragment())
                        "KAP Speksi" -> replaceFragment(KAPSpeksiFragment())
                        else -> replaceFragment(MandorFragment())
                    }
                    true
                }
                R.id.Profil -> {
                    replaceFragment(ProfilFragment.newInstance(currentRole))
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, fragment)
            .commit()
    }
}
