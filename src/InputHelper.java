import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHelper
{
    /**
     * made with help of Claude
     * to be honest this isnt what I asked the AI to do, I dont know why it did it this way, but it works and I dont care enough to change it
     * reads a whole number from the scanner, re-prompting until the user enters one
     * also consumes the rest of the line so leftover input doesn't carry into the next read
     */
    public static int readInt(Scanner keyboard)
    {
        while (true)
        {
            try
            {
                int value = keyboard.nextInt();
                keyboard.nextLine();
                return value;
            }
            catch (InputMismatchException e)
            {
                // throw away the bad input so the scanner doesn't keep reading it
                keyboard.nextLine();
                System.out.println("Please enter an integer:");
            }
        }
    }
}
