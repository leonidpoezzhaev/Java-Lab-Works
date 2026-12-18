import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

// Задача №1.4, Задача №3.1, Задача №4.2, Задача №6.1, Задача №8.3
final class Fraction extends Number {
    private final int numerator;
    private final int denominator;

    Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("denominator = 0");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public int intValue() {
        return numerator / denominator;
    }

    @Override
    public long longValue() {
        return (long) numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Fraction)) return false;
        Fraction other = (Fraction) obj;
        return numerator == other.numerator && denominator == other.denominator;
    }

    @Override
    public Fraction clone() {
        return new Fraction(numerator, denominator);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}

// Задача №1.7
final class Name {
    private final String firstName;
    private final String surname;
    private final String patronymic;

    Name(String firstName) {
        this(firstName, null, null);
    }

    Name(String firstName, String surname) {
        this(firstName, surname, null);
    }

    Name(String firstName, String surname, String patronymic) {
        if (isEmpty(firstName) && isEmpty(surname) && isEmpty(patronymic)) {
            throw new IllegalArgumentException("all name parts are empty");
        }
        this.firstName = firstName;
        this.surname = surname;
        this.patronymic = patronymic;
    }

    private static boolean isEmpty(String s) {
        return s == null || s.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!isEmpty(surname)) {
            sb.append(surname);
        }
        if (!isEmpty(firstName)) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(firstName);
        }
        if (!isEmpty(patronymic)) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(patronymic);
        }
        return sb.toString();
    }
}

// Задача №2.2
class Secret {
    private final String keeperName;
    private final String text;
    private final int order;
    private Secret previous;
    private Secret next;

    Secret(String keeperName, String text) {
        if (keeperName == null || text == null) {
            throw new IllegalArgumentException();
        }
        this.keeperName = keeperName;
        this.text = text;
        this.order = 1;
    }

    Secret(Secret source, String keeperName) {
        if (source == null || keeperName == null) {
            throw new IllegalArgumentException();
        }
        if (source.next != null) {
            throw new IllegalStateException("secret already told");
        }
        this.keeperName = keeperName;
        this.previous = source;
        source.next = this;
        this.order = source.order + 1;
        System.out.println(source.keeperName + " сказал что " + source.text);
        this.text = addRandomChars(source.text);
    }

    private static String addRandomChars(String source) {
        int x = (int) (Math.random() * (source.length() / 10 + 1));
        StringBuilder sb = new StringBuilder(source);
        for (int i = 0; i < x; i++) {
            int pos = (int) (Math.random() * (sb.length() + 1));
            char c = (char) ('a' + (int) (Math.random() * 26));
            sb.insert(pos, c);
        }
        return sb.toString();
    }

    int getOrder() {
        return order;
    }

    int getAfterCount() {
        int count = 0;
        Secret current = next;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    String getName(int n) {
        return getByOffset(n).keeperName;
    }

    int getCharDifference(int n) {
        return text.length() - getByOffset(n).text.length();
    }

    private Secret getByOffset(int n) {
        Secret current = this;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                if (current.next == null) {
                    throw new IllegalArgumentException();
                }
                current = current.next;
            }
        } else if (n < 0) {
            for (int i = 0; i < -n; i++) {
                if (current.previous == null) {
                    throw new IllegalArgumentException();
                }
                current = current.previous;
            }
        }
        return current;
    }

    @Override
    public String toString() {
        return keeperName + ": это секрет!";
    }
}

// Задача №5.1, Задача №7.2, Задача №7.3
public class Main {
    static double sum(Number... values) {
        double result = 0;
        for (Number value : values) {
            result += value.doubleValue();
        }
        return result;
    }

    static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    public static void main(String[] args) {
        Fraction f1 = new Fraction(2, -4);
        System.out.println(f1);

        try {
            new Name(null, null, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка имени: " + e.getMessage());
        }

        Name n1 = new Name("Иван");
        Name n2 = new Name(null, "Петров");
        System.out.println(n1);
        System.out.println(n2);

        Secret s1 = new Secret("Вася", "тайна");
        Secret s2 = new Secret(s1, "Петя");
        Secret s3 = new Secret(s2, "Коля");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println("Порядок: " + s1.getOrder());
        System.out.println("После: " + s1.getAfterCount());
        System.out.println("Следующий: " + s1.getName(1));
        System.out.println("Предыдущий: " + s3.getName(-1));
        System.out.println("Разница: " + s1.getCharDifference(1));
        try {
            new Secret(s1, "Другой");
        } catch (IllegalStateException e) {
            System.out.println("Повторная передача запрещена");
        }

        System.out.println(sum(2, new Fraction(3, 5), 2.3));
        System.out.println(sum(3.6, new Fraction(49, 12), 3, new Fraction(3, 2)));
        System.out.println(sum(new Fraction(1, 3), 1));

        Fraction f2 = new Fraction(1, 2);
        Fraction f3 = new Fraction(1, 2);
        System.out.println("Дроби равны: " + f2.equals(f3));

        Fraction f4 = f2.clone();
        System.out.println("Клон: " + f4);
        System.out.println("Клон равен: " + f2.equals(f4));
        System.out.println("Клон не тот же объект: " + (f2 != f4));

        if (args.length >= 2) {
            System.out.println("Степень: " + power(args[0], args[1]));
        } else {
            System.out.println("Степень: " + power("2", "3"));
        }
    }
}