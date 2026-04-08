package Lessons.Loops;

public class ForLoop3
{
    public static void main(String[]args)
    {
        int i=0;
        for ( ;i<10;i=i+1) // i=i+1 can be written as ++1 or 1++
        {
            System.out.println("testing no =" +i);
        }

        System.out.println("i= "+ i); //(if int is inside loop, int i will be discarded from memory when loop ends
    }
}
// initializer is optional
// if 1++ is not there loop will be infinite
