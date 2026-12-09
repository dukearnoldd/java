# Car Savings Planner

A Java program that helps the user plan how much to save for a car.

The user chooses how many years to save for (1-10) and how much to save each year (£5-£10,000).
The program adds 4% yearly interest, shows the balance at the end of each year, and works out
their total car budget and finance bracket. The user then picks a car type, and the program
lists the cars of that type they could afford. The program can be run again as many times as
the user wants.

## How to run

1. Open the project folder in VS Code (with the Java extensions installed).
2. Open `DigitalArtifact.java` and press Run.

## How to run the tests

1. Click the Testing icon (the flask) on the left of VS Code.
2. Click Run All Tests. The tests use JUnit, which is included in the `lib` folder.

## Project structure

| File / folder | What it does |
|---|---|
| `DigitalArtifact.java` | The main program: asks the questions, shows the results and the car menu |
| `model/Saver.java` | Stores the savings plan and does the interest calculations |
| `model/Car.java` | Stores one car's name and price |
| `UnitTests.java` | Automated JUnit tests for `Saver` and `Car` |
| `lib/` | The JUnit library needed to run the tests |
| `Car Savings Planner Test Plan.xlsx` | Test plan with 43 test cases |
| `screenshots/` | Screenshots used as testing evidence |

## Design decisions

- **Saver and Car are separate classes** so the calculations and car data are kept apart from
  the menu code. This also means they can be tested on their own with JUnit.
- **Car objects instead of two arrays** (one for names, one for prices) so each car's name and
  price are always kept together and can't get out of step.
- **readInt and readDouble methods** because every question needed the same "keep asking until
  the answer is valid" loop. Writing it once means it only needs fixing in one place.
- **Saver and Car are in a model package** to keep the classes that hold data and do
  calculations separate from the main program.

## Testing

The test plan (`Car Savings Planner Test Plan.xlsx`) has 43 test cases covering typical inputs,
boundary values and invalid input (letters, decimals, empty input and numbers out of range).

- TC-001 to TC-038 are manual tests of the running program.
- TC-039 to TC-043 are automated JUnit tests in `UnitTests.java`.

The JUnit tests cover 100% of `Saver.java` and `Car.java`. `DigitalArtifact.java` handles user
input, so it is covered by the manual tests instead.

Two tests found real bugs, which were fixed and retested.

## Testing evidence

### TC-042: Saver crashed with 0 years
Before the fix, the JUnit test failed with ArrayIndexOutOfBoundsException, because
calculateBalance() tried to read balances[-1]:

![TC-042 before](EvidencePictures/TC-042/TC-042Before.png)

After adding a check that returns 0 when years is 0, all 5 tests pass:

![TC-042 after](EvidencePictures/TC-042/TC-042After.png)

### TC-010: two numbers on one line answered the next question
Before the fix, typing "5 1000" at the years question skipped the savings question
and used 1000 as the savings amount:

![TC-010 before result](EvidencePictures/TC-010/TC-010BeforeResult.png)

This happened because readInt used nextInt(), which only reads the first number
and leaves the rest of the line for the next question:

![TC-010 before code](EvidencePictures/TC-010/TC-010BeforeCode.png)

The fix was to add input.nextLine() to readInt and readDouble, which clears the
rest of the line after a valid number is read:

![TC-010 after code](EvidencePictures/TC-010/TC-010AfterCode.png)

After the fix, the program waits for the savings answer. 500 was entered and
used, and the extra 1000 was ignored:

![TC-010 after result](EvidencePictures/TC-010/TC-010AfterResult.png)



## GitHub Repository 
https://github.com/dukearnoldd/java/tree/master/uni/DigitalArtifact