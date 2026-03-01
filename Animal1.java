class Animal1{
int legs;
String animalTypre;
String foodType;
public Animal(int legs,String animalType,String foodType){
this.legs=legs;
this.animalType=animalType;
this.foodType=foodType;
}
}
class Dog extends Animal{
boolean tail;
public Dog(int legs,String animalType,String foodType,boolean tail){
super(legs,animalType,foodType);
this.tail=tail;
}
}
