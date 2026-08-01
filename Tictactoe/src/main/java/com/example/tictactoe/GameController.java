package com.example.tictactoe;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;

@Controller
public class GameController {

    @GetMapping("/")
    public String startGame(HttpSession session) {
        session.setAttribute("board", new String[]{"", "", "", "", "", "", "", "", ""});
        session.setAttribute("turn", "X");
        session.setAttribute("winner", null);
        session.setAttribute("message", "X's turn to play.");
        return "redirect:/game";
    }

    @GetMapping("/game")
    public String game(Model model, HttpSession session) {
        if (session.getAttribute("board") == null) {
            return "redirect:/";
        }
        model.addAttribute("board", session.getAttribute("board"));
        model.addAttribute("message", session.getAttribute("message"));
        model.addAttribute("winner", session.getAttribute("winner"));
        return "game";
    }

    @GetMapping("/move")
    public String makeMove(@RequestParam int slot, HttpSession session) {
        String[] board = (String[]) session.getAttribute("board");
        String turn = (String) session.getAttribute("turn");
        String winner = (String) session.getAttribute("winner");

        // If game is over or board is not initialized, do nothing
        if (winner != null || board == null) {
            return "redirect:/game";
        }

        // Check if the slot is valid and empty
        if (slot >= 0 && slot < 9 && board[slot].isEmpty()) {
            board[slot] = turn;
            winner = checkWinner(board);

            if (winner != null) {
                session.setAttribute("winner", winner);
                if (winner.equals("draw")) {
                    session.setAttribute("message", "It's a draw! Thanks for playing.");
                } else {
                    session.setAttribute("message", "Congratulations! " + winner + " has won!");
                }
            } else {
                // Toggle turn
                turn = turn.equals("X") ? "O" : "X";
                session.setAttribute("turn", turn);
                session.setAttribute("message", turn + "'s turn to play.");
            }
            session.setAttribute("board", board);
        }

        return "redirect:/game";
    }

    private String checkWinner(String[] board) {
        // All possible winning lines
        int[][] winningLines = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
                {0, 4, 8}, {2, 4, 6}  // diagonals
        };

        for (int[] line : winningLines) {
            String p1 = board[line[0]];
            String p2 = board[line[1]];
            String p3 = board[line[2]];

            if (!p1.isEmpty() && p1.equals(p2) && p2.equals(p3)) {
                return p1; // "X" or "O"
            }
        }

        // Check for a draw (board is full)
        boolean isDraw = true;
        for (String s : board) {
            if (s.isEmpty()) {
                isDraw = false;
                break;
            }
        }
        if (isDraw) {
            return "draw";
        }

        return null; // Game is not over yet
    }
}