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

import javax.swing.JButton;

public class Cell extends JButton {

    private boolean mine;
    private boolean opened;
    private boolean flagged;
    private int neighbourMines;

    public Cell() {

        mine = false;
        opened = false;
        flagged = false;
        neighbourMines = 0;

        setFocusPainted(false);

    }

    public boolean isMine() {
        return mine;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public boolean isOpened() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public int getNeighbourMines() {
        return neighbourMines;
    }

    public void setNeighbourMines(int neighbourMines) {
        this.neighbourMines = neighbourMines;
    }

    public void reset() {

        mine = false;
        opened = false;
        flagged = false;
        neighbourMines = 0;
        setText("");
        setEnabled(true);
        setForeground(java.awt.Color.BLACK);
        setBackground(null);

    }

}
