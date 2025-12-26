import java.util.*;

public class AptitudeChatbot {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {

        System.out.println("🤖 Hi! I'm APTI-BOT");
        Thread.sleep(700);
        System.out.print("🤖 What's your name? 👉 ");
        String name = sc.nextLine();

        System.out.println("🤖 Nice to meet you, " + name + " 😊");
        Thread.sleep(700);
        System.out.println("🤖 I'm here to train your aptitude skills!");

        while (true) {
            System.out.println("\n🤖 What do you want to practice?");
            System.out.println("1️⃣ Quantitative");
            System.out.println("2️⃣ Logical Reasoning");
            System.out.println("3️⃣ Verbal Ability");
            System.out.println("4️⃣ Exit");

            System.out.print("👉 Your choice: ");
            int ch = sc.nextInt();

            if (ch == 4) {
                System.out.println("🤖 Bye " + name + "! Keep practicing 💪");
                break;
            }

            List<Question> questions = switch (ch) {
                case 1 -> QuestionBank.quant();
                case 2 -> QuestionBank.logical();
                case 3 -> QuestionBank.verbal();
                default -> null;
            };

            if (questions == null) {
                System.out.println("🤖 Oops! I didn't understand 😅");
                continue;
            }

            chatQuiz(questions);
        }
    }

    static void chatQuiz(List<Question> qs) throws InterruptedException {
        Collections.shuffle(qs);
        int score = 0;

        System.out.println("\n🤖 Let's start! Answer carefully 😄\n");

        for (Question q : qs) {
            System.out.println("🤖 " + q.q);
            for (String o : q.options) System.out.println(o);

            System.out.print("👉 Your answer: ");
            char a = sc.next().toUpperCase().charAt(0);

            if (a == q.ans) {
                System.out.println("🤖 🎉 Correct! Well done!");
                score++;
            } else {
                System.out.println("🤖 ❌ Oops! Correct answer is " + q.ans);
            }
            Thread.sleep(500);
            System.out.println("--------------------------------");
        }

        System.out.println("🤖 Quiz finished!");
        System.out.println("🤖 Your score: " + score + "/" + qs.size());

        if (score >= 8)
            System.out.println("🤖 🔥 Excellent performance!");
        else if (score >= 5)
            System.out.println("🤖 👍 Good job, keep improving!");
        else
            System.out.println("🤖 💡 Practice more, you'll get better!");
    }
}
