package com.example.mrm_oreo.Menu

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.bumptech.glide.Glide
import com.example.mrm_oreo.databinding.ItemMessageBinding

class MessageAdapter(
    context: Context,
    private val Messages: List<MessageModel>
) : ArrayAdapter<MessageModel>(context, 0, Messages) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val binding = ItemMessageBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )

        val data = Messages[position]

        // Menampilkan gambar menu
        Glide.with(context)
            .load(data.avatarUrl)
            .into(binding.avatarImg)

        // Menampilkan nama menu
        binding.textSender.text = data.senderName

        // Menampilkan deskripsi menu
        binding.textMessage.text = data.messageText

        // Klik menu untuk melakukan pemesanan
        binding.root.setOnClickListener {

            AlertDialog.Builder(context)
                .setTitle("Konfirmasi Pesanan")
                .setMessage(
                    "Apakah kamu ingin memesan ${data.senderName}?"
                )
                .setPositiveButton("Pesan") { dialog, _ ->

                    Toast.makeText(
                        context,
                        "${data.senderName} berhasil dipesan!",
                        Toast.LENGTH_SHORT
                    ).show()

                    dialog.dismiss()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
        return binding.root
    }

}