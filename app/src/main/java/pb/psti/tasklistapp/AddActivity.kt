package pb.psti.tasklistapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDesc = findViewById<EditText>(R.id.etDesc)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val dbHelper = DatabaseHelper(this)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            // Validasi Input
            if (title.isEmpty()) {
                etTitle.error = "Judul tidak boleh kosong!"
                return@setOnClickListener
            }
            if (desc.isEmpty()) {
                etDesc.error = "Deskripsi tidak boleh kosong!"
                return@setOnClickListener
            }

            // Simpan ke SQLite
            val status = dbHelper.insertTask(TaskModel(title = title, description = desc))
            if (status > -1) {
                Toast.makeText(this, "Tugas berhasil disimpan", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke halaman utama
            } else {
                Toast.makeText(this, "Gagal menyimpan tugas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}