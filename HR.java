interface HR {
   public int computeOT(int hours);
   public double increaseSalary(int fstHrs, int scdHrs);
}
class Lecturer implements HR {
    private int salary = 30000;
    private String name;
    private String id ;
    public int computeOT(int hours) {
        int totalSalary = (salary / (30*8)) * hours;
        System.out.println("Total Salary with OT: " + totalSalary);
        return totalSalary;
    };

    @Override
    public double increaseSalary(int fstHrs, int scdHrs){
        double workloadPerWeek = fstHrs + (scdHrs * 0.5);
        double workloadPerYear = workloadPerWeek * 52;
        if (workloadPerWeek > 10 && workloadPerYear > 50) {
            salary += salary * 0.04;
            System.out.println("New Salary: " + salary);
            return salary;
        } else if (workloadPerWeek > 10 && workloadPerYear < 50) {
            salary += salary * 0.03;
            System.out.println("New Salary: " + salary);
            return salary;
        }else  {
            salary += salary * 0.01;
            System.out.println("New Salary: " + salary);
        }
        return salary;
    }
}

class Staff implements HR {
    private int salary = 20000;
    private String name;
    private String id ;
    public int computeOT(int hours) {
        int totalSalary = (salary / (30*8)) * hours;
        System.out.println("Total Salary with OT: " + totalSalary);
        return totalSalary;
    }
    @Override
    public double increaseSalary(int fstHrs, int scdHrs){
        double workloadPerWeek = fstHrs + (scdHrs * 0.5);
        double workloadPerYear = workloadPerWeek * 52;
        if (workloadPerWeek > 10 && workloadPerYear > 50) {
            salary += salary * 0.04;
            System.out.println("New Salary: " + salary);
            return salary;
        } else if (workloadPerWeek > 10 && workloadPerYear < 50) {
            salary += salary * 0.03;
            return salary;
        }else  {
            salary += salary * 0.01;
            System.out.println("New Salary: " + salary);
        }
        return salary;
    }

    public int evaluate(int scholar){
        int value = 0;
        if (scholar <= 100000) {
            value = 1000;
        } else if (scholar <= 500000) {
            value = 2000;
        } else {
            value = 3000;
        }
        System.out.println(value);
        return value;
    }


}

