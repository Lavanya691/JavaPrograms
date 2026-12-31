package java8;

public class StreamEmployee {

		int empid;
		String empname;
		String location;
		int salary;
		public StreamEmployee(int empid, String empname, String location, int salary) {
			super();
			this.empid = empid;
			this.empname = empname;
			this.location = location;
			this.salary = salary;
		}
		public int getEmpid() {
			return empid;
		}
		public void setEmpid(int empid) {
			this.empid = empid;
		}
		public String getEmpname() {
			return empname;
		}
		public void setEmpname(String empname) {
			this.empname = empname;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public int getSalary() {
			return salary;
		}
		public void setSalary(int salary) {
			this.salary = salary;
		}
		@Override
		public String toString() {
			return "StreamEmployee [empid=" + empid + ", empname=" + empname + ", location=" + location + ", salary="
					+ salary + "]";
		}
		
		
		
		
	
	
}
