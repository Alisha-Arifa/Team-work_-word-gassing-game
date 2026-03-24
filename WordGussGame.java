
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            
import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.util.Random; 
 
public class WordGuessGame extends JFrame { 
    private JLabel label; 
    private JTextField textField; 
    private JButton button; 
    private String[] words = {"mango"}; 
    private String selectedWord; 
    private int attempts = 3; 
 
    public WordGuessGame() { 
        setTitle("Word Guessing Game"); 
        setSize(300, 150); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setLayout(new FlowLayout()); 
 
        label = new JLabel("Enter a guess:"); 
        textField = new JTextField(10); 
        button = new JButton("Guess"); 
 
        add(label); 
        add(textField); 
        add(button); 
 
        // Randomly select a word from the array 
        Random rand = new Random(); 
        selectedWord = words[rand.nextInt(words.length)]; 
 
        button.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e) { 
                checkGuess(); 
            } 
        }); 
    } 
 
    private void checkGuess() { 
        String guess = textField.getText().toLowerCase(); 
        if (guess.equals(selectedWord)) { 
            JOptionPane.showMessageDialog(this, "Congratulations! You guessed the word correctly."); 
            resetGame(); 
        } else { 
            attempts--; 
            if (attempts == 0) { 
                JOptionPane.showMessageDialog(this, "You've run out of attempts. The word was: " + selectedWord); 
                resetGame(); 
            } else { 
                JOptionPane.showMessageDialog(this, "Incorrect guess. Attempts left: " + attempts); 
            } 
        } 
    } 
 
    private void resetGame() { 
        Random rand = new Random(); 
        selectedWord = words[rand.nextInt(words.length)]; 
        attempts = 3; 
        textField.setText(""); 
    } 
 
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(new Runnable() { 
            @Override 
            public void run() { 
                new WordGuessGame().setVisible(true); 
            } 
        }); 
    } 
}



