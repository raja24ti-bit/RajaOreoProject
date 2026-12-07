package com.example.mrm_oreo.Pesan

import android.graphics.Bitmap
import android.graphics.Color
import android.content.Intent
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
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.mrm_oreo.R
import com.example.mrm_oreo.databinding.FragmentHasilBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.integration.android.IntentIntegrator
import com.google.zxing.qrcode.QRCodeWriter

class HasilFragment : Fragment() {

    private var _binding: FragmentHasilBinding? = null
    private val binding get() = _binding!!

    // DAFTAR PRODUK GADOCA
    private val productList = listOf(
//        HasilModel("Ayam Geprek", "Rp 15.000", R.drawable.menugadoca1),
        HasilModel("Ayam Rica Rica", "Rp 18.000", R.drawable.menugadoca2),
        HasilModel("Pisang Keju Karamel", "Rp 15.000", R.drawable.menugadoca3),
        HasilModel("Mix Platter", "Rp 14.000", R.drawable.menugadoca4),
        HasilModel("Butterscotch", "Rp 20.000", R.drawable.menugadoca5),
        HasilModel("Vanila Oreo", "Rp 12.000", R.drawable.menugadoca6),
        HasilModel("Nasi Talua Barendo", "Rp 13.000", R.drawable.menugadoca7),
        HasilModel("Risol Mayo", "Rp 10.000", R.drawable.menugadoca8),
        HasilModel("Enoki Jamur Krispy", "Rp 13.000", R.drawable.menugadoca9),
        HasilModel("Nugget Kanzler", "Rp 15.000", R.drawable.menugadoca10)
    )

    // MEMBUAT FRAGMENT
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHasilBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    // MENAMPILKAN PRODUK DAN TOMBOL SCAN
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Adapter produk
        val adapter = HasilAdapter(productList) { selectedItem ->

            val qrContent = """
                GADOCA
                MENU: ${selectedItem.name}
                HARGA: ${selectedItem.price}
                STATUS: Produk Gadoca
            """.trimIndent()

            // Klik produk menampilkan QR Generator
            showQrCode(
                selectedItem.name,
                qrContent
            )
        }

        // RecyclerView Grid 2 kolom
        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            this.adapter = adapter
        }

        // Tombol Scan QR Code
        binding.btnScanQr.setOnClickListener {
            startQrScanner()
        }
    }

    // =====================================
    // QR CODE GENERATOR
    // =====================================

    private fun showQrCode(
        productName: String,
        qrContent: String
    ) {

        try {

            val writer = QRCodeWriter()

            val bitMatrix = writer.encode(
                qrContent,
                BarcodeFormat.QR_CODE,
                700,
                700
            )

            val bitmap = Bitmap.createBitmap(
                700,
                700,
                Bitmap.Config.ARGB_8888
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

            val qrSize = (
                    240 * resources.displayMetrics.density
                    ).toInt()

            val imageView = ImageView(requireContext()).apply {
                setImageBitmap(bitmap)
                scaleType = ImageView.ScaleType.FIT_CENTER
            }

            val textView = TextView(requireContext()).apply {
                text = """
                    Produk Gadoca

                    Nama Produk: $productName

                    QR Code berhasil dibuat!
                    Silakan scan QR Code ini.
                """.trimIndent()

                textSize = 16f
                gravity = Gravity.CENTER
                setTextColor(Color.BLACK)
                setPadding(16, 20, 16, 20)
            }

            val layout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(16, 16, 16, 16)

                addView(
                    imageView,
                    LinearLayout.LayoutParams(qrSize, qrSize)
                )

                addView(textView)
            }

            AlertDialog.Builder(requireContext())
                .setTitle("QR Code Produk Gadoca")
                .setView(layout)
                .setPositiveButton("Tutup", null)
                .show()

        } catch (e: Exception) {

            Toast.makeText(
                requireContext(),
                "Gagal membuat QR Code: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // =====================================
    // MEMBUKA KAMERA QR SCANNER
    // =====================================

    private fun startQrScanner() {

        val integrator = IntentIntegrator.forSupportFragment(this)

        integrator.setDesiredBarcodeFormats(
            IntentIntegrator.QR_CODE
        )

        integrator.setPrompt(
            "Arahkan kamera ke QR Code Gadoca"
        )

        integrator.setCameraId(0)
        integrator.setBeepEnabled(true)
        integrator.setOrientationLocked(false)

        integrator.initiateScan()
    }

    // =====================================
    // MENERIMA HASIL SCAN
    // =====================================

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        val result = IntentIntegrator.parseActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (result != null) {

            if (result.contents == null) {

                Toast.makeText(
                    requireContext(),
                    "Scan QR Code dibatalkan",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val scanResult = result.contents

                AlertDialog.Builder(requireContext())
                    .setTitle("Hasil Scan QR Gadoca")
                    .setMessage(scanResult)
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }

    // MEMBERSIHKAN BINDING
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
