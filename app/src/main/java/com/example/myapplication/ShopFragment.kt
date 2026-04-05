package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.myapplication.databinding.FragmentShopBinding

class ShopFragment : Fragment() {

    private var _binding: FragmentShopBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: CarViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // ფრაგმენტის XML დიზაინის შემოტანა
        _binding = FragmentShopBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // მანქანების სია
        val cars = listOf(
            Car(1, "BMW M3 (F80 generation)", 38000.0, R.drawable.bmw_m3),
            Car(2, "Mercedes-Benz CLA-Class (Second Generation)", 46400.0, R.drawable.mercedes_cla),
            Car(3, "Porsche 911 GT3 RS (991.1 Generation)", 189000.0, R.drawable.porsche_911),
            Car(4, "Ferrari 488 Spider", 260000.0, R.drawable.ferrari_488)
        )

        val adapter = CarAdapter(cars) { car ->
            val fragment = PaymentFragment()
            val bundle = Bundle()
            // არჩეული მანქანის ობიექტის ჩადება Bundle-ში გადასაცემად
            bundle.putParcelable("selected_car", car)
            fragment.arguments = bundle

            // გადასვლა გადახდის ფრაგმენტზე
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        // RecyclerView-სთვის ადაპტერის მინიჭება
        binding.rvCars.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}