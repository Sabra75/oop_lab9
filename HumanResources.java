package lab9;

import java.util.*;

public final class HumanResources {
    private Map<Integer, Person> personMap;
    private int nextId;

    public HumanResources() {
        personMap = new HashMap<>();
        nextId = 100;
    }

    protected static void logAction(String action) {
        System.out.println("[LOG] " + action);
    }

    public boolean addPerson(Person person) {
        if (person == null) {
            logAction("Cannot add null person.");
            return false;
        }

        int id;
        if (person instanceof Employee) {
            Employee emp = (Employee) person;
            id = emp.getEmployeeId();
        } else {
            id = nextId++;
        }

        if (personMap.containsKey(id)) {
            logAction("ID " + id + " already exists.");
            return false;
        }

        personMap.put(id, person);
        logAction("Added: " + person.getClass().getSimpleName() + 
                 " - ID: " + id + ", Name: " + person.getName());
        return true;
    }

    public boolean removePerson(int id) {
        if (personMap.containsKey(id)) {
            Person removed = personMap.remove(id);
            logAction("Removed: " + removed.getClass().getSimpleName() + 
                     " - ID: " + id + ", Name: " + removed.getName());
            return true;
        }
        logAction("ID " + id + " not found.");
        return false;
    }

    public boolean updateBonus(int employeeId, double bonus) {
        Person person = personMap.get(employeeId);
        if (person instanceof Employee && !(person instanceof Student)) {
            Employee emp = (Employee) person;
            emp.setBonus(bonus);
            logAction("Bonus updated for Employee ID: " + employeeId);
            return true;
        }
        logAction("Employee ID " + employeeId + " not found or is a Student.");
        return false;
    }

    public void displayAllPersons() {
        if (personMap.isEmpty()) {
            System.out.println("No persons to display.");
            return;
        }

        System.out.println("\n=== All Persons (" + personMap.size() + " total) ===");
        
        Map<String, Integer> roleCount = new HashMap<>();
        
        for (Person person : personMap.values()) {
            if (person instanceof Employee) {
                ((Employee) person).displayDetails();
                
                String role = ((Employee) person).getRole();
                roleCount.put(role, roleCount.getOrDefault(role, 0) + 1);
            } else {
                System.out.println(person.toString());
            }
        }
        
        System.out.println("\n--- Role Statistics ---");
        for (Map.Entry<String, Integer> entry : roleCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " person(s)");
        }
        System.out.println("======================\n");
    }

    public void displayEmployeesOnly() {
        System.out.println("\n=== Employees List ===");
        boolean found = false;
        int count = 0;
        
        for (Person person : personMap.values()) {
            if (person instanceof Employee && !(person instanceof Student)) {
                ((Employee) person).displayDetails();
                found = true;
                count++;
            }
        }
        
        if (!found) {
            System.out.println("No employees found.");
        } else {
            System.out.println("Total Employees: " + count);
        }
        System.out.println("====================\n");
    }

    public void displayStudentsOnly() {
        System.out.println("\n=== Students List ===");
        boolean found = false;
        int count = 0;
        
        for (Person person : personMap.values()) {
            if (person instanceof Student) {
                ((Student) person).displayDetails();
                found = true;
                count++;
            }
        }
        
        if (!found) {
            System.out.println("No students found.");
        } else {
            System.out.println("Total Students: " + count);
        }
        System.out.println("====================\n");
    }

    public void displayByRole(String role) {
        System.out.println("\n=== Persons with Role: " + role + " ===");
        boolean found = false;
        int count = 0;
        
        for (Person person : personMap.values()) {
            if (person instanceof Employee) {
                Employee emp = (Employee) person;
                if (emp.getRole().equalsIgnoreCase(role)) {
                    emp.displayDetails();
                    found = true;
                    count++;
                }
            }
        }
        
        if (!found) {
            System.out.println("No persons found with role: " + role);
        } else {
            System.out.println("Total with role '" + role + "': " + count);
        }
        System.out.println("==========================\n");
    }

    public int getTotalCount() {
        return personMap.size();
    }

    public boolean containsId(int id) {
        return personMap.containsKey(id);
    }
}