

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
    public void gameTypeCheck()
    {
        MultiPlayer multiPla1 = new MultiPlayer("Roblox", "Wow, this gameis cool!", "September 2012", Platform.PC, Genre.HORROR, AgeRating.TEEN, 6);
        assertEquals("MultiPlayer", multiPla1.getGameType());
    }
}
