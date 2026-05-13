# Kreeda Ankana (Sports Ground & Match Organizer)

Kreeda Ankana is a robust, professional-grade Android application designed to bridge the gap between rural sports communities. It serves as a digital notice board and scheduling hub for local village grounds, allowing teams to organize matches, book slots, and track scores in real-time.

## 🚀 Key Features

### 1. Advanced Ground Availability Board
* **Real-time Status**: View a live board of ground slots (e.g., 6 AM - 8 PM).
* **Visual Indicators**: Instant visual feedback on whether a slot is **AVAILABLE** (Green) or **BOOKED** (Red).
* **Transparency**: See which team has reserved specific time slots to avoid scheduling conflicts.

### 2. Secure Ground Reservation
* **Collision Prevention**: The system intelligently validates bookings to ensure no two teams can pick the same time.
* **Streamlined Workflow**: Easy-to-use booking interface with predefined time slots for standardized scheduling.

### 3. Community Challenge Board
* **Find Opponents**: Post challenges to find "Friendly Matches" with neighboring villages.
* **Reply System**: Integrated reply functionality allowing other teams to accept challenges and coordinate games.
* **Live Feed**: Powered by Firebase for instant updates across all users.

### 4. Live Match Score Wall
* **Broadcast Scores**: Real-time scoreboard to keep the community updated on ongoing or completed matches.
* **Advanced UI**: Professional scoreboard layout featuring Team A vs Team B formatting.

### 5. Local Team Profiles & History
* **Offline Storage**: Uses **Room Database** to store team profiles and local match history securely on the device.
* **History Tracking**: Maintain a log of past opponents and scores for performance tracking.

### 6. Secure Authentication
* **User Management**: Powered by **Firebase Auth** for secure user registration and login.
* **Session Persistence**: Automatic login for return users to provide a seamless experience.

## 🛠 Technical Stack
* **Language**: Kotlin
* **Architecture**: MVVM / Repository Pattern
* **Database (Local)**: Room DB
* **Database (Remote)**: Firebase Firestore
* **Authentication**: Firebase Auth
* **UI**: Material Components (Cards, Elevations, Outlined Inputs)
* **Asynchronous Operations**: Coroutines & Lifecycle Scope

## 🛡️ Best Practices Implemented
* **Security**: Sensitive configuration files (API keys) are excluded via `.gitignore`.
* **Resource Management**: All UI strings are managed in `strings.xml` for scalability and clean code standards.
* **UI/UX**: Bold, sporty Material Design theme with high-contrast visual status indicators.

## 📦 Installation
1. Clone the repository.
2. Add your own `google-services.json` from Firebase to the `app/` directory.
3. Build and run on an Android device (API 24+).

---
*Developed as part of the MindMatrix VTU Internship Program.*
