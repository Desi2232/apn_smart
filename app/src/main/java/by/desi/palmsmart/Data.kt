package by.desi.palmsmart

import android.content.Context
import android.content.Intent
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

class Data : AppCompatActivity() {
    private lateinit var etNik: TextInputEditText
    private lateinit var etNama: TextInputEditText
    private lateinit var tvRegional: TextInputEditText
    private lateinit var tvKebun: TextInputEditText
    private lateinit var tvAfdeling: TextInputEditText
    private lateinit var tvBlok: TextInputEditText
    private lateinit var btnSimpan: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data)

        // Ambil judul dari intent (default DFarm kalau kosong)
        val titleName = intent.getStringExtra("TITLE_NAME") ?: "DFarm"

        // Set toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        toolbar.title = "DFarm - $titleName"
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Inisialisasi field
        etNik = findViewById(R.id.etNik)
        etNama = findViewById(R.id.etNama)
        tvRegional = findViewById(R.id.tvRegional)
        tvKebun = findViewById(R.id.tvKebun)
        tvAfdeling = findViewById(R.id.tvAfdeling)
        tvBlok = findViewById(R.id.tvBlok)
        btnSimpan = findViewById(R.id.btnSimpan)

        // === Dummy pilihan list ===
        val regionalList = listOf("Regional I", "Regional II", "Regional III")
        val kebunList = listOf("Kebun A", "Kebun B", "Kebun C")
        val afdelingList = listOf("Afdeling 1", "Afdeling 2", "Afdeling 3")
        val blokList = listOf("Blok 101", "Blok 102", "Blok 103")

        // Bottom sheet klik
        tvRegional.setOnClickListener {
            showBottomSheet("Pilih Regional", regionalList) { selected ->
                tvRegional.setText(selected)
                validateForm()
            }
        }
        tvKebun.setOnClickListener {
            showBottomSheet("Pilih Kebun/Unit", kebunList) { selected ->
                tvKebun.setText(selected)
                validateForm()
            }
        }
        tvAfdeling.setOnClickListener {
            showBottomSheet("Pilih Afdeling", afdelingList) { selected ->
                tvAfdeling.setText(selected)
                validateForm()
            }
        }
        tvBlok.setOnClickListener {
            showBottomSheet("Pilih Blok", blokList) { selected ->
                tvBlok.setText(selected)
                validateForm()
            }
        }

        // Tombol simpan
        btnSimpan.setOnClickListener {
            if (validateForm()) {
                val prefs = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
                prefs.edit().apply {
                    putString("NIK", etNik.text.toString())
                    putString("Nama", etNama.text.toString())
                    putString("Regional", tvRegional.text.toString())
                    putString("Kebun", tvKebun.text.toString())
                    putString("Afdeling", tvAfdeling.text.toString())
                    putString("Blok", tvBlok.text.toString())
                    putString("Role", titleName) // Mandor / KCS / KAP
                    apply()
                }

                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()

                // Arahkan ke Activity sesuai role
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("USER_ROLE", titleName) // Pass the role
                startActivity(intent)
                finish() //
            }
        }

        // TextWatcher buat NIK & Nama
        etNik.addTextChangedListener(textWatcher)
        etNama.addTextChangedListener(textWatcher)
    }

    // Validasi form
    private fun validateForm(): Boolean {
        val isValid = etNik.text?.isNotEmpty() == true &&
                etNama.text?.isNotEmpty() == true &&
                tvRegional.text?.isNotEmpty() == true &&
                tvKebun.text?.isNotEmpty() == true &&
                tvAfdeling.text?.isNotEmpty() == true &&
                tvBlok.text?.isNotEmpty() == true

        btnSimpan.isEnabled = isValid
        return isValid
    }

    private val textWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) { validateForm() }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    }

    // Bottom sheet function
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
        val adapter = SimpleAdapter(items) { selected ->
            onItemSelected(selected)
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
