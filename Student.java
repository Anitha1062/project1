class Student{
private String name;
private int id;
private int age;
private double marks;
public void setName(String name){
this.name=name;
}
public void setID(int id){
this.id=id;
}
public void setAge(int age){
this.age=age;
}
public void setMarks(double marks){
if(marks>=0&&marks<=100){
this.marks=marks;
}
}
public String getName(){
return name;
}
public int getID(){
return id;
}
public int getAge(){
return age;
}
public double getMarks(){
return marks;
}
}

