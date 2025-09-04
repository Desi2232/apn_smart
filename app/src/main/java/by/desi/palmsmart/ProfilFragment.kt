package by.desi.palmsmart

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.button.MaterialButton

private const val ARG_ROLE = "role"

class ProfilFragment : Fragment() {

    private var role: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            role = it.getString(ARG_ROLE)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profil, container, false)

        // Ambil referensi TextView dari XML
        val tvJudul: TextView = view.findViewById(R.id.tvJudul)
        val tvNik: TextView = view.findViewById(R.id.tvNik)
        val tvNama: TextView = view.findViewById(R.id.tvNama)
        val tvRegional: TextView = view.findViewById(R.id.tvRegional)
        val tvKebun: TextView = view.findViewById(R.id.tvKebun)
        val tvAfdeling: TextView = view.findViewById(R.id.tvAfdeling)
        val tvBlok: TextView = view.findViewById(R.id.tvBlok)
        val tvMenu: TextView = view.findViewById(R.id.tvMenu)

        val btnGantiMenu: MaterialButton = view.findViewById(R.id.btnGantiMenu)
        val btnEditProfil: MaterialButton = view.findViewById(R.id.btnEditProfil)

        // Ambil data dari SharedPreferences
        val sharedPref = requireContext().getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        val nik = sharedPref.getString("NIK", "")
        val nama = sharedPref.getString("Nama", "")
        val regional = sharedPref.getString("Regional", "")
        val kebun = sharedPref.getString("Kebun", "")
        val afdeling = sharedPref.getString("Afdeling", "")
        val blok = sharedPref.getString("Blok", "")
        val menu = sharedPref.getString("Role", role ?: "Mandor")

        // Set text ke TextView
        tvJudul.text = "Informasi Profil $menu"
        tvNik.text = nik
        tvNama.text = nama
        tvRegional.text = regional
        tvKebun.text = kebun
        tvAfdeling.text = afdeling
        tvBlok.text = blok
        tvMenu.text = menu

        // Aksi tombol Ganti Menu
        btnGantiMenu.setOnClickListener {
            sharedPref.edit().clear().apply()
            val intent = Intent(requireContext(), Menu::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            requireActivity().finish()
        }

        // Aksi tombol Edit Profil
        btnEditProfil.setOnClickListener {
            val intent = Intent(requireContext(), EditProfil::class.java)
            startActivity(intent)
        }

        return view
    }

    override fun onResume() {
        super.onResume()

        val sharedPref = requireContext().getSharedPreferences("UserProfile", Context.MODE_PRIVATE)

        val nik = sharedPref.getString("NIK", "")
        val nama = sharedPref.getString("Nama", "")
        val regional = sharedPref.getString("Regional", "")
        val kebun = sharedPref.getString("Kebun", "")
        val afdeling = sharedPref.getString("Afdeling", "")
        val blok = sharedPref.getString("Blok", "")
        val role = sharedPref.getString("Role", "Mandor")

        view?.findViewById<TextView>(R.id.tvJudul)?.text = "Informasi Profil $role"
        view?.findViewById<TextView>(R.id.tvNik)?.text = nik
        view?.findViewById<TextView>(R.id.tvNama)?.text = nama
        view?.findViewById<TextView>(R.id.tvRegional)?.text = regional
        view?.findViewById<TextView>(R.id.tvKebun)?.text = kebun
        view?.findViewById<TextView>(R.id.tvAfdeling)?.text = afdeling
        view?.findViewById<TextView>(R.id.tvBlok)?.text = blok
        view?.findViewById<TextView>(R.id.tvMenu)?.text = role
    }

    companion object {
        @JvmStatic
        fun newInstance(role: String) =
            ProfilFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_ROLE, role)
                }
            }
    }
}
