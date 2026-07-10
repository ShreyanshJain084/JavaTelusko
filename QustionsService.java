import java.util.Scanner;

public class QustionsService 
{
    Questions que[]=new Questions[5];
    String selections[]=new String[5];
    QustionsService()
    {
        que[0]=new Questions(1, "Hi", "A", "B", "C", "D", "D");
        que[1]=new Questions(2, "Bye", "A", "B", "C", "D", "C");
        que[2]=new Questions(3, "Good Day", "A", "B", "C", "D", "B");
        que[3]=new Questions(4, "Good Night", "A", "B", "C", "D", "A");
        que[4]=new Questions(5, "Smart Boy", "A", "B", "C", "D", "C");
    }
    public void PlayQuiz()
    {
        for(int i=0; i<5; i++)
        {
            Questions q=que[i];
            System.out.println("Question id is: "+q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc=new Scanner(System.in);
            String opted=sc.nextLine();
            selections[i]=opted;
        }
    }
    public void displayScore()
    {
        int score=0;
        for(int i=0; i<5; i++)
        {
            if(que[i].getAnswer().equals(selections[i]))
            {
                score++;
            }
        }
        System.out.println("Your Score is: "+score);
    }
}
