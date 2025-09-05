package org.example;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Random;
import java.util.Scanner;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GameTest {

    public static final int OPTION_ROCK = 0;
    public static final int OPTION_PAPER = 1;
    public static final int OPTION_SCISSORS = 2;

    private Random random;
    private ByteArrayOutputStream out;

    @Before
    public void setup() {
        random = mock(Random.class);
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void when_writeQuit_then_exitGame() {
        Scanner scanner = new Scanner(new StringReader("Quit\n"));
        Game game = new Game(scanner, random);

        try {
            game.play();
        } catch (Exception e) {
        }

        Assert.assertTrue(out.toString().contains("Let's play Rock"));
    }

    @Test
    public void when_chooseRock_then_beatsScissors() {
        Scanner scanner = new Scanner(new StringReader("Rock\nQuit\n"));
        Game game = new Game(scanner, random);

        when(random.nextInt(3)).thenReturn(OPTION_SCISSORS);

        game.play();

        Assert.assertTrue(out.toString().contains("Computer chose scissors"));
        Assert.assertTrue(out.toString().contains("wins:1"));
    }

    @Test
    public void when_chooseScissors_then_beatsPaper() {
        Scanner scanner = new Scanner(new StringReader("Scissors\nQuit\n"));
        Game game = new Game(scanner, random);

        when(random.nextInt(3)).thenReturn(OPTION_PAPER);

        game.play();

        Assert.assertTrue(out.toString().contains("Computer chose paper"));
        Assert.assertTrue(out.toString().contains("wins:1"));
    }

    @Test
    public void when_choosePaper_then_beatsRock() {
        Scanner scanner = new Scanner(new StringReader("Paper\nQuit\n"));
        Game game = new Game(scanner, random);

        when(random.nextInt(3)).thenReturn(OPTION_ROCK);

        game.play();

        Assert.assertTrue(out.toString().contains("Computer chose rock"));
        Assert.assertTrue(out.toString().contains("wins:1"));
    }

    @Test
    public void when_bothChooseRock_then_tie() {
        Scanner scanner = new Scanner(new StringReader("Rock\nQuit\n"));
        Game game = new Game(scanner, random);

        when(random.nextInt(3)).thenReturn(OPTION_ROCK);

        game.play();

        Assert.assertTrue(out.toString().contains("Computer chose rock"));
        Assert.assertTrue(out.toString().contains("ties:1"));
    }

    @Test
    public void when_chooseRockAndComputerChoosePaper_then_loose() {
        Scanner scanner = new Scanner(new StringReader("Rock\nQuit\n"));
        Game game = new Game(scanner, random);

        when(random.nextInt(3)).thenReturn(OPTION_PAPER);

        game.play();

        Assert.assertTrue(out.toString().contains("Computer chose paper"));
        Assert.assertTrue(out.toString().contains("loses:1"));
    }
}
