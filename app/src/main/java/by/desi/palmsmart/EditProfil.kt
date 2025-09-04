package by.desi.palmsmart

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class EditProfil : AppCompatActivity() {

    private lateinit var etNik: TextInputEditText
    private lateinit var etNama: TextInputEditText
    private lateinit var tvRegional: TextInputEditText
    private lateinit var tvKebun: TextInputEditText
    private lateinit var tvAfdeling: TextInputEditText
    private lateinit var tvBlok: TextInputEditText
    private lateinit var btnUpdate: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profil)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        toolbar.title = "Edit Profil"
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Inisialisasi
        etNik = findViewById(R.id.etNik)
        etNama = findViewById(R.id.etNama)
        tvRegional = findViewById(R.id.tvRegional)
        tvKebun = findViewById(R.id.tvKebun)
        tvAfdeling = findViewById(R.id.tvAfdeling)
        tvBlok = findViewById(R.id.tvBlok)
        btnUpdate = findViewById(R.id.btnUpdate)

        // Dummy list
        val regionalList = listOf("Regional I", "Regional II", "Regional III")
        val kebunList = listOf("Kebun A", "Kebun B", "Kebun C")
        val afdelingList = listOf("Afdeling 1", "Afdeling 2", "Afdeling 3")
        val blokList = listOf("Blok 101", "Blok 102", "Blok 103")

        // Ambil data lama dari SharedPreferences
        val prefs = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        etNik.setText(prefs.getString("NIK", ""))
        etNama.setText(prefs.getString("Nama", ""))
        tvRegional.setText(prefs.getString("Regional", ""))
        tvKebun.setText(prefs.getString("Kebun", ""))
        tvAfdeling.setText(prefs.getString("Afdeling", ""))
        tvBlok.setText(prefs.getString("Blok", ""))

        // Buka bottom sheet saat klik
        tvRegional.setOnClickListener {
            showBottomSheet("Pilih Regional", regionalList) { tvRegional.setText(it) }
        }
        tvKebun.setOnClickListener {
            showBottomSheet("Pilih Kebun", kebunList) { tvKebun.setText(it) }
        }
        tvAfdeling.setOnClickListener {
            showBottomSheet("Pilih Afdeling", afdelingList) { tvAfdeling.setText(it) }
        }
        tvBlok.setOnClickListener {
            showBottomSheet("Pilih Blok", blokList) { tvBlok.setText(it) }
        }

        // Update data
        btnUpdate.setOnClickListener {
            if (validateForm()) {
                prefs.edit().apply {
                    putString("NIK", etNik.text.toString())
                    putString("Nama", etNama.text.toString())
                    putString("Regional", tvRegional.text.toString())
                    putString("Kebun", tvKebun.text.toString())
                    putString("Afdeling", tvAfdeling.text.toString())
                    putString("Blok", tvBlok.text.toString())
                    apply()
                }
                Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        // Listener buat validasi
        etNik.addTextChangedListener(textWatcher)
        etNama.addTextChangedListener(textWatcher)
    }

    // Cek form valid
    private fun validateForm(): Boolean {
        val valid = etNik.text?.isNotEmpty() == true &&
                etNama.text?.isNotEmpty() == true &&
                tvRegional.text?.isNotEmpty() == true &&
                tvKebun.text?.isNotEmpty() == true &&
                tvAfdeling.text?.isNotEmpty() == true &&
                tvBlok.text?.isNotEmpty() == true
        btnUpdate.isEnabled = valid
        return valid
    }

    private val textWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) { validateForm() }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    }

    // Fungsi bottom sheet
    private fun showBottomSheet(title: String, items: List<String>, onItemSelected: (String) -> Unit) {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_list, null)
        dialog.setContentView(view)

        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val etCari = view.findViewById<TextInputEditText>(R.id.etCari)
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvList)
        val btnClose = view.findViewById<android.widget.ImageButton>(R.id.btnClose)

        tvTitle.text = title
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = SimpleAdapter(items) {
            onItemSelected(it)
            dialog.dismiss()
        }
        recyclerView.adapter = adapter

        btnClose.setOnClickListener { dialog.dismiss() }

        etCari.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = if (s.isNullOrEmpty()) items else items.filter { it.contains(s, ignoreCase = true) }
                adapter.updateList(filtered)
            }
        })

        dialog.show()
    }
}
