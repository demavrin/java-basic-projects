package javaminesweeper;

//
//  ██████╗ ███████╗███╗   ███╗ █████╗ ██╗   ██╗██████╗ ██╗██╗   ██╗
//  ██╔══██╗██╔════╝████╗ ████║██╔══██╗██║   ██║██╔══██╗██║██║   ██║
//  ██║  ██║█████╗  ██╔████╔██║███████║██║   ██║██████╔╝██║██║   ██║
//  ██║  ██║██╔══╝  ██║╚██╔╝██║██╔══██║╚██╗ ██╔╝██╔══██╗██║╚██╗ ██╔╝
//  ██████╔╝███████╗██║ ╚═╝ ██║██║  ██║ ╚████╔╝ ██║  ██║██║ ╚████╔╝
//  ╚═════╝ ╚══════╝╚═╝     ╚═╝╚═╝  ╚═╝  ╚═══╝  ╚═╝  ╚═╝╚═╝  ╚═══╝
//
// ==========================================================
// Project     : Demavrin Minesweeper
// Author      : Devran Türköz
// Role        : Software Engineering Student
// University  : Nişantaşı University
// GitHub      : https://github.com/demavrin
// ==========================================================
//

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class GameFrame extends JFrame {

    private int rows = 10;
    private int cols = 10;
    private int mineCount = 10;

    private Cell[][] cells;
    private Random random = new Random();

    private JPanel boardPanel;
    private JLabel mineLabel;
    private JLabel timerLabel;
    private JButton restartButton;
    private JComboBox<String> difficultyBox;

    private Timer gameTimer;
    private int seconds = 0;

    private boolean gameOver = false;
    private boolean gameWon = false;
    private boolean firstClick = true;

    public GameFrame() {

        setTitle("Demavrin Minesweeper");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createTopPanel();
        createBoardPanel();

        startNewGame();

        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    private void createTopPanel() {

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.setBackground(new Color(192, 192, 192));

        JPanel diffPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        diffPanel.setBackground(new Color(192, 192, 192));

        difficultyBox = new JComboBox<String>();
        difficultyBox.addItem("Easy (10x10)");
        difficultyBox.addItem("Medium (16x16)");
        difficultyBox.addItem("Hard (20x20)");
        difficultyBox.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                applyDifficulty();
                startNewGame();

            }

        });

        diffPanel.add(difficultyBox);
        topWrapper.add(diffPanel, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new BorderLayout(20, 8));
        topPanel.setBackground(new Color(192, 192, 192));

        mineLabel = new JLabel("\uD83D\uDCA3 Mines: 10");
        mineLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));

        restartButton = new JButton("\uD83D\uDE0A Restart");
        restartButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        restartButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                startNewGame();

            }

        });

        timerLabel = new JLabel("\u23F1 00:00");
        timerLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));
        timerLabel.setHorizontalAlignment(JLabel.RIGHT);

        topPanel.add(mineLabel, BorderLayout.WEST);
        topPanel.add(restartButton, BorderLayout.CENTER);
        topPanel.add(timerLabel, BorderLayout.EAST);

        topWrapper.add(topPanel, BorderLayout.CENTER);

        add(topWrapper, BorderLayout.NORTH);

        gameTimer = new Timer(1000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                seconds++;

                if (seconds > 3599) {
                    seconds = 3599;
                }

                updateTimerLabel();

            }

        });

    }

    private void createBoardPanel() {

        boardPanel = new JPanel();
        add(boardPanel, BorderLayout.CENTER);

    }

    private void applyDifficulty() {

        String selected = (String) difficultyBox.getSelectedItem();

        if (selected.startsWith("Easy")) {

            rows = 10;
            cols = 10;
            mineCount = 10;

        } else if (selected.startsWith("Medium")) {

            rows = 16;
            cols = 16;
            mineCount = 40;

        } else {

            rows = 20;
            cols = 20;
            mineCount = 80;

        }

    }

    private void startNewGame() {

        gameTimer.stop();
        seconds = 0;
        gameOver = false;
        gameWon = false;
        firstClick = true;

        updateTimerLabel();
        restartButton.setText("\uD83D\uDE0A Restart");
        setTitle("Demavrin Minesweeper");

        getContentPane().setBackground(new Color(192, 192, 192));

        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(rows, cols));
        boardPanel.setBackground(new Color(192, 192, 192));
        cells = new Cell[rows][cols];

        buildBoard();
        placeMines();
        calculateNumbers();
        updateMineLabel();

        int cellSize = 28;
        int topHeight = 90;
        setSize(cols * cellSize + 20, rows * cellSize + topHeight + 40);

        boardPanel.revalidate();
        boardPanel.repaint();

    }

    private void buildBoard() {

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                cells[row][col] = new Cell();
                cells[row][col].setPreferredSize(new Dimension(28, 28));

                final int r = row;
                final int c = col;

                cells[row][col].addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        openCell(r, c);

                    }

                });

                cells[row][col].setComponentPopupMenu(null);

                cells[row][col].addMouseListener(new MouseAdapter() {

                    @Override
                    public void mousePressed(MouseEvent e) {

                        if (SwingUtilities.isRightMouseButton(e)) {

                            toggleFlag(r, c);
                            e.consume();

                        }

                    }

                });

                boardPanel.add(cells[row][col]);

            }

        }

    }

    private void placeMines() {

        int placed = 0;

        while (placed < mineCount) {

            int row = random.nextInt(rows);
            int col = random.nextInt(cols);

            if (!cells[row][col].isMine()) {

                cells[row][col].setMine(true);
                placed++;

            }

        }

    }

    private void calculateNumbers() {

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                if (cells[row][col].isMine()) {
                    continue;
                }

                int count = 0;

                for (int i = -1; i <= 1; i++) {

                    for (int j = -1; j <= 1; j++) {

                        int r = row + i;
                        int c = col + j;

                        if (r >= 0 && r < rows && c >= 0 && c < cols) {

                            if (cells[r][c].isMine()) {

                                count++;

                            }

                        }

                    }

                }

                cells[row][col].setNeighbourMines(count);

            }

        }

    }

    private void openCell(int row, int col) {

        if (gameOver || gameWon) {
            return;
        }

        Cell cell = cells[row][col];

        if (cell.isOpened() || cell.isFlagged()) {
            return;
        }

        if (firstClick) {

            firstClick = false;
            gameTimer.start();

        }

        cell.setOpened(true);
        cell.setEnabled(false);
        cell.setBackground(new Color(192, 192, 192));

        if (cell.isMine()) {

            gameOver = true;
            gameTimer.stop();

            showBoomEffect();
            revealAllMines(row, col);
            disableBoard();
            restartButton.setText("\uD83D\uDE15 Restart");
            setTitle("Demavrin Minesweeper - BOOM! Game Over");
            return;

        }

        showCellNumber(cell);

        if (cell.getNeighbourMines() == 0) {

            for (int i = -1; i <= 1; i++) {

                for (int j = -1; j <= 1; j++) {

                    int newRow = row + i;
                    int newCol = col + j;

                    if (newRow >= 0 && newRow < rows
                            && newCol >= 0 && newCol < cols) {

                        if (!cells[newRow][newCol].isOpened()) {

                            openCell(newRow, newCol);

                        }

                    }

                }

            }

        }

        checkWin();

    }

    private void showCellNumber(Cell cell) {

        int number = cell.getNeighbourMines();

        if (number > 0) {

            cell.setText(String.valueOf(number));
            setNumberColor(cell, number);

        } else {

            cell.setText("");

        }

    }

    private void setNumberColor(Cell cell, int number) {

        if (number == 1) {
            cell.setForeground(new Color(0, 0, 255));
        } else if (number == 2) {
            cell.setForeground(new Color(0, 128, 0));
        } else if (number == 3) {
            cell.setForeground(Color.RED);
        } else if (number == 4) {
            cell.setForeground(new Color(0, 0, 128));
        } else if (number == 5) {
            cell.setForeground(new Color(128, 0, 0));
        } else if (number == 6) {
            cell.setForeground(new Color(0, 128, 128));
        } else if (number == 7) {
            cell.setForeground(Color.BLACK);
        } else if (number == 8) {
            cell.setForeground(new Color(128, 128, 128));
        }

    }

    private void toggleFlag(int row, int col) {

        if (gameOver || gameWon) {
            return;
        }

        Cell cell = cells[row][col];

        if (cell.isOpened()) {
            return;
        }

        if (cell.isFlagged()) {

            cell.setFlagged(false);
            cell.setText("");
            cell.setFont(new Font("Arial", Font.PLAIN, 12));

        } else {

            cell.setFlagged(true);
            cell.setText("\uD83D\uDEA9");
            cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));

        }

        updateMineLabel();

    }

    private int countFlags() {

        int flags = 0;

        if (cells == null) {
            return 0;
        }

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                if (cells[r][c].isFlagged()) {
                    flags++;
                }

            }

        }

        return flags;

    }

    private void updateMineLabel() {

        int remaining = mineCount - countFlags();
        mineLabel.setText("\uD83D\uDCA3 Mines: " + remaining);
        mineLabel.repaint();

    }

    private void updateTimerLabel() {

        int mins = seconds / 60;
        int secs = seconds % 60;
        timerLabel.setText("\u23F1 " + String.format("%02d:%02d", mins, secs));
        timerLabel.repaint();

    }

    private void showBoomEffect() {

        Timer boomFlash = new Timer(150, null);
        boomFlash.addActionListener(new ActionListener() {

            int ticks = 0;

            @Override
            public void actionPerformed(ActionEvent e) {

                if (ticks % 2 == 0) {
                    boardPanel.setBackground(Color.RED);
                    getContentPane().setBackground(Color.RED);
                } else {
                    boardPanel.setBackground(new Color(192, 192, 192));
                    getContentPane().setBackground(new Color(192, 192, 192));
                }

                ticks++;

                if (ticks >= 6) {
                    boomFlash.stop();
                    boardPanel.setBackground(new Color(192, 192, 192));
                    getContentPane().setBackground(new Color(192, 192, 192));
                }

            }

        });

        boomFlash.start();

    }

    private void showMineIcon(Cell cell, boolean clicked) {

        cell.setText("\uD83D\uDCA3");
        cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        cell.setHorizontalAlignment(SwingConstants.CENTER);
        cell.setVerticalAlignment(SwingConstants.CENTER);
        cell.setEnabled(false);
        cell.setContentAreaFilled(true);
        cell.setOpaque(true);

        if (clicked) {
            cell.setBackground(Color.RED);
        } else {
            cell.setBackground(new Color(192, 192, 192));
        }

    }

    private void revealAllMines(int hitRow, int hitCol) {

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                Cell cell = cells[r][c];

                if (cell.isMine()) {

                    if (r == hitRow && c == hitCol) {
                        showMineIcon(cell, true);
                    } else {
                        showMineIcon(cell, false);
                    }

                }

            }

        }

    }

    private void disableBoard() {

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                cells[r][c].setEnabled(false);

            }

        }

    }

    private void checkWin() {

        int openedCount = 0;

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                if (cells[r][c].isOpened()) {
                    openedCount++;
                }

            }

        }

        int safeCells = (rows * cols) - mineCount;

        if (openedCount == safeCells) {

            gameWon = true;
            gameTimer.stop();
            disableBoard();
            restartButton.setText("\uD83D\uDE0E Restart");
            setTitle("Demavrin Minesweeper - You Win!");

        }

    }

}
