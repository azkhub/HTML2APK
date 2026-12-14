package com.azk.webapp
import android.app.Activity
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
 
 val web = WebView(this); web.webViewClient = WebViewClient()
 web.settings.javaScriptEnabled = true
 web.settings.domStorageEnabled = true
 web.settings.cacheMode = android.webkit.WebSettings.LOAD_DEFAULT
 setContentView(web); web.loadUrl("file:///android_asset/index.html")
 }
}