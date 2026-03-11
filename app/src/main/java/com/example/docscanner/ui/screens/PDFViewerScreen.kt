package com.example.docscanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Article
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PDFViewerScreen(
    onBackPressed: () -> Unit
) {
    var isLoading by remember { mutableStateOf(true) }
    
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(1500)
        isLoading = false
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Medical Document",
                    fontWeight = FontWeight.Medium
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackPressed) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF2196F3),
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            )
        )
        
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFF2196F3),
                        strokeWidth = 4.dp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Loading document...",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF2196F3)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(20.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Article,
                                contentDescription = "Document",
                                modifier = Modifier.size(48.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "🏥 HealthSaarthi",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "CLINICAL HEALTH PROFILE",
                                fontSize = 14.sp,
                                color = Color.White.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Medical Summary for Healthcare Professionals",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Generated: 25/02/2026 10:34:37",
                                fontSize = 10.sp,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
                
                item {
                    DocumentSection("PATIENT INFORMATION") {
                        PatientInfoRow("Name", "Aditya Kumrawat")
                        PatientInfoRow("DOB", "15/06/2006 (Age: 19 years)")
                        PatientInfoRow("Gender", "Male")
                        PatientInfoRow("Blood Group", "O+")
                        PatientInfoRow("BMI", "23.1 kg/m² (Height: 180cm, Weight: 75kg)")
                        PatientInfoRow("Emergency Contact", "Ramesh Kumrawat (Father)")
                        PatientInfoRow("Phone", "+91 9876543210")
                    }
                }
                
                item {
                    DocumentSection("CHIEF COMPLAINTS & PRESENT ILLNESS") {
                        Text(
                            text = "Chief Complaints:",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1976D2)
                        )
                        Text(
                            text = "Intermittent chest tightness during exertion",
                            fontSize = 14.sp,
                            color = Color(0xFF424242),
                            modifier = Modifier.padding(start = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "History of Present Illness:",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1976D2)
                        )
                        Text(
                            text = "Patient reports intermittent chest tightness during moderate to vigorous physical activity, duration 2 months. No associated dyspnea, palpitations, or syncope. Symptoms resolve with rest within 2-3 minutes.",
                            fontSize = 14.sp,
                            color = Color(0xFF424242),
                            lineHeight = 20.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
                
                item {
                    DocumentSection("PAST MEDICAL HISTORY") {
                        MedicalHistoryItem(
                            condition = "Type 2 Diabetes Mellitus",
                            icdCode = "E11.9",
                            diagnosed = "15/03/2021",
                            status = "Controlled on medication"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        MedicalHistoryItem(
                            condition = "Essential Hypertension",
                            icdCode = "I10",
                            diagnosed = "20/08/2020",
                            status = "Well controlled"
                        )
                    }
                }
                
                item {
                    DocumentSection("SYSTEM-SPECIFIC ASSESSMENT") {
                        SystemAssessment()
                    }
                }
                
                item {
                    DocumentSection("LABORATORY INVESTIGATIONS") {
                        Text(
                            text = "Date: 15/01/2025",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF666666)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LabResultsTable()
                    }
                }
                
                item {
                    DocumentSection("CURRENT MEDICATIONS") {
                        MedicationItem("Metformin", "500 mg PO BID")
                        MedicationItem("Amlodipine", "5 mg PO OD")
                    }
                }
                
                item {
                    DocumentSection("ALLERGIES & ADVERSE DRUG REACTIONS") {
                        AllergyItem(
                            allergen = "Penicillin",
                            reaction = "Cutaneous (rash, urticaria)",
                            severity = "Moderate"
                        )
                    }
                }
                
                item {
                    DocumentSection("FUNCTIONAL ASSESSMENT") {
                        PatientInfoRow("ADL Status", "Independent in all ADLs")
                        PatientInfoRow("Karnofsky Score", "90/100")
                        PatientInfoRow("ECOG Score", "0/5")
                    }
                }
                
                item {
                    DocumentSection("SOCIAL HISTORY & ADVANCE DIRECTIVES") {
                        PatientInfoRow("Smoking", "Never smoker (0 pack-years)")
                        PatientInfoRow("Alcohol", "Non-drinker (0 units/week)")
                        PatientInfoRow("Occupation", "Student")
                        PatientInfoRow("DNR Status", "No")
                        PatientInfoRow("Organ Donation", "Yes")
                    }
                }
                
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF5F5F5)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Generated by HealthSaarthi – Doctor's Copy",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1976D2),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "This clinical summary is generated from patient-reported data and verified medical records.",
                                fontSize = 12.sp,
                                color = Color(0xFF424242),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "For medical use only. Please verify critical information before making clinical decisions.",
                                fontSize = 12.sp,
                                color = Color(0xFF666666),
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                
                item {
                    Text(
                        text = "25/02/2026, 10:34 Clinical Health Profile - Aditya Kumrawat",
                        fontSize = 10.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun DocumentSection(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(20.dp)
                        .background(
                            color = Color(0xFF2196F3),
                            shape = RoundedCornerShape(2.dp)
                        )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1976D2)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun PatientInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF424242)
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = Color(0xFF424242)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun MedicalHistoryItem(
    condition: String,
    icdCode: String,
    diagnosed: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8F9FA)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = condition,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1976D2)
                )
                Text(
                    text = icdCode,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF666666),
                    modifier = Modifier
                        .background(
                            Color(0xFFE3F2FD),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Diagnosed: $diagnosed | Status: $status",
                fontSize = 12.sp,
                color = Color(0xFF424242)
            )
        }
    }
}

@Composable
private fun SystemAssessment() {
    Column {
        AssessmentSystem(
            "Cardiovascular System",
            listOf(
                "Echocardiogram LVEF: 58%",
                "NYHA Class: Class I",
                "Findings: Normal left ventricular systolic function, no regional wall motion abnormalities"
            )
        )
        Spacer(modifier = Modifier.height(12.dp))
        AssessmentSystem(
            "Endocrine System",
            listOf(
                "HbA1c: 7.2%",
                "Fasting Glucose: 128 mg/dL",
                "Management: Not required, managed with Metformin"
            )
        )
        Spacer(modifier = Modifier.height(12.dp))
        AssessmentSystem(
            "Respiratory System",
            listOf(
                "FEV1/FVC Ratio: 82%",
                "SpO2: 98-99% on room air",
                "COPD Status: No COPD"
            )
        )
        Spacer(modifier = Modifier.height(12.dp))
        AssessmentSystem(
            "Psychiatric Assessment",
            listOf(
                "PHQ-9 Score: 6/27",
                "GAD-7 Score: 4/21",
                "Interpretation: Mild depression (PHQ-9: 6), Minimal anxiety (GAD-7: 4)"
            )
        )
    }
}

@Composable
private fun AssessmentSystem(title: String, findings: List<String>) {
    Column {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1976D2)
        )
        findings.forEach { finding ->
            Text(
                text = finding,
                fontSize = 13.sp,
                color = Color(0xFF424242),
                modifier = Modifier.padding(start = 8.dp, top = 2.dp)
            )
        }
    }
}

@Composable
private fun LabResultsTable() {
    Column {
        LabCategoryHeader("Complete Blood Count")
        LabResultRow("Hemoglobin", "14.2 g/dL", "13.5-17.5 g/dL (M)", "Normal")
        LabResultRow("WBC Count", "7,600/μL", "4,000-11,000/μL", "Normal")
        LabResultRow("Platelets", "240,000/μL", "150,000-450,000/μL", "Normal")
        
        Spacer(modifier = Modifier.height(8.dp))
        
        LabCategoryHeader("Lipid Profile")
        LabResultRow("Total Cholesterol", "210 mg/dL", "<200 mg/dL", "High")
        LabResultRow("LDL Cholesterol", "140 mg/dL", "<100 mg/dL", "High")
        LabResultRow("HDL Cholesterol", "38 mg/dL", ">40 mg/dL (M)", "Low")
        LabResultRow("Triglycerides", "180 mg/dL", "<150 mg/dL", "High")
        
        Spacer(modifier = Modifier.height(8.dp))
        
        LabCategoryHeader("Liver Function Tests")
        LabResultRow("AST", "22 U/L", "10-40 U/L", "Normal")
        LabResultRow("ALT", "24 U/L", "7-56 U/L", "Normal")
        
        Spacer(modifier = Modifier.height(8.dp))
        
        LabCategoryHeader("Renal Function Tests")
        LabResultRow("Creatinine", "1.0 mg/dL", "0.7-1.3 mg/dL (M)", "Normal")
        LabResultRow("eGFR", "92 mL/min/1.73m²", ">90 mL/min/1.73m²", "Normal")
    }
}

@Composable
private fun LabCategoryHeader(category: String) {
    Text(
        text = category,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF1976D2),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun LabResultRow(
    parameter: String,
    value: String,
    referenceRange: String,
    status: String
) {
    val statusColor = when (status.lowercase()) {
        "normal" -> Color(0xFF4CAF50)
        "high" -> Color(0xFFF44336)
        "low" -> Color(0xFFFF9800)
        else -> Color(0xFF424242)
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 1.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFAFAFA)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = parameter,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF424242),
                modifier = Modifier.weight(2f)
            )
            Text(
                text = value,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF212121),
                modifier = Modifier.weight(1.5f),
                textAlign = TextAlign.Center
            )
            Text(
                text = referenceRange,
                fontSize = 10.sp,
                color = Color(0xFF666666),
                modifier = Modifier.weight(1.8f),
                textAlign = TextAlign.Center
            )
            Text(
                text = status,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = statusColor,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun MedicationItem(name: String, dosage: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1976D2)
        )
        Text(
            text = dosage,
            fontSize = 14.sp,
            color = Color(0xFF424242),
            modifier = Modifier
                .background(
                    Color(0xFFE8F5E8),
                    RoundedCornerShape(4.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun AllergyItem(
    allergen: String,
    reaction: String,
    severity: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF3E0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = allergen,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
                Text(
                    text = "Severity: $severity",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFFF9800),
                    modifier = Modifier
                        .background(
                            Color(0xFFFFF8E1),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = reaction,
                fontSize = 13.sp,
                color = Color(0xFF424242)
            )
        }
    }
}