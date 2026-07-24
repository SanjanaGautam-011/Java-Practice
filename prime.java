void main(String [] x)
{
	/*int num = Integer.parseInt(x[0]);
	int count = 0;
	
	for(int i = 1;i<=num;i++)
	{
		if(num % i == 0)
		{
			count++;
		}
	}
		if(count == 2)
		{
			IO.println(num+ " is a prime number");
		}
		else
		{
			IO.println(num+ " is not prime number");
		}
	
}*/

int num = Integer.parseInt(x[0]);
int count = 0;
for(int i = 1;i<=num;i++)
	{
	if(num%i==0)
		{
		count++
		}
	}
	if(count == 2)
	{
		IO.println("prime number");
	}
	else
	{
		IO.println("not a prime number");
	}
}
			