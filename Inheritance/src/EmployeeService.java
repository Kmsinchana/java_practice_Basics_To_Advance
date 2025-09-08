
public class EmployeeService {
	public static void callSalary(Employee e) {
		if(e instanceof PermanentEmployee) {
			System.out.println("now printing salary details of permanent employee");
		}else if(e instanceof ContractEmployee) {
			System.out.println("now printing salary details of contact employee");
		}
		e.CalculateNetSalary();
	}
}
