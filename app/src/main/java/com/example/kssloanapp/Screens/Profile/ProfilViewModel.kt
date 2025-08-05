package com.example.kssloanapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    private val _totalForms = MutableStateFlow(0)
    val totalForms: StateFlow<Int> = _totalForms

    private val _approvedForms = MutableStateFlow(0)
    val approvedForms: StateFlow<Int> = _approvedForms

    private val _rejectedForms = MutableStateFlow(0)
    val rejectedForms: StateFlow<Int> = _rejectedForms

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun fetchLoanFormCounts() {
        val currentUserEmail = auth.currentUser?.email ?: return

        viewModelScope.launch {
            firestore.collection("loanForms")
                .whereEqualTo("email", currentUserEmail)
                .get()
                .addOnSuccessListener { documents ->
                    val allForms = documents.size()
                    val approved = documents.count { it.getString("status") == "Approved" }
                    val rejected = documents.count { it.getString("status") == "Rejected" }

                    _totalForms.value = allForms
                    _approvedForms.value = approved
                    _rejectedForms.value = rejected
                }
                .addOnFailureListener {
                    _totalForms.value = 0
                    _approvedForms.value = 0
                    _rejectedForms.value = 0
                }
        }
    }
}
