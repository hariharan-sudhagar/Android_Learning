package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val cartItems = mutableListOf<Product>()
    private lateinit var cartAdapter: CartAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val productRecyclerView = findViewById<RecyclerView>(R.id.productRecyclerView)
        val cartRecyclerView = findViewById<RecyclerView>(R.id.cartRecyclerView)
        val checkoutButton = findViewById<Button>(R.id.checkoutButton)

        productRecyclerView.layoutManager = LinearLayoutManager(this)
        cartRecyclerView.layoutManager = LinearLayoutManager(this)

        val products = listOf(
            Product("🍎", "Apple", "$2.00"),
            Product("🍌", "Banana", "$1.50"),
            Product("🥛", "Milk", "$3.00"),
            Product("🍫", "Chocolate", "$2.50"),
            Product("🍇", "Grapes", "$2.80"),
            Product("🍊", "Orange", "$1.80"),
            Product("🍉", "Watermelon", "$3.50"),
            Product("🍍", "Pineapple", "$4.00"),
            Product("🥭", "Mango", "$2.70"),
            Product("🥩", "Steak", "$6.50"),
            Product("🍗", "Chicken", "$5.00"),
            Product("🥚", "Eggs (Dozen)", "$3.20"),
            Product("☕", "Coffee", "$4.50"),
            Product("🥤", "Soda", "$1.80")
        )


        cartAdapter = CartAdapter(cartItems)
        cartRecyclerView.adapter = cartAdapter

        productRecyclerView.adapter = ProductAdapter(products) { product ->
            cartItems.add(product)
            cartAdapter.notifyDataSetChanged()
        }

        checkoutButton.setOnClickListener {
            val totalPrice = cartItems.sumOf { it.price.replace("$", "").toDouble() }
            val message = "You have ${cartItems.size} items in your cart.\nTotal: $${"%.2f".format(totalPrice)}"

            AlertDialog.Builder(this)
                .setTitle("Checkout Summary")
                .setMessage(message)
                .setPositiveButton("Confirm") { dialog, _ ->
                    Toast.makeText(this, "Order confirmed!", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }


    }
}
