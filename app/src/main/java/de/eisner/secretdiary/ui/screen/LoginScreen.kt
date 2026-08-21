package de.eisner.secretdiary.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.eisner.secretdiary.data.DiaryRepository
import de.eisner.secretdiary.ui.viewmodel.LoginViewModel
import kotlinx.coroutines.launch

private enum class PinState { CREATE, CONFIRM, ENTER }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val savedPin by viewModel.savedPin.collectAsState()

    var currentState by remember(savedPin) {
        mutableStateOf(if (savedPin == null) PinState.CREATE else PinState.ENTER)
    }
    var firstPinInput by remember { mutableStateOf("") }
    var currentInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val titleText = when (currentState) {
        PinState.CREATE -> "Set New PIN"
        PinState.CONFIRM -> "Confirm New PIN"
        PinState.ENTER -> "Enter PIN"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Lock,
            contentDescription = "Lock",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = titleText,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(
                            color = if (currentInput.length > index) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant,
                            shape = CircleShape
                        )
                )
            }
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = currentInput,
            onValueChange = {
                if (it.length <= 4) {
                    currentInput = it
                    errorMessage = null
                }
            },
            label = { Text("4-digit PIN") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (currentInput.length < 4) {
                    errorMessage = "PIN must be 4 digits"
                    return@Button
                }

                when (currentState) {
                    PinState.CREATE -> {
                        firstPinInput = currentInput
                        currentInput = ""
                        currentState = PinState.CONFIRM
                    }

                    PinState.CONFIRM -> {
                        if (currentInput == firstPinInput) {
                            viewModel.savePin(currentInput) {
                                onLoginSuccess()
                            }
                        } else {
                            errorMessage = "PINs do not match. Try again."
                            currentInput = ""
                            firstPinInput = ""
                            currentState = PinState.CREATE
                        }
                    }

                    PinState.ENTER -> {
                        if (currentInput == savedPin) {
                            onLoginSuccess()
                        } else {
                            errorMessage = "Wrong PIN!"
                            currentInput = ""
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Text(if (currentState == PinState.CREATE) "Next" else "Confirm")
        }
    }
}