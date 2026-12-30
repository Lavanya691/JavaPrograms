package Collections.Map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class Employee implements Comparable<Employee>{
	private int id;
	private String name;
	private int did;
	public Employee(int id, String name,int did) {
		this.id = id;
		this.name = name;
		this.did = did;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", did=" + did + "]";
	}
	@Override
	public int compareTo(Employee o) {
		return this.id-o.id;
	}
	
	
	
	
}

public class EmployeeTree{
	public static void main(String[] args) {
		TreeMap<Employee,Integer> tm = new TreeMap<>(new EmpNameComparator());
		HashMap<Employee,Integer> tm1 = new HashMap<>();
		//TreeMap<Integer,List<Employee>> tm1 = new TreeMap<>();
		
		tm.put(new Employee(1,"Sundhar",100), 100);
		tm.put(new Employee(5,"Pooja", 102), 102);
		tm.put(new Employee(3,"Ranjith",101), 101);
		tm.put(new Employee(8,"Laavs",103), 103);
		tm.put(new Employee(3,"Ranjith",101), 101);
		
		
		for(Map.Entry<Employee,Integer> entry:tm.entrySet()) {
			System.out.println(entry);
		}
		
		
		
		
		
		
		
		
		
	}
}