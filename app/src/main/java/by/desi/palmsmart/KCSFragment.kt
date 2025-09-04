package by.desi.palmsmart

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class KCSFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_kcs, container, false)

        // LinearLayout PB.24-B
        val llPB24B = view.findViewById<LinearLayout>(R.id.ll_pb24b)
        llPB24B.setOnClickListener {
            val intent = Intent(requireContext(), PB24BActivity::class.java)
            startActivity(intent)
        }

        // LinearLayout PB.25
        val llPB25 = view.findViewById<LinearLayout>(R.id.ll_pb25)
        llPB25.setOnClickListener {
            val intent = Intent(requireContext(), PB25Activity::class.java)
            startActivity(intent)
        }

        // LinearLayout Kirim
        val llKirim = view.findViewById<LinearLayout>(R.id.ll_kirim)
        llKirim.setOnClickListener {
            showConfirmDialog()
        }

        // LinearLayout Ambil
        val llAmbil = view.findViewById<LinearLayout>(R.id.ll_ambil)
        llAmbil.setOnClickListener {
            showStatusDialog(
                R.drawable.ic_success,
                "Data berhasil diambil",
                "Operasi berhasil dilakukan"
            )
        }

        return view
    }

    // ✅ fungsi dialog sukses
    private fun showStatusDialog(
        iconRes: Int,
        title: String,
        message: String
    ) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_success, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setCancelable(false)
            .create()

        val icon = dialogView.findViewById<ImageView>(R.id.iconStatus)
        val textTitle = dialogView.findViewById<TextView>(R.id.textTitle)
        val textMessage = dialogView.findViewById<TextView>(R.id.textMessage)
        val btnOk = dialogView.findViewById<Button>(R.id.btnOk)

        icon.setImageResource(iconRes)
        textTitle.text = title
        textMessage.text = message

        btnOk.setOnClickListener { dialog.dismiss() }

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }

    // ✅ fungsi dialog konfirmasi
    private fun showConfirmDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_confirm, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setCancelable(false)
            .create()

        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)
        val btnConfirm = dialogView.findViewById<Button>(R.id.btnConfirm)

        btnCancel.setOnClickListener { dialog.dismiss() }
        btnConfirm.setOnClickListener {
            dialog.dismiss()
            showStatusDialog(
                R.drawable.ic_success,
                "Data berhasil dikirim",
                "Operasi berhasil dilakukan"
            )
        }

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}
