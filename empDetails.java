package Employee;

import java.util.*;

public class empDetails {
//	private int empId;
//	private String empName;
//	private double monthlySalary;
//	
//	public empDetails(int empId, String empName, double monthlySalary) {
//		this.empId = empId;
//		this.empName = empName;
//		this.monthlySalary = monthlySalary;
//	}
//	
//	
//	public double calculateAnnualSalary() {
//		return monthlySalary * 12;
//	}
//	
//	
//	public void displayEmployeeInfo() {
//		System.out.println("Employee Id: "+ empId);
//		System.out.println("Employee Name: "+ empName);
//		System.out.println("Monthly");
//	}
//	

	public static void main(String[] args) {
		List<String> arr = Arrays.asList("Richa", "Manan", "Shoaib", "Manan", "Harshit", "Richa","SHOaib", "saif");
		
		HashMap<String, Integer> mpp = new LinkedHashMap<String, Integer>();
		List<String> res = new ArrayList<>();
		
		for(String item: arr) {
//			String mapValue = mpp.keySet()
//			String value = 
			mpp.put(item, mpp.getOrDefault(item, 0)+1);
		}
		
//		for(String item: arr) {
//			res.add(item + mpp.get(item));
//
//			mpp.put(item, mpp.get(item)-1);
//		}
		
		
		
		
		for(String str : mpp.keySet()) {
		
			int count = mpp.get(str);
			
			if(count==1) {
				res.add(str);
				continue;
			}
			int i=1;
			while(i <= count) {
				res.add(str + i++);					
				
			}
		}
		
		System.out.println(res);

	}
}
