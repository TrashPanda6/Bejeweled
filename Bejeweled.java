import java.util.*;
import java.io.*;

public class Bejeweled {
  final int MAIN_MENU_CHOICE = -1;
  final int CHAIN_REQ = 3;
  final int NUMMOVE = 10;
  final int NUMPIECESTYLE = 7;
  final int EMPTY = NUMPIECESTYLE + 1;
  final int NUMCOL = 8;
  final int NUMROW = 8;
  final String GAMEFILEFOLDER = "gamefiles";

  static int board[][];
  static int score;
  static int numMoveLeft;
  static boolean running;

  public static void main(String[] args) {
    Bejeweled game = new Bejeweled();
    game.start();
  }

  public void initBoard() {

    // Fill the board with random numbers 1-7
    for (int r = 0; r < NUMROW; r++) {
      for (int c = 0; c < NUMCOL; c++) {
        board[r][c] = (int) (Math.random() * NUMPIECESTYLE) + 1;
      }
    }
  }

  public boolean adjacentSlots(int rowNum1, int colNum1, int rowNum2, int colNum2) {
    boolean adjacent = false;

    if (rowNum1 == rowNum2) {
      if (colNum1 == colNum2 - 1 || colNum1 == colNum2 + 1) {
        adjacent = true;
      }
    } else if (colNum1 == colNum2) {
      if (rowNum1 == rowNum2 - 1 || rowNum1 == rowNum2 + 1) {
        adjacent = true;
      }
    }

    return adjacent;
  }

  // use for loop.
  public int countLeft(int rowNum, int colNum) {
    boolean continueChain = true;
    int currentNum = board[rowNum][colNum];
    int count = 1;

    for (int i = colNum-1; i >= 0; i--) {
      if (currentNum == board[rowNum][i] && continueChain) {
        count += 1;
      }
      else {
        continueChain = false;
      }
    }
    
    return count;
  }

  public int countRight(int rowNum, int colNum) {
    boolean continueChain = true;
    int currentNum = board[rowNum][colNum];
    int count = 1;

    for (int i = colNum+1; i < NUMCOL; i++) {
      if (currentNum == board[rowNum][i] && continueChain) {
        count += 1;
      }
      else {
        continueChain = false;
      }
    }
    
    return count;
  }

  public int countDown(int rowNum, int colNum) {
    boolean continueChain = true;
    int currentNum = board[rowNum][colNum];
    int count = 1;

    for (int i = rowNum+1; i < NUMROW; i++) {
      if (currentNum == board[i][colNum] && continueChain) {
        count += 1;
      }
      else {
        continueChain = false;
      }
    }
    
    return count;
  }

  public int countUp(int rowNum, int colNum) {
    boolean continueChain = true;
    int currentNum = board[rowNum][colNum];
    int count = 1;

    for (int i = rowNum-1; i > 0; i--) {
      if (currentNum == board[i][colNum] && continueChain) {
        count += 1;
      }
      else {
        continueChain = false;
      }
    }
    
    return count;
  }

  public void swapPieces(int colNum1, int rowNum1, int colNum2, int rowNum2) {
    int temp;

    if (rowNum1 == (rowNum2 + 1) || colNum1 == (colNum2 + 1) || rowNum1 == (rowNum2 - 1) || colNum1 == (colNum2 - 1)) {
      temp = board[rowNum1][colNum1];

      board[rowNum1][colNum1] = board[rowNum2][colNum2];
      board[rowNum2][colNum2] = temp;

    } else {
      System.out.println("Invalid move. Please try again.");
    }
  }

  public void markPiece(int rowNum, int colNum) {
    board[rowNum][colNum] = board[rowNum][colNum] - 32;
  }

  public void unMarkPiece(int rowNum, int colNum) {
    board[rowNum][colNum] = board[rowNum][colNum] + 32;
  }

  public void markDeletePiece(int rowNum, int colNum) {
    board[rowNum][colNum] = EMPTY;
  }

  public void markDeletePieceLeft(int rowNum, int colNum, int count) {
    for (int i = 1; i < count; i++) {
      board[rowNum][(colNum-i)] = EMPTY;
    }
  }

  public void markDeletePieceRight(int rowNum, int colNum, int count) {
    for (int i = 1; i < count; i++) {
      board[rowNum][(colNum+i)] = EMPTY;
    }
  }

  public void markDeletePieceUp(int rowNum, int colNum, int count) {
    for (int i = 1; i < count; i++) {
      board[(rowNum-i)][colNum] = EMPTY;
    }
  }

  public void markDeletePieceDown(int rowNum, int colNum, int count) {
    for (int i = 1; i < count; i++) {
      board[(rowNum+i)][colNum] = EMPTY;
    }
  }

  public void updateBoard() {
    int currentRow;
    int numEmpties = 0;

    displayBoard();

    for (int c = 0; c < NUMCOL; c++) {
      for (int r = NUMROW - 1; r >= 0; r--) {
          if (board[r][c] == 'X') {
              // Drop pieces above the 'X'
              for (int i = r; i > 0; i--) {
                  board[i][c] = board[i - 1][c];
              }
              // Replace the top piece with a random letter
              board[0][c] = (int) (Math.random() * 7 + 1);
          }
      }
  }
  }

  public boolean saveToFile(String fileName) {
    try {
      BufferedWriter bw = new BufferedWriter(new FileWriter((GAMEFILEFOLDER + "/" + fileName + ".txt"), false));

      bw.write(score);
      bw.newLine();
      bw.write(numMoveLeft);
      bw.newLine();

      for (int r = 0; r < NUMROW; r++) {
        for (int c = 0; c < NUMCOL; c++) {
          bw.write(board[r][c] + " ");
        }
        bw.newLine();
      }

      bw.close();

      return true;

    } catch (IOException e) {
      return false;
    }
  }

  public boolean loadFromFile(String fileName) {
    Scanner sc;

    try {
      sc = new Scanner(new File(GAMEFILEFOLDER + "/" + fileName + ".txt"));

      score = sc.nextInt();
      numMoveLeft = sc.nextInt();

      for (int r = 0; r < NUMROW; r++) {
        for (int c = 0; c < NUMCOL; c++) {
          board[r][c] = sc.nextInt();
        }
      }

      return true;

    } catch (IOException e) {
      return false;
    }
  }

  public void start() {
    running = true;
    board = new int[NUMROW][NUMCOL];
    numMoveLeft = NUMMOVE;
    Scanner sc;
    int option;
    initBoard();
    score = 0;

    while (running) {
      sc = new Scanner(System.in);
      System.out.print("Welcome to Bejeweled!\n1. Play Game\n2. Save Game\n3. Load Game\n4. Exit\nEnter option: ");
  
      option = sc.nextInt();
  
      switch(option) {
        case 1:
          running = play();
          break;
        case 2:
          System.out.print("Enter a name for your file: ");
          if (!(saveToFile(sc.nextLine()))) {
            System.out.println("Error saving file.");
          }
          else {
            System.out.println("File saved successfully");
          }
          break;
        case 3:
          System.out.print("Enter the name of your file: ");
          if (!(saveToFile(sc.nextLine()))) {
            System.out.println("Error retrieving file.");
          }
          else {
            System.out.println("File loaded successfully");
          }
          break;
        default:
          System.out.println("Invalid option. Please try again.");  
      }
    }
    
  }

  public void displayBoard() {
    System.out.println("\nTotal Score: " + score);
    System.out.println("Number of moves Left: " + numMoveLeft + "\n");
    System.out.println("     0   1   2   3   4   5   6   7");
    System.out.println("   ---------------------------------");
    for (int r = 0; r < NUMROW; r++) {
      System.out.print(r + " | ");
      for (int c = 0; c < NUMCOL; c++) {
        if (board[r][c] != EMPTY) {
          System.out.print(" " + (char) (board[r][c] + 96) + "  ");
        } else {
          System.out.print(" X  ");
        }
      }
      System.out.print("|");
      System.out.println();
      if (r < (NUMROW - 1)) {
        System.out.println("  |                                 |");
      } else {
        System.out.println("   ---------------------------------");
      }
    }
  }

  public boolean play() {
    boolean playing = true;
    boolean chainFound;
    boolean chainFound2;
    boolean adjacent;
    int longestChainLeft;
    int longestChainRight;
    int longestChainUp;
    int longestChainDown;
    int totalHorizontal;
    int totalVertical;
    int rowNum1, colNum1;
    int rowNum2, colNum2;
    Scanner sc;

    while (playing) {
      chainFound = false;
      chainFound2 = false;
      sc = new Scanner(System.in);
      
      displayBoard();

      System.out.println("\nSelection #1 (Enter -1 for row or column # to return to main menu)");
      System.out.print("Row #: ");
      rowNum1 = sc.nextInt();
      System.out.print("Column #: ");
      colNum1 = sc.nextInt();    
            
      if (rowNum1 != -1 && colNum1 != -1) {

        System.out.println("\nSelection #2 (Enter -1 for row or column # to return to main menu)");
        System.out.print("Row #: ");
        rowNum2 = sc.nextInt();
        System.out.print("Column #: ");
        colNum2 = sc.nextInt();
        
        adjacent = adjacentSlots(rowNum1, colNum1, rowNum2, colNum2);
        
   
        if (adjacent) {
          markPiece(rowNum1, colNum1);
          markPiece(rowNum2, colNum2);
          swapPieces(colNum1, rowNum1, colNum2, rowNum2);
          unMarkPiece(rowNum1, colNum1);
          unMarkPiece(rowNum2, colNum2);
          
          // Check for chains for piece 1
          longestChainLeft = countLeft(rowNum1, colNum1);
          longestChainRight = countRight(rowNum1, colNum1);
          totalHorizontal = longestChainLeft+longestChainRight-1;
          longestChainUp = countUp(rowNum1, colNum1);
          longestChainDown = countDown(rowNum1, colNum1);
          totalVertical = longestChainUp+longestChainDown-1;
  
          if (longestChainLeft >= CHAIN_REQ || totalHorizontal > longestChainRight && totalHorizontal > longestChainLeft) {
            chainFound = true;
            markDeletePieceLeft(rowNum1, colNum1, longestChainLeft);
            score = score + (longestChainLeft);
          }
          if (longestChainRight >= CHAIN_REQ || totalHorizontal > longestChainLeft && totalHorizontal > longestChainRight) {
            chainFound = true;
            markDeletePieceRight(rowNum1, colNum1, longestChainRight);
            score = score + (longestChainRight);
          }
          if (longestChainUp >= CHAIN_REQ || totalVertical > longestChainDown && totalVertical > longestChainUp) {
            chainFound = true;
            markDeletePieceUp(rowNum1, colNum1, longestChainUp);
            score = score + (longestChainUp);
          }
          if (longestChainDown >= CHAIN_REQ || totalVertical > longestChainUp && totalVertical > longestChainDown) {
            chainFound = true;
            markDeletePieceDown(rowNum1, colNum1, longestChainDown);
            score = score + (longestChainDown);
          }
          
          // Check for chains for piece 2
          longestChainLeft = countLeft(rowNum2, colNum2);
          longestChainRight = countRight(rowNum2, colNum2);
          totalHorizontal = longestChainLeft+longestChainRight-1;
          longestChainUp = countUp(rowNum2, colNum2);
          longestChainDown = countDown(rowNum2, colNum2);
          totalVertical = longestChainUp+longestChainDown-1;
  
          if (longestChainLeft >= CHAIN_REQ || totalHorizontal > longestChainRight && totalHorizontal > longestChainLeft) {
            chainFound2 = true;
            markDeletePieceLeft(rowNum2, colNum2, longestChainLeft);
            score = score + (longestChainLeft);
          }
          if (longestChainRight >= CHAIN_REQ || totalHorizontal > longestChainLeft && totalHorizontal > longestChainRight) {
            chainFound2 = true;
            markDeletePieceRight(rowNum2, colNum2, longestChainRight);
            score = score + (longestChainRight);
          }
          if (longestChainUp >= CHAIN_REQ || totalVertical > longestChainDown && totalVertical > longestChainUp) {
            chainFound2 = true;
            markDeletePieceUp(rowNum2, colNum2, longestChainUp);
            score = score + (longestChainUp);
          }
          if (longestChainDown >= CHAIN_REQ || totalVertical > longestChainUp && totalVertical > longestChainDown) {
            chainFound2 = true;
            markDeletePieceDown(rowNum2, colNum2, longestChainDown);
            score = score + (longestChainDown);
          }
          displayBoard();
          if (chainFound2) {
            markDeletePiece(rowNum2, colNum2);
            score++;
           }
          if (chainFound) {
            markDeletePiece(rowNum1, colNum1);
            score++;
          }
          updateBoard();
          displayBoard();
          numMoveLeft--;
          if (!chainFound && !chainFound2) {
            System.out.println("\nThat move is invalid!");
          }
        }
        else {
          System.out.println("\nThat move is invalid!");
        }
      }
      else {
        playing = false;
      }
   }

    return running;
  }
}