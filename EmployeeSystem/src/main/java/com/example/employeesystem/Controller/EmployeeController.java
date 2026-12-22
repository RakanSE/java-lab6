package com.example.employeesystem.Controller;

import com.example.employeesystem.Api.ApiResponse;
import com.example.employeesystem.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEmplloyee(){
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors ){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("employee added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmplpyee(@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i = 0; i < employees.size(); i++){
            if (employees.get(i).getId().equals(id)){
                employees.set(i, employee);
                return ResponseEntity.status(200).body(new ApiResponse("employee updated successfully"));

            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("employee not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id){
        for (int i = 0; i < employees.size(); i++){
            if (employees.get(i).getId().equals(id)){
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("employee deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("employee not found"));
    }

    @GetMapping("/position/{position}")
    public ResponseEntity<?> getByPosition(@PathVariable String position) {

        if (!position.equals("supervisor") && !position.equals("coordinator")) {
            return ResponseEntity.status(400).body(new ApiResponse("position should be supervisor or coordinator"));
        }

        ArrayList<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getPosition().equals(position)) {
                result.add(employee);
            }
        }
        return ResponseEntity.status(200).body(result);

    }

    @GetMapping("/age/{minAge}/{maxAge}")
    public ResponseEntity<?> getByAge(@PathVariable int minAge, @PathVariable int maxAge ) {

        if (minAge < 26 || maxAge < minAge) {
            return ResponseEntity.status(400).body(new ApiResponse("Age range is not valid"));
        }
        ArrayList<Employee> result = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getAge() >= minAge && employee.getAge() <= maxAge) {
                result.add(employee);
            }
        }
        return ResponseEntity.status(200).body(result);

    }

    @PutMapping("/leave/{id}")
    public ResponseEntity<?> applyLeave(@PathVariable String id){
        for (Employee employee : employees){
            if (employee.getId().equals(id)){
                if (employee.isOnLeave()){
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is already on leave"));
                }
                if (employee.getAnnualLeave() < 1){
                    return ResponseEntity.status(400).body(new ApiResponse("Employee has no annual leave left"));
                }
                employee.setOnLeave(true);
                employee.setAnnualLeave(employee.getAnnualLeave() -1);
                return ResponseEntity.status(200).body(new ApiResponse("Leave applied successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("employee not found"));
    }

    @GetMapping("/no-leave")
    public ResponseEntity<?> getNoLeave(){

        ArrayList<Employee> result = new ArrayList<>();

        for (Employee employee : employees){
            if (employee.getAnnualLeave() == 0){
                result.add(employee);
            }
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/promote/{requesterId}/{employeeId}")
    public ResponseEntity<?> promote(@PathVariable String requesterId, @PathVariable String employeeId){
        Employee requester = null;
        Employee employee = null;

        for (Employee e : employees){
            if (e.getId().equals(requesterId)){
                requester = e;
            }
            if (e.getId().equals(employeeId)){
                employee = e;
            }
        }

        if (requester == null || employee == null){
            return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
        }
        if (!requester.getPosition().equals("supervisor")){
            return ResponseEntity.status(400).body(new ApiResponse("Only supervisor can promote"));
        }
        if (employee.getAge() < 30){
            return ResponseEntity.status(400).body(new ApiResponse("Employee age should be at least 30"));
        }
        if (employee.isOnLeave()){
            return ResponseEntity.status(400).body(new ApiResponse("Employee is on leave"));
        }
        employee.setPosition("supervisor");
        return ResponseEntity.status(200).body(new ApiResponse("Employee promoted to supervisor"));
    }

}
