package com.nexter.application.loginmodule

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.models.AddStripeModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.AddStripeViewModel
import com.nexter.application.retrofit.UserNetwork.sharePref
import kotlinx.android.synthetic.main.activity_stripe_web_view.imgBack
import kotlinx.android.synthetic.main.activity_stripe_web_view.webview

class StripeWebViewActivity : AppCompatActivity() {

    private lateinit var addStripeViewModel: AddStripeViewModel

    var type = "no"
    var base_url = "https://nexterapp.nexterforall.com/nexterstripe/authorize"
    var pBar: ProgressBar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stripe_web_view)
        pBar = findViewById(R.id.pBar)

        addStripeViewModel = ViewModelProvider(this)[AddStripeViewModel::class.java]

        setStripePage()
        setClicks()
    }

    private fun setClicks() {
        imgBack.setOnClickListener {

            finish()

        }
    }

    private fun setStripePage() {
        pBar!!.visibility = View.VISIBLE

        webview.settings.javaScriptEnabled = true

        webview.webViewClient = object : WebViewClient() {

            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {

                view?.loadUrl(url!!)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                super.onPageStarted(view, url, favicon)

                pBar!!.visibility = View.VISIBLE
                val url: Uri = Uri.parse(webview.url)
                val paramNames: Set<String> = url.queryParameterNames
                for (key in paramNames) {
                    val value: String = url.getQueryParameter(key)!!

                    if (key == "stripe_user_id") {

                        if (intent.getStringExtra("extra").equals("from_community_list")) {

                            addStripeViewModel.addStripe(value)
                            addStripeViewModel.loginResponse.observe(this@StripeWebViewActivity) {
                                when (it) {
                                    is BaseResponse.Loading -> {
                                        pBar!!.visibility = View.VISIBLE
                                    }

                                    is BaseResponse.Success -> {
                                        pBar!!.visibility = View.GONE
                                        successResponse(it.data)
                                    }

                                    is BaseResponse.Error -> {
                                    }

                                    else -> {
                                        pBar!!.visibility = View.GONE
                                    }
                                }
                            }


                        } else {

                            sharePref.saveString(Constant.STRIPE_ID, value)

                            finish()
                            Toast.makeText(
                                this@StripeWebViewActivity,
                                "Stripe Id Got Successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    }


                }
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)

                pBar!!.visibility = View.GONE

            }
        }


        type = intent.getStringExtra("type").toString()
        if (type.equals("yes")) {
            base_url = Constant.BASEURL + "nexterstripe/authorize"
        } else {
            base_url = "https://dashboard.stripe.com/register"
        }
        webview.loadUrl(base_url)


    }

    private fun successResponse(data: AddStripeModel?) {
        if (data!!.statusCode == 200) {
            sharePref.saveString(Constant.User_Stripe_Id, data.data!!.stripeId)
//            ToastMsg(data.message.toString())
            Toast.makeText(this@StripeWebViewActivity, data.message.toString(), Toast.LENGTH_SHORT)
                .show()

            finish()

        } else {
            Toast.makeText(this@StripeWebViewActivity, data.message.toString(), Toast.LENGTH_SHORT)
                .show()

        }
    }
}