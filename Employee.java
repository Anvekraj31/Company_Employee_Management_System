import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Employee {
    private String id;
    private String name;
    private String email;
    private String contactNumber;
    private String currentProject;
    private String assignedTeamLeader;

    public Employee(String id, String name, String email, String contactNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getCurrentProject() {
        return currentProject;
    }

    public void setCurrentProject(String currentProject) {
        this.currentProject = currentProject;
    }

    public String getAssignedTeamLeader() {
        return assignedTeamLeader;
    }

    public void setAssignedTeamLeader(String assignedTeamLeader) {
        this.assignedTeamLeader = assignedTeamLeader;
    }

    public void displayDetails() {
        System.out.println("----------------------------------");
        System.out.println("Role: Employee");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Current Project: " + (currentProject != null ? currentProject : "N/A"));
        System.out.println("Assigned Team Leader: " + (assignedTeamLeader != null ? assignedTeamLeader : "N/A"));
        System.out.println("----------------------------------");
    }

    
    public static void main(String[] args) {
        System.out.println("Welcome to Virtusa Employee Management System");

        Scanner scanner = new Scanner(System.in);

    
        ArrayList<Employee> employeeList = new ArrayList<>();
        ArrayList<String> progressList = new ArrayList<>();

        Employee emp1 = new Employee("VE101", "Anvek", "anvek.g@virtusa.com", "9876543210");
        emp1.setCurrentProject("Virtusa Cloud Migration");
        emp1.setAssignedTeamLeader("VT401");
        employeeList.add(emp1);
        progressList.add("Anvek - 60% Complete");

        Employee emp2 = new Employee("VE102", "chaman", "chaman.v@virtusa.com", "9123456780");
        emp2.setCurrentProject("AI Chatbot Development");
        emp2.setAssignedTeamLeader("VT401");
        employeeList.add(emp2);
        progressList.add("chaman - 45% Complete");

        Manager manager = new Manager("VM201", "venkatesh", "venky.b@virtusa.com", "9988776655", "Bangalore");

        HR hr = new HR("VH301", "Deekshith", "deekshtih.p@virtusa.com", "9865321478", "Technology Sector");

        TeamLeader teamLeader = new TeamLeader("VT401", "Rahul ", "rahul.m@virtusa.com", "9911223344", "API Gateway Integration", "Microservices Upgrades");
        teamLeader.addTeamMember(emp1);
        teamLeader.addTeamMember(emp2);

        boolean applicationRunning = true;

        while (applicationRunning) {
            System.out.println("\nEnter your ID (or type EXIT to close):");
            String inputId = scanner.nextLine().trim().toUpperCase();

            if (inputId.equals("EXIT")) {
                System.out.println("Thank you for using Virtusa Employee Management System. Goodbye!");
                break;
            }

            if (inputId.length() < 2) {
                System.out.println("Invalid ID format. Please try again.");
                continue;
            }

            String prefix = inputId.substring(0, 2);

            switch (prefix) {
                case "VE" -> handleEmployeeRole(inputId, employeeList, scanner);
                case "VM" -> handleManagerRole(inputId, manager, employeeList, progressList, scanner);
                case "VH" -> handleHRRole(inputId, hr, scanner);
                case "VT" -> handleTeamLeaderRole(inputId, teamLeader, scanner);
                default -> System.out.println("Invalid ID prefix. Please enter a valid role ID (VE, VM, VH, VT).");
            }
        }
        scanner.close();
    }

    private static void handleEmployeeRole(String id, ArrayList<Employee> employeeList, Scanner scanner) {
        Employee loggedEmployee = findEmployeeById(id, employeeList);
        if (loggedEmployee == null) {
            System.out.println("Employee not found, please check the ID.");
            return;
        }

        boolean isActive = true;

        while (isActive) {
            System.out.println("\n-- Employee Menu --");
            System.out.println("1. View Profile");
            System.out.println("2. Logout");
            System.out.println("Choose an option:");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> loggedEmployee.displayDetails();
                case "2" -> {
                    System.out.println("Logging out from employee...");
                    isActive = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleManagerRole(String id, Manager manager, ArrayList<Employee> employeeList, ArrayList<String> progressList, Scanner scanner) {
        if (!manager.getId().equalsIgnoreCase(id)) {
            System.out.println("Manager not found, please check the ID.");
            return;
        }

        boolean isActive = true;

        while (isActive) {
            System.out.println("\n-- Manager Menu --");
            System.out.println("1. View Profile");
            System.out.println("2. Add Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Give Hike to Employee");
            System.out.println("5. View next employee eligible for hike");
            System.out.println("6. View employee work progress");
            System.out.println("7. View number of projects completed in branch");
            System.out.println("8. Logout");
            System.out.println("Choose an option:");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> manager.displayDetails();
                case "2" -> manager.addEmployee(employeeList, scanner);
                case "3" -> manager.removeEmployee(employeeList, scanner);
                case "4" -> manager.giveHike(employeeList, scanner);
                case "5" -> manager.viewNextHikeEligible(employeeList);
                case "6" -> manager.viewWorkProgress(progressList);
                case "7" -> manager.viewProjectsCompleted(scanner);
                case "8" -> {
                    System.out.println("Logging out from manager...");
                    isActive = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleHRRole(String id, HR hr, Scanner scanner) {
        if (!hr.getId().equalsIgnoreCase(id)) {
            System.out.println("HR not found, please check the ID.");
            return;
        }

        boolean isActive = true;
        while (isActive) {
            System.out.println("\n-- HR Menu --");
            System.out.println("1. View Profile");
            System.out.println("2. View next client meeting date");
            System.out.println("3. View number of scheduled meetings");
            System.out.println("4. Logout");
            System.out.println("Choose an option:");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> hr.displayDetails();
                case "2" -> hr.viewNextClientMeeting();
                case "3" -> hr.viewScheduledMeetings();
                case "4" -> {
                    System.out.println("Logging out from HR...");
                    isActive = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleTeamLeaderRole(String id, TeamLeader teamLeader, Scanner scanner) {
        if (!teamLeader.getId().equalsIgnoreCase(id)) {
            System.out.println("Team Leader not found, please check the ID.");
            return;
        }

        boolean isActive = true;
        while (isActive) {
            System.out.println("\n-- Team Leader Menu --");
            System.out.println("1. View Profile");
            System.out.println("2. View next project to be assigned");
            System.out.println("3. Logout");
            System.out.println("Choose an option:");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> teamLeader.displayDetails();
                case "2" -> teamLeader.viewNextProject();
                case "3" -> {
                    System.out.println("Logging out from Team Leader...");
                    isActive = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static Employee findEmployeeById(String id, List<Employee> employeeList) {
        for (Employee employee : employeeList) {
            if (employee.getId().equalsIgnoreCase(id)) {
                return employee;
            }
        }
        return null;
    }
}

class Manager extends Employee {
    private String branchLocation;

    public Manager(String id, String name, String email, String contactNumber, String branchLocation) {
        super(id, name, email, contactNumber);
        this.branchLocation = branchLocation;
    }

    public String getBranchLocation() {
        return branchLocation;
    }

    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------");
        System.out.println("Role: Manager");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Contact Number: " + getContactNumber());
        System.out.println("Branch Location: " + branchLocation);
        System.out.println("----------------------------------");
    }

    public void addEmployee(ArrayList<Employee> employeeList, Scanner scanner) {
        System.out.println("Enter new employee ID (format VE***):");
        String id = scanner.nextLine().trim().toUpperCase();
        if (!id.startsWith("VE") || id.length() < 3) {
            System.out.println("Invalid Employee ID format.");
            return;
        }

        if (employeeList.stream().anyMatch(e -> e.getId().equalsIgnoreCase(id))) {
            System.out.println("Employee ID already exists.");
            return;
        }

        System.out.println("Enter employee name:");
        String name = scanner.nextLine().trim();
        System.out.println("Enter employee email:");
        String email = scanner.nextLine().trim();
        System.out.println("Enter contact number:");
        String contact = scanner.nextLine().trim();
        System.out.println("Enter current project:");
        String project = scanner.nextLine().trim();
        System.out.println("Assign team leader ID (VT***):");
        String teamLeader = scanner.nextLine().trim().toUpperCase();

        Employee newEmployee = new Employee(id, name, email, contact);
        newEmployee.setCurrentProject(project);
        newEmployee.setAssignedTeamLeader(teamLeader);
        employeeList.add(newEmployee);

        System.out.println("Employee " + name + " added successfully.");
    }

    public void removeEmployee(ArrayList<Employee> employeeList, Scanner scanner) {
        System.out.println("Enter employee ID to remove:");
        String id = scanner.nextLine().trim().toUpperCase();

        Employee emp = employeeList.stream().filter(e -> e.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        employeeList.remove(emp);
        System.out.println("Employee " + id + " removed successfully.");
    }

    public void giveHike(ArrayList<Employee> employeeList, Scanner scanner) {
        System.out.println("Enter employee ID to give hike:");
        String id = scanner.nextLine().trim().toUpperCase();

        Employee emp = employeeList.stream().filter(e -> e.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("Enter hike percentage (e.g., 10 for 10%):");
        String hikeStr = scanner.nextLine().trim();
        try {
            double hike = Double.parseDouble(hikeStr);
            System.out.println("Hike of " + hike + "% applied to " + emp.getName() + " successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid hike amount.");
        }
    }

    public void viewNextHikeEligible(ArrayList<Employee> employeeList) {
        if (employeeList.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        Employee eligible = employeeList.get(0);
        System.out.println("Next employee eligible for hike: " + eligible.getName() + " (" + eligible.getId() + ")");
    }

    public void viewWorkProgress(ArrayList<String> progressList) {
        System.out.println("Work progress status for employees:");
        if (progressList.isEmpty()) {
            System.out.println("No progress data available.");
            return;
        }
        for (String progress : progressList) {
            System.out.println("- " + progress);
        }
    }

    public void viewProjectsCompleted(Scanner scanner) {
        System.out.println("Enter number of completed projects to display:");
        String countStr = scanner.nextLine().trim();
        try {
            int count = Integer.parseInt(countStr);
            System.out.println("Branch " + branchLocation + " has " + count + " completed projects.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }
}

class HR extends Employee {
    private String workingSector;

    public HR(String id, String name, String email, String contactNumber, String workingSector) {
        super(id, name, email, contactNumber);
        this.workingSector = workingSector;
    }

    public String getWorkingSector() {
        return workingSector;
    }

    public void setWorkingSector(String workingSector) {
        this.workingSector = workingSector;
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------");
        System.out.println("Role: HR");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Contact Number: " + getContactNumber());
        System.out.println("Working Sector: " + workingSector);
        System.out.println("----------------------------------");
    }

    public void viewNextClientMeeting() {
        System.out.println("Next client meeting date: 2026-04-10");
    }

    public void viewScheduledMeetings() {
        System.out.println("Number of scheduled meetings: 5");
    }
}

class TeamLeader extends Employee {
    private String currentProject;
    private String previousProjects;
    private ArrayList<Employee> teamMembers = new ArrayList<>();

    public TeamLeader(String id, String name, String email, String contactNumber, String currentProject, String previousProjects) {
        super(id, name, email, contactNumber);
        this.currentProject = currentProject;
        this.previousProjects = previousProjects;
    }

    public String getCurrentProjectTL() {
        return currentProject;
    }

    public void setCurrentProjectTL(String currentProject) {
        this.currentProject = currentProject;
    }

    public String getPreviousProjects() {
        return previousProjects;
    }

    public void setPreviousProjects(String previousProjects) {
        this.previousProjects = previousProjects;
    }

    public void addTeamMember(Employee employee) {
        if (!teamMembers.contains(employee)) {
            teamMembers.add(employee);
        }
    }

    public int getTeamMemberCount() {
        return teamMembers.size();
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------");
        System.out.println("Role: Team Leader");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Contact Number: " + getContactNumber());
        System.out.println("Current Project: " + currentProject);
        System.out.println("Previous Projects: " + previousProjects);
        System.out.println("Number of Team Members: " + getTeamMemberCount());
        System.out.println("Team Members:");
        for (Employee member : teamMembers) {
            System.out.println("- " + member.getName() + " (" + member.getId() + ")");
        }
        System.out.println("----------------------------------");
    }

    public void viewNextProject() {
        System.out.println("Next project to be assigned: Real-time Data Analytics Platform");
    }
}
