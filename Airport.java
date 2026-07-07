abstract class Fly
{
abstract void transit();
void dutyfree()
	{
	System.out.println("buy tax free items from dutyfree shops");
	}
} 

class FrequentFlyer extends Fly
{
	void transit()
{
	System.out.println("access airport lounge");
	}
}

class Airport 
{
	public static void main(String[] args) 
	{
		FrequentFlyer f1=new FrequentFlyer();
		f1.transit();
		f1.dutyfree();
	}
}
