package InterviewQA;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeesListSort {
    public static  void main(String args[]){

        Employees emp1=new Employees(1,"Rajesh", 45446L);
        Employees emp2=new Employees(2,"Ramesh", 30006L);
        Employees emp3=new Employees(3,"Tendulkar", 56446L);
        Employees emp4=new Employees(4,"Rajani", 89446L);

        List<Employees> list = Arrays.asList(new Employees(1, "Rajesh", 45446L),
                new Employees(2, "aamesh", 30006L),
                new Employees(3, "Tendulkar", 56446L),
                new Employees(3, "zendulkar", 56446L),
                new Employees(4, "Rajani", 89446L));

        List<Employees> collect = list.stream().sorted(Comparator.comparing(Employees::getSalary)).
                collect(Collectors.toList());

        //stream -convert to stream
        //sorted()--sort elements
        //Comparator.comparing()- Based on field
        //Employee::getSalary--Method Reference
        //Collect - back to list


        System.out.println(collect);
      //  collect.forEach(System.out::println);


        List<Employees> collect1 = list.stream().sorted(Comparator.comparing(Employees::getSalary).reversed().thenComparing(Employees::getName))
                .collect(Collectors.toList());

        System.out.println(collect1);



    }
}
