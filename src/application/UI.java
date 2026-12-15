package application;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import chess.ChessMatch;
import chess.ChessPiece;
import chess.ChessPosition;
import chess.Color;

public class UI {

    // Cores ANSI
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_WHITE = "\u001B[97m";
    private static final String ANSI_YELLOW = "\u001B[93m";

    public static void printBoard(ChessPiece[][] pieces) {

        for (int i = 0; i < pieces.length; i++) {

            System.out.print((8 - i) + " ");

            for (int j = 0; j < pieces[i].length; j++) {

                printPiece(pieces[i][j]);
            }

            System.out.println();
        }

        printColumns();
    }

    public static void printBoard(ChessPiece[][] pieces, boolean[][] possibleMoves) {
        for (int i = 0; i < pieces.length; i++) {
            System.out.print((8 - i) + " ");
            for (int j = 0; j < pieces[i].length; j++) {
                if (possibleMoves[i][j]) {
                    System.out.print("* ");
                } else {
                    printPiece(pieces[i][j]);
                }
            }
            System.out.println();
        }

        printColumns();
    }

    private static void printPiece(ChessPiece piece) {

        if (piece == null) {
            System.out.print("- ");
        } else {

            if (piece.getColor() == Color.WHITE) {
                System.out.print(ANSI_WHITE + piece + ANSI_RESET + " ");
            } else {
                System.out.print(ANSI_YELLOW + piece + ANSI_RESET + " ");
            }
        }
    }
    
    private static void printCapturedPieces(List<ChessPiece> captured) {
    	List<ChessPiece> white = captured.stream().filter(x -> x.getColor() == Color.WHITE).collect(Collectors.toList());
    	List<ChessPiece> black = captured.stream().filter(x -> x.getColor() == Color.BLACK).collect(Collectors.toList());
    	System.out.println("Captured Pieces: ");
    	System.out.print("White: ");
    	System.out.print(ANSI_WHITE);
    	System.out.println(Arrays.toString(white.toArray()));
    	System.out.print(ANSI_RESET);
    	
    	System.out.print("Black: ");
    	System.out.print(ANSI_YELLOW);
    	System.out.println(Arrays.toString(black.toArray()));
    	System.out.print(ANSI_RESET);
    }

    private static void printColumns() {

        System.out.println("  a b c d e f g h");
    }

    public static void clearScreen() {

        try {
            new ProcessBuilder("clear")
                .inheritIO()
                .start()
                .waitFor();
        } catch (Exception e) {
            System.out.println("Unable to clear the screen");
        }
    }

    public static ChessPosition readChessPosition(Scanner sc) {

        try {

            String s = sc.nextLine();
            char column = s.charAt(0);
            int row = Integer.parseInt(s.substring(1));

            return new ChessPosition(column, row);

        } catch (RuntimeException e) {
            throw new InputMismatchException(
                "Error reading chess position. Valid values are from a1 to h8");
        }   
    }
    
    public static void printMatch(ChessMatch chessMatch, List<ChessPiece> captured) {
    	printBoard(chessMatch.getPieces());
    	System.out.println();
    	printCapturedPieces(captured);
    	System.out.println();
    	System.out.println("Turn : " + chessMatch.getTurn());
    	if(!chessMatch.getCheckMate()) {
        	System.out.println("Waiting Player: " + chessMatch.currentPlayer());
        	if(chessMatch.getCheck()) {
        		System.out.println("CHECK!");
        	}
    	}
    	else {
    		System.out.println("CHECKMATE!");
    		System.out.println("Winner: " + chessMatch.currentPlayer());
    	}
    	
    	if(chessMatch.getCheck()) {
    		System.out.println("CHECK!");
    	}

    }
}