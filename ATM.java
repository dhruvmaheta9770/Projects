class User
{
    public void UserDetail()
    {
        String username = "dhruv";
        String password = "dhruv123";
        int Pin = 12345;

        System.out.println(username);
        System.out.println(password);
        System.out.println(Pin);
    }
}
class BankBallance
{
	int BBallance=90000;
	public void Ballance()
	{
		System.out.println(BBallance);
	}
	public void show()
	{
		System.out.println(BBallance);
	}
}
class ATM
{
	public static void main(String args[])
	{
        User obj=new User();
		obj.UserDetail();
		BankBallance bal=new BankBallance();
		bal.Ballance();
		bal.show();
	}
}
