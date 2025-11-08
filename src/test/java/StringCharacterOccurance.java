import java.util.HashMap;
import java.util.Map;

public class StringCharacterOccurance {

	public static void main(String[] args) {

		String s = "vinothvinothvinu";
	
	char ss[] = s.toCharArray();
	
	Map<Character, Integer> mp = new HashMap<Character, Integer>();

	for (char c : ss) {
		
		if (mp.containsKey(c)) {

				mp.put(c, mp.get(c) + 1);

			} else {

				mp.put(c, 1);

			}

		}

		System.out.println(mp);

	}

}


//public class AccountOpportunitySearch {
//    
//    public static List<List<SObject>> searchAccountsAndOpportunities(String searchString) {
//        
//        if (String.isBlank(searchString)) {
//            System.debug('Search string cannot be null or empty.');
//            return new List<List<SObject>>();
//        }
//
//        List<List<SObject>> results = [FIND :searchString IN NAME FIELDS 
//            RETURNING Account(Id, Name, Rating WHERE Rating = 'Hot'),
//                      Opportunity(Id, Name WHERE Name LIKE :('%' + searchString + '%'))];
//
//        System.debug('Accounts and Opportunities Found: ' + results);
//
//        return results;
//    }
//}
//
//String searchString = 'Ba';
//List<List<SObject>> results = SOSL31.searchAccountsAndOpportunities(searchString);
//Account[] ac = (Account[])results[0];
//for (Account acc:ac) {
//
//System.debug('Account Id: ' + acc.Id +  ', Rating: ' + acc.Rating);
//
//}
//
//Opportunity[] ac1 = (Opportunity[])results[1];
//for (Opportunity acc1:ac1) {
//
//System.debug('Opportunity Id: ' + acc1.Id +  ', Name: ' + acc1.Name);
//
//}
//
//
//public class Department {
//    public String DepartmentName;
//    public Integer Employees;
//    public String HeadQuarters;
//    
//    public static void insertDepartment(String deptName, Integer empCount, String hq) {
//        if([SELECT COUNT() FROM Department__c WHERE Name = :deptName] > 0) {
//            System.debug('Department with this name already exists.');
//            return;
//        }
//        
//        Department__c dept = new Department__c(Name = deptName, Employees__c = empCount, Head_Quarters__c = hq);
//        insert dept;
//        System.debug('Department inserted: ' + dept);
//    }
//    
//    public static void deleteDepartment(String deptName) {
//        List<Department__c> depts = [SELECT Id FROM Department__c WHERE Name = :deptName];
//        if(depts.isEmpty()) {
//            System.debug('No department found to delete.');
//            return;
//        }
//        delete depts;
//        System.debug(depts.size() + ' department(s) deleted.');
//    }
//}
//
//public class Employee {
//    public String EmployeeName;
//    public String Email;
//    public String Gender;
//    public String Position;
//    public Decimal Salary;
//    public String Department;
//    
//    public static void insertEmployee(String empName, String email, String gender, String position, Decimal salary, String deptName) {
//        if([SELECT COUNT() FROM Employee__c WHERE Name = :empName] > 0) {
//            System.debug('Employee with this name already exists.');
//            return;
//        }
//        
//        if (position == null || position == '') {
//            position = 'Other';
//        }
//        
//        if (position != 'Head Department' && salary > 80000) {
//            System.debug('Salary should not be greater than 80,000 for this position.');
//            return;
//        }
//        
//        Employee__c emp = new Employee__c(
//            Name = empName, 
//            Email__c = email, 
//            Gender__c = gender, 
//            Position__c = position, 
//            Salary__c = salary,
//            Department__c = [SELECT Id FROM Department__c WHERE Name = :deptName LIMIT 1].Id
//        );
//        insert emp;
//        System.debug('Employee inserted: ' + emp);
//    }
//    
//    public static void deleteEmployee(String empName) {
//        List<Employee__c> emps = [SELECT Id FROM Employee__c WHERE Name = :empName];
//        if(emps.isEmpty()) {
//            System.debug('No employee found to delete.');
//            return;
//        }
//        delete emps;
//        System.debug(emps.size() + ' employee(s) deleted.');
//    }
//}
//
//
//List<Account> accList=[Select Name from Account where Name Like 'Test%'];
//for(Account acc:accList)
//{
//acc.BillingCity-'NY';
//}
//update accList;
//
//
//List<Account> accList=[
//delete accList;
//SELECT
//Name
//FROM Account
//WHERE Name Like 'Test%'];
//
//
//    // Method to Create multiple department records using a map
//    public static String createRecord(Map<String, Department__c> departmentMap)
//    {   
//        for(String deptName : departmentMap.keySet())
//        {
//            Department__c Data = departmentMap.get(deptName);
//            List<Department__c> existingDepartments = [SELECT Name 
//                                                       FROM Department__c 
//                                                       WHERE Name = :deptName];
//            if(existingDepartments.isEmpty())
//            {
//                try
//                {
//                    Department__c deptObject = new Department__c();
//                    deptObject.Department_name__c = Data.Department_name__c;
//                    deptObject.Employee__c = Data.Employee__c;
//                    deptObject.Head_Quarters__c = Data.Head_Quarters__c;
//                    departmentsToInsert.add(deptObject);  
//                }
//                catch(Exception exc)
//                {
//                    return 'Unable to Create record for department : '+exc.getMessage();
//                }
//            }
//            else
//            {
//                return 'This Department ' + deptName + ' already exists';
//            }
//        }
//        
//        if (!departmentsToInsert.isEmpty()) 
//        {
//            try 
//            {
//                insert departmentsToInsert; // Bulk insert
//                resultMessage = 'Number of records processed: ' + departmentsToInsert.size();
//            } 
//            catch (Exception exc) 
//            { 
//                resultMessage = 'Error during insertion: ' + exc.getMessage();
//            }
//        } 
//        else 
//        {
//            resultMessage = 'No new records were inserted. All departments already exist.';
//        }
//        
//        return resultMessage; // Return the result message
//    }
//
//    // Method to display salary ranges for each position
//    public static void displaySalaryByPosition()
//    {
//        List<AggregateResult> salaryList = [SELECT Position__c, MAX(Salary__c) maxSalary, MIN(Salary__c) minSalary
//                                            FROM Employe__c
//                                            GROUP BY Position__c];
//        for(AggregateResult result :salaryList)
//        {
//            String position = (String)result.get('Position__c');
//            Decimal maxSalary = (Decimal)result.get('maxSalary');
//            Decimal minSalary = (Decimal)result.get('minSalary');
//            
//            System.debug('Position: ' + position + ', Max Salary: ' + maxSalary + ', Min Salary: ' + minSalary); 
//        }
//    }
// 
//
//
//
//// Execution
//
//String mess = DepartmentDMLDIY.createRecord('Mech', 20, 'Chennai');
//system.debug(mess);
//
////-----------------------------
//
//Map<String, Department__c> departmentDataMap = new Map<String, Department__c>();
//
//departmentDataMap.put('Marketing', new Department__c(Name = 'Marketing', Employee__c = 20, Head_Quarters__c = 'Mumbai'));
//departmentDataMap.put('HR', new Department__c(Name = 'HR', Employee__c = 15, Head_Quarters__c = 'Hyd'));
//
//String result = DepartmentDMLDIY.createRecord(departmentDataMap);
//
//System.debug(result);
//
////-----------------------------
//
//String mess = DepartmentDMLDIY.updateRecord('Mech', 20, 'Chennai', 'eee');
//system.debug(mess);
//
////-----------------------------
//
//String mess = DepartmentDMLDIY.deleteRecord('eee');
//system.debug(mess);
//
////-----------------------------
//
//DepartmentDMLDIY.searchRecord('Marketing');
//
////-----------------------------
//
//DepartmentDMLDIY.findMinimumEmployee();
//
//
//
////Execution
//
//// Insert employee records using a map
//Map<String, Employee_c> employeeMap = new Map<String, Employee_c>();
//employeeMap.put('Virat', new Employee_c(Salaryc = 75000, Position_c = 'Professor'));
//employeeMap.put('Rohit', new Employee_c(Salaryc = 90000, Position_c = 'Head of Department'));
//String insertMessage = EmployeeDMLDIY.insertEmployee(employeeMap);
//System.debug(insertMessage);
//
//// Update an employee record
//String updateMessage = EmployeeDMLDIY.updateEmployee('Virat', 80000, 'Others');
//System.debug(updateMessage);
//
//// Delete an employee record
//String deleteMessage = EmployeeDMLDIY.deleteEmployeeRecord('Veer');
//System.debug(deleteMessage);
//
//// Search an employee record
//String searchRecord = EmployeeDMLDIY.searchRecord('Virat');
//System.debug(searchRecord);
//
//// Find the employee with the maximum salary for a given position
//String findSalary = EmployeeDMLDIY.findMaximumSalaryByPosition('Professor');
//System.debug(findSalary);
//
//// Display salary ranges for each position
//EmployeeDMLDIY.displaySalaryByPosition();
//
//
//
//
//
//
//
//String c = DepartmentDYI35.createRecord('Marketing', 10, 'Trichy');
//system.debug(c);
//
//
//String u = DepartmentDYI35.updateRecord('Marketing', 20, 'Chennai', 'cse');
//system.debug(u);
//
//
//String d = DepartmentDYI35.deleteRecord('cse');
//system.debug(d);
//
//
//DepartmentDYI35.searchRecord('Finance');
//
//
//
//DepartmentDYI35.findMinimumEmployee();
//
//Map<String, Employe__c> employeeMap = new Map<String, Employe__c>();
//employeeMap.put('arun', new Employe__c(Salary__c = 75000, Position__c = 'Professor'));
//employeeMap.put('karthick', new Employe__c(Salary__c = 90000, Position__c = 'Head of Department'));
//String insertMessage = EmployeDYI35.insertEmployee(employeeMap);
//System.debug(insertMessage);
//
//String updateMessage = EmployeDYI35.updateEmployee('Virat', 80000, 'Others');
//System.debug(updateMessage);
//
//String deleteMessage = EmployeDYI35.deleteEmployeeRecord('Veer');
//System.debug(deleteMessage);
//
//String searchRecord = EmployeDYI35.searchRecord('Virat');
//System.debug(searchRecord);
//
//String findSalary = EmployeDYI35.findMaximumSalaryByPosition('Professor');
//System.debug(findSalary);
//
//
//
