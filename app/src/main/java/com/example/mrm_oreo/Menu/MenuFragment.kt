package com.example.mrm_oreo.Menu

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mrm_oreo.R
import com.example.mrm_oreo.databinding.FragmentMenuBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import java.util.UUID

class MenuFragment : Fragment() {

    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!

    // DAFTAR MENU MAKANAN
    private val messageList = listOf(
        MessageModel("Ayam Geprek", "Pedasnya mantap!", R.drawable.menugadoca1),
        MessageModel("Ayam Rica Rica", "Favorit banget!", R.drawable.menugadoca2),
        MessageModel("Pisang Keju Karamel", "Manisnya pas!", R.drawable.menugadoca3),
        MessageModel("Mix Platter", "Cocok buat sharing!", R.drawable.menugadoca4),
        MessageModel("Butterscotch", "Creamy dan bikin nagih!", R.drawable.menugadoca5),
        MessageModel("Vanila Oreo", "Manisnya bikin happy!", R.drawable.menugadoca6),
        MessageModel("Nasi Talua Barendo", "Gurihnya bikin ketagihan!", R.drawable.menugadoca7),
        MessageModel("Risol Mayo", "Lumer di mulut!", R.drawable.menugadoca8),
        MessageModel("Enoki Jamur Krispy", "Renyah di setiap gigitan!", R.drawable.menugadoca9),
        MessageModel("Nugget Kanzler", "Enak buat teman santai!", R.drawable.menugadoca10)
    )

    // MEMBUAT FRAGMENT
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentMenuBinding.inflate(inflater, container, false)

        return binding.root
    }

    // MENAMPILKAN MENU MAKANAN
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Toolbar
        (requireActivity() as AppCompatActivity).apply {
            setSupportActionBar(binding.toolbar)
            supportActionBar?.title = "Menu Makanan Gadoca"
        }

        // Adapter
        val adapter = MessageAdapter(
            requireContext(),
            messageList
        )

        binding.listMessageItems.adapter = adapter

        // Klik menu makanan
        binding.listMessageItems.setOnItemClickListener { _, _, position, _ ->

            val menu = messageList[position]

            AlertDialog.Builder(requireContext())
                .setTitle("Konfirmasi Pesanan")
                .setMessage("Apakah kamu ingin memesan ${menu.senderName}?")

                // TOMBOL PESAN
                .setPositiveButton("Pesan") { _, _ ->

                    val orderId = "GD-${UUID.randomUUID().toString().take(8)}"

                    val qrContent = """
        GADOCA
        ID Pesanan: $orderId
        Menu: ${menu.senderName}
        Status: Menunggu
    """.trimIndent()

                    showQrCode(
                        orderId,
                        menu.senderName,
                        qrContent
                    )
                }

                // TOMBOL BATAL
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    // =====================================
    // QR CODE GENERATOR
    // =====================================

    private fun showQrCode(
        orderId: String,
        menuName: String,
        qrContent: String
    ) {
        Toast.makeText(
            requireContext(),
            "FUNGSI QR CODE TERPANGGIL!",
            Toast.LENGTH_LONG
        ).show()


        try {

            // Membuat QR Code
            val writer = QRCodeWriter()

            val bitMatrix = writer.encode(
                qrContent,
                BarcodeFormat.QR_CODE,
                700,
                700
            )

            // Mengubah QR Code menjadi Bitmap
            val bitmap = Bitmap.createBitmap(
                700,
                700,
                Bitmap.Config.RGB_565
            )

            for (x in 0 until 700) {
                for (y in 0 until 700) {

                    bitmap.setPixel(
                        x,
                        y,
                        if (bitMatrix[x, y]) Color.BLACK
                        else Color.WHITE
                    )
                }
            }

            // Ukuran QR Code
            val qrSize = (240 * resources.displayMetrics.density).toInt()

            // ImageView QR Code
            val imageView = ImageView(requireContext()).apply {
                setImageBitmap(bitmap)
                scaleType = ImageView.ScaleType.FIT_CENTER
                contentDescription = "QR Code Pesanan Gadoca"
            }

            // Informasi pesanan
            val textView = TextView(requireContext()).apply {

                text = """
                    PESANAN BERHASIL!
                    
                    ID Pesanan: $orderId
                    Menu: $menuName
                    Status: Menunggu
                    
                    Silakan scan QR Code ini.
                """.trimIndent()

                textSize = 16f
                gravity = Gravity.CENTER
                setTextColor(Color.BLACK)
                setPadding(16, 20, 16, 20)
            }

            // Layout QR Code
            val layout = LinearLayout(requireContext()).apply {

                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(16, 16, 16, 16)

                addView(
                    imageView,
                    LinearLayout.LayoutParams(
                        qrSize,
                        qrSize
                    )
                )

                addView(textView)
            }

            // Menampilkan dialog QR Code
            AlertDialog.Builder(requireContext())
                .setTitle("QR Code Pesanan Gadoca")
                .setView(layout)
                .setPositiveButton("Selesai", null)
                .show()

        } catch (e: Exception) {

            Toast.makeText(
                requireContext(),
                "Gagal membuat QR Code: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // MEMBERSIHKAN BINDING
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}