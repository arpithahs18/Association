package com.vtech.association.aggregation.composition;

public class CompanyRunner {

	public static void main(String[] args) {
		Employee employee=new Employee("Arpitha");
		Company company=new Company("chitrayana","nagarbhavi",employee);
		company.display();
	}
}
