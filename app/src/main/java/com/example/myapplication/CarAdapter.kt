package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemCarBinding
import java.text.NumberFormat
import java.util.Locale

class CarAdapter(
    private val cars: List<Car>,
    private val onCarClick: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    class CarViewHolder(val binding: ItemCarBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        // XML დიზაინის გარდაქმნა
        val binding = ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.binding.apply {
            tvCarName.text = car.name
            // რიცხვითი მნიშვნელობის გადაყვანა ვალუტის ფორმატში
            val formatter = NumberFormat.getCurrencyInstance(Locale.US)
            tvCarPrice.text = formatter.format(car.price)
            ivCar.setImageResource(car.imageRes)


            root.setOnClickListener { onCarClick(car) }
        }
    }

    override fun getItemCount() = cars.size
}