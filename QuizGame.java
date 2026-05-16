import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.Arrays;
import java.util.Collections;

public class QuizGame extends JFrame implements ActionListener {

    JFrame startFrame, levelFrame, resultFrame;

    JLabel questionLabel, timerLabel, progressLabel;
    JRadioButton option1, option2, option3, option4;
    JButton nextButton, previousButton;
    ButtonGroup optionsGroup;

    String playerName = "";
    String level = "";

    String[] questions;
    String[][] options;
    int[] answers;

    String[] selectedAnswers;
    String[][] displayedOptions;

    int currentQuestion = 0;
    int score = 0;
    int timeLeft = 60;

    Timer timer;

    String[] easyQ = {
            "Which Indian city is known as the Silicon Valley of India?",
            "Which country hosted the FIFA World Cup 2022?",
            "Which is the longest river in the world?",
            "Who was the first Indian to win a Nobel Prize?",
            "Which Indian state is famous for tea production?",
            "Which country has the largest population in the world?"
    };

    String[][] easyOpt = {
            {"Hyderabad", "Pune", "Bangalore", "Chennai"},
            {"Brazil", "Qatar", "Russia", "France"},
            {"Amazon", "Nile", "Ganga", "Yangtze"},
            {"Rabindranath Tagore", "C.V Raman", "APJ Abdul Kalam", "Satyajit Ray"},
            {"Punjab", "Assam", "Kerala", "Rajasthan"},
            {"India", "USA", "China", "Russia"}
    };

    int[] easyAns = {2, 1, 1, 0, 1, 0};

    String[] mediumQ = {
            "Which programming language is mainly used for Android App Development?",
            "Which company created ChatGPT?",
            "What does HTTP stand for?",
            "Which cricketer is known as the 'God of Cricket'?",
            "Which planet is known for its rings?",
            "Which data structure works on FIFO principle?"
    };

    String[][] mediumOpt = {
            {"Python", "Java", "C++", "Swift"},
            {"Google", "Microsoft", "OpenAI", "Meta"},
            {"Hyper Text Transfer Protocol", "High Text Transfer Protocol", "Hyperlink Transfer Process", "Home Transfer Text Protocol"},
            {"Virat Kohli", "MS Dhoni", "Sachin Tendulkar", "Rohit Sharma"},
            {"Mars", "Jupiter", "Saturn", "Neptune"},
            {"Stack", "Queue", "Tree", "Graph"}
    };

    int[] mediumAns = {1, 2, 0, 2, 2, 1};

    String[] hardQ = {
            "If 5 machines take 5 minutes to make 5 items, how long will 100 machines take to make 100 items?",
            "Which technology is mainly used in Cryptocurrency?",
            "What is the binary representation of decimal number 10?",
            "A train running at 60 km/h crosses a pole in 9 seconds. What is the train length?",
            "Which scientist is known as the Father of Modern Physics?",
            "Which sorting algorithm has the best average-case performance?"
    };

    String[][] hardOpt = {
            {"5 minutes", "10 minutes", "20 minutes", "100 minutes"},
            {"AI", "Blockchain", "Cloud Computing", "IoT"},
            {"1010", "1001", "1110", "1100"},
            {"120 m", "150 m", "180 m", "200 m"},
            {"Newton", "Einstein", "Bohr", "Tesla"},
            {"Bubble Sort", "Selection Sort", "Merge Sort", "Linear Sort"}
    };

    int[] hardAns = {0, 1, 0, 1, 1, 2};

    static class BackgroundPanel extends JPanel {
        Image backgroundImage;

        BackgroundPanel(String imagePath) {
            backgroundImage = new ImageIcon(imagePath).getImage();
            setLayout(null);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    void showStartScreen() {
        startFrame = new JFrame("Smart Quiz Arena");
        startFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        startFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background = new BackgroundPanel("C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\loginn.png");
        startFrame.setContentPane(background);

        JLabel title = new JLabel("SMART QUIZ ARENA");
        title.setBounds(430, 150, 600, 60);
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(new Color(20, 20, 40));

        JLabel nameLabel = new JLabel("Enter Your Name:");
        nameLabel.setBounds(540, 280, 300, 40);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        nameLabel.setForeground(new Color(20, 20, 40));

        JTextField nameField = new JTextField();
        nameField.setBounds(500, 340, 320, 45);
        nameField.setFont(new Font("Arial", Font.PLAIN, 20));

        JButton startButton = new JButton("Start Quiz");
        startButton.setBounds(570, 430, 180, 50);
        startButton.setBackground(new Color(0, 102, 255));
        startButton.setForeground(Color.WHITE);
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.setFocusPainted(false);

        startButton.addActionListener(e -> {
            playerName = nameField.getText();

            if (playerName.isEmpty()) {
                JOptionPane.showMessageDialog(startFrame, "Please enter your name!");
            } else {
                startFrame.dispose();
                showLevelScreen();
            }
        });

        startFrame.getRootPane().setDefaultButton(startButton);

        background.add(title);
        background.add(nameLabel);
        background.add(nameField);
        background.add(startButton);

        startFrame.setVisible(true);
    }

    void showLevelScreen() {
        levelFrame = new JFrame("Select Level");
        levelFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        levelFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background = new BackgroundPanel("C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\loginn.png");
        levelFrame.setContentPane(background);

        JLabel label = new JLabel("Select Difficulty Level");
        label.setBounds(420, 160, 500, 50);
        label.setFont(new Font("Arial", Font.BOLD, 38));
        label.setForeground(new Color(20, 20, 40));

        JButton easy = new JButton("Easy");
        JButton medium = new JButton("Medium");
        JButton hard = new JButton("Hard");

        easy.setBounds(560, 300, 220, 55);
        medium.setBounds(560, 390, 220, 55);
        hard.setBounds(560, 480, 220, 55);

        JButton[] buttons = {easy, medium, hard};

        for (JButton b : buttons) {
            b.setBackground(new Color(0, 102, 255));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 22));
            b.setFocusPainted(false);
        }

        easy.addActionListener(e -> startQuiz("Easy"));
        medium.addActionListener(e -> startQuiz("Medium"));
        hard.addActionListener(e -> startQuiz("Hard"));

        background.add(label);
        background.add(easy);
        background.add(medium);
        background.add(hard);

        levelFrame.setVisible(true);
    }

    void startQuiz(String selectedLevel) {
        level = selectedLevel;
        currentQuestion = 0;
        score = 0;

        if (level.equals("Easy")) {
            timeLeft = 90;
            questions = easyQ.clone();
            options = easyOpt.clone();
            answers = easyAns.clone();
        } else if (level.equals("Medium")) {
            timeLeft = 60;
            questions = mediumQ.clone();
            options = mediumOpt.clone();
            answers = mediumAns.clone();
        } else {
            timeLeft = 45;
            questions = hardQ.clone();
            options = hardOpt.clone();
            answers = hardAns.clone();
        }

        shuffleQuestions();

        selectedAnswers = new String[questions.length];
        displayedOptions = new String[questions.length][4];
        prepareShuffledOptions();

        levelFrame.dispose();
        setupQuizUI();
    }

    void shuffleQuestions() {
        Random random = new Random();

        for (int i = questions.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            String tempQ = questions[i];
            questions[i] = questions[j];
            questions[j] = tempQ;

            String[] tempOpt = options[i];
            options[i] = options[j];
            options[j] = tempOpt;

            int tempAns = answers[i];
            answers[i] = answers[j];
            answers[j] = tempAns;
        }
    }

    void prepareShuffledOptions() {
        for (int i = 0; i < questions.length; i++) {
            String[] temp = options[i].clone();
            java.util.List<String> list = Arrays.asList(temp);
            Collections.shuffle(list);

            for (int j = 0; j < 4; j++) {
                displayedOptions[i][j] = list.get(j);
            }
        }
    }

    void setupQuizUI() {
        setTitle("Smart Quiz Arena - " + level);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String bgPath;

        if (level.equals("Easy")) {
            bgPath ="C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\levels.png";
        } else if (level.equals("Medium")) {
            bgPath = "C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\levels.png";
        } else {
            bgPath = "C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\levels.png";
        }

        BackgroundPanel mainPanel = new BackgroundPanel(bgPath);
        setContentPane(mainPanel);

        JPanel quizCard = new JPanel();
        quizCard.setLayout(null);
        quizCard.setBounds(180, 80, 1000, 580);
        quizCard.setBackground(new Color(255, 255, 255, 220));

        JLabel heading = new JLabel(level + " Quiz Challenge");
        heading.setBounds(40, 25, 500, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(30, 30, 30));

        progressLabel = new JLabel();
        progressLabel.setBounds(40, 80, 250, 30);
        progressLabel.setFont(new Font("Arial", Font.BOLD, 18));
        progressLabel.setForeground(new Color(40, 40, 40));

        timerLabel = new JLabel();
        timerLabel.setBounds(730, 80, 240, 30);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(Color.RED);

        questionLabel = new JLabel();
        questionLabel.setBounds(40, 140, 920, 55);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 22));
        questionLabel.setForeground(new Color(20, 20, 20));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        option1.setBounds(70, 230, 850, 45);
        option2.setBounds(70, 295, 850, 45);
        option3.setBounds(70, 360, 850, 45);
        option4.setBounds(70, 425, 850, 45);

        JRadioButton[] radioButtons = {option1, option2, option3, option4};

        for (JRadioButton rb : radioButtons) {
            rb.setFont(new Font("Arial", Font.BOLD, 18));
            rb.setForeground(new Color(20, 20, 20));
            rb.setBackground(new Color(245, 245, 245));
            rb.setFocusPainted(false);
        }

        optionsGroup = new ButtonGroup();
        optionsGroup.add(option1);
        optionsGroup.add(option2);
        optionsGroup.add(option3);
        optionsGroup.add(option4);

        previousButton = new JButton("Previous");
        previousButton.setBounds(280, 500, 160, 50);
        previousButton.setBackground(new Color(80, 80, 80));
        previousButton.setForeground(Color.WHITE);
        previousButton.setFont(new Font("Arial", Font.BOLD, 20));
        previousButton.setFocusPainted(false);
        previousButton.addActionListener(this);

        nextButton = new JButton("Next");
        nextButton.setBounds(560, 500, 160, 50);
        nextButton.setBackground(new Color(0, 102, 255));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("Arial", Font.BOLD, 20));
        nextButton.setFocusPainted(false);
        nextButton.addActionListener(this);

        quizCard.add(heading);
        quizCard.add(progressLabel);
        quizCard.add(timerLabel);
        quizCard.add(questionLabel);
        quizCard.add(option1);
        quizCard.add(option2);
        quizCard.add(option3);
        quizCard.add(option4);
        quizCard.add(previousButton);
        quizCard.add(nextButton);

        mainPanel.add(quizCard);

        loadQuestion();
        startTimer();

        setVisible(true);
    }

    void loadQuestion() {
        progressLabel.setText("Question " + (currentQuestion + 1) + "/" + questions.length);
        timerLabel.setText("Time Left: " + timeLeft + " sec");

        questionLabel.setText("Q" + (currentQuestion + 1) + ". " + questions[currentQuestion]);

        option1.setText(displayedOptions[currentQuestion][0]);
        option2.setText(displayedOptions[currentQuestion][1]);
        option3.setText(displayedOptions[currentQuestion][2]);
        option4.setText(displayedOptions[currentQuestion][3]);

        optionsGroup.clearSelection();

        String saved = selectedAnswers[currentQuestion];

        if (saved != null) {
            if (option1.getText().equals(saved)) {
                option1.setSelected(true);
            } else if (option2.getText().equals(saved)) {
                option2.setSelected(true);
            } else if (option3.getText().equals(saved)) {
                option3.setSelected(true);
            } else if (option4.getText().equals(saved)) {
                option4.setSelected(true);
            }
        }

        previousButton.setEnabled(currentQuestion != 0);

        if (currentQuestion == questions.length - 1) {
            nextButton.setText("Submit");
        } else {
            nextButton.setText("Next");
        }
    }

    void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + " sec");

            if (timeLeft <= 0) {
                timer.stop();
                saveSelectedAnswer();
                calculateScore();
                showResult();
            }
        });

        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        saveSelectedAnswer();

        if (e.getSource() == nextButton) {
            if (currentQuestion < questions.length - 1) {
                currentQuestion++;
                loadQuestion();
            } else {
                timer.stop();
                calculateScore();
                showResult();
            }
        } else if (e.getSource() == previousButton) {
            if (currentQuestion > 0) {
                currentQuestion--;
                loadQuestion();
            }
        }
    }

    void saveSelectedAnswer() {
        if (option1.isSelected()) {
            selectedAnswers[currentQuestion] = option1.getText();
        } else if (option2.isSelected()) {
            selectedAnswers[currentQuestion] = option2.getText();
        } else if (option3.isSelected()) {
            selectedAnswers[currentQuestion] = option3.getText();
        } else if (option4.isSelected()) {
            selectedAnswers[currentQuestion] = option4.getText();
        }
    }

    void calculateScore() {
        score = 0;

        for (int i = 0; i < questions.length; i++) {
            String correctAnswer = options[i][answers[i]];

            if (selectedAnswers[i] != null && selectedAnswers[i].equals(correctAnswer)) {
                score++;
            }
        }
    }

    void showResult() {
        resultFrame = new JFrame("Quiz Result");
        resultFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel mainPanel = new BackgroundPanel("C:\\Users\\ratna\\OneDrive\\Documents\\Desktop\\JavaInternship\\images\\loginn.png");
        resultFrame.setContentPane(mainPanel);

        JPanel resultCard = new JPanel();
        resultCard.setLayout(null);
        resultCard.setBounds(430, 150, 520, 430);
        resultCard.setBackground(new Color(0, 0, 0, 120));

        JLabel title = new JLabel("Quiz Completed!");
        title.setBounds(115, 35, 320, 40);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel nameLabel = new JLabel("Name: " + playerName);
        nameLabel.setBounds(120, 110, 320, 30);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        nameLabel.setForeground(Color.WHITE);

        JLabel levelLabel = new JLabel("Level: " + level);
        levelLabel.setBounds(120, 155, 320, 30);
        levelLabel.setFont(new Font("Arial", Font.BOLD, 20));
        levelLabel.setForeground(Color.WHITE);

        JLabel scoreLabel = new JLabel("Score: " + score + "/" + questions.length);
        scoreLabel.setBounds(120, 200, 320, 30);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel.setForeground(Color.WHITE);

        int percentage = (score * 100) / questions.length;

        JLabel percentLabel = new JLabel("Percentage: " + percentage + "%");
        percentLabel.setBounds(120, 245, 320, 30);
        percentLabel.setFont(new Font("Arial", Font.BOLD, 20));
        percentLabel.setForeground(Color.WHITE);

        String messageText;
        if (percentage >= 80) {
            messageText = "Excellent Performance!";
        } else if (percentage >= 50) {
            messageText = "Good Job!";
        } else {
            messageText = "Keep Practicing!";
        }

        JLabel messageLabel = new JLabel(messageText);
        messageLabel.setBounds(120, 290, 320, 30);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 20));
        messageLabel.setForeground(new Color(80, 255, 120));

        JButton exit = new JButton("Exit");
        exit.setBounds(190, 350, 130, 45);
        exit.setBackground(new Color(0, 102, 255));
        exit.setForeground(Color.WHITE);
        exit.setFont(new Font("Arial", Font.BOLD, 18));
        exit.setFocusPainted(false);

        exit.addActionListener(e -> System.exit(0));

        resultCard.add(title);
        resultCard.add(nameLabel);
        resultCard.add(levelLabel);
        resultCard.add(scoreLabel);
        resultCard.add(percentLabel);
        resultCard.add(messageLabel);
        resultCard.add(exit);

        mainPanel.add(resultCard);

        resultFrame.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        QuizGame quiz = new QuizGame();
        quiz.showStartScreen();
    }
}