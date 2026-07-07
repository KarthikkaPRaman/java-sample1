


class Semresult
{

	private String name;
	private String branch;
	private long rollno;


public Semresult(String name,String branch,long rollno)
{
	this.name=name;
	this.branch=branch;
	this.rollno=rollno;
}

public String getname()
{
	System.out.println("Enter name");
	return name;
}
public String getbranch()
{
	System.out.println("Enter branch");
	return branch;
}
public long getrollno()
{
	System.out.println("Enter rollno");
	return rollno;
}

public void setname(String name)
{
	System.out.println("Enter name");
	this.name=name;
}
public void setbranch(String branch)
{
	System.out.println("Enter branch");
	this.branch=branch;
}
public void setrollno(long rollno)
{
	System.out.println("Enter rollno");
	this.rollno=rollno;
}
}



class Mainclass1
{
	public static void main(String[] args) 
	{
		Semresult V1=new Semresult("Karthi","ECE",543268l);
	}
}
