package com.nexter.application.Activities

import android.os.Bundle
import android.os.Handler
import com.nexter.application.common.Constant
import com.nexter.application.R

class SplashActivity : BaseActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)




        Handler().postDelayed({

            if (sharePref.getString(Constant.TOKEN, "").equals("")) {
                passIntentWithFinish(this, WelcomeActivity::class.java, "")

            } else {
                passIntentWithFinish(this, DashboardActivity::class.java, "")

            }
        }, 2000)

    }




}