package com.workintech.developers;

public class HRManager extends Employee {

    public JuniorDeveloper[] juniorDevelopers;
    public MidDeveloper[] midDevelopers;
    public SeniorDeveloper[] seniorDevelopers;



    public HRManager(long id, String name, int salary) {
        super(id, name, salary);
        juniorDevelopers = new JuniorDeveloper[3];
        midDevelopers = new MidDeveloper[3];
        seniorDevelopers = new SeniorDeveloper[3];
    }

    @Override
    public void work(){
        System.out.println("Hr Manager starts to working");
        setSalary(getSalary() + 1000);
    }

    public void addEmployee(JuniorDeveloper juniorDeveloper, int index){

        if(index < 0 || index >= juniorDevelopers.length){
            System.out.println("Index değeri yanlış.");
            return;
        }
        if(juniorDevelopers[index] != null){
            System.out.println("Junior developer pozisyonu dolu.");
            return;
        }
        juniorDevelopers[index] = juniorDeveloper;
    }

    public void addEmployee(MidDeveloper midDeveloper, int index){

            if(index < 0 || index >= midDevelopers.length){
                System.out.println("Index değeri yanlış.");
                return;
            }
            if(midDevelopers[index] != null){
            System.out.println("Mid developer pozisyonu dolu.");
            return;
              }

            midDevelopers[index] = midDeveloper;
    }

    public void addEmployee(SeniorDeveloper seniorDeveloper, int index){

        if(index < 0 || index >= seniorDevelopers.length){
            System.out.println("Index değeri yanlış.");
            return;
        }
        if(seniorDevelopers[index] != null){
            System.out.println("Senior developer pozisyonu dolu.");
            return;
        }

        seniorDevelopers[index] = seniorDeveloper;
    }





}


