# 📝 **Hangman Game**

A classic Hangman game built in Java, where you guess letters to reveal a hidden word before the hangman is complete. This project is a simple command-line application that demonstrates fundamental Java concepts like file I/O, user input handling, and basic game logic.

---

## ✨ **Features**

* **Word Selection:** A random word is selected from the `words.txt` file for each new game.
* **Interactive Gameplay:** The game prompts the user for letter guesses and provides real-time feedback.
* **Visual Feedback:** The hangman drawing is updated with each incorrect guess, providing a clear visual representation of the player's remaining attempts.
* **Win/Loss Condition:** The game ends when the player successfully guesses the word or makes six incorrect guesses.

---

## 🕹️ **How to Play**

1.  **Run the Game:** Compile and run the `HangmanGame.java` file.
    ```bash
    javac HangmanGame.java
    java HangmanGame
    ```
2.  **Guess a Letter:** The game will display a series of underscores representing the hidden word. Enter a single letter when prompted and press Enter.
3.  **Correct Guesses:** If your guessed letter is in the word, all instances of that letter will be **revealed**.
4.  **Incorrect Guesses:** If the letter is not in the word, a part of the hangman will be drawn, and you'll lose one of your **six chances**.
5.  **Win or Lose:** The game continues until you either guess the **entire word correctly and win**, or you make **six incorrect guesses and lose**.

---

## 🖼️ **Game Screenshots**

Here's a glimpse of what the game looks like when you play.

### **Starting a New Game**
<img width="279" height="187" alt="image" src="https://github.com/user-attachments/assets/9b7f5bd8-9d9c-4cac-b885-01cfd0b01225" />


*The game starts with an empty gallows and underscores representing the word.*

### **A Few Incorrect Guesses**
<img width="253" height="689" alt="image" src="https://github.com/user-attachments/assets/cf8efed6-9355-4a3d-89f0-f5a4f809dfd0" />


*Each wrong guess adds a new part to the hangman.*

### **The Final Outcome (Loss)**
<img width="250" height="160" alt="image" src="https://github.com/user-attachments/assets/023cf2cf-4ff0-4369-8d03-a0a02c9e721d" />

*If you make six wrong guesses, the game is over and the full hangman is revealed.*

### **The Final Outcome (Win)**
<img width="251" height="181" alt="image" src="https://github.com/user-attachments/assets/435bef29-ce9e-4341-ad94-915e4e407616" />

*If you make the correct guesses the you get a win message and the current score(a.k.a the hangman) is revealed.*

---

## 🛠️ **Project Structure**

* `HangmanGame.java`: Contains the main game logic, including the `main` method and the `printHangman` function to display the hangman's state.
* `words.txt`: A text file containing a list of words that the game can choose from. You can easily add more words to this file to expand the game's vocabulary.

---
