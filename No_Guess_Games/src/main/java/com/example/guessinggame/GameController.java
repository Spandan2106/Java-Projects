package com.example.guessinggame;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class GameController {

    private static final int MAX_ATTEMPTS = 5;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    @GetMapping("/")
    public String startGame(HttpSession session) {
        // Generate a new random number and reset attempts
        // ThreadLocalRandom is more efficient and preferred in modern applications.
        int number = ThreadLocalRandom.current().nextInt(MIN_NUMBER, MAX_NUMBER + 1);
        session.setAttribute("number", number);
        session.setAttribute("attempts", 0);
        String initialMessage = String.format("A number is chosen between %d and %d. You have %d attempts.", MIN_NUMBER, MAX_NUMBER, MAX_ATTEMPTS);
        session.setAttribute("message", initialMessage);
        session.setAttribute("messageType", "info"); // Add a type for the initial message
        return "redirect:/game";
    }

    @GetMapping("/game")
    public String showGamePage(HttpSession session, Model model) {
        // Add session attributes to the model to be displayed on the page
        model.addAttribute("message", session.getAttribute("message"));
        model.addAttribute("messageType", session.getAttribute("messageType"));
        model.addAttribute("attempts", session.getAttribute("attempts"));
        model.addAttribute("max_attempts", MAX_ATTEMPTS);
        return "game"; // This corresponds to game.html
    }

    @PostMapping("/guess")
    public String makeGuess(@RequestParam int guess, HttpSession session, Model model) {
        Integer number = (Integer) session.getAttribute("number");
        Integer attempts = (Integer) session.getAttribute("attempts");

        if (number == null || attempts == null) {
            return "redirect:/"; // Game not started, redirect to start
        }

        attempts++;
        session.setAttribute("attempts", attempts);
        String message;
        String messageType;

        if (guess == number) {
            message = String.format("Congratulations! You guessed the correct number in %d attempts.", attempts);
            messageType = "success";
            // Invalidate session to force a new game on next visit
            session.invalidate();
        } else if (attempts >= MAX_ATTEMPTS) {
            message = String.format("You've exhausted all attempts. The correct number was: %d", number);
            messageType = "error";
            session.invalidate();
        } else if (guess < number) {
            message = String.format("The number is greater than %d", guess);
            messageType = "hint";
        } else {
            message = String.format("The number is less than %d", guess);
            messageType = "hint";
        }

        // If the game is over, the session was invalidated. We show the final page directly.
        if (session.getAttribute("number") == null) {
            model.addAttribute("message", message);
            model.addAttribute("messageType", messageType);
            return "game";
        }
        // Otherwise, the game is ongoing. Store the message and redirect.
        session.setAttribute("message", message);
        session.setAttribute("messageType", messageType);
        return "redirect:/game";
    }
}