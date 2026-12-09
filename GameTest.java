

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameTest.
 *
 * @author  Rainier Tabing and Mohammed Mehdi Faiq
 * @version 2026/12/09
 */
public class GameTest
{
    /**
     * Default constructor for test class GameTest
     */
    public GameTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void ratingAvg()
    {
        Game game1 = new Game("Roblox", "This game is cool", "September 2021", Platform.PC, Genre.HORROR, AgeRating.TEEN);
        game1.rateGame(4.5);
        assertEquals(4.5, game1.getRatingAverage(), 0.1);
    }


    @Test
    public void getGenre()
    {
        Game game1 = new Game("hi", "hi", "hi", Platform.PC, Genre.HORROR, AgeRating.TEEN);
        assertEquals(Genre.HORROR, game1.getGenre());
    }

    @Test
    public void getPlatform()
    {
        Game game1 = new Game("hi", "hi", "hi", Platform.PC, Genre.HORROR, AgeRating.TEEN);
        assertEquals(Platform.PC, game1.getPlatform());
    }
}




