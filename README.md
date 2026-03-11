# Doctor Scanner App 🏥

A modern Android doctor app built with Jetpack Compose featuring secure login, QR code scanning, and PDF document viewing.

## Features ✨

- **Rich Login UI** with gradient background and Material Design 3
- **Dummy Authentication** (ID: `doctor`, Password: `123456`)
- **QR Code Scanner** with camera integration and scanning animation
- **PDF Viewer** for medical documents
- **Modern Navigation** with smooth transitions
- **Medical Theme** with professional color scheme

## Screenshots 📱

### Login Screen
- Beautiful gradient background
- Input validation with error messages  
- Loading animations
- Demo credentials display

### QR Scanner
- Live camera preview
- Scanning overlay with corner brackets
- Animated scanning line
- Fake scanning progress with realistic animation
- Permission handling

### PDF Viewer  
- Full-screen PDF display
- Zoom and pan functionality
- Error handling for missing files
- Professional medical document theming

## Setup Instructions 🚀

### 1. PDF File Placement
To display your PDF document in the app:

1. Navigate to the assets folder:
   ```
   /app/src/main/assets/
   ```

2. Place your PDF file and rename it to:
   ```
   sample_document.pdf
   ```

3. Complete file path should be:
   ```
   /app/src/main/assets/sample_document.pdf
   ```

### 2. Build and Run
```bash
./gradlew assembleDebug
# or
./gradlew installDebug
```

## App Flow 🔄

1. **Login Screen**: Enter credentials (doctor/123456)
2. **QR Scanner**: Tap scan button for fake scanning animation  
3. **PDF Viewer**: Automatically opens the placed PDF document

## Technical Details 🛠️

### Dependencies
- **Jetpack Compose** - Modern Android UI toolkit
- **Navigation Compose** - Type-safe navigation
- **CameraX** - Camera functionality for QR scanning
- **ZXing** - QR code processing (for future real scanning)
- **PDFViewer** - PDF document rendering
- **Material Design 3** - Modern UI components

### Architecture
- **Single Activity** with Compose Navigation
- **MVVM Pattern** ready structure
- **State Management** with Compose State
- **Permission Handling** for camera access

### Permissions Required
- `android.permission.CAMERA` - For QR code scanning

## Customization 🎨

### Change PDF File Name
Edit `PDFViewerScreen.kt` and update:
```kotlin
fromAsset("your_pdf_name.pdf")
```

### Update Login Credentials  
Edit `LoginScreen.kt` and modify:
```kotlin
if (username == "your_id" && password == "your_password") {
    // Login logic
}
```

### Modify UI Colors
Update colors in `Color.kt`:
```kotlin
val MedicalBlue = Color(0xFF2196F3)  // Change to your brand color
```

## File Structure 📁

```
app/src/main/
├── java/com/example/docscanner/
│   ├── MainActivity.kt              # Main entry point
│   ├── navigation/
│   │   └── NavGraph.kt             # Navigation setup
│   └── ui/
│       ├── screens/
│       │   ├── LoginScreen.kt      # Login with authentication
│       │   ├── QRScannerScreen.kt  # Camera and scanning
│       │   └── PDFViewerScreen.kt  # Document display
│       └── theme/                  # App theming
├── assets/
│   ├── sample_document.pdf         # ← Place your PDF here
│   └── README_PDF_PLACEMENT.txt    # Instructions
└── AndroidManifest.xml             # Permissions and config
```

## Future Enhancements 🚧

- Real QR code scanning and processing
- Multiple PDF document support
- User authentication with backend
- Document encryption/security
- Cloud storage integration
- Biometric authentication

## Troubleshooting 🔧

### PDF Not Loading
1. Verify file is named `sample_document.pdf`
2. Check file is in `/app/src/main/assets/` directory
3. Ensure PDF is not corrupted
4. Check file size (keep under 10MB)

### Camera Permission Issues
- Grant camera permission manually in app settings
- Restart app after granting permission

### Build Issues
```bash
./gradlew clean
./gradlew build
```

## Support 💬

For issues or questions:
1. Check the troubleshooting section above
2. Verify all files are in correct locations  
3. Ensure all dependencies are properly synced

---

**Happy Coding! 👨‍⚕️📱**