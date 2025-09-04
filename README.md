# HeadlinesNow Android App

A lightweight Android news application with resizable home screen widgets for displaying real-time headlines.

## Features

### Main App
- Real-time news headlines from trusted sources
- Multiple view modes (Grid, List, Compact)
- Search and category filtering
- Dark/Light theme support
- Read Later functionality
- Configurable settings (refresh intervals, display options)

### Home Screen Widgets
- **Standard Widget (4x3)**: Full news widget with multiple headlines
- **Compact Widget (2x2)**: Single headline rotator
- **List Widget (4x3)**: Scrollable list of headlines
- Auto-updating widgets (15min/30min/1hr/2hr intervals)
- Resizable widgets that adapt to different sizes
- Tap to open articles or app
- Widget configuration during placement

## Technical Architecture

### Built With
- **Kotlin** - Primary language
- **Jetpack Compose** - Modern UI toolkit
- **Glance** - Widget framework
- **Hilt** - Dependency injection
- **WorkManager** - Background tasks
- **Retrofit** - Network requests
- **DataStore** - Settings persistence
- **Material Design 3** - UI components

### Widget Implementation
- Uses Jetpack Glance for modern widget development
- Three widget providers for different sizes/layouts
- WorkManager handles automatic updates
- Battery-optimized background updates
- Configuration activity for widget customization

### News API Integration
- Supports NewsAPI.org for real news data
- Category filtering (Technology, Business, Health, etc.)
- Search functionality
- Error handling and offline fallbacks

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24+ (Android 7.0+)
- Kotlin 1.9.22+

### Installation
1. Open Android Studio
2. Choose "Open an existing project"
3. Navigate to the `android_project` folder
4. Wait for Gradle sync to complete

### Configuration
1. Get a free API key from [NewsAPI.org](https://newsapi.org)
2. Replace `YOUR_NEWS_API_KEY_HERE` in `NewsRepository.kt` with your actual API key
3. Alternatively, add it to your `local.properties`:
   ```
   NEWS_API_KEY=your_actual_api_key_here
   ```

### Building
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

## Widget Usage

### Adding Widgets
1. Long press on home screen
2. Select "Widgets"
3. Find "HeadlinesNow" widgets
4. Choose from:
   - **HeadlinesNow** (Standard 4x3)
   - **Headlines Compact** (Compact 2x2)
   - **Headlines List** (List 4x3)
5. Drag to desired location
6. Configure category and refresh interval

### Widget Features
- **Auto-resize**: Widgets adapt to available space
- **Auto-update**: Background updates based on user settings
- **Tap actions**: 
  - Tap headline → Open article in browser
  - Tap header → Open main app
  - Tap refresh → Force update
- **Theme aware**: Adapts to system light/dark theme

## App Structure

```
app/src/main/java/com/headlinesnow/android/
├── data/
│   ├── api/              # Network layer
│   ├── model/            # Data models
│   ├── preferences/      # Settings management
│   └── repository/       # Data repository
├── di/                   # Dependency injection
├── ui/
│   ├── components/       # Reusable UI components
│   ├── navigation/       # Navigation setup
│   ├── screens/          # App screens
│   ├── theme/            # Material theme
│   └── viewmodel/        # ViewModels
├── widget/               # Widget implementations
├── worker/               # Background tasks
└── MainActivity.kt       # Entry point
```

## Widget Architecture

### Widget Providers
- `NewsWidgetProvider` - Standard 4x3 widget
- `CompactNewsWidgetProvider` - Compact 2x2 widget  
- `ListNewsWidgetProvider` - List 4x3 widget

### Widget Content
- `NewsWidgetContent` - Standard widget UI
- `CompactNewsWidgetContent` - Compact widget UI
- `ListNewsWidgetContent` - List widget UI

### Background Updates
- `WidgetUpdateWorker` - Handles background news fetching
- `WidgetActions` - User interaction handling
- Automatic scheduling based on user preferences

## Customization

### Adding New Categories
1. Update `NewsCategory` enum in `data/model/NewsArticle.kt`
2. Add category to `WidgetConfigurationActivity`
3. Update string resources

### Widget Layouts
- Modify widget content in `widget/*Content.kt` files
- Update widget info in `res/xml/*_widget_info.xml`
- Adjust preview layouts in `res/layout/*_preview.xml`

### Themes
- Customize colors in `res/values/colors.xml`
- Update Material theme in `ui/theme/Theme.kt`

## Deployment

### Release Build
1. Generate signed APK/Bundle in Android Studio
2. Or use command line:
   ```bash
   ./gradlew bundleRelease
   ```

### Play Store
- Target API level 34 (Android 14)
- Includes all required permissions
- Widget preview images included
- Material Design 3 compliance

## Troubleshooting

### Common Issues
1. **Widgets not updating**
   - Check battery optimization settings
   - Verify internet connection
   - Ensure valid API key

2. **API key errors**
   - Verify API key is correct
   - Check NewsAPI quota limits
   - Ensure proper network permissions

3. **Build errors**
   - Clean and rebuild project
   - Check Gradle and Android Studio versions
   - Verify SDK installation

### Debug Mode
- Enable logging in debug builds
- Use Android Studio logcat for widget debugging
- Check WorkManager status in device settings

## License
This project is intended for educational/demonstration purposes. Please ensure compliance with NewsAPI terms of service for production use.