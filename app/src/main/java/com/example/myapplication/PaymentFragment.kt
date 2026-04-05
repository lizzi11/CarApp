package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.myapplication.databinding.FragmentPaymentBinding
import java.text.NumberFormat
import java.util.Locale

class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: CarViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        
        // Bundle-დან არჩეული მანქანის წამოღება
        val car = arguments?.getParcelable<Car>("selected_car")
        car?.let {
            viewModel.selectCar(it)
        }
        
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ვალუტის ფორმატირება
        val formatter = NumberFormat.getCurrencyInstance(Locale.US)

        // არჩეული მანქანის მონაცემების (სახელი, სურათი, ფასი) ასახვა UI-ზე
        viewModel.selectedCar.observe(viewLifecycleOwner) { car ->
            car?.let {
                binding.tvItemDesc.text = it.name
                binding.ivItem.setImageResource(it.imageRes)
                binding.tvItemPrice.text = formatter.format(it.price)
            }
        }

        // ფასდაკლების გამოჩენა/დამალვა სტატუსის მიხედვით
        viewModel.isDiscountApplied.observe(viewLifecycleOwner) { isApplied ->
            binding.chipDiscount.visibility = if (isApplied) View.VISIBLE else View.GONE
        }

        // მიწოდების ტიპის მიხედვით შესაბამისი RadioButton-ის მონიშვნა
        viewModel.isExpressShipping.observe(viewLifecycleOwner) { isExpress ->
            binding.rbExpress.isChecked = isExpress
            binding.rbStandard.isChecked = !isExpress
        }

        // საბოლოო ფასის ტექსტის განახლება
        viewModel.totalPrice.observe(viewLifecycleOwner) { total ->
            binding.tvTotalPrice.text = "Total ${formatter.format(total)}"
        }

        // ფასდაკლების გაუქმება
        binding.chipDiscount.setOnCloseIconClickListener {
            viewModel.setDiscountApplied(false)
        }

        // კონტეინერებზე და RadioButton-ებზე კლიკის დამუშავება
        binding.clShippingStandard.setOnClickListener { viewModel.setExpressShipping(false) }
        binding.rbStandard.setOnClickListener { viewModel.setExpressShipping(false) }

        binding.clShippingExpress.setOnClickListener { viewModel.setExpressShipping(true) }
        binding.rbExpress.setOnClickListener { viewModel.setExpressShipping(true) }

        binding.btnPay.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SuccessFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}