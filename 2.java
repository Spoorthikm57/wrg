import java.util.Scanner;
class Staff {
    int staffId;
    String name;
    String phoneNumber;
    double salary;

    Staff(int staffId, String name, String phoneNumber, double salary) {
        this.staffId = staffId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.salary = salary;
    }

    void display() {
        System.out.println("Staff ID: " + staffId);
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Salary: " + salary);
    }
}

class Teaching extends Staff {
    String domain;
    String publication;

    Teaching(int staffId, String name, String phoneNumber, double salary, String domain, String publication) {
        super(staffId, name, phoneNumber, salary);
        this.domain = domain;
        this.publication = publication;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Domain: " + domain);
        System.out.println("Publication: " + publication);
    }
}

class Technical extends Staff {
    String skills;

    Technical(int staffId, String name, String phoneNumber, double salary, String skills) {
        super(staffId, name, phoneNumber, salary);
        this.skills = skills;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Skills: " + skills);
    }
}

class Contract extends Staff {
    int contractPeriod;

    Contract(int staffId, String name, String phoneNumber, double salary, int contractPeriod) {
        super(staffId, name, phoneNumber, salary);
        this.contractPeriod = contractPeriod;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Contract Period (months): " + contractPeriod);
    }
}

class staffDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Teaching Staff details:");
        System.out.print("Staff ID: ");
        int tId = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Name: ");
        String tName = sc.nextLine();
        System.out.print("Phone Number: ");
        String tPhone = sc.nextLine();
        System.out.print("Salary: ");
        double tSalary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Domain: ");
        String domain = sc.nextLine();
        System.out.print("Publication: ");
        String publication = sc.nextLine();
        Teaching teachingStaff = new Teaching(tId, tName, tPhone, tSalary, domain, publication);

       
        System.out.println("\nEnter Technical Staff details:");
        System.out.print("Staff ID: ");
        int techId = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String techName = sc.nextLine();
        System.out.print("Phone Number: ");
        String techPhone = sc.nextLine();
        System.out.print("Salary: ");
        double techSalary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Skills: ");
        String skills = sc.nextLine();
        Technical technicalStaff = new Technical(techId, techName, techPhone, techSalary, skills);

        
        System.out.println("\nEnter Contract Staff details:");
        System.out.print("Staff ID: ");
        int cId = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String cName = sc.nextLine();
        System.out.print("Phone Number: ");
        String cPhone = sc.nextLine();
        System.out.print("Salary: ");
        double cSalary = sc.nextDouble();
        System.out.print("Contract Period (months): ");
        int contractPeriod = sc.nextInt();
        Contract contractStaff = new Contract(cId, cName, cPhone, cSalary, contractPeriod);

        
        System.out.println("\n--- Teaching Staff Details ---");
        teachingStaff.display();

        System.out.println("\n--- Technical Staff Details ---");
        technicalStaff.display();

        System.out.println("\n--- Contract Staff Details ---");
        contractStaff.display();

        sc.close();
    }
}
