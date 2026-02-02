package Lab2;

public class Time {
    private int hour;   
    private int minute; 
    private int second; 

    public Time(int hour, int minute, int second) {
        setTime(hour, minute, second);
    }

    public void setTime(int hour, int minute, int second) {
        if (hour < 0 || hour >= 24 || minute < 0 || minute >= 60 || second < 0 || second >= 60) {
            throw new IllegalArgumentException("Некорректные значения часа, минут или секунд");
        }
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public String toUniversal() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toStandard() {
        return String.format("%02d:%02d:%02d %s",
                ((hour == 0 || hour == 12) ? 12 : hour % 12),
                minute, second, (hour < 12 ? "AM" : "PM"));
    }

    public void add(Time other) {
        this.second += other.second;
        this.minute += this.second / 60;
        this.second %= 60;

        this.minute += other.minute;
        this.hour += this.minute / 60;
        this.minute %= 60;

        this.hour = (this.hour + other.hour) % 24;
    }

    public static void main(String[] args) {
        Time t = new Time(23, 5, 6);
        System.out.println("Universal: " + t.toUniversal()); // 23:05:06
        System.out.println("Standard: " + t.toStandard());   // 11:05:06 PM

        Time t2 = new Time(4, 24, 33);
        t.add(t2);
        
        System.out.println("After addition (Universal): " + t.toUniversal());
    }
}