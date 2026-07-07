class Quaterlyexam
{
	void card()
	{
	System.out.println("just pass");
	}
}

class Halfyearlyexam extends Quaterlyexam
{
	void card()
	{
	System.out.println("passed with 60%");
	}
}

class Annualexam 
{
	public static void main(String[] args) 
	{
		Halfyearlyexam m1=new Halfyearlyexam();
		m1.card();
	}
}
