import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        // array of quesi
        String[] questions = {"which one is one of the main goals of IT Security ?","which cipher method is the most secure ?","in the block cipher , what is the size of the block ?","how many network layers exist in OSI model?","which Algorithem is only for exchanging the Public Key "};
        // 2D Array Options
        String [][] options  ={
                {"1.Security ","2.Integrity","3.Deginty"},
                {"1. one time Pad","2.ceaser","3.AES"},
                {"1. 16","2. 256","3. 128"},
                {"1. 5","2. 6","3. 7"},
                {"1. RSA","2. Diffie Hellmann","3. ARP"}
        };
      int [] answers= {2,1,3,3,2};
      int score=0;
      int guess ;
      Scanner scanner = new Scanner(System.in);


        //welcome message
        System.out.println("***********************************");
        System.out.println("Welcome to the Cyber Security Quiz ");
        System.out.println("***********************************");
        for (int i=0;i<questions.length;i++){
            System.out.println(questions[i]);
            for (String option: options[i]){
                System.out.println(option);}
            System.out.print("choose one Answer:");
            guess = scanner.nextInt();


            if (guess== answers[i]){
                System.out.println(" Correct Answer wuhu ");
                score ++; }
            else {
                System.out.println( "Wrong answer ");
            }




        }

            // get guess from the user
            // Check our Guess
            //Display final score
        System.out.println("Your score is : "+ score +" out of "+ questions.length);
scanner.close();
    }

}