package com.gestionstock

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "GestionStock.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE products (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                category TEXT,
                quantity INTEGER,
                purchasePrice REAL,
                sellingPrice REAL,
                expirationDate TEXT
            )
        """)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS products")
        onCreate(db)
    }

    fun addProduct(product: Product): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", product.name)
            put("category", product.category)
            put("quantity", product.quantity)
            put("purchasePrice", product.purchasePrice)
            put("sellingPrice", product.sellingPrice)
            put("expirationDate", product.expirationDate)
        }

        return db.insert("products", null, values) != -1L
    }

    fun getProducts(): List<Product> {
        val products = mutableListOf<Product>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM products", null)

        cursor.use {
            while (it.moveToNext()) {
                products.add(
                    Product(
                        id = it.getInt(0),
                        name = it.getString(1),
                        category = it.getString(2),
                        quantity = it.getInt(3),
                        purchasePrice = it.getDouble(4),
                        sellingPrice = it.getDouble(5),
                        expirationDate = it.getString(6)
                    )
                )
            }
        }
        return products
    }
    }
