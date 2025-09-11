package QuizApplication;

import java.util.Scanner;

public class QuestionService {
    Question[] questions=new Question[5];//storing all the values of Question class in an Array.Thats why we Created the question class with another Class
    String[] selection=new String[5];
    public QuestionService(){
        questions[0]=new Question("What is java",1,"OOPSL","Procedural","Imperative","OOPSL","None");
        questions[1]=new Question("Size of int",2,"4","2","6","4","8");
        questions[2]=new Question("Size of double",3,"8","2","6","4","8");
        questions[3]=new Question("Size of char",4,"2","4","8","2","6");
        questions[4]=new Question("Size of long",5,"8","6","8","4","2");

    }
    public void playQuiz() {
        int i=0;
        for (Question q : questions) {

            System.out.println("Question no: "+q.getId());
            System.out.println(q.getQuestion());//inorder to print the object we use To string method in Question class
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner scanner=new Scanner(System.in);
            selection[i]=scanner.nextLine();
            i++;
        }
        for(String s:selection)
        {
            System.out.println(s);

        }
    }
    public void printScore(){
        int score=0;

        for(int i=0;i<questions.length;i++){
            Question que =questions[i];
            String answer=que.getAnswer();
            String userAns=selection[i];
            if (answer.equals(userAns)){
                score++;
            }
        }
        System.out.println("Your Score is: "+score);
    }



}
