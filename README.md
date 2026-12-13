
## Overview

StudySmart is a Java based revision task management application designed to help students organise their workload, manage deadlines and prioritise their revision effectively.
The application allows users to input their revision tasks, including the subject, task description, deadline and estimated time required. Based on this information, StudySmart automatically calculates a priority level to help students identify which tasks need the most attention.

## Features

1) **Task Management:** Add revision tasks for different subjects.
2) **Deadline Tracking:** Enter deadlines for individual tasks.
3) **Time Estimation:** Record how long each revision task is expected to take.
4) **Automatic Priority Calculation:** Tasks are automatically assigned a High, Medium or Low priority.
5) **Prioritised Task List:** Displays tasks in order of priority to help students manage their workload.
6) **Input Validation:** Handles invalid dates, empty inputs and incorrect numerical values to improve the user experience.

## Priority System

StudySmart calculates task priorities using two factors: the deadline and the estimated time required to complete the task.

High: Deadline is within 2 days OR task takes 3+ hours 
Medium: Deadline is within 7 days OR task takes 2+ hours
Low:  Deadline is more than 7 days away AND task takes less than 2 hours 

This allows students to identify urgent tasks and plan their revision more effectively.

## Technologies Used

1) **Java:** Main programming language used to develop the application.
2) **Maven:** Project and dependency management.
3) **JUnit 5:** Unit testing to check the accuracy of the priority calculation.

## Object-Oriented Programming

The project uses object-oriented programming principles to organise and manage revision tasks.

1) **Classes and Objects:** Each revision task is represented as an individual object.
2) **Inheritance:** `RevisionTask` inherits common attributes and methods from the parent class `StudyTask`.
3) **Encapsulation:** Private attributes and getter methods are used to manage access to task information.
4) **Methods:** Reusable methods are used to handle task creation, priority calculation and displaying priority descriptions.

## Testing

JUnit 5 is used to test the priority calculation method.

The tests cover:
- High, Medium and Low priority outcomes.
- Deadline-based priority calculations.
- Time-based priority calculations.
- Boundary conditions, including deadlines of exactly 2 and 7 days.
- Values just below the 2-hour and 3-hour thresholds.

I also did manual testing, information about this is stored in the Excel document "Testing doc".

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 11 or later.
- Apache Maven.
- An IDE such as IntelliJ IDEA or Eclipse (optional).

### Running the Project

1. Clone the repository:

   git clone https://github.com/fatimapatell/Digital-Artefact.git
   

2. Navigate into the Maven project directory:
  
   cd Digital-Artefact/studysmart
   

3. Compile and run the tests:

   mvn test
   

4. Run the application:

   mvn compile exec:java -Dexec.mainClass="com.studysmart.StudySmart"
   

   Alternatively, run the `StudySmart.java` main class directly from your IDE.

## Future Improvements

Potential features I would like to explore developing further include:

- Allowing users to edit and delete existing tasks.
- Saving tasks so they are available when the application is reopened.
- Adding a graphical user interface (GUI).
- Introducing additional task categories and filtering options.
- Developing a revision timetable based on task priorities and deadlines.

## What I Learned

Through developing StudySmart, I gained experience in:

- Applying Java programming concepts to solve a real-world problem.
- Using object-oriented programming, particularly inheritance and encapsulation.
- Working with ArrayLists to store and organise objects.
- Using Java's date and time API to calculate deadlines.
- Implementing input validation and exception handling.
- Writing unit tests using JUnit 5.
- Organising a project using Maven.

This project helped me develop my problem-solving skills and improve my understanding of how software can be designed to meet the needs of users.



*StudySmart – Making revision more organised, manageable and effective.*
