package QuizAppllication;

import java.util.Scanner;

public class QuestionService {

    Questions[] question = new Questions[5];
    String[] ans = new String[question.length];

    public QuestionService() {

        question[0] = new Questions(1, "Size of Int", "2", "4", "6", "8", "4");
        question[1] = new Questions(2, "Size of Float", "2", "4", "6", "8", "8");
        question[2] = new Questions(3, "Size of Long", "2", "4", "16", "8", "16");
        question[3] = new Questions(4, "Size of Boolean", "1", "4", "6", "8", "1");
        question[4] = new Questions(5, "Size of Double", "2", "4", "6", "10", "10");

    }

    public void playQuiz() {

        Scanner s = new Scanner(System.in);

        int i = 0;
        for (Questions q : question) {
            System.out.println("Question no: " + q.getId());
            System.out.println("Question: " + q.getQuestion());
            System.out.println("Option 1: " + q.getOp1());
            System.out.println("Option 2: " + q.getOp2());
            System.out.println("Option 3: " + q.getOp3());
            System.out.println("Option 4: " + q.getOp4());
            System.out.println("Enter your Answer: ");
            ans[i] = s.nextLine();
            i++;

        }

    }

    public void getScore() {

        int score=0;

        for (int j = 0; j < ans.length; j++) {
            Questions q1= question[j];
            String actualAnswer = ans[j];
            String expectedAnswer = q1.getAnswer();

            if (actualAnswer.equals(expectedAnswer)) {
              score=score+10;
                
            }

        }

        System.out.println("OVERALL SCORE: "+score);

    }

}
