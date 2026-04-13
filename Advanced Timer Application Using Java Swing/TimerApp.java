import java.awt.*;
import javax.swing.*;
class AdvancedTimerTask extends Thread {
 private int totalSeconds;
 private int remainingSeconds;
 private JLabel label;
 private JLabel statusLabel;
 private JProgressBar progressBar;
 private boolean running = true;
 private boolean paused = false;
 public AdvancedTimerTask(int seconds, JLabel label, JLabel statusLabel,
JProgressBar progressBar) {
 this.totalSeconds = seconds;
 this.remainingSeconds = seconds;
 this.label = label;
 this.statusLabel = statusLabel;
 this.progressBar = progressBar;
 progressBar.setMaximum(totalSeconds);
 progressBar.setValue(totalSeconds);
 }
 public void stopTimer() {
 running = false;
 }
 public void pauseTimer() {
 paused = true;
 }
 public void resumeTimer() {
 paused = false;
 }
 public void resetTimer(int seconds) {
 this.totalSeconds = seconds;
 this.remainingSeconds = seconds;
 progressBar.setMaximum(totalSeconds);
 progressBar.setValue(totalSeconds);
 }
 public void run() {
 SwingUtilities.invokeLater(() -> statusLabel.setText("Status: Running"));
 while (remainingSeconds >= 0 && running) {
 while (paused && running) {
 SwingUtilities.invokeLater(() -> statusLabel.setText("Status: Paused"));
 try {
 Thread.sleep(300);
 } catch (Exception e) {
 e.printStackTrace();
 }
 }
 int current = remainingSeconds;
 SwingUtilities.invokeLater(() -> {
 label.setText("Time Left: " + formatTime(current));
 progressBar.setValue(current);
 });
 if (remainingSeconds == 0) {
 break;
 }
 try {
 Thread.sleep(1000);
 } catch (Exception e) {
 e.printStackTrace();
 }
 remainingSeconds--;
 }
 if (running) {
 SwingUtilities.invokeLater(() -> {
 label.setText("Time Left: 00:00");
 statusLabel.setText("Status: Finished");
 progressBar.setValue(0);
 });
 Toolkit.getDefaultToolkit().beep(); // beep sound
 }
 }
 private String formatTime(int sec) {
 int minutes = sec / 60;
 int seconds = sec % 60;
 return String.format("%02d:%02d", minutes, seconds);
 }
}
public class TimerApp extends JFrame {
 private JTextField inputField;
 private JButton startButton, stopButton, pauseButton, resumeButton, resetButton;
 private JLabel timerLabel, statusLabel;
 private JProgressBar progressBar;
 private AdvancedTimerTask timerTask;
 public TimerApp() {
 setTitle("Advanced Timer App");
 setSize(450, 300);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setLocationRelativeTo(null);
 setLayout(new BorderLayout());
 JPanel topPanel = new JPanel(new FlowLayout());
 topPanel.add(new JLabel("Enter Seconds:"));
 inputField = new JTextField(10);
 topPanel.add(inputField);
 add(topPanel, BorderLayout.NORTH);
 JPanel centerPanel = new JPanel();
 centerPanel.setLayout(new GridLayout(3, 1));
 timerLabel = new JLabel("Time Left: 00:00", SwingConstants.CENTER);
 timerLabel.setFont(new Font("Arial", Font.BOLD, 26));
 statusLabel = new JLabel("Status: Idle", SwingConstants.CENTER);
 statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
 progressBar = new JProgressBar();
 progressBar.setStringPainted(true);
 centerPanel.add(timerLabel);
 centerPanel.add(statusLabel);
 centerPanel.add(progressBar);
 add(centerPanel, BorderLayout.CENTER);
 JPanel buttonPanel = new JPanel(new FlowLayout());
 startButton = new JButton("Start");
 pauseButton = new JButton("Pause");
 resumeButton = new JButton("Resume");
 stopButton = new JButton("Stop");
 resetButton = new JButton("Reset");
 buttonPanel.add(startButton);
 buttonPanel.add(pauseButton);
 buttonPanel.add(resumeButton);
 buttonPanel.add(stopButton);
 buttonPanel.add(resetButton);
 add(buttonPanel, BorderLayout.SOUTH);
 // BUTTON ACTIONS
 startButton.addActionListener(e -> startTimer());
 pauseButton.addActionListener(e -> pauseTimer());
 resumeButton.addActionListener(e -> resumeTimer());
 stopButton.addActionListener(e -> stopTimer());
 resetButton.addActionListener(e -> resetTimer());
 setVisible(true);
 }
 private void startTimer() {
 String input = inputField.getText().trim();
 if (input.isEmpty()) {
 JOptionPane.showMessageDialog(this, "Please enter seconds!", "Error",
JOptionPane.ERROR_MESSAGE);
 return;
 }
 int seconds;
 try {
 seconds = Integer.parseInt(input);
 if (seconds <= 0) {
 JOptionPane.showMessageDialog(this, "Enter a number greater than 0!", "Error",
JOptionPane.ERROR_MESSAGE);
 return;
 }
 } catch (Exception ex) {
 JOptionPane.showMessageDialog(this, "Invalid input! Enter numbers only.",
"Error", JOptionPane.ERROR_MESSAGE);
 return;
 }
 if (timerTask != null && timerTask.isAlive()){
 timerTask.stopTimer();
 }
 timerTask = new AdvancedTimerTask(seconds, timerLabel, statusLabel,
progressBar);
 timerTask.start();
 }
 private void pauseTimer(){
 if (timerTask != null && timerTask.isAlive()) {
 timerTask.pauseTimer();
 }
 }
 private void resumeTimer(){
 if (timerTask != null && timerTask.isAlive()) {
 timerTask.resumeTimer();
 statusLabel.setText("Status: Running");
 }
 }
 private void stopTimer(){
 if (timerTask != null){
 timerTask.stopTimer();
 }
 statusLabel.setText("Status: Stopped");
 timerLabel.setText("Time Left: 00:00");
 progressBar.setValue(0);
 }
 private void resetTimer(){
 inputField.setText("");
 stopTimer();
 statusLabel.setText("Status: Reset Done");
 }
 public static void main(String[] args){
 SwingUtilities.invokeLater(() -> new TimerApp());
 }
}
