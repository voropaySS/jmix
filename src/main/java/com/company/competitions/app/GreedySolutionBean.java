package com.company.competitions.app;

import com.company.competitions.entity.Employee;
import io.jmix.core.ReferenceToEntitySupport;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component("comp_GreedySolutionBean")
public class GreedySolutionBean {

//    private final ReferenceToEntitySupport referenceToEntitySupport;
//
//    public GreedySolutionBean(@Qualifier("core_ReferenceToEntitySupport") ReferenceToEntitySupport referenceToEntitySupport) {
//        this.referenceToEntitySupport = referenceToEntitySupport;
//    }
//
//    //жадный алгоритм
//    //на входе есть сотрудник, мы делим его эффективность на зп и сортируем по этому показателю, в зависимости
//    //от максимального бюджета наполняем команду сотрудниками пока сумма их зп меньше либо равна бюджету
//   public static class Solution {
//
//        List<Employee> team;
//        int totalCost;
//        int totalEffectiveness;
//
//        Solution() {
//            this.team = new ArrayList<>();
//            this.totalCost = 0;
//            this.totalEffectiveness = 0;
//        }
//
//        public  List<Employee> getTeam() {
//            return team;
//        }
//
//        public  int getTotalEffectiveness() {
//            return totalEffectiveness;
//        }
//
//        Solution(List<Employee> team, int totalCost, int totalEffectiveness) {
//            this.team = new ArrayList<>(team);
//            this.totalCost = totalCost;
//            this.totalEffectiveness = totalEffectiveness;
//        }
//    }
//
//
//    public Solution getResult(List<Employee> employeeList, double maxBudget) {
//
//        employeeList.sort((e1, e2) -> Double.compare(
//                (double) e2.getEffectivity()/e2.getSalary(),
//                (double) e1.getEffectivity()/e1.getSalary()
//        ));
//        Solution solution = new Solution();
//
//        for (Employee e : employeeList) {
//            if ((e.getSalary() + solution.totalCost) < maxBudget) {
//                solution.team.add(e);
//                solution.totalCost += e.getSalary();
//                solution.totalEffectiveness += e.getEffectivity();
//            }
//        }
//        System.out.println(solution.totalCost + " totalCost solution");
//        System.out.println(solution.team+ " employees");
//        return solution;
//    }
//
//    // Генерация соседнего решения для отжига
//    public Solution generateNeighbor(Solution current, List<Employee> employees, double maxBudget, Random rand) {
//        Solution neighbor = new Solution(current.team, current.totalCost, current.totalEffectiveness);
//
//        // Выбираем случайно сотрудника для добавления или удаления
//        if (rand.nextBoolean() && neighbor.team.size() > 0) {
//            // Удаляем случайного сотрудника
//            int idx = rand.nextInt(neighbor.team.size());
//            Employee e = neighbor.team.remove(idx);
//            neighbor.totalCost -= e.getSalary();
//            neighbor.totalEffectiveness -= e.getEffectivity();
//        } else {
//            // Добавляем случайного сотрудника, если он ещё не в команде и хватает бюджета
//            Employee e = employees.get(rand.nextInt(employees.size()));
//            if (!neighbor.team.contains(e) && neighbor.totalCost + e.getSalary() <= maxBudget) {
//                neighbor.team.add(e);
//                neighbor.totalCost += e.getSalary();
//                neighbor.totalEffectiveness += e.getEffectivity();
//            }
//        }
//
//        return neighbor;
//    }



}