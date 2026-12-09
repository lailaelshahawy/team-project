# NeuroArcade - Cognitive Minigames Swing Application

## Team Information

### Team Members
- Laila Elshahawy
- Fatma Alzahra Al Hooti
- Alsade Daley
- Yeon Ji Kim

## Domain: 

**Educational entertainment**

NeuroArcade is a Java desktop application which features short, interactive challenges in visual memory and general knowledge. Players can create accounts, play games at different difficulty levels, and review their past results and achievements. The application uses a Java Swing graphical user interface, follows Clean Architecture and SOLID principles, and saves account and game data between sessions.

Our minimum viable product (MVP) consists of a card-matching memory game, API-powered trivia quiz, user authentication, and a player progress dashboard. Additional mini-games may be considered as future extensions, not as part of the initial MVP.

## User stories 

### User Story 1: Memory Challenge
As a player, I want to flip cards to find matching pairs at different difficulty levels so that I can challenge my visual memory and receive a score based on my performance.

### User Story 2: Trivia Challenge
As a player, I want to complete a ten-question trivia quiz in a category and difficulty level of my choice so that I can test my knowledge, receive a final score, and review my answers after the quiz.

### User Story 3: Progress Tracking
As a player, I want to view my past game results, personal bests, and achievements so that I can monitor my progress over time.

### User Story 4: Player Authentication
As a player, I want to create and securely access my account so that my game results and progress remain associated with my profile across sessions.


## Use cases:
### Trivia Challenge — Laila
- Start Trivia Quiz
- Submit Trivia Answer
- Review Trivia Results

#### Use Case 1: Start Trivia Quiz

- **Primary actor:** Player
- **Supporting actor:** The Trivia API
- **Preconditions:** The player is logged in and has opened the trivia game.
- **Trigger:** The player chooses a category and difficulty and asks to start a quiz.
- **Success outcome:** A new ten-question quiz has started and the first question is shown.

**Main success scenario:**
1. The player chooses a category and a difficulty level.
2. The player asks to start a quiz.
3. The system gets ten matching questions from The Trivia API.
4. The system creates a new quiz, with each question's answers in random order.
5. The system shows question 1 of 10.

**Extensions:**
- 3a. The request fails (for example, a brief network problem): the system tries again, up to three attempts in total.
- 3b. Every attempt fails: the system says the questions could not be loaded, and no quiz is started.

#### Use Case 2: Submit Trivia Answer

- **Primary actor:** Player
- **Preconditions:** A quiz is in progress.
- **Trigger:** The player chooses an answer and asks to submit it.
- **Success outcome:** The answer is recorded, the score is updated, and the next question (or the final score) is shown.

**Main success scenario:**
1. The player chooses one of the four answers.
2. The player asks to submit it.
3. The system checks the answer and updates the score.
4. The system shows whether it was correct (and the right answer if not).
5. The system shows the next question.

**Extensions:**
- 2a. No answer was chosen: the system asks the player to choose one and stays on the same question.
- 5a. That was the tenth question: the system shows the final score, saves it to the player's progress, and lets them review their results.

#### Use Case 3: Review Trivia Results

- **Primary actor:** Player
- **Preconditions:** The player has answered all ten questions.
- **Trigger:** The player asks to review their results.
- **Success outcome:** The player sees how they answered each question.

**Main success scenario:**
1. The player asks to review their results.
2. The system shows the final score and, for each question, the player's answer, whether it was correct, and the correct answer.

**Extensions:**
- 1a. The quiz is not finished yet: the system says all ten questions must be answered first.

### Memory Challenge — Alsade
- Select a memory game difficulty 
- Play game on relevant board by flipping cards
- Have score recorded

#### Use Case 1: Select a Memory Game Difficulty
Primary actor: Player
Preconditions: Player has opened the memory game and is on the game setup screen.
Trigger: Player chooses to start a new game.
Success outcome: The selected difficulty is saved, and the player is presented with the corresponding game board.

Main success scenario:
1. Player selects the option to start a new game.
2. System displays the available difficulty levels: Easy, Medium and Hard.
3. Player selects a difficulty level.
4. System configures the game board according to the selected difficulty.
5. System displays the game board with all cards face-down.
6. Player is ready to begin playing.

Extensions:
2a. Player decides not to start a game (quit). System returns to the main menu.
3a. Player does not select a difficulty. System is set to easy by default so an easy game would be generated. 

#### Use Case 2: Play a Memory Game
Primary actor: Player
Preconditions: Player has selected a difficulty level, and the corresponding game board has been generated with all cards face-down.
Trigger: Player selects a card on the game board.
Success outcome: All matching pairs have been identified, the game is completed, and the player's performance data is displayed.

Main success scenario:
1. Player selects a face-down card.
2. System reveals the selected card.
3. Player selects a second face-down card.
4. System reveals the second card.
5. System checks whether the two revealed cards match.
6. If the cards match, the system keeps both cards face-up and updates the player's score.
7. Player continues selecting pairs of cards until all matching pairs have been identified.
8. System detects that all pairs have been matched and ends the game.
9. System displays player performance result. 

Extensions:
1a. Player selects a card that has already been matched or is currently face-up. System ignores the selection.
3a. Player attempts to select a third card while two unmatched cards are being displayed. System prevents the selection until the two cards are turned face-down.
6a. If the cards do not match, the system displays both cards temporarily before turning them face-down again and updates the score. 
7a. Player attempts to select another card before the unmatched cards are turned face-down. System prevents the selection.

### Progress Tracking — Angela
- View Progress and High Scores
- Filter Score History by Game
- Record Completed Game Score to Progress

#### Use Case 1: View Progress and High Scores

- **Primary actor:** Player
- **Supporting actor:** Progress Storage (`scores.csv` / `ViewProgressDataAccessInterface`)
- **Preconditions:** The player is logged in and on the home screen.
- **Trigger:** The player clicks **Progress Tracker** on the home screen.
- **Success outcome:** The player's high scores per game and formatted score history (newest first) are displayed on the progress screen.

**Main success scenario:**
1. The player clicks **Progress Tracker** on the home screen.
2. The system sets the active username on the progress state, switches to the progress view, and requests progress data with the `"ALL"` game filter.
3. The system retrieves all score records for the active user from progress storage.
4. The system calculates the highest score achieved for each game and formats the matching history entries (`yyyy-MM-dd HH:mm | <gameName>: <score> / <maxScore>`), sorted newest first.
5. The system displays the high scores by game and the score history list.

**Extensions:**
- 2a. The player selects a specific game filter (`"ALL"`, `"Trivia"`, or `"Memory"`) from the filter dropdown: the system re-runs the progress query with the chosen filter and refreshes the displayed history list while keeping the high scores by game summary.
- 3a. No active user is found (username is null or blank): the system displays a failure message (`"No active user found."`) and does not update the high scores or history list.
- 4a. The player has no recorded scores yet: the system displays `"No games played yet."` in the high scores area and an empty score history list.



#### Use Case 2: Filter Score History by Game

- **Primary actor:** Player
- **Supporting actor:** Progress Storage (`scores.csv` / `ViewProgressDataAccessInterface`)
- **Preconditions:** The player is viewing the progress screen.
- **Trigger:** The player selects a game filter (`"ALL"`, `"Trivia"`, or `"Memory"`) from the game filter dropdown.
- **Success outcome:** The score history list updates to show only entries matching the selected game filter (or all games if `"ALL"` is selected), sorted newest first.

**Main success scenario:**
1. The player chooses `"ALL"`, `"Trivia"`, or `"Memory"` in the game filter dropdown on the progress view.
2. The system requests progress data for the current username using the selected game filter.
3. The system retrieves the user's score records from progress storage.
4. The system filters records by the selected game (case-insensitively, or keeps all if `"ALL"`), sorts them newest first by play time, formats each row, and updates the progress view.

**Extensions:**
- 2a. The filter value is null or blank: the system defaults the filter to `"ALL"`.
- 3a. No active user is found (username is null or blank): the system displays `"No active user found."`.



#### Use Case 3: Record Completed Game Score to Progress

- **Primary actor:** Player (completing or ending a game)
- **Supporting actor:** Progress Storage (`scores.csv` / `ViewProgressDataAccessInterface`)
- **Preconditions:** A game session (`TriviaSession` or `MemoryGame`) is in progress.
- **Trigger:** The player finishes a 10-question trivia quiz, or a memory game ends (win, loss from zero mistakes left, or quitting the game).
- **Success outcome:** If a player is logged in, a `ScoreRecord` with the game name, score, max score, and current timestamp is saved to progress storage for later viewing.

**Main success scenario (Trivia):**
1. The player submits an answer that completes the 10-question trivia quiz.
2. The system checks for the currently logged-in username.
3. Because a logged-in username is present, the system creates a `ScoreRecord` for `"Trivia"` with the player's score, `10` as the max score, and the current timestamp, and appends it to progress storage.

**Main success scenario (Memory):**
1. A card selection causes the memory game to end (all pairs matched or zero mistakes remaining).
2. The system checks that the game is over and has not already been recorded (`gameId` not yet recorded).
3. If won, the system records a win on the memory `Progress` entity (`1 + mistakesLeft`) and sets the score to `1 + mistakesLeft`; otherwise, it records a loss on `Progress` and sets the score to `0` (with `maxScore` set to `11`).
4. If a non-blank username is available and progress storage is configured, the system saves a `ScoreRecord` for `"Memory"` with the current timestamp and marks `gameId` as recorded.

**Extensions:**
- 2a. (Trivia) No player is logged in (username is null or blank): the quiz still completes normally, but no `ScoreRecord` is saved to progress storage.
- 3a. (Memory) The `gameId` has already been recorded: the system skips recording a duplicate entry.
- 4a. (Memory) No username is supplied or progress storage is null: in-memory `Progress` is still updated, while file/DAO score history persistence is skipped.

### User Authentication — Fatma
- Register Player Account
- Log In
- Log Out
- Change Password

#### Use Case 1: Register Player Account

- **Primary actor:** Player
- **Supporting actor:** None
- **Preconditions:** The player is not logged in and has opened the signup screen.
- **Trigger:** The player chooses to create a new account.
- **Success outcome:** A new player account is created and saved, and the player is directed to the login screen.

**Main success scenario:**
1. The player enters a username and password.
2. The player enters the password again for confirmation.
3. The player asks to sign up.
4. The system checks that the username is not already registered.
5. The system checks that the two passwords match.
6. The system creates and saves the new player account.
7. The system directs the player to the login screen.

**Extensions:**
- The username already exists: the system displays an error message and no account is created.
- The passwords do not match: the system displays an error message and asks the player to correct their input.

#### Use Case 2: Log In

- **Primary actor:** Player
- **Supporting actor:** None
- **Preconditions:** The player has a registered account and has opened the login screen.
- **Trigger:** The player asks to log in.
- **Success outcome:** The player is successfully authenticated and directed to the home screen.

**Main success scenario:**
1. The player enters their username and password.
2. The player asks to log in.
3. The system checks whether the username exists.
4. The system verifies that the entered password matches the account's password.
5. The system logs the player in.
6. The system displays the home screen, where the player can access the application's features.

**Extensions:**
- The username does not exist: the system displays an error message and the player remains on the login screen.
- The password is incorrect: the system displays an error message and the player remains on the login screen.

#### Use Case 3: Log Out
- **Primary actor:** Player
- **Supporting actor:** None
- **Preconditions:** The player is logged in and has opened the home screen.
- **Trigger:** The player chooses to log out.
- **Success outcome:** The player is logged out and returned to the login screen, with the previous password cleared.

**Main success scenario:**
1. The player selects the Log Out button.
2. The system ends the player's authenticated session.
3. The system clears the password from the login state.
4. The system directs the player to the login screen.

**Extensions:**
- None.

#### Use Case 4: Change Password
- **Primary actor:** Player
- **Supporting actor:** None
- **Preconditions:** The player is logged in and has opened the home screen.
- **Trigger:** The player chooses to change their password.
- **Success outcome:** The player's password is updated and saved, allowing them to use the new password for future logins.
  
**Main success scenario:**
1. The player selects the Change Password button.
2. The system displays the change password screen.
3. The player enters a new password.
4. The player asks to save the new password.
5. The system checks that the new password is not empty.
6. The system updates and saves the player's password.
7. The system notifies the player that the password has been successfully changed.
   
**Extensions:**
- The new password is empty: the system displays an error message and the existing password remains unchanged.


## Minimum Viable Product

| Team member | Use case | Minimum functionality |
| :--- | :---: | ---: |
| Laila | Play Trivia challenge | Player selects a category and difficulty, answers 10 API-based multiple choice questions, and receives a final score with answer review|
| Alsade | Play Memory challenge | Player can play an easy card matching game on a 3x4 grid and receives a final message on whether they won or lost|
| Fatma | Player authentication | Player signs in into the app, player's username and password saved for future login, and user be able to logout anytime with automatic saving |
| Angela | Progress tracking | Player can view highscores and score history for all games from logged in menu. |

The MVP will be a Java Swing applications that allows users to register and log in, play a card-matching memory game, API-based trivia quiz game, and view their saved game results. Each team member will use clean architecture to implement the use case they are leading.


## Entities

### Shared Entities

- **User:** a registered player account. Used by authentication, and to link game results to the logged-in player.
  - Instance variables: name, password
  - Methods: getName(), getPassword()

- **ScoreRecord:** one saved game result. Both games save one when a game ends, and progress tracking reads them.
  - Instance variables: username, gameName (Trivia or Memory), score, maxScore, playedAt
  - Methods: getUsername(), getGameName(), getScore(), getMaxScore(), getPlayedAt(), getFormattedDate()

### Trivia Challenge Entities (Laila)

- **TriviaQuestion:** one multiple-choice question.
  - Instance variables: questionText, options (the four answers), correctAnswer, category, difficulty
  - Methods: isCorrect(answer), plus getters for each variable

- **TriviaSession:** one ten-question quiz in progress.
  - Instance variables: questions (the ten questions), submittedAnswers, score
  - Methods: getCurrentQuestion(), submitAnswer(answer), isComplete(), getScore(), getAnsweredCount()

### Memory Game Entities (Alsade)

- **MemoryGame:** Represents a card matching game session with game ID, difficulty and score.
  - Instance variables: gameId, difficulty, board, mistakesLeft, firstSelectedCard, secondSelectedCard, waitingForMismatch, gameOver
  - Methods: getMistakesLeft(), getBoard(), getDifficulty(), getGameID(), selectCard(row, column), getInstructions(), hideUnmatchedCards(), isGameComplete(), endGame(), isGameOver()
- **Board:** Represents a game board with rows, columns, cards, difficulty.
  - Instance variables: rows, columns, cardsLayout
  - Methods: createBoard(list of cards), getLayout()
- **Card** Represents a game card that can be flipped etc.
  - Instance variables: pairId, faceUp, matched, imagePath 
  - Methods: isFaceUp(), setFaceUp(faceUp), getPairId(), isMatched(), setMatched(matched), checkMatch(card), getImagePath()
- **Progress** Tracks the player's overall performance across memory games of different difficulty levels. It maintains the player's total score, as well as the number of games won and lost for each difficulty level
   - Instance variables: totalScore, gamesWon, gamesLost
   - Methods: recordWin(difficulty, mistakesLeft), recordLoss(difficulty), getTotalScore(), getGamesWon(difficulty), getGamesLost(difficulty)

### Progress Tracking Entities
- **ScoreRecord:** Represents a single persisted game score entry for a player, including the username, game name (Trivia or Memory), achieved score, maximum score, and time played (playedAt). Used to build score history and compute per-game high scores.


## API Usage 
### The Trivia API

- **API Name:** The Trivia API
- **Documentation:** https://the-trivia-api.com/docs/
  
- The Trivia Challenge uses The Trivia API to retrieve multiple-choice questions based on the player's selected category and difficulty level. For each quiz, the app sends one request, for example:
 
```
GET https://the-trivia-api.com/v2/questions?limit=10&categories=science&difficulties=easy
```
The response is a JSON list of ten questions. For each one, the app reads the question text, the correct answer, the three incorrect answers, the category, and the difficulty. It shuffles the four answers (the API lists the correct answer separately) and builds a `TriviaQuestion` entity.
 
How it fits the architecture:
- All HTTP and JSON code is in `TriviaApiDataAccessObject` (data access layer). The Start Trivia Quiz interactor only calls `fetchQuestions(category, difficulty)` on `StartTriviaQuizDataAccessInterface`, so it depends only on an abstraction, never on low-level details like HTTP or JSON, and the API could be swapped by changing one class. This keeps coupling low and follows the Dependency Inversion Principle.
- `RetryingTriviaQuestionDataAccessObject` wraps the API class and tries the request up to three times (one second apart) before giving up.
- If the request still fails (no internet, a non-200 status, or bad JSON), the error is turned into one message ("Could not load trivia questions. Please try again.") that the player sees. The app does not crash.

## Design Patterns

- **Decorator:** `RetryingTriviaQuestionDataAccessObject` implements the same interface as `TriviaApiDataAccessObject`, holds it, and adds automatic retries around its `fetchQuestions` calls. Neither the API class nor the interactor changed; only one line in `AppBuilder` wraps the API class.
- **Observer:** each view listens to its view model (`PropertyChangeSupport`). Presenters update the view model's state, and the view model notifies the view, which redraws.
- **Builder:** `AppBuilder` creates the real objects and connects the views, controllers, interactors, presenters, and data access objects step by step.

## Testing

Tests are in `src/test/java` and use JUnit. Run them with mvn test, or in IntelliJ by right-clicking `src/test/java` and choosing **Run 'All Tests'**.

The interactors are tested with fake data access objects and recording presenters, so success and failure cases (such as the API failing or no answer being selected) can be tested without a UI, files, or internet. The trivia entities and use cases have 100% line coverage.

## Code Quality

The project uses Checkstyle with the course's Google style rules (`checkstyle/google_checks.xml`). It runs as part of the Maven build (`mvn validate`) and in IntelliJ with the CheckStyle-IDEA plugin. It lists warnings without failing the build. The project uses 4-space indentation and underscore package names (such as `trivia_use_case`) throughout, which Google style flags, so those two warning types are expected.

---

## Design Diagrams

### UML Class Diagram

**Submit Trivia Answer (Laila)**

![UML class diagram for Submit Trivia Answer](images/Submit_Trivia_Answer_UML.png)

The diagram is split into the four Clean Architecture layers. Every dependency that crosses a layer points inward, toward the use case and entities. The data access objects implement interfaces owned by the use case (dependency inversion).

### Sequence Diagrams

**Submit Trivia Answer (Laila)**

![Sequence diagram for Submit Trivia Answer](images/Submit_Trivia_Answer_Sequence.png)

What happens, in order, when the player clicks Submit answer: the controller passes the answer to the interactor, the interactor gets the session and lets the `TriviaSession` entity check the answer, saves the session, saves the final score once the quiz is complete, and sends the result to the presenter. The presenter updates the view model, which notifies the view to redraw.

---

## How to Run

1. Open the project in IntelliJ with JDK 11 or newer, and let Maven load the dependencies.
2. Run `src/main/java/app/Main.java`.
3. Sign up, log in, and choose a game from the home screen. The trivia game needs an internet connection.

Accounts are saved in `users.csv` and scores in `scores.csv`, in the project folder, so they persist between sessions.

---

## Notes

- The trivia game needs an internet connection, because questions come from The Trivia API.
- CheckStyle: 4-space indentation and underscore package names are project-wide conventions, so those warnings are expected.
- Possible future improvements: caching trivia questions for offline play, and adding more game types.
