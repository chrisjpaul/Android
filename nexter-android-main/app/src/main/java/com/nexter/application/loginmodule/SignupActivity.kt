package com.nexter.application.loginmodule

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.text.method.PasswordTransformationMethod
import androidx.lifecycle.ViewModelProvider
import com.nexter.application.Activities.BaseActivity
import com.nexter.application.Activities.DashboardActivity
import com.nexter.application.R
import com.nexter.application.common.Constant
import com.nexter.application.loginmodule.models.RegisterModel
import com.nexter.application.loginmodule.repository.BaseResponse
import com.nexter.application.loginmodule.viewmodels.RegisterViewModel
import kotlinx.android.synthetic.main.signup_screen.checkbox
import kotlinx.android.synthetic.main.signup_screen.edtConfirmPassword
import kotlinx.android.synthetic.main.signup_screen.edtEmail
import kotlinx.android.synthetic.main.signup_screen.edtFullName
import kotlinx.android.synthetic.main.signup_screen.edtPassword
import kotlinx.android.synthetic.main.signup_screen.imgBack
import kotlinx.android.synthetic.main.signup_screen.imgStrip
import kotlinx.android.synthetic.main.signup_screen.txtConfirmShow
import kotlinx.android.synthetic.main.signup_screen.txtShow
import kotlinx.android.synthetic.main.signup_screen.txtSignup
import kotlinx.android.synthetic.main.signup_screen.txtTermsCondition


class SignupActivity : BaseActivity() {


    private lateinit var viewModel: RegisterViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup_screen)

        viewModel = ViewModelProvider(this)[RegisterViewModel::class.java]


        setClicks()



        viewModel.successReponse.observe(this) {
            when (it) {
                is BaseResponse.Loading -> {
                    showProgress()
                }

                is BaseResponse.Success -> {
                    dismissProgress()
                    processRegsiter(it.data)
                }

                is BaseResponse.Error -> {
                    dismissProgress()

                    processError(it.msg)
                }

                else -> {
                    dismissProgress()
                }
            }
        }

    }

    private fun processError(msg: String?) {

        ToastMsg(msg.toString())
    }

    private fun processRegsiter(model: RegisterModel?) {
        if (model!!.statusCode == 200) {
            ToastMsg(model.message.toString())
            sharePref.saveString(Constant.TOKEN, model.data!!.token)
            sharePref.saveString(Constant.USERNAME, model.data!!.user!!.name.toString())

            sharePref.saveString(Constant.USERID, model.data!!.user!!.id?.toString())
            sharePref.saveString(Constant.USERTYPE, "User")
            sharePref.saveString(Constant.User_Stripe_Id, model.data!!.user!!.stripeId)

            passIntentToNextActivity(this, DashboardActivity::class.java, "")
        } else {

            ToastMsg(model.message.toString())

        }

    }

    private fun setClicks() {

        // Initially hide the password
        edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
        edtConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        var isPasswordVisible = false
        var isConfirmPasswordVisible = false



        txtShow.setOnClickListener {

            edtPassword.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

//            edtPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                // Show password
                edtPassword.transformationMethod = null
                txtShow.text = "Hide"
            } else {
                // Hide password
                edtPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                txtShow.text = "Show"
            }


        }

        txtConfirmShow.setOnClickListener {

//            edtPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

            isConfirmPasswordVisible = !isConfirmPasswordVisible
            if (isConfirmPasswordVisible) {
                // Show password
                edtConfirmPassword.transformationMethod = null
                txtConfirmShow.text = "Hide"

            } else {
                // Hide password
                edtConfirmPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                txtConfirmShow.text = "Show"
            }



        }

        imgStrip.setOnClickListener {

            setAlertDialog()
        }
        imgBack.setOnClickListener {

            finish()
        }

        txtSignup.setOnClickListener {

            if (validation()) {

                viewModel.registerUser(
                    edtFullName.text.toString(),
                    edtEmail.text.toString(),
                    edtPassword.text.toString(),
                    sharePref.getString(Constant.STRIPE_ID, "").toString()
                )

            }
        }


        txtTermsCondition.setOnClickListener {
            val uri =
                Uri.parse(Constant.BASEURL + "privacy-policy") // missing 'http://' will cause crashed
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }


    private fun validation(): Boolean {

        if (edtFullName.text!!.toString().isEmpty()) {
            ToastMsg("Enter name")
            return false
        } else if (edtEmail.text!!.toString().isEmpty()) {
            ToastMsg("Please enter email")
            return false
        } else if (!isValidEmail(edtEmail.text.toString())) {
            ToastMsg("Please enter valid email address")
            return false
        } else if (edtPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter password")
            return false
        } else if (edtPassword.text.toString().length < 6) {
            ToastMsg("The password must be at least 6 characters.")
            return false
        } else if (edtConfirmPassword.text!!.toString().isEmpty()) {
            ToastMsg("Enter confirm password")
            return false
        } else if (edtConfirmPassword.text.toString().length < 6) {
            ToastMsg("The confirm password must be at least 6 characters.")
            return false
        } else if (edtConfirmPassword.text.toString() != edtPassword.text.toString()) {
            ToastMsg("Password and confirm password doesn't match.")
            return false
        } else if (checkbox.isChecked == false) {
            ToastMsg("Please accept Terms & Conditions and Privacy Policy .")
            return false
        }
        return true
    }

    fun setAlertDialog() {

        val builder1 = AlertDialog.Builder(this)
        builder1.setTitle("Nexter")
        builder1.setMessage("If you have already strip account then click YES otherwise click on NO")
        builder1.setCancelable(true)

        builder1.setPositiveButton("YES") { dialog, id ->
//            passIntentToNextActivity(this, StripeWebViewActivity::class.java, "yes")
            startActivity(Intent(this, StripeWebViewActivity::class.java).putExtra("type", "yes"))

            dialog.dismiss()


        }

        builder1.setNegativeButton("NO") { dialog, id ->
//            passIntentToNextActivity(this, StripeWebViewActivity::class.java, "no")

            startActivity(Intent(this, StripeWebViewActivity::class.java).putExtra("type", "no"))
            dialog.dismiss()


        }


        val alert11 = builder1.create()
        alert11.show()

    }

}