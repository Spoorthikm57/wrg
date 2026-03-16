mport java.util.scanner;
 
this.name=name;
this.phone=phone;
this.salary=salary;
}
public void display details()
{
system.out.println("staffID:"+staffID);
system.out.println("name:"+name);
system.out.println("phone:"+phone);
system.out.println("salary:$"+salary);
}
}
class teaching extends staff
{
private string domain;
private int publication;
public teaching(int staffID,string name, string phone, double salary, string domain ,int publication)
{
super(staffID,name,phone,salary);
this.domian=domain;
this.publication=publication;
}
@override
public void display details()
{
super.display details()
system.out.println("domain:"+domain);
system.out.println(publication:"+publication);
}
}
