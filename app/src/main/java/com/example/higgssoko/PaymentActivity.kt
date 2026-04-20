package com.example.higgssoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch 3 textviews,1 image view ,1 edittext,1  button
        val product_name=findViewById< TextView>(R.id.product_name)
        val product_cost=findViewById< TextView>(R.id.product_cost)
        val product_description=findViewById< TextView>(R.id.product_description)
        val product_photo=findViewById< ImageView>(R.id.product_photo)
        val phone= findViewById<EditText>(R.id.phone)
        val purchsebutton=findViewById<Button>(R.id.purchase)
//    retrieve product details from main activity
        val productname=intent.getStringExtra("product_name")
        val productphoto=intent.getStringExtra("product_photo")
        val productdescription=intent.getStringExtra("product_description")
        val productcost=intent.getIntExtra("product_cost",0)
//        give the textviews and image view actual data
        product_name.text=productname
        product_description.text=productdescription
        product_cost.text="ksh $productcost"
        val imageUrl = "https://markhiggs.alwaysdata.net/static/images/${productphoto}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(product_photo)
//        set onclick listener
        purchsebutton.setOnClickListener {
//            define mpesa api
            val api ="http://markhiggs.alwaysdata.net/api/mpesa_payment"
//            create empty envelop
            val data= RequestParams()
            data.put("amount",productcost)
            data.put("phone",phone.text.toString())
//            define helper and post data
            val helper= ApiHelper(applicationContext)
            helper.post(api,data)
        }

    }
}