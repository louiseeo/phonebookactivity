package com.louiseeo.service;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Type;

import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.typeadapters.RuntimeTypeAdapterFactory;
import com.louiseeo.model.Employee;
import com.louiseeo.model.EmployeeType;
import com.louiseeo.model.HourlyEmployee;
import com.louiseeo.model.SalariedEmployee;

public class FileHandler {
    ArrayList<Employee> employee = new ArrayList<>();
    // implement file handling methods here
    static RuntimeTypeAdapterFactory<Employee> adapter = RuntimeTypeAdapterFactory
            .of(Employee.class, "type", true) // "type" is the field name in JSON -> UPDATED: Added true to fix error on parsing the JSON which makes this value null
            .registerSubtype(SalariedEmployee.class, EmployeeType.SALARIED.name())
            .registerSubtype(HourlyEmployee.class, EmployeeType.HOURLY.name());

    static Gson gson = new GsonBuilder()
            .registerTypeAdapterFactory(adapter)
            .setPrettyPrinting()
            .serializeNulls()
            .create();

    // save to file method
    public static ArrayList<Employee> saveToFile(String filename) {
        try (FileWriter fw = new FileWriter(filename)) {
            gson.toJson(employee, fw);
            System.out.println("Employee records saved succesfully!\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /*
       public static ArrayList<Employee> loadFile(String filename) {

        try (FileReader fr = new FileReader(filename)) {

            Type employeeListType = new TypeToken<ArrayList<Employee>>() {}.getType();

            ArrayList<Employee> emp = gson.fromJson(fr, employeeListType);

            // if file is empty or null
            if (emp == null) {
                return new ArrayList<>();
            }

            return emp;

        } catch (IOException e) {
            System.out.println("No file found. Starting with empty list.");
            return new ArrayList<>();
        }
    }
}
     */

    // load to file method
    public static ArrayList<Employee> loadFile(String filename) {
        try (FileReader fr = new FileReader(filename)) {

            Type employeeListType = new TypeToken<ArrayList<Employee>>() {}.getType();

            ArrayList<Employee> emp = gson.fromJson(fr, employeeListType);

            if (emp != null) {
                employeeList = emp;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return employeeList;
    }


}
