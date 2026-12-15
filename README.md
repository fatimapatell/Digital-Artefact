
## Features

1) Task Management: Add revision tasks for different subjects.
2) Deadline Tracking: Enter deadlines for individual tasks.
3) Time Estimation: Record how long each revision task is expected to take.
4) Automatic Priority Calculation: Tasks are automatically assigned a High, Medium or Low priority.
5) Prioritised Task List: Displays tasks in order of priority to help students manage their workload.
6) Input Validation: Handles invalid dates, empty inputs and incorrect numerical values to improve the user experience.

## Testing

JUnit 5 is used to test the priority calculation method.

I also did manual testing, information about this is stored in the Excel document "Testing doc".

## Installation and setup

### Prerequisites

- Java Development Kit (JDK) 11 or later.
- Apache Maven.
- An IDE

### Running the project

1. Clone the repository:

   git clone https://github.com/fatimapatell/Digital-Artefact.git
   

2. Navigate into the Maven project directory:
  
   cd Digital-Artefact/studysmart
   

3. Compile and run the tests:

   mvn test
   

4. Run the application:

   mvn compile exec:java -Dexec.mainClass="com.studysmart.StudySmart"
   
   Alternatively, run the `StudySmart.java` main class directly from your IDE.




