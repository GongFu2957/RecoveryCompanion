<div align="center">
  <img src="heart_plus_150dp_E3E3E3_FILL0_wght400_GRAD0_opsz48.png" alt="Recovery Companion" width="150">
  <h1>Recovery Companion</h1>
  <p>Recovery Companion is an app designed to give you useful insights into specific triggers and temptations. Allowing you to build connections and see patterns and help prevent relapses when temptations arise. It's primary focus is to give you awareness into your triggers and explore around why you do what you do and when you do it. Allowing you to notice things and respond to them in healthier ways.<p>

  [![License: GPL-3.0](https://img.shields.io/badge/License_GPL--3.0-blue?style=for-the-badge)](LICENSE.md)
  [![Android Badge](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=fff&style=for-the-badge)]()
  [![Kotlin Badge](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=fff&style=for-the-badge)](https://kotlinlang.org/)
</div>

## Screenshots
<p float="center">
  <img width="45%" alt="Sample of LogListScreen" src="https://github.com/user-attachments/assets/cffbd690-f9e2-43bb-9e1b-d6f5da4556a0" />
 />
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
  <img width="45%" alt="Sample of Adding a Log" src="https://github.com/user-attachments/assets/fe6cf56c-a278-4bdb-b726-7242c5c1f940" />
/>
</p>

## Getting Started
Follow these steps to clone and run the project locally.

### Prerequisites
- Git installed ([download here](https://git-scm.com/))
- Android Studio ([download here](https://developer.android.com/studio))

### Cloning the Repository
- Open Android Studio
- On the welcome screen, select **Check out project from Version Control.**
- Alternatively, go to **File > New > Project from Version Control > Git.** 
- Paste the repository URL: https://github.com/GongFu2957/RecoveryCompanion.git

## Contributions

Contributing is what makes open source so powerful. Collaborating and creating allows projects to grow and improve for the community as a whole. I thank _**You**_ for taking the time to contribute to the project.

If you have a suggestion or an improvement, fork the repo and make a pull request. You can also open an issue and use the **"enhancement"** tag.

If you like the project and the mission, consider giving the project a star so more people can see it!

### Before you contribute

- Open an issue or discussion first if the change is large or new. This avoids duplicate work and helps align on direction.
- Make sure the feature is complete and useful in its current form before submitting.
- UI changes should be clear to the user: use descriptive labels, icons, or tooltips where needed.

### Project architecture

This project follows **MVI (Model-View-Intent)** architecture:

- **State** lives in the ViewModel / Store as immutable state.
- **Actions / Events** are dispatched from the UI to update state.
- Avoid using `var` to hold state inside Composables or business logic.

If you are unsure where something belongs, ask in the issue or PR before writing code.

### Contributing Steps
1.  Fork the Project
2. Create a feature branch (`'git checkout -b feature/FeatureName'`)
3. Commit changes (`'git commit -am 'New feature added'`)
4. Push to the branch (`git push origin feature/FeatureName`)
5. Open a Pull Request.

## License

This project is licensed under [GPL-3.0](LICENSE.md)
