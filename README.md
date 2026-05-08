# HANJA App README

## Project Overview

The **HANJA** app is an educational Android application designed to enhance students' literacy skills through Hanja education. The app provides various features such as vocabulary lists, quizzes, and search functionalities, all tailored to improve understanding and retention of Hanja characters and their meanings.

## Features

1. **Vocabulary List**: 
   - Organized by subject, allowing users to navigate through different categories.
   - Each word can be clicked to view detailed meanings.

2. **Quiz Mode**:
   - **Multiple Choice**: Users answer questions based on the subject meanings of words.
   - **Initial Consonant Quiz**: Users guess words based on their initial consonants.
   - **Hanja Matching**: Users match Hanja words with their original meanings.

3. **Search Functionality**:
   - Users can search for vocabulary using tags, enhancing accessibility and user experience.

4. **Settings**:
   - Users can manage subjects and customize app settings.

## Technical Stack

- **Programming Language**: Kotlin/Java
- **Database**: Room for local data storage
- **JSON Parsing**: Gson or Kotlin Serialization for handling JSON data
- **Dependency Injection**: Dagger or Hilt for managing dependencies

## Project Structure

```
HANJA
├── .github
│   └── workflows
│       └── build-apk.yml
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── com
│   │   │   │       └── hanja
│   │   │   │           ├── data
│   │   │   │           │   ├── local
│   │   │   │           │   │   ├── db
│   │   │   │           │   │   │   ├── AppDatabase.kt
│   │   │   │           │   │   │   └── dao
│   │   │   │           │   │   │       └── TermDao.kt
│   │   │   │           │   │   ├── entity
│   │   │   │           │   │   │   ├── SubjectEntity.kt
│   │   │   │           │   │   │   ├── UnitEntity.kt
│   │   │   │           │   │   │   └── TermEntity.kt
│   │   │   │           │   │   └── converter
│   │   │   │           │   │       └── TagListConverter.kt
│   │   │   │           │   ├── model
│   │   │   │           │   │   ├── Subject.kt
│   │   │   │           │   │   ├── Unit.kt
│   │   │   │           │   │   └── Term.kt
│   │   │   │           │   ├── parser
│   │   │   │           │   │   └── JsonParser.kt
│   │   │   │           │   └── repository
│   │   │   │           │       └── HanjaRepository.kt
│   │   │   │           ├── di
│   │   │   │           │   └── AppModule.kt
│   │   │   │           ├── ui
│   │   │   │           │   ├── navigation
│   │   │   │           │   │   └── NavGraph.kt
│   │   │   │           │   ├── screen
│   │   │   │           │   │   ├── home
│   │   │   │           │   │   │   ├── HomeScreen.kt
│   │   │   │           │   │   │   └── HomeViewModel.kt
│   │   │   │           │   │   ├── vocabulary
│   │   │   │           │   │   │   ├── VocabularyScreen.kt
│   │   │   │           │   │   │   └── VocabularyViewModel.kt
│   │   │   │           │   │   ├── termdetail
│   │   │   │           │   │   │   ├── TermDetailScreen.kt
│   │   │   │           │   │   │   └── TermDetailViewModel.kt
│   │   │   │           │   │   ├── quiz
│   │   │   │           │   │   │   ├── QuizModeSelectScreen.kt
│   │   │   │           │   │   │   ├── MultipleChoiceQuizScreen.kt
│   │   │   │           │   │   │   ├── InitialConsonantQuizScreen.kt
│   │   │   │           │   │   │   ├── HanjaMatchQuizScreen.kt
│   │   │   │           │   │   │   └── QuizViewModel.kt
│   │   │   │           │   │   ├── search
│   │   │   │           │   │   │   ├── SearchScreen.kt
│   │   │   │           │   │   │   └── SearchViewModel.kt
│   │   │   │           │   │   └── settings
│   │   │   │           │   │       ├── SubjectManageScreen.kt
│   │   │   │           │   │       └── SettingsViewModel.kt
│   │   │   │           │   └── theme
│   │   │   │           │       ├── Color.kt
│   │   │   │           │       ├── Theme.kt
│   │   │   │           │       └── Type.kt
│   │   │   │           ├── util
│   │   │   │           │   └── Extensions.kt
│   │   │   │           ├── MainActivity.kt
│   │   │   │           └── HanjaApplication.kt
│   │   │   ├── assets
│   │   │   │   └── data
│   │   │   │       ├── math.json
│   │   │   │       ├── korean.json
│   │   │   │       ├── social.json
│   │   │   │       ├── art.json
│   │   │   │       ├── technology_home.json
│   │   │   │       ├── science.json
│   │   │   │       └── pe.json
│   │   │   ├── res
│   │   │   │   ├── values
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── xml
│   │   │   │       └── backup_rules.xml
│   │   │   └── AndroidManifest.xml
│   │   ├── test
│   │   │   └── java
│   │   │       └── com
│   │   │           └── hanja
│   │   │               └── QuizLogicTest.kt
│   │   └── androidTest
│   │       └── java
│   │           └── com
│   │               └── hanja
│   │                   └── NavigationTest.kt
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── local.properties
└── README.md
```

## Getting Started

To get started with the **HANJA** app, follow these steps:

1. Clone the repository:
   ```
   git clone https://github.com/lilyffff/hanja.git
   ```

2. Open the project in Android Studio.

3. Sync the project with Gradle files.

4. Run the app on an emulator or physical device.

## Contributing

Contributions are welcome! Please feel free to submit a pull request or open an issue for any suggestions or improvements.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.