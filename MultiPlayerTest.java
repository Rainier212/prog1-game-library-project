

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class MultiPlayerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MultiPlayerTest
{
    /**
     * Default constructor for test class MultiPlayerTest
     */
    public MultiPlayerTest()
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
    public void multiPlayerCount()
    {
        MultiPlayer multiPla1 = new MultiPlayer("Minecraft", "All i see are cubes!!!", "December 2084", Platform.PC, Genre.HORROR, AgeRating.EVERYONE, 6);
        MultiPlayer multiPla2 = new MultiPlayer("Fortnite", "Last one standing wins...", "November 2019", Platform.PC, Genre.RPG, AgeRating.TEEN, 100);
        assertEquals(2, MultiPlayer.getCount());
    }
}
