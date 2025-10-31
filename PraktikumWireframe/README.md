# ☕ Café Delights - Premium Coffee & Desserts App

An elegant Android application for ordering premium coffee and desserts with a sophisticated, minimalist design built using Kotlin and View Binding.

## 📱 About The App

**Café Delights** is a mobile application that makes it easy for users to order various premium coffee and desserts with an attractive and user-friendly interface. This app features 12 menu items with complete information including name, description, and price.

## ✨ Key Features

- ✅ **User Authentication** - Login and Register
- ✅ **12 Premium Menu Items** - Coffee and desserts selection
- ✅ **Order Review** - View order details before checkout
- ✅ **Address Input** - Complete delivery address form
- ✅ **Order Confirmation** - Success notification after order
- ✅ **Bottom Navigation** - Easy navigation between pages
- ✅ **Elegant Design** - Sophisticated UI/UX with premium colors
- ✅ **Material Design** - Using Material Components

## 📸 App Screenshots

Here is the documentation of the successfully running application:

### 1. Splash Screen
![Splash Screen](screenshot/01_splash.png)
- Deep coffee background with coffee emoji ☕
- "Café Delights" title with premium typography
- "Explore Menu" button with golden accent
- **Design Style**: Minimalist & Elegant with letter spacing

### 2. Auth Choice
![Auth Choice](screenshot/02_auth_choice.png)
- Choice to Register or Login
- Brief app description
- Different colored buttons for each option

### 3. Login
![Login](screenshot/03_login.png)
- Mint fresh header with coffee emoji ☕
- "Welcome Back" title with sophisticated typography
- Form login with username and password
- Material TextInputLayout with icons
- Password toggle for show/hide password
- "Sign In" button with mint color
- **Design Difference**: Rounded buttons (28dp radius), letter spacing, textAllCaps=false

### 4. Register
![Register](screenshot/04_register.png)
- Berry pink header with emoji 📝
- "Create your account" subtitle
- Complete registration form (Name, Username, Password)
- Material Design Components
- "Sign Up" button with berry pink color
- **Design Difference**: More padding, refined typography

### 5. Home - Menu List
![Home](screenshot/05_home.png)
- Coffee mocha header with elegant greeting
- "What would you like today?" subtitle
- Section title "☕ Coffee & Desserts"
- 12 premium menu items in attractive cards:
  - Espresso Double Shot - Rp 18.000
  - Caramel Macchiato - Rp 28.000
  - Tiramisu Classic - Rp 35.000
  - Chocolate Lava Cake - Rp 32.000
  - Matcha Cheesecake - Rp 38.000
  - Affogato Premium - Rp 30.000
  - Red Velvet Cake - Rp 36.000
  - Vanilla Latte - Rp 25.000
  - Mocha Frappuccino - Rp 32.000
  - Panna Cotta Berry - Rp 33.000
  - Cappuccino Hazelnut - Rp 27.000
  - Creme Brulee - Rp 40.000
- Each card displays name, description, price, and color indicator
- Integrated RadioButton in card
- Bottom Navigation Bar (Home, Order, Profile)
- **Design Difference**: "✨ Place Order" button with golden caramel color

### 6. Order Review
![Order Review](screenshot/06_order_review.png)
- Coffee mocha header with user information
- "Review your order" subtitle
- White card displaying selected orders
- "Continue to Delivery" button with mocha color
- Bottom Navigation Bar
- **UX Difference**: English text, more professional tone

### 7. Delivery Address
![Address](screenshot/07_address.png)
- Dark chocolate header with personal greeting
- "Enter delivery address" subtitle
- Complete address input form:
  - 👤 Recipient Name
  - 🏠 Complete Address
  - 🗺️ Address Landmark
- Material TextInputLayout with icons
- "Confirm Order" button with chocolate color
- **Design Difference**: Darker, more premium color scheme

> **Note**: The application has been run successfully and all features have been tested. The screenshots above are proof that the application runs well.

## 🛠️ Technologies Used

- **Language**: Kotlin
- **SDK**: Android SDK (Min SDK 24, Target SDK 36)
- **Build Tool**: Gradle 8.13
- **Architecture Pattern**: MVVM (Model-View-ViewModel)
- **UI Components**:
  - View Binding
  - Material Design Components
  - ConstraintLayout
  - ScrollView
  - Material TextInputLayout
  - Material CardView
  - Bottom Navigation View

## 📁 Project Structure

```
PraktikumWireframe/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/praktikumwireframe/
│   │   │   │   ├── SplashActivity.kt          # Splash screen
│   │   │   │   ├── AuthChoiceActivity.kt      # Auth choice
│   │   │   │   ├── LoginActivity.kt           # Login
│   │   │   │   ├── RegisterActivity.kt        # Register
│   │   │   │   ├── HomeActivity.kt            # Menu list
│   │   │   │   ├── OrderReviewActivity.kt     # Order review
│   │   │   │   ├── AddressActivity.kt         # Address input
│   │   │   │   ├── ConfirmActivity.kt         # Confirmation
│   │   │   │   ├── FoodItem.kt                # Menu data class
│   │   │   │   └── OrderData.kt               # Order singleton
│   │   │   ├── res/
│   │   │   │   ├── layout/                    # Layout files
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml             # Color definitions
│   │   │   │   │   └── strings.xml
│   │   │   │   ├── menu/
│   │   │   │   │   └── menu_bottom.xml
│   │   │   │   └── drawable/
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle.kts
│   └── ...
├── screenshot/                                 # Screenshot folder (7 files)
│   ├── 01_splash.png
│   ├── 02_auth_choice.png
│   ├── 03_login.png
│   ├── 04_register.png
│   ├── 05_home.png
│   ├── 06_order_review.png
│   └── 07_address.png
└── README.md
```

## 🎨 Color Scheme

The app uses an elegant and premium color scheme for coffee & dessert theme:

- **Coffee Deep**: `#5D4037` - Primary dark brown
- **Coffee Mocha**: `#8D6E63` - Home header, Order review
- **Creamy White**: `#FFF8E1` - Text on dark backgrounds
- **Chocolate Dark**: `#3E2723` - Address header
- **Caramel Gold**: `#D4AF37` - Splash button, Home button, Confirm
- **Mint Fresh**: `#80CBC4` - Login header and button
- **Berry Pink**: `#F48FB1` - Register header and button

## 🎯 Design Philosophy

### Version 3 Unique Features:

1. **Typography Enhancement**
   - Letter spacing for more elegant feel
   - `textAllCaps="false"` for modern button style
   - Larger font sizes with refined spacing

2. **Button Design**
   - Rounded corners (28dp radius) instead of 12dp
   - Height 56dp instead of 60dp for better proportion
   - Subtle color palette instead of bright colors

3. **Color Psychology**
   - Brown tones for warmth and comfort
   - Gold accents for premium feel
   - Mint for freshness
   - Pink for sweetness

4. **UX Improvements**
   - English text for international appeal
   - Professional tone in all messages
   - More padding and spacing
   - Refined visual hierarchy

## 🚀 How to Run

### Prerequisites
- Android Studio Arctic Fox or newer
- JDK 11 or higher
- Android SDK with API Level 24 or higher
- Android emulator or physical device

### Steps

1. **Clone Repository**
   ```bash
   git clone https://github.com/hilmanmaulana1237/UTS_HilmanMaulana_PAM.git
   cd PraktikumWireframe
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build Project**
   ```bash
   ./gradlew build
   ```
   or through Android Studio: Build → Make Project

4. **Run Application**
   - Select device/emulator
   - Click Run button (▶️) or Shift+F10
   - App will install and run

## 📦 Main Components

### Data Classes

**FoodItem.kt**
```kotlin
data class FoodItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: String,
    val colorRes: Int
)
```

**OrderData.kt** - Singleton for order data storage
```kotlin
object OrderData {
    var namaUser: String = ""
    val makananDipilih = mutableListOf<String>()
    var namaPenerima: String = ""
    var alamat: String = ""
    var patokan: String = ""
}
```

### Activities

1. **SplashActivity** - Landing page with coffee branding
2. **AuthChoiceActivity** - Login/Register selection
3. **LoginActivity** - User authentication
4. **RegisterActivity** - New user registration
5. **HomeActivity** - Display 12 menu items
6. **OrderReviewActivity** - Review before checkout
7. **AddressActivity** - Delivery address input
8. **ConfirmActivity** - Successful order confirmation

## 🎯 App Flow

```
Splash Screen (Café Delights)
    ↓
Auth Choice (Register/Login)
    ↓
Login/Register Form
    ↓
Home (Select Coffee/Dessert)
    ↓
Order Review
    ↓
Address Input
    ↓
Confirmation
    ↓
Back to Home
```

## 💡 Special Features

### 1. Premium Menu List
- Coffee and dessert menu dynamically generated from FoodData
- Each item has different color indicator
- Higher price range (Rp 18.000 - Rp 40.000)
- Premium naming and descriptions

### 2. Elegant Material Design
- TextInputLayout with icons and animated hints
- Password toggle for show/hide
- CardView with elevation and rounded corners
- Bottom Navigation with custom styling
- Refined typography with letter spacing

### 3. Data Persistence
- Using Singleton pattern for OrderData
- User and order data stored during session

### 4. Superior User Experience
- Personal greetings on each page
- Toast notification for validation
- Smooth navigation flow
- Responsive design with consistent coffee theme
- Professional English text throughout
- Premium color palette
- Enhanced spacing and padding

## 📝 Dependencies

```kotlin
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}
```

## 👨‍💻 Developer

- **Name**: Hilman Maulana
- **Repository**: UTS_HilmanMaulana_PAM
- **GitHub**: hilmanmaulana1237
- **Course**: Mobile Application Programming

## 📄 Build Status

✅ **Build Successful** - Application compiled and run successfully
✅ **All Features Working** - All features work properly
✅ **Screenshots Documented** - 7 screenshots available in `/screenshot` folder
✅ **Premium Design** - Elegant and sophisticated UI/UX

## 🔄 Version Comparison

**Version 3 vs Previous Versions:**
- ✨ More elegant and minimalist design
- ✨ Premium color palette (browns, gold, mint)
- ✨ Enhanced typography with letter spacing
- ✨ Rounded buttons (28dp vs 12dp radius)
- ✨ Professional English text
- ✨ Coffee & dessert theme instead of drinks/snacks
- ✨ Higher price range for premium feel
- ✨ Refined spacing and padding throughout

## 🙏 Thank You

Thanks to:
- Mobile Application Programming course instructor
- Friends who have helped
- Material Design reference from Google

---

**© 2025 Café Delights - Premium Coffee & Desserts**

*Crafted with ❤️ using Kotlin & Material Design*

*Build Date: October 31, 2025*
