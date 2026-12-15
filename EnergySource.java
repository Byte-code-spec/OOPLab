abstract class EnergySource{
String id, name;
double energy;
EnergySource(String id, String name, double energy){
this.id=id;
this.name=name;
this.energy=energy;
}
abstract double calc_efficiency();
void display(){
System.out.println("ID: "+id);
System.out.println("Efficiency= "+calc_efficiency()+"%");
}
}
class SolarEnergy extends EnergySource{
SolarEnergy(String id, String name, double energy){
super(id,name,energy);
}
double calc_efficiency(){
return(energy/5000)*100;
}
}
class WindEnergy extends EnergySource{
WindEnergy(String id, String name, double energy){
super(id, name, energy);
}
double calc_efficiency(){
return(energy/8000)*100;
}
}
class EnergyEfficiency{
public static void main(String[] args){
EnergySource e1;
e1= new SolarEnergy("A1","Solar",2000);
EnergySource e2;
e2= new WindEnergy("A2","Wind",3000);
e1.display();
e2.display();
}
}