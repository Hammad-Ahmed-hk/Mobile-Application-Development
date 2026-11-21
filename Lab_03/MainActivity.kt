package com.example.studentregistration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    StudentRegistrationScreen()
                }
            }
        }
    }
}

@Composable
fun StudentRegistrationScreen() {
    // Individual observable state variables, as required by the lab.
    var fullName by remember { mutableStateOf("") }
    var rollNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var selectedProgramme by remember { mutableStateOf("") }
    var selectedStudyMode by remember { mutableStateOf("") }

    var mobileDevelopment by remember { mutableStateOf(false) }
    var webDevelopment by remember { mutableStateOf(false) }
    var softwareTesting by remember { mutableStateOf(false) }

    var receiveUpdates by remember { mutableStateOf(false) }
    var studyHours by remember { mutableFloatStateOf(0f) }

    var showValidation by remember { mutableStateOf(false) }
    var showSuccess by remember { mutableStateOf(false) }
    var programmeMenuExpanded by remember { mutableStateOf(false) }

    val programmes = listOf(
        "Software Engineering Technology",
        "Computer Science",
        "Information Technology"
    )

    fun formChanged() {
        showSuccess = false
    }

    val nameError = showValidation && fullName.isBlank()
    val rollError = showValidation && rollNumber.isBlank()
    val emailError = showValidation && email.isBlank()
    val programmeError = showValidation && selectedProgramme.isBlank()
    val studyModeError = showValidation && selectedStudyMode.isBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Student Registration Form",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Please enter your registration details.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        HorizontalDivider()

        Text("Student Information", style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold)

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it; formChanged() },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Full Name") },
            placeholder = { Text("Enter full name") },
            singleLine = true,
            isError = nameError,
            supportingText = {
                if (nameError) Text("Full name is required.")
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )

        OutlinedTextField(
            value = rollNumber,
            onValueChange = { rollNumber = it; formChanged() },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Roll Number") },
            placeholder = { Text("Enter roll number") },
            singleLine = true,
            isError = rollError,
            supportingText = {
                if (rollError) Text("Roll number is required.")
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; formChanged() },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email Address") },
            placeholder = { Text("Enter email address") },
            singleLine = true,
            isError = emailError,
            supportingText = {
                if (emailError) Text("Email address is required.")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            )
        )

        HorizontalDivider()
        Text("Programme", style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold)

        Column {
            OutlinedTextField(
                value = selectedProgramme.ifBlank { "Select programme" },
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { programmeMenuExpanded = true },
                readOnly = true,
                label = { Text("Programme") },
                trailingIcon = {
                    TextButton(onClick = { programmeMenuExpanded = true }) {
                        Text("▼")
                    }
                },
                isError = programmeError,
                supportingText = {
                    if (programmeError) Text("Please select a programme.")
                }
            )
            DropdownMenu(
                expanded = programmeMenuExpanded,
                onDismissRequest = { programmeMenuExpanded = false },
                modifier = Modifier.fillMaxWidth(0.88f)
            ) {
                programmes.forEach { programme ->
                    DropdownMenuItem(
                        text = { Text(programme) },
                        onClick = {
                            selectedProgramme = programme
                            programmeMenuExpanded = false
                            formChanged()
                        }
                    )
                }
            }
        }

        HorizontalDivider()
        Text("Study Mode", style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold)

        listOf("On campus", "Online").forEach { mode ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedStudyMode = mode
                        formChanged()
                    }
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedStudyMode == mode,
                    onClick = {
                        selectedStudyMode = mode
                        formChanged()
                    }
                )
                Spacer(Modifier.width(8.dp))
                Text(mode)
            }
        }
        if (studyModeError) {
            Text("Please select a study mode.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall)
        }

        HorizontalDivider()
        Text("Areas of Interest", style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold)

        InterestCheckbox("Mobile Development", mobileDevelopment) {
            mobileDevelopment = it
            formChanged()
        }
        InterestCheckbox("Web Development", webDevelopment) {
            webDevelopment = it
            formChanged()
        }
        InterestCheckbox("Software Testing", softwareTesting) {
            softwareTesting = it
            formChanged()
        }

        HorizontalDivider()
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Receive course updates", fontWeight = FontWeight.Medium)
                Text("Optional", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(
                checked = receiveUpdates,
                onCheckedChange = {
                    receiveUpdates = it
                    formChanged()
                }
            )
        }

        HorizontalDivider()
        Text("Weekly Study Hours", style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold)
        Text("${studyHours.toInt()} hours per week",
            style = MaterialTheme.typography.bodyLarge)
        Slider(
            value = studyHours,
            onValueChange = {
                studyHours = it
                formChanged()
            },
            valueRange = 0f..20f,
            steps = 19
        )
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween) {
            Text("0 hours", style = MaterialTheme.typography.labelSmall)
            Text("20 hours", style = MaterialTheme.typography.labelSmall)
        }

        if (showSuccess) {
            Text(
                text = "Registration form completed successfully.",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    showValidation = true
                    showSuccess = fullName.isNotBlank() &&
                        rollNumber.isNotBlank() &&
                        email.isNotBlank() &&
                        selectedProgramme.isNotBlank() &&
                        selectedStudyMode.isNotBlank()
                }
            ) {
                Text("Register")
            }

            TextButton(
                modifier = Modifier.weight(1f),
                onClick = {
                    fullName = ""
                    rollNumber = ""
                    email = ""
                    selectedProgramme = ""
                    selectedStudyMode = ""
                    mobileDevelopment = false
                    webDevelopment = false
                    softwareTesting = false
                    receiveUpdates = false
                    studyHours = 0f
                    showValidation = false
                    showSuccess = false
                    programmeMenuExpanded = false
                }
            ) {
                Text("Reset")
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun InterestCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}
