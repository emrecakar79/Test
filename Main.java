


public class Main
{
    public static void main(String args[])
    {
        int og = 50;
        int summe = 0;
        for (int i = 0; i < og; ++i)
        {
            summe += i;
        }
        System.out.println("Die Summe ist " + summe);
        
        double mult = 1;
        for (int i = 1; i < og ; ++i)
        {
            mult *= i;
        }
        System.out.println("Die Multiplikation ist " + mult);
    }
}
