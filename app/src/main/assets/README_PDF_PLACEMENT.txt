PDF FILE PLACEMENT INSTRUCTIONS
=====================================

To display your PDF document in the app:

1. Place your PDF file in this assets folder: 
   /app/src/main/assets/

2. Rename your PDF file to: sample_document.pdf

3. The complete path should be:
   /app/src/main/assets/sample_document.pdf

4. Rebuild and run the app

5. After scanning the QR code, your PDF will be displayed automatically

Note: The assets folder is included in the APK and the PDF will be accessible 
within the app without requiring external storage permissions.

Alternative file names you can use (update PDFViewerScreen.kt accordingly):
- medical_report.pdf
- patient_document.pdf  
- lab_results.pdf

File size recommendations:
- Keep PDF files under 10MB for better performance
- Compress images in PDF if file size is large