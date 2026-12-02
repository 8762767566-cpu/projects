import java.util.*;
class exception1
{
    public static void checkage(int age) throws Exception
    {
        if(age < 18)
        {
            System.out.println("You are not eligible for voting ");

        }
        System.out.println("You  are eligible");

    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        try
        {
            checkage(age);
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.getMessage());
        }
    }
}