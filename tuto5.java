import java.util.Scanner;

/**
 * Write a description of class tuto5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tuto5
{
    public static void main(String[] args){
        int sum=0;
        Scanner input= new Scanner(System.in);
        System.out.println("Ask for rangr:");
        int range= input.nextInt();
        
        for(int i=1; i<=10; i++){
            sum= sum+1;
        }
        System.out.println(sum);
        
    }
}