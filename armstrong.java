void main(String[]x)
{
	int num = Integer.parseInt(x[0]);
	 int count = 0;
	 int result = 0;
	 int temp = num;
	 int OriginalNumber = num;
	 
	 //counting the digit
	 while(temp != 0)
	{
		 count++;
		 temp /= 10;
	}
	
	//sum the digit
	temp = num;
	while(temp != 0)
	{
		int last = temp % 10;
		result += (int)Math.pow(last,count);
		temp /= 10;
	}
	if( OriginalNumber == result)
	{
		IO.println(OriginalNumber+" is an armstrong.");
	}
	else
	{
		IO.println(OriginalNumber+" is not an armstrong");
	}
}