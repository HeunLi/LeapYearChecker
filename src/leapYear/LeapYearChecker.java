package leapYear;

public class LeapYearChecker {
    private int year;
    private boolean yearFlag;
    
    public LeapYearChecker(int year) {
        this.year = year;
    }
    
    public boolean isLeapYear() {
        if (this.year % 4 == 0 && this.year % 100 != 0 || this.year % 400 == 0) {
            yearFlag = true;
            System.out.println(yearFlag);
            return true;
        } else {
            yearFlag = false;
            System.out.println(yearFlag);
            return false;
        }
    }
    public static void main (String[] args) {
        LeapYearChecker year1 = new LeapYearChecker(2000);
        year1.isLeapYear();
        LeapYearChecker year2 = new LeapYearChecker(1900);
        year2.isLeapYear();
        LeapYearChecker year3 = new LeapYearChecker(2016);
        year3.isLeapYear();
        LeapYearChecker year4 = new LeapYearChecker(2017);
        year4.isLeapYear();


    }
}
