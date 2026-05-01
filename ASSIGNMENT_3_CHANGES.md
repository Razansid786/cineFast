# CineFast Assignment 3 - Summary Document

## 1. Updated Application Flow
The application flow has been updated to include authentication and session management:

**Splash Screen (`start.java`)**  
- Animates the logo.
- Checks `SharedPreferences` (`cinefast_session_pref_v3`) for an active session.
- **If Logged In:** Navigates directly to `MainActivity`.
- **If Not Logged In:** Navigates to `Onboarding`.

**Onboarding Screen (`Onboarding.java`)**  
- Introduces the app.
- "Get Started" button now navigates to `LoginActivity`.

**Login & Signup (`LoginActivity.java`, `SignupActivity.java`)**  
- Implements Firebase Authentication.
- Signup validates empty fields and a minimum 8-character password.
- Successful Signup stores user details (Name, Email) in Firebase Realtime Database.
- Login includes a "Remember Me" option to maintain the session.

**MainActivity (Drawer Navigation)**  
- Uses `DrawerLayout` with a `NavigationView`.
- Menu options: **Home**, **My Bookings**, and **Logout**.
- Shows a Toast "CineFAST" on launch.

**Booking Flow**  
- **Home:** Movies are loaded from `assets/movies.json` (JSON Parsing).
- **Seat Selection:** Users **must** select a **Date** and **Time** using pickers before proceeding.
- **Snacks:** Snack list is loaded from an SQLite database (`cinefast.db`).
- **Ticket Summary:** Confirms all details and saves the booking to Firebase Realtime Database under `bookings/{userId}/{bookingId}`.
- **My Bookings:** Displays a history of bookings. Users can cancel **future** bookings with a confirmation dialog.

---

## 2. Newly Added Functions & Logic

### Firebase Integration
- **Authentication:** `mAuth.signInWithEmailAndPassword` and `mAuth.createUserWithEmailAndPassword`.
- **Realtime Database:** 
    - `mDatabase.child("users").child(userId).setValue(userMap)` stores profile info.
    - `mDatabase.child("bookings").child(userId).push().setValue(booking)` stores ticket details.
    - `ValueEventListener` in `MyBookingsFragment` keeps the list updated in real-time.

### SQLite Database (`DatabaseHelper.java`)
- Created a database to store snacks.
- Columns: `id`, `name`, `detail`, `price`, `image`.
- Automatically populates with initial data (Popcorn, Nachos, etc.) on the first run.

### JSON Parsing (`JsonUtils.java`, `NowShowingFragment.java`, `ComingSoonFragment.java`)
- Replaced hardcoded movie lists.
- Uses `Gson` to parse `movies.json` from assets.
- Resolves drawable resource IDs dynamically using `getIdentifier()`.

### Session Management
- Uses `SharedPreferences` to store a boolean `isLoggedIn` and the `userId`.
- Checked at the Splash screen to skip the login process for returning users.

### Date & Time Validation
- In `SeatSelectionFragment`, the buttons to proceed are locked behind a validation check.
- `DatePickerDialog` and `TimePickerDialog` are used to ensure valid formatting.

### Cancellation Logic
- Before deleting a booking from Firebase, the app compares the booking's timestamp with the current system time using `SimpleDateFormat`.
- Only bookings with a date/time after the current moment can be removed.

---

## 3. UI Design Improvements
- **Custom EditTexts:** Rounded backgrounds with dark themes to match Figma.
- **Custom Buttons:** Red primary buttons used for main actions (Log In, Sign Up, Confirm).
- **Booking Cards:** Professional layout in `My Bookings` with movie posters and clean text alignment.
- **Navigation Header:** Displays the logged-in user's email dynamically.
