package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.MediatorLiveData

class CarViewModel : ViewModel() {

    private val _selectedCar = MutableLiveData<Car?>()
    val selectedCar: LiveData<Car?> = _selectedCar

    private val _isExpressShipping = MutableLiveData(false)
    val isExpressShipping: LiveData<Boolean> = _isExpressShipping

    private val _isDiscountApplied = MutableLiveData(true)
    val isDiscountApplied: LiveData<Boolean> = _isDiscountApplied

    private val _totalPrice = MediatorLiveData<Double>()
    val totalPrice: LiveData<Double> = _totalPrice

    init {
        // MediatorLiveData-ს წყაროების დამატება. როცა რომელიმე მათგანი იცვლება,
        // ხელახლა სრულდება საერთო ფასის გამოთვლა (calculateTotal)
        _totalPrice.addSource(_selectedCar) { calculateTotal() }
        _totalPrice.addSource(_isExpressShipping) { calculateTotal() }
        _totalPrice.addSource(_isDiscountApplied) { calculateTotal() }
    }

    private fun calculateTotal() {
        val car = _selectedCar.value
        val isExpress = _isExpressShipping.value ?: false
        val hasDiscount = _isDiscountApplied.value ?: true
        
        if (car != null) {
            val basePrice = car.price
            // 5%-იანი ფასდაკლების გამოკლება (ფასი * 0.95)
            val priceAfterDiscount = if (hasDiscount) basePrice * 0.95 else basePrice
            // მიწოდების საფასურის განსაზღვრა (Express: $1700, Standard: $0)
            val shipCost = if (isExpress) 1700.0 else 0.0
            // საბოლოო ფასის დაჯამება
            _totalPrice.value = priceAfterDiscount + shipCost
        } else {
            _totalPrice.value = 0.0
        }
    }

    fun selectCar(car: Car) {
        _selectedCar.value = car
        _isDiscountApplied.value = true // ყოველთვის ჩაირთოს ფასდაკლება ახალ მანქანაზე
        _isExpressShipping.value = false // დაუბრუნდეს სტანდარტულ მიწოდებას
    }

    fun setExpressShipping(isExpress: Boolean) {
        _isExpressShipping.value = isExpress
    }

    fun setDiscountApplied(applied: Boolean) {
        _isDiscountApplied.value = applied
    }
}