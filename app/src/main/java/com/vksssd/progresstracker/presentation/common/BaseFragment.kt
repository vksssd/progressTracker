package com.vksssd.progresstracker.presentation.common

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewbinding.ViewBinding
import com.vksssd.progresstracker.R

abstract class BaseFragment<VB : ViewBinding> : Fragment() {

    private var _binding: VB? = null

    protected val binding: VB
        get() = _binding?:throw IllegalStateException(
            "Binding accessed outside of view lifecycle "+
            "Make sure to access binding only between onCreateView and onDestroyView"
        )

    abstract  fun getViewBinding(inflater: LayoutInflater, container: ViewGroup?) : VB

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = getViewBinding(inflater, container)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

    //just to check in case fragment is still loaded

    protected fun safeNavigate(action: () -> Unit){
        if(isAdded && view != null)
            action()
    }

}