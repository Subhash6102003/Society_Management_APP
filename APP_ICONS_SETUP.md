# App Icons Setup Guide

## Current Status
The app currently has placeholder icon files to prevent Android Studio compilation errors. You need to replace these with actual PNG images for a production-ready app.

## Quick Setup Using Android Studio (Recommended)

1. **Open Android Studio** and navigate to your project
2. **Right-click** on `app/src/main/res` folder
3. **Select** `New` → `Image Asset`
4. **Choose** "Launcher Icons (Adaptive and Legacy)"
5. **Select** your source asset (PNG, SVG, or use built-in clipart)
6. **Configure** your icon:
   - **Name**: `ic_launcher`
   - **Foreground Layer**: Your main icon design
   - **Background Layer**: Solid color or pattern
7. **Click** "Next" then "Finish"

Android Studio will automatically generate all required files:
- `mipmap-*/ic_launcher.png` (48x48 to 192x192)
- `mipmap-*/ic_launcher_round.png`
- `mipmap-anydpi-v26/ic_launcher.xml`
- `drawable/ic_launcher_background.xml`
- `drawable/ic_launcher_foreground.xml`

## Manual Setup (Alternative)

If you prefer to create icons manually:

### Required Files & Sizes:

**Standard Icons** (`ic_launcher.png`):
- `mipmap-mdpi/`: 48x48 px
- `mipmap-hdpi/`: 72x72 px  
- `mipmap-xhdpi/`: 96x96 px
- `mipmap-xxhdpi/`: 144x144 px
- `mipmap-xxxhdpi/`: 192x192 px

**Round Icons** (`ic_launcher_round.png`):
- Same sizes as above, but with rounded corners

**Adaptive Icons** (Android 8.0+):
- `mipmap-anydpi-v26/ic_launcher.xml`
- `drawable/ic_launcher_background.xml`
- `drawable/ic_launcher_foreground.xml`

### Design Guidelines:

1. **Icon Style**: Material Design guidelines
2. **Safe Zone**: Keep important content within center 66dp circle
3. **Colors**: Use your app's brand colors
4. **Simplicity**: Ensure icon is recognizable at small sizes
5. **Consistency**: Follow platform conventions

## Society Management App Icon Ideas

For a society management app, consider these design elements:
- 🏢 Building/apartment icon
- 🔒 Security shield
- 👥 Community symbol  
- 🏠 Home with checkmark
- 📱 Digital/tech elements

## Testing Your Icons

After adding your icons:
1. **Build** the app (`Ctrl/Cmd + F9`)
2. **Install** on device/emulator
3. **Check** home screen appearance
4. **Test** different launcher styles (some devices use round icons)
5. **Verify** adaptive icon behavior on Android 8.0+

## Production Checklist

Before publishing:
- ✅ Icons display correctly on all target devices
- ✅ Adaptive icons work properly (Android 8.0+)
- ✅ Round icons look good on supporting launchers
- ✅ Icon follows Google Play Store guidelines
- ✅ High resolution versions (512x512) ready for store listing

## Troubleshooting

**Build Errors**: 
- Ensure all PNG files are properly formatted
- Check file naming matches exactly: `ic_launcher.png`
- Verify XML files have correct syntax

**Icon Not Updating**:
- Clear app data on device
- Uninstall and reinstall app
- Check if launcher is caching old icon

**Adaptive Icon Issues**:
- Test foreground/background contrast
- Ensure foreground fits within safe zone
- Verify XML resource references are correct