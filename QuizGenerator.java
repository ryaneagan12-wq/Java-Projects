import java.util.ArrayList;
import java.util.Scanner;
public class QuizGenerator
{
    ArrayList<Question>quiz = new ArrayList<Question>();

    public static void main(String[] args)
    {
        QuizGenerator quiz = new QuizGenerator();
        quiz.QuizGeneration();
        System.out.println("---Questions---");
        for(int i = 0; i < quiz.quiz.size(); i++)
        {
            System.out.println((i + 1) + "." + quiz.quiz.get(i));
            for(int  j = 0; j < quiz.quiz.get(i).Answer.size(); j++)
            {
                System.out.println(quiz.quiz.get(i).Answer.get(j));
            }
        }
    }
    public void Answers(Question card)
    {
        try
        {
            Scanner input = new Scanner(System.in);
            ArrayList<String> answers = new ArrayList<String>();
            System.out.println("How Many Answers Do you wanna Generate for this Quiz?");
            int Size = input.nextInt();
            input.nextLine();
            for(int i = 0; i < Size; i++)
            {
                System.out.println("Input Answer " + (i+1) + ":");
                String Answer = input.nextLine();
                card.Answer = answers;
                answers.add(Answer);
            }
        }
        catch(Exception e)
        {
            System.out.println("Try again");
            Answers(card);
        }
    }
    public void QuizGeneration()
    {
        try
        {
            Scanner input = new Scanner(System.in);
            System.out.println("How Many Questions Do you wanna Generate for this Quiz?");
            int Amount =  input.nextInt();
            input.nextLine();
            for(int i = 0; i < Amount; i++)
            {
                System.out.println("Input Question" + (i+1) + ":");
                String text = input.nextLine();
                Question card = new Question();
                card.text = text;
                Answers(card);
                Correct(card);
                quiz.add(card);
            }


        }
        catch(Exception e)
        {
            System.out.println("Try again");
            QuizGeneration();
        }
    }
    public void Correct(Question card)
    {
        try
        {
            Scanner input = new Scanner(System.in);
            System.out.println("Input Correct Answer for this Quiz?");
            String correct = input.nextLine();
            card.Correct = correct;
        }
        catch(Exception e)
        {
            System.out.println("Correct answer must exist in this quiz / try again");
            Correct(card);
        }
    }
}
class Question
{
    String text;
    String Correct;
    ArrayList<String> Answer;

    @Override
    public String toString()
    {
        return text;
    }
}
