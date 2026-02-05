# 📱 Programchi — University Android App

This is my university project and a nostalgic reminder of when I was young and loved building apps.  
The app connects to **programchi.ir** and shows the latest posts from the website.

## ✨ Features

- 📰 Latest articles feed with infinite scroll
- 🗂️ Browse posts by category
- 🔍 Search articles with suggestions history
- 💬 View and submit comments
- 🔗 Share articles to other apps
- 🌐 Open posts in an in‑app browser
- 📶 Retry & no‑internet handling
- 📢 AdMob banner/interstitial support (configurable)

## 🧩 What the app can do

| Capability | Description |
|---|---|
| Read posts | Fetches recent posts from `programchi.ir` |
| Categories | Lists categories and shows posts inside each |
| Search | Finds posts by keyword |
| Comments | Reads and submits comments on posts |
| Share | Shares post links via Android share sheet |
| In‑app browser | Opens content with back/forward/refresh |
| Ads | Optional AdMob integration |

## 🛠️ Tech Stack

- Java (Android)
- Volley (networking)
- WordPress JSON API endpoints
- Material Design UI components

## 🧭 Project Structure

- `Source_code/app/Programchi` — Android Studio project
- `Source_code/api` — PHP API scripts
- `Application/app-debug.apk` — Debug APK build
- `Document/App Pictures` — Screenshots

## 🚀 How to Run

1. Open Android Studio.
2. Open the project at `Source_code/app/Programchi`.
3. Let Gradle sync.
4. Run the `app` module on an emulator or device.

> The app expects the WordPress site at `http://programchi.ir/` (configured in `Utils.java`).

## 🖼️ Screenshots

| | |
|---|---|
| ![Programchi 1](Document/App%20Pictures/Screenshot_20190225-132343_Programchi.jpg) | ![Programchi 2](Document/App%20Pictures/Screenshot_20190225-132357_Programchi.jpg) |
| ![Programchi 3](Document/App%20Pictures/Screenshot_20190225-132406_Programchi.jpg) | ![Programchi 4](Document/App%20Pictures/Screenshot_20190225-132446_Programchi.jpg) |
| ![Programchi 5](Document/App%20Pictures/Screenshot_20190225-132540_Programchi.jpg) | ![Programchi 6](Document/App%20Pictures/Screenshot_20190225-132612_Programchi.jpg) |

## 📌 Notes

- This app was built as a university project.
- If you use a different WordPress site, update `WORDPRESS_URL` in `Utils.java`.

## 🙌 Credits

Created by Mohammad Hossein Jafarpour.
