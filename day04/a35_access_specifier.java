package day04;

class Person {
    private String name;
    protected int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void setDefaultValue() {
        System.out.println("Default access: accessible within the same package.");
    }

    protected void protectedMessage() {
        System.out.println("Protected access: accessible in the same package or subclass.");
    }

    private void privateMessage() {
        System.out.println("Private access: accessible only inside this class.");
    }

    public void showPrivateMessage() {
        privateMessage();
    }
}

class Employee extends Person {
    public void showProtectedAccess() {
        age = 30;
        protectedMessage();
        System.out.println("Age: " + age);
    }
}

class a35 {
    public static void main(String[] args) {
        Employee employee = new Employee();

        employee.setName("Himanshu");
        System.out.println("Name: " + employee.getName());

        employee.showProtectedAccess();
        employee.setDefaultValue();
        employee.showPrivateMessage();
    }
}
