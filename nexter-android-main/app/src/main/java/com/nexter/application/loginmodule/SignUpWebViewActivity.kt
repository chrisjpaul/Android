package com.nexter.application.loginmodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.WebViewClient
import com.nexter.application.R
import com.nexter.application.common.Constant
import kotlinx.android.synthetic.main.activity_sign_up_web_view.*

class SignUpWebViewActivity : AppCompatActivity() {
    var type = "no"
    var base_url = Constant.BASEURL+"nexterstripe/authorize"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up_web_view)

        type = intent.getStringExtra("type").toString()

        imgBack.setOnClickListener {
            finish()
        }


        webview.webViewClient = WebViewClient()
        // this will load the url of the website
        if (type.equals("yes")){
            base_url=  Constant.BASEURL+"nexterstripe/authorize"
        }else{
            base_url=  "https://dashboard.stripe.com/register"
        }
        webview.loadUrl(base_url)

        // this will enable the javascript settings, it can also allow xss vulnerabilities
        webview.settings.javaScriptEnabled = true

        // if you want to enable zoom feature
        webview.settings.setSupportZoom(true)
    }
}