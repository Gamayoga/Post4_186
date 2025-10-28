package com.yoga.post4_186

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseKewarganegaraan
    private lateinit var dao: DatakewarnegaraanDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Inisialisasi Database dan DAO ---
        database = DatabaseKewarganegaraan.getDatabase(this)
        dao = database.datakewarnegaraanDAO()

        // --- Ambil ID dari komponen XML ---
        val nik = findViewById<EditText>(R.id.nik)
        val namaLengkap = findViewById<EditText>(R.id.namalengkap)
        val kabupaten = findViewById<EditText>(R.id.kabupaten)
        val kecamatan = findViewById<EditText>(R.id.kecamatan)
        val rt = findViewById<EditText>(R.id.rt)
        val rw = findViewById<EditText>(R.id.rw)
        val radioGroup = findViewById<RadioGroup>(R.id.jeniskelamin)
        val spinnerStatus = findViewById<Spinner>(R.id.status)
        val btnSimpan = findViewById<Button>(R.id.simpan)
        val btnRiset = findViewById<Button>(R.id.riset)

        // --- Tombol Simpan Data ---
        btnSimpan.setOnClickListener {
            val selectedGenderId = radioGroup.checkedRadioButtonId
            if (selectedGenderId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedGender = findViewById<RadioButton>(selectedGenderId).text.toString()
            val status = spinnerStatus.selectedItem.toString()

            // Buat objek data dari input
            val data = Data_Kewarganegaraan(
                nik = nik.text.toString(),
                namalengkap = namaLengkap.text.toString(),
                kabupaten = kabupaten.text.toString(),
                kecamatan = kecamatan.text.toString(),
                RT = rt.text.toString().toIntOrNull() ?: 0,
                RW = rw.text.toString().toIntOrNull() ?: 0,
                jeniskelamin = selectedGender,
                status = status
            )

            // Simpan data ke database (di background thread)
            lifecycleScope.launch(Dispatchers.IO) {
                dao.insert(data)
            }

            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }

        // --- Tombol Reset Data ---
        btnRiset.setOnClickListener {
            nik.text.clear()
            namaLengkap.text.clear()
            kabupaten.text.clear()
            kecamatan.text.clear()
            rt.text.clear()
            rw.text.clear()
            radioGroup.clearCheck()
            spinnerStatus.setSelection(0)
        }
    }
}
