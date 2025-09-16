import java.util.Date;

public class Main{
	static void part2(){

	class Customer{
		String name, memberType;
		boolean member = false;

		// Constructor
		public Customer(String name){
			this.name = name;
		}

		public String toString(){
			String ret_str = "Name: " + name + "\nMembership: " + member;
	
			if(member){ 
				ret_str = ret_str + "\nMembership Type: " + memberType;
			}

			return ret_str;
	
		}

		public String getName(){
			return name;
		}

		public boolean isMember(){
			return member;
		}
	
		public String getMemberType(){
			if (member){
				return memberType;
			}
			return "";
		}

		public void setMember(boolean newMember){
			this.member = newMember;
		}

		public void setMemberType(String newType){
			if(member){
				this.memberType = newType;
			}
			else{
				this.setMember(true);
				this.memberType = newType;
			}
		}
	}

	class Visit{
		Customer customer;
		Date date;
		double serviceExpense, productExpense;

		public Visit(Customer customer, Date date){
			this.customer = customer;
			this.date = date;
		}

		public String getName(){
			return customer.getName();
		}

		public double getServiceExpense(){
			String membershipType = customer.getMemberType();
			double discount = DiscountRate.getServiceDiscountRate(membershipType); 
			return serviceExpense - (serviceExpense * discount);
		}

		public double getProductExpense(){
			String membershipType = customer.getMemberType();
			double discount = DiscountRate.getProductDiscountRate(membershipType);
			return productExpense - (productExpense * discount);
		}

		public double getTotalExpense(){
			return this.getServiceExpense() + this.getProductExpense();
		}

		public void setServiceExpense(double ex){
			this.serviceExpense = ex;
		}

		public void setProductExpense(double ex){
			this.productExpense = ex;
		}

		public String toString(){
			String ret_str = "Name: " + this.getName() + "\nDate: " + date + "\nService Expense: " + serviceExpense + "\nProduct Expense: " + productExpense + "\nTotal Expense: " + this.getTotalExpense(); 
			return ret_str;
		}
	

		public static class DiscountRate {
			static double serviceDiscountPremium = 0.2;
			static double serviceDiscountGold = 0.15;
			static double serviceDiscountSilver = 0.1;
			static double productDiscountPremium  = 0.1;
			static double productDiscountGold  = 0.1;
			static double productDiscountSilver  = 0.1;

			public static double getServiceDiscountRate(String type){
	
				double discount = 0;

				if(type.equals("Premium")){
					discount = serviceDiscountPremium;
				}
				else if(type.equals("Gold")){
					discount = serviceDiscountGold;
				}
				else if(type.equals("Silver")){
					discount = serviceDiscountSilver;
				}

				return discount;
			}

			public static double getProductDiscountRate(String type){

				double discount = 0;

				if(type.equals("Premium")){
					discount = productDiscountPremium;
				}
				else if(type.equals("Gold")){
					discount = productDiscountGold;
				}
				else if(type.equals("Silver")){
					discount = productDiscountSilver;
				}
				
				return discount;
			}
		}	
	}

	Customer Dave = new Customer("Dave");	
	System.out.println(Dave);
	System.out.println(Dave.isMember());	

	System.out.println("\nDave is visiting the salon:\n");
	Visit visit1 = new Visit(Dave, new Date());
	visit1.setServiceExpense(25.0);
	visit1.setProductExpense(10.0);
	System.out.println(visit1);

	System.out.println("\nUpdating membership\n");
	Dave.setMember(true);
	Dave.setMemberType("Gold");
	System.out.println(Dave);
	System.out.println(Dave.isMember() + " " + Dave.getMemberType());

	System.out.println("\nDave is visiting the salon with his new membership, he's getting the same thing:\n");
	Visit visit2 = new Visit(Dave, new Date());
	visit1.setServiceExpense(25.0);
	visit1.setProductExpense(10.0);
	System.out.println(visit1);
}

	public static void main(String[] args){
		part2();	
	}
}
