


public class Main
{
    public static void main(String args[])
    {
        int summe = 0;
        for (int i = 0; i < 15; ++i)
        {
            summe += i;
        }
        System.out.println("Die Summe ist " + summe);
        
        int mult = 1;
        for (int i = 1; i < 15 ; ++i)
        {
            mult *= i;
        }
        System.out.println("Die Multiplikation ist " + mult);
    }
}
