package com.nexter.application.donationmodule

import android.app.ProgressDialog
import android.content.DialogInterface
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.nexter.application.R
import com.nexter.application.databinding.FragmentAddCardDetailBinding
import com.nexter.application.donationmodule.models.Craete_CardToken
import com.nexter.application.donationmodule.models.StripeErrorResponse
import com.nexter.application.donationmodule.models.postPaymentModel
import com.nexter.application.retrofit.UserNetwork
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class AddCardDetailFragment(
    var paymentActivity: PaymentActivity, var campainamount: String?, var camp_id: String?
) : Fragment(), View.OnClickListener {


    lateinit var binding: FragmentAddCardDetailBinding
    lateinit var pDialog: ProgressDialog


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment

        binding = FragmentAddCardDetailBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.txtAmount.setText(campainamount)

        pDialog = ProgressDialog(requireContext())
        pDialog.setCancelable(false)
        pDialog.setMessage("Loading...")

        binding.edtCardNumber.doAfterTextChanged { text ->
            val formattedText = text.toString().replace(" ", "").chunked(4).joinToString(" ")

            if (formattedText != text.toString()) {
                binding.edtCardNumber.setText(formattedText)
                binding.edtCardNumber.setSelection(binding.edtCardNumber.length())
            }
        }
        lisener()

    }

    fun lisener() {
        binding.txtSendPayment.setOnClickListener(this)
        binding.imgBackk.setOnClickListener(this)
    }


    override fun onClick(v: View?) {
        when (v!!.id) {
            R.id.txtSendPayment -> {
                if (validation()) {


                    var cardNumber = binding.edtCardNumber.text.toString()
                    var cardMonth = binding.edtExpiryYear.text.toString()
                    var cardExpiry = binding.edtExpiryMonth.text.toString()
                    var cardCvv = binding.edtCvv.text.toString()

                    showProgress()

                    UserNetwork.getStripe()
                        .createCardInterface(cardNumber, cardExpiry, cardMonth, cardCvv)
                        .enqueue(object : Callback<Craete_CardToken> {

                            override fun onResponse(
                                call: Call<Craete_CardToken>, response: Response<Craete_CardToken>
                            ) {
                                if (response.isSuccessful) {
                                    payList(
                                        response.body()?.id ?: "",
                                        response.body()?.card?.last4 ?: ""
                                    )
                                    Log.e("111", "onResponse: " + response)

                                } else {

                                    dismissProgress()
                                    val errorResponse: StripeErrorResponse? = Gson().fromJson(
                                        response.errorBody()?.string(),
                                        StripeErrorResponse::class.java
                                    )

                                    Toast.makeText(
                                        requireContext(),
                                        errorResponse!!.error.message,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                }
                            }


                            override fun onFailure(call: Call<Craete_CardToken>, t: Throwable) {

                                if (t.message.equals("Payment Required")) {
                                    Toast.makeText(requireContext(), t.message, Toast.LENGTH_SHORT)
                                        .show()
                                    Log.e("1234234", "onResponse: " + t.message)
                                }
                            }
                        })
                }
            }


            R.id.imgBackk -> {

                paymentActivity.finish()

            }
        }
    }


    fun validation() : Boolean {
        if(  binding.edtCvv.text.toString() == ""){
            Toast.makeText(requireContext(), "please enter valid cvv", Toast.LENGTH_SHORT).show()
            return false
        }
      return true
    }


    fun payList(id: String, amout: String) {
        showProgress()

        var hashMapp = HashMap<String, Any>()
        hashMapp["token"] = id
        hashMapp["campaign_id"] = camp_id ?: ""
        hashMapp["amount"] = campainamount ?: ""

        UserNetwork.retrofit.postPaymentInterface(hashMapp)
            .enqueue(object : Callback<postPaymentModel> {
                override fun onResponse(
                    call: Call<postPaymentModel>, response: Response<postPaymentModel>
                ) {
                    dismissProgress()
                    showSettingsDialog()

                }

                override fun onFailure(call: Call<postPaymentModel>, t: Throwable) {
                    dismissProgress()

                }


            })


    }


    private fun showSettingsDialog() {
        val builder: AlertDialog.Builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Payment Done Successfully")
        builder.setMessage("Thank You ")
        builder.setPositiveButton(
            "Ok",
            DialogInterface.OnClickListener { dialog, which ->
                dialog.cancel()
             paymentActivity.finish()
            })
        builder.setNegativeButton(
            "Cancel",
            DialogInterface.OnClickListener { dialog, which -> dialog.cancel() })
        builder.show()
    }




    fun showPaymentDialog() {
        val dialog = AlertDialog.Builder(requireContext()).setTitle(" Payment Done Successfully")
            .setMessage(" Thank You ")


        val alert = dialog.create()
        alert.show()

// Hide after some seconds
        val handler = Handler()
        val runnable = Runnable {
            if (alert.isShowing) {
                alert.dismiss()
            }
        }

        alert.setOnDismissListener {
            handler.removeCallbacks(runnable)
        }

        handler.postDelayed(runnable, 3000)

//        paymentActivity.finish()


    }


    fun showProgress() {
        pDialog.show()
    }

    fun dismissProgress() {
        pDialog.dismiss()
    }
}


//    private fun setCardDetail() {
//
//
//        txtAmount.text = "$" + amount!! + ".00"
//
//
//
//
//
//        if (paymentActivity.sharePref.getString(
//                Constant.CardSave, ""
//            ).equals("Yes")
//        ) {
//
//            saveCardCheck.isChecked = true
//            edtCardNumber.setText(paymentActivity.sharePref.getString(Constant.CardNumber, ""))
//            edtExpiryMonth.setText(paymentActivity.sharePref.getString(Constant.CardMonth, ""))
//            edtExpiryYear.setText(paymentActivity.sharePref.getString(Constant.CardYear, ""))
//            edtCvv.setText(paymentActivity.sharePref.getString(Constant.CardCvv, ""))
//            edtCardHolderName.setText(paymentActivity.sharePref.getString(Constant.CardName, ""))
//        }


/*      edtExpiryDate.addTextChangedListener(object : TextWatcher {
          override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
          override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
              var current = s.toString()
              if (current.length == 2 && start == 1) {
                  edtExpiryDate.setText("$current/")
                  edtExpiryDate.setSelection(current.length + 1)
              } else if (current.length == 2 && before == 1) {
                  current = current.substring(0, 1)
                  edtExpiryDate.setText(current)
                  edtExpiryDate.setSelection(current.length)
              }
          }

          override fun afterTextChanged(s: Editable) {}
      })*/

/*
        edtExpiryDate.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(p0: Editable?) {}

            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}

            override fun onTextChanged(p0: CharSequence?, start: Int, removed: Int, added: Int) {
                if (start == 1 && start+added == 2 && p0?.contains('/') == false) {
                    edtExpiryDate.setText("$p0/")
                } else if (start == 3 && start-removed == 2 && p0?.contains('/') == true) {
                    edtExpiryDate.setText(p0.toString().replace("/", ""))
                }
            }
        })
*/


//    private fun setClicks() {
//
//        imgBack.setOnClickListener {
//            paymentActivity.finish()
//            paymentActivity.supportFragmentManager.popBackStack()
//
//
////            requireFragmentManager().popBackStack()
////childFragmentManager.popBackStack()
//        }
//
//        txtSave.setOnClickListener {
//
//            if (Validation()) {
//                addcardViewModel = ViewModelProvider(this)[AddCardViewModel::class.java]
//                addcardViewModel.addCardApi(
//                    edtCardNumber.text.toString(),
//                    edtExpiryMonth.text.toString(),
//                    edtExpiryYear.text.toString(),
//                    edtCvv.text.toString(),
//                    amount!!, camp_id!!
//                )
//
//                addcardViewModel.adCardResponse.observe(paymentActivity) {
//                    when (it) {
//                        is BaseResponse.Loading -> {
//                            paymentActivity.showProgress()
//                        }
//
//                        is BaseResponse.Success -> {
//                            paymentActivity.dismissProgress()
//                            successResponse(it.data)
//
//
//                        }
//
//                        is BaseResponse.Error -> {
//                        }
//                        else -> {
//                            paymentActivity.dismissProgress()
//                        }
//                    }
//                }
//            }
//
//        }
//    }
//

//    private fun succcessMessage(amount: String?) {
//
//        val dialog = Dialog(paymentActivity)
//        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        dialog.setCancelable(false)
//        dialog.setContentView(R.layout.payment_sucess_dialog)
//        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
//
//        dialog.show()
//
//        val txtAmt: TextView = dialog.findViewById(R.id.txtAmt)
//        val imgCancel: ImageView = dialog.findViewById(R.id.imgCancel)
//
//        txtAmt.text = "$$amount"
//
//        imgCancel.setOnClickListener {
//
//            dialog.dismiss()
//
//            paymentActivity.finish()
////            paymentActivity.passIntentWithFinish(paymentActivity, DashboardActivity::class.java, "")
//        }
//    }

//    private fun Validation(): Boolean {
//        if (edtCardNumber.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card detail")
//            return false
//        } else if (edtExpiryMonth.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card expire month")
//            return false
//        } else if (edtExpiryYear.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card expire year")
//            return false
//        } else if (edtCvv.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card cvv number")
//            return false
//        } else if (edtCardHolderName.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card holder name")
//            return false
//        }
//
//        return true
//    }


//    private fun successResponse(data: AddcardModel?) {
//
//
//        if (data!!.data!!.status.equals("failed")) {
//
//            paymentActivity.ToastMsg(data.message!!)
//        } else {
//
//
//            if (saveCardCheck.isChecked) {
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardSave,
//                    "Yes"
//                )
//
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardNumber,
//                    edtCardNumber.text.toString()
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardMonth,
//                    edtExpiryMonth.text.toString()
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardYear,
//                    edtExpiryYear.text.toString()
//                )
//                paymentActivity.sharePref.saveString(Constant.CardCvv, edtCvv.text.toString())
//                paymentActivity.sharePref.saveString(
//                    Constant.CardName,
//                    edtCardHolderName.text.toString()
//                )
//            } else {
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardSave,
//                    "No"
//                )
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardNumber,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardMonth,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardYear,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(Constant.CardCvv, "")
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardName,
//                    ""
//                )
//
//
//            }
//
//
//            succcessMessage(data.data!!.amount)
//
//        }
//
//
//    }

//
//
//                        }
//
//                        is BaseResponse.Error -> {
//                        }
//                        else -> {
//                            paymentActivity.dismissProgress()
//                        }
//                    }
//                }
//            }
//
//        }
//    }
//
//
//    private fun succcessMessage(amount: String?) {
//
//        val dialog = Dialog(paymentActivity)
//        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        dialog.setCancelable(false)
//        dialog.setContentView(R.layout.payment_sucess_dialog)
//        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
//
//        dialog.show()
//
//        val txtAmt: TextView = dialog.findViewById(R.id.txtAmt)
//        val imgCancel: ImageView = dialog.findViewById(R.id.imgCancel)
//
//        txtAmt.text = "$$amount"
//
//        imgCancel.setOnClickListener {
//
//            dialog.dismiss()
//
//            paymentActivity.finish()
////            paymentActivity.passIntentWithFinish(paymentActivity, DashboardActivity::class.java, "")
//        }
//    }
//
//    private fun Validation(): Boolean {
//        if (edtCardNumber.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card detail")
//            return false
//        } else if (edtExpiryMonth.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card expire month")
//            return false
//        } else if (edtExpiryMonth.text.toString().toInt() > 12) {
//
//            paymentActivity.ToastMsg("Invalid month")
//            return false
//        }
//        else if (edtExpiryYear.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card expire year")
//            return false
//        } else if (edtCvv.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card cvv number")
//            return false
//        } else if (edtCardHolderName.text.toString() == "") {
//
//            paymentActivity.ToastMsg("Enter card holder name")
//            return false
//        }
//
//        return true
//    }
//
//
//    private fun successResponse(data: AddcardModel?) {
//
//
//        if (data!!.data!!.status.equals("failed")) {
//
//            paymentActivity.ToastMsg(data.message!!)
//        } else {
//
//
//            if (saveCardCheck.isChecked) {
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardSave,
//                    "Yes"
//                )
//
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardNumber,
//                    edtCardNumber.text.toString()
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardMonth,
//                    edtExpiryMonth.text.toString()
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardYear,
//                    edtExpiryYear.text.toString()
//                )
//                paymentActivity.sharePref.saveString(Constant.CardCvv, edtCvv.text.toString())
//                paymentActivity.sharePref.saveString(
//                    Constant.CardName,
//                    edtCardHolderName.text.toString()
//                )
//            } else {
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardSave,
//                    "No"
//                )
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardNumber,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardMonth,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(
//                    Constant.CardYear,
//                    ""
//                )
//                paymentActivity.sharePref.saveString(Constant.CardCvv, "")
//
//
//                paymentActivity.sharePref.saveString(
//                    Constant.CardName,
//                    ""
//                )
//
//
//            }
//
//
//            succcessMessage(data.data!!.amount)
//
//        }
//
//
//    }
//
//
//}
//>>>>>>> 31d7727e40991c0a7450a70b968ee586ad7112dc
