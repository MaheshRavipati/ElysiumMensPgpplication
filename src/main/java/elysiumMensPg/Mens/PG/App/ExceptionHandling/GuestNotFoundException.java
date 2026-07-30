package elysiumMensPg.Mens.PG.App.ExceptionHandling;

public class GuestNotFoundException extends RuntimeException
{

    public GuestNotFoundException(String message)
    {
        super(message);
    }
}
