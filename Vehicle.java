class vehicle
{
void start()
{
System.out.println("Vehicle started");
}

void stop()
{
System.out.println("Vehicle stopped");
}
}

class car extends vehicle
{
void openTrunk()
{
System.out.println("Trunk opened");
}
}

class bike extends vehicle
{
void kickStart()
{
System.out.println("Bike kick started");
}
}

class main
{
public static void main(String args[])
{
car c=new car();
c.start();
c.openTrunk();

bike b=new bike();
b.start();
b.kickStart();
}
}