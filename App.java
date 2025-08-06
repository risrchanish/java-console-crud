package risrchanish.students.records;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import risrchanish.students.records.entity.Student;

/*
 * This is a basic console based students CRUD operation.
 * 
 * further more improvements will be done later on. 
 * 
 * 
 */

public class App 
{
	
	public static void message()
	{
		System.out.println("Welcome to console based CRUD project \n");
	}
	
	public static void instructions()
	{
		System.out.println("Press 1 to add a Student into record\n");
		System.out.println("Press 2 to view the record\n");
		System.out.println("Press 3 to update any record\n");
		System.out.println("Press 4 to delete a record\n");
		System.out.println("Press 5 to exit\n");
		
	}
	
	public static void addStudent(List<Student> studentsList)
	{
		Scanner userInput = new Scanner(System.in);
		System.out.println("Enter Id: ");
		int id = userInput.nextInt();
		System.out.println("Enter a name of the Student: ");
		String name = userInput.next();
		System.out.println("Enter marks for the Student: ");
		double marks = userInput.nextDouble();
		
		studentsList.add(new Student(id,name,marks));
		
	}
	
	public static List<Student> viewRecord(List<Student> studentList)
	{
		return studentList;
	}
	
	public static List<Student> deleteRecord(List<Student> studentList)
	{
		Scanner userInput = new Scanner(System.in);
		System.out.println("Enter a ID to delete it's record");
		int id = userInput.nextInt();
		
		List<Integer> idList = studentList.stream().map(students -> students.getId()).collect(Collectors.toList());
		Set<Integer> idSet = new HashSet<>(idList);
		
		if(studentList != null && idSet.contains(id))
		{
			int  i = 0;
			while(id != studentList.get(i).getId() && i < studentList.size())
			{
				i++;
			}
			
			if(id == studentList.get(i).getId())
			{
				studentList.remove(i);
				
			}
			
			System.out.println("Record deleted sucessfully!!\n");
		}
		
		else
		{
			System.out.println("Id not found!! \n");
			
			System.out.println("Enter a ID from the below: \n");
			
			System.out.println(idSet);
			
		}
			
		return studentList;
		
	}
	
    public static void main( String[] args )
    {
    	message();
    	instructions();
    	
    	// Taking an ArrayList to perform the CRUD operation
    	
    	List<Student> studentsList = new ArrayList<>();
    	
    	Scanner userInput = new Scanner(System.in);
    	
    	while(true)
    	{
    		System.out.println("Enter a number from 1-5");
    		int input = userInput.nextInt();
    		
    		if(input < 1 || input > 5)
    		{
    			System.out.println("You have entered a wrong number, please enter a number from 1 to 5" );
    			continue;
    		}
    		
    		else if(input == 5)
    		{
    			System.out.println("You chose to exit, Good Bye!!");
    			break;
    		}	
    		
    		else
    		{
    				
    			String operations = "";
    			switch(input) 
    			{
    			
    				case 1 -> {
    							System.out.println("You have chosen to add a Student details into record\n");
    							operations = "Added a Student Record sucessfully !!";
    							
    							addStudent(studentsList);
    							
    						  }
    				
    				case 2 -> {
    							System.out.println("You have chosen to view Students record\n");
    							
    							operations = "viewed students record";
    							System.out.println(viewRecord(studentsList)+"\n");
    							
    						  }
    				case 3 -> {
    					// Update record need to rewrite again by checking the details
    							System.out.println("You chose to update a Students record by entering Id\\n");
    							
    							System.out.println("Please enter a Id: \n");
    							
    							int enteredId = userInput.nextInt();
    								
    							// making the search o(1) for the IDs to match the IDs with the user input
    							List<Integer> idList = studentsList.stream().map(students -> students.getId())
    																	.collect(Collectors.toList());
    							Set<Integer> studentsSet = new HashSet<>(idList);
    								
    							if(!studentsSet.contains(enteredId))
    							{
    								System.out.println("opps!! entered id is not available in the record. Try again later!!\n");
    								System.out.println("Available Ids are: \\n");
    								System.out.println(studentsSet);
    								
    							}
    								
    							else if(studentsSet.contains(enteredId))
    							{
    								int i = 0;
    								while(i < studentsList.size())
    								{
    									if(enteredId == studentsList.get(i).getId())
    									{
    										addStudent(studentsList);
    										studentsList.remove(i);
    										System.out.println("Updated the record sucessfully!!");
    										break;
    									}
    									
    									i++;
    								}
    							}		
    							
								operations = "Updated the record sucessfully!!";
					  		  }
    				
    				case 4 -> {
    							System.out.println("You chose to delete a record \n");
								
								deleteRecord(studentsList);
					  		  }		
    				
    			}
    			
    			
    		}
    			
    	}
    	  	
    }
}
