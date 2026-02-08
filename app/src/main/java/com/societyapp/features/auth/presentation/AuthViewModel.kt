package com.societyapp.features.auth.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.societyapp.data.models.User
import com.societyapp.data.models.UserRole
import com.societyapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {
    
    private val _authState = mutableStateOf(AuthState())
    val authState: State<AuthState> = _authState
    
    private var verificationId: String? = null
    
    fun sendOTP(phoneNumber: String) {
        _authState.value = _authState.value.copy(isLoading = true, error = null)
        
        // Format phone number for Firebase (add country code if needed)
        val formattedPhone = if (phoneNumber.startsWith("+91")) phoneNumber else "+91$phoneNumber"
        
        // Firebase Phone Auth implementation would go here
        // For demo purposes, we'll simulate OTP sending
        viewModelScope.launch {
            try {
                // Simulate OTP sending delay
                kotlinx.coroutines.delay(2000)
                
                // For demo, we'll set a mock verification ID
                verificationId = "mock_verification_id"
                
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    phoneNumber = formattedPhone,
                    otpSent = true
                )
            } catch (e: Exception) {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to send OTP"
                )
            }
        }
    }
    
    fun verifyOTP(otp: String) {
        _authState.value = _authState.value.copy(isLoading = true, error = null)
        
        viewModelScope.launch {
            try {
                // For demo purposes, we'll accept "123456" as valid OTP
                if (otp == "123456") {
                    // Check if user exists
                    val existingUser = userRepository.getUserByPhone(_authState.value.phoneNumber)
                    
                    if (existingUser != null) {
                        // User exists, log them in
                        _authState.value = _authState.value.copy(
                            isLoading = false,
                            isAuthenticated = true,
                            currentUser = existingUser,
                            needsOnboarding = false
                        )
                    } else {
                        // New user, needs onboarding
                        _authState.value = _authState.value.copy(
                            isLoading = false,
                            isAuthenticated = true,
                            needsOnboarding = true
                        )
                    }
                } else {
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        error = "Invalid OTP"
                    )
                }
            } catch (e: Exception) {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to verify OTP"
                )
            }
        }
    }
    
    fun completeOnboarding(
        name: String,
        role: UserRole,
        flatNo: String,
        tower: String
    ) {
        _authState.value = _authState.value.copy(isLoading = true)
        
        viewModelScope.launch {
            try {
                val newUser = User(
                    userId = firebaseAuth.currentUser?.uid ?: System.currentTimeMillis().toString(),
                    role = role,
                    name = name,
                    phone = _authState.value.phoneNumber,
                    flatNo = flatNo,
                    tower = tower,
                    isVerified = role != UserRole.RESIDENT // Non-residents need admin approval
                )
                
                userRepository.insertUser(newUser)
                
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    currentUser = newUser,
                    needsOnboarding = false,
                    isAuthenticated = true
                )
            } catch (e: Exception) {
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to complete onboarding"
                )
            }
        }
    }
    
    fun checkAuthenticationStatus() {
        viewModelScope.launch {
            val currentUserPhone = firebaseAuth.currentUser?.phoneNumber
            if (currentUserPhone != null) {
                val user = userRepository.getUserByPhone(currentUserPhone)
                if (user != null) {
                    _authState.value = _authState.value.copy(
                        isAuthenticated = true,
                        currentUser = user,
                        phoneNumber = currentUserPhone,
                        needsOnboarding = false
                    )
                }
            }
        }
    }
    
    fun signOut() {
        firebaseAuth.signOut()
        _authState.value = AuthState()
    }
    
    fun clearError() {
        _authState.value = _authState.value.copy(error = null)
    }
}

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val phoneNumber: String = "",
    val otpSent: Boolean = false,
    val needsOnboarding: Boolean = false,
    val currentUser: User? = null,
    val error: String? = null
)