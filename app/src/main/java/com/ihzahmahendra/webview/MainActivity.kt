package com.ihzahmahendra.webview

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var urlEditText: EditText
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        urlEditText = findViewById(R.id.urlEditText)
        webView = findViewById(R.id.webView1)
    }

    fun tampilkanButton_onClick(view: View) {
        var url = urlEditText.text.toString().trim()

        if (!url.startsWith("https://")) {
            url = "https://$url"
            urlEditText.setText(url)
            urlEditText.setSelection(url.length)
        }

        webView.webViewClient = WebViewClient()
        webView.loadUrl(url)
    }

    fun shareButton_onClick(view: View) {
        val currentUrl = webView.url

        if (!currentUrl.isNullOrEmpty()) {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText(getString(R.string.clipboard_label), currentUrl)
            clipboard.setPrimaryClip(clip)

            Toast.makeText(this, getString(R.string.link_copied), Toast.LENGTH_SHORT).show()

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, currentUrl)
            }
            startActivity(Intent.createChooser(shareIntent, getString(R.string.share_chooser_title)))
        } else {
            Toast.makeText(this, getString(R.string.no_link_to_share), Toast.LENGTH_SHORT).show()
        }
    }
}
