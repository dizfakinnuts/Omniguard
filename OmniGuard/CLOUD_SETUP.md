# Running OmniGuard Online (No Android Studio Required)

Since you don't have Android Studio, Java, or Git installed locally, you can develop your app entirely in the browser using cloud-based development environments.

## Option 1: Project IDX (Recommended)
**Project IDX** is a browser-based workspace by Google that includes a full Android emulator and development tools.

### Steps to setup:
1.  **Create a GitHub Account**: Go to [github.com](https://github.com) and create an account if you don't have one.
2.  **Create a Repository**:
    *   Click the "+" icon in the top right -> "New repository".
    *   Name it `OmniGuard`.
    *   Check "Add a README file".
    *   Select `.gitignore` template: `Android`.
    *   Click "Create repository".
3.  **Upload Your Files**:
    *   In your new repository, click "Add file" -> "Upload files".
    *   Drag and drop your entire `OmniGuard` folder (excluding `build` or `.gradle` folders if they exist).
    *   Commit the changes.
4.  **Open in Project IDX**:
    *   Go to [idx.google.com](https://idx.google.com).
    *   Sign in with your Google account.
    *   Choose "Import a repo" and paste your GitHub repository URL.
    *   Select "Android" environment if prompted.
5.  **Run the App**:
    *   Once the environment loads, wait for the "Android Emulator" to start (it typically appears on the right side).
    *   Click the "Run" (play) button to install and run your app on the virtual device in your browser.

## Option 2: GitHub Codespaces
**GitHub Codespaces** allows you to edit and build your code, but lacks a graphical emulator by default (you can only see logs).

1.  Follow steps 1-3 above to get your code on GitHub.
2.  Click the likely green "<> Code" button in your repository.
3.  Select "Codespaces" tab -> "Create codespace on main".
4.  This opens a VS Code editor in your browser. You can run `./gradlew build` to check for errors, but you won't see the app UI without advanced configuration.

## Summary
For the best experience similar to having a phone on your screen, use **Project IDX**.
