class Menu1
{
	void card()
	{
	System.out.println("main meals");
	}
}

class Menu2 extends Menu1
{
	void card()
	{
	System.out.println("starters along with main meals");
	}
}

class Hotel 
{
	public static void main(String[] args) 
	{
		Menu2 m1=new Menu2();
		m1.card();
	}
}
