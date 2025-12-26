import java.util.*;

public class QuestionBank {

    public static List<Question> quant() {
        List<Question> q = new ArrayList<>();

        q.add(new Question("What is 20% of 150?",
                new String[]{"A. 20", "B. 25", "C. 30", "D. 35"}, 'C'));
        q.add(new Question("Square root of 169?",
                new String[]{"A. 11", "B. 12", "C. 13", "D. 14"}, 'C'));
        q.add(new Question("5 × (6 + 4) = ?",
                new String[]{"A. 30", "B. 40", "C. 50", "D. 60"}, 'C'));
        q.add(new Question("LCM of 3 and 7?",
                new String[]{"A. 10", "B. 14", "C. 21", "D. 28"}, 'C'));
        q.add(new Question("1000 ÷ 25 = ?",
                new String[]{"A. 40", "B. 30", "C. 20", "D. 50"}, 'A'));
        q.add(new Question("Average of 10 and 20?",
                new String[]{"A. 10", "B. 15", "C. 20", "D. 25"}, 'B'));
        q.add(new Question("Perimeter of square side 4?",
                new String[]{"A. 8", "B. 12", "C. 16", "D. 20"}, 'C'));
        q.add(new Question("2³ = ?",
                new String[]{"A. 4", "B. 6", "C. 8", "D. 10"}, 'C'));
        q.add(new Question("15% of 200?",
                new String[]{"A. 20", "B. 25", "C. 30", "D. 35"}, 'C'));
        q.add(new Question("What comes next: 2,4,6,?",
                new String[]{"A. 7", "B. 8", "C. 9", "D. 10"}, 'B'));

        return q;
    }

    public static List<Question> logical() {
        List<Question> q = new ArrayList<>();

        q.add(new Question("Odd one out: Cat, Dog, Cow, Car",
                new String[]{"A. Cat", "B. Dog", "C. Cow", "D. Car"}, 'D'));
        q.add(new Question("Next: 1,4,9,16,?",
                new String[]{"A. 20", "B. 24", "C. 25", "D. 30"}, 'C'));
        q.add(new Question("All pens are books. Some books are bags. Pens are bags?",
                new String[]{"A. Yes", "B. No", "C. Maybe", "D. Can't say"}, 'D'));
        q.add(new Question("Find next: A, C, E, ?",
                new String[]{"A. F", "B. G", "C. H", "D. I"}, 'B'));
        q.add(new Question("Odd one: Apple, Mango, Banana, Potato",
                new String[]{"A. Apple", "B. Mango", "C. Banana", "D. Potato"}, 'D'));
        q.add(new Question("If today is Sunday, after 2 days?",
                new String[]{"A. Monday", "B. Tuesday", "C. Wednesday", "D. Friday"}, 'B'));
        q.add(new Question("2, 6, 12, 20, ?",
                new String[]{"A. 28", "B. 30", "C. 32", "D. 36"}, 'B'));
        q.add(new Question("All birds fly. Penguin is a bird. Penguin flies?",
                new String[]{"A. Yes", "B. No", "C. Maybe", "D. Can't say"}, 'A'));
        q.add(new Question("Find next: 5,10,20,40,?",
                new String[]{"A. 50", "B. 60", "C. 80", "D. 100"}, 'C'));
        q.add(new Question("Odd one: Red, Blue, Green, Chair",
                new String[]{"A. Red", "B. Blue", "C. Green", "D. Chair"}, 'D'));

        return q;
    }

    public static List<Question> verbal() {
        List<Question> q = new ArrayList<>();

        q.add(new Question("Synonym of Happy?",
                new String[]{"A. Sad", "B. Angry", "C. Joyful", "D. Weak"}, 'C'));
        q.add(new Question("Antonym of Strong?",
                new String[]{"A. Weak", "B. Power", "C. Solid", "D. Firm"}, 'A'));
        q.add(new Question("Correct spelling?",
                new String[]{"A. Recieve", "B. Receive", "C. Receeve", "D. Recive"}, 'B'));
        q.add(new Question("Synonym of Begin?",
                new String[]{"A. End", "B. Stop", "C. Start", "D. Finish"}, 'C'));
        q.add(new Question("Antonym of Hot?",
                new String[]{"A. Warm", "B. Cold", "C. Heat", "D. Cool"}, 'B'));
        q.add(new Question("Plural of Child?",
                new String[]{"A. Childs", "B. Childes", "C. Children", "D. Childrens"}, 'C'));
        q.add(new Question("Fill blank: She ___ singing.",
                new String[]{"A. is", "B. are", "C. am", "D. were"}, 'A'));
        q.add(new Question("Synonym of Fast?",
                new String[]{"A. Slow", "B. Quick", "C. Weak", "D. Lazy"}, 'B'));
        q.add(new Question("Antonym of Begin?",
                new String[]{"A. End", "B. Start", "C. Open", "D. Enter"}, 'A'));
        q.add(new Question("Correct word: He ___ the match.",
                new String[]{"A. win", "B. wins", "C. won", "D. winning"}, 'C'));

        return q;
    }
}
