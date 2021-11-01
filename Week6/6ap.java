class Client {                                  // остальные классы находится в 6bp.java and 6cp.java
	private String name;
	private String phone;
	private String ID;

	public Client(String name, String phone, String ID) {
		this.name = name;
		this.phone = phone;
		this.ID = ID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getID() {
		return ID;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

}

class Application {
	public static void main(String[] args) {
		Client client = new Client("John Doe", "+77012012020", "950303300737");
		System.out.println(client.getName());

		BankAccount bacc = new BankAccount("KZ12312321321321", "1", client);
		
		Bank bank = new Bank("AnyBank");

		for(int i = 0; i < 150; i++) {
			System.out.println(bank.createAccount(bacc));
			System.out.println(bank.createClient(client));
		}

		System.out.println(bank.makeReport());

	}
}