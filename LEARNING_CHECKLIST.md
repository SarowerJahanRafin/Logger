# Learning Checklist - Track Your Progress

Use this checklist to track your understanding of the Log Parser project.

## 📋 Phase 1: Basic Understanding

### Understanding What the Project Does
- [ ] I understand what a log file is
- [ ] I understand what GET and POST requests are
- [ ] I can explain what the program does in my own words
- [ ] I've run the program and seen the output
- [ ] I understand what the output table means

### Understanding the Project Structure
- [ ] I know what the `src/main/java` folder structure means
- [ ] I understand what packages are (`net.therap.model`, etc.)
- [ ] I can identify which files are in which folders
- [ ] I understand the difference between `.java` and `.class` files

---

## 📋 Phase 2: Reading the Code

### Main Application
- [ ] I've read `LogParserApplication.java`
- [ ] I understand what `main()` method does
- [ ] I understand what command-line arguments are
- [ ] I can trace how the program starts

### Model Classes (Data Containers)
- [ ] I've read `LogEntry.java`
- [ ] I understand what fields are (timestamp, uri, etc.)
- [ ] I understand what getters and setters do
- [ ] I've read `HourlySummary.java`
- [ ] I understand how data is stored in HourlySummary
- [ ] I understand what a Set is (for unique URIs)

### Service Classes (Workers)
- [ ] I've read `LogFileReader.java`
- [ ] I understand how files are read line by line
- [ ] I've read `LogParser.java`
- [ ] I understand what regular expressions are (at least the concept)
- [ ] I understand how data is extracted from log lines
- [ ] I've read `SummaryGenerator.java`
- [ ] I understand how data is grouped by hour
- [ ] I understand how counting works

### View Classes (Display)
- [ ] I've read `SummaryFormatter.java`
- [ ] I understand how the table is formatted
- [ ] I understand how time is converted to "11.00 am - 12.00 pm"

### Controller (Manager)
- [ ] I've read `LogParserController.java`
- [ ] I understand how it coordinates everything
- [ ] I understand the flow: validate → read → generate → display

---

## 📋 Phase 3: Understanding Concepts

### Object-Oriented Programming
- [ ] I understand what a class is
- [ ] I understand what an object is
- [ ] I understand the difference between class and object
- [ ] I understand what methods are
- [ ] I understand what fields/properties are

### Java Basics
- [ ] I understand what `public` and `private` mean
- [ ] I understand what `static` means (at least for main method)
- [ ] I understand what `void` means (method returns nothing)
- [ ] I understand what `return` does
- [ ] I understand basic data types (String, int, boolean)

### Collections
- [ ] I understand what a List is
- [ ] I understand what a Set is
- [ ] I understand the difference between List and Set
- [ ] I understand how to loop through collections (for-each loop)

### Regular Expressions
- [ ] I understand that regex is used to find patterns in text
- [ ] I understand that `\\d` means "digit"
- [ ] I understand that `.*?` means "any characters"
- [ ] I understand that parentheses `()` capture groups

### Exception Handling
- [ ] I understand what `try-catch` does
- [ ] I understand what `throws IOException` means
- [ ] I understand why we need error handling

---

## 📋 Phase 4: Advanced Understanding

### Design Patterns
- [ ] I understand what MVC (Model-View-Controller) is
- [ ] I can identify which classes are Model, View, or Controller
- [ ] I understand why we separate concerns

### Code Organization
- [ ] I understand why we have separate packages
- [ ] I understand why each class has one responsibility
- [ ] I understand what encapsulation means (private fields)

### Data Flow
- [ ] I can trace data from file to final output
- [ ] I understand how LogEntry becomes HourlySummary
- [ ] I understand how multiple LogEntries combine into one summary

---

## 📋 Phase 5: Practical Skills

### Running the Program
- [ ] I can compile the program
- [ ] I can run the program with a log file
- [ ] I can use the `--sort` flag
- [ ] I understand error messages

### Modifying the Code
- [ ] I've added a print statement to see what's happening
- [ ] I've changed some output text
- [ ] I've added a simple method
- [ ] I can fix simple compilation errors

### Debugging
- [ ] I can use print statements to debug
- [ ] I understand what the code is doing at each step
- [ ] I can identify where errors might occur

---

## 📋 Phase 6: Mastery

### Code Understanding
- [ ] I can explain every class and its purpose
- [ ] I can explain how data flows through the system
- [ ] I can identify potential improvements
- [ ] I understand all the design decisions

### Extending the Code
- [ ] I can add a new field to LogEntry
- [ ] I can add a new statistic to HourlySummary
- [ ] I can modify the output format
- [ ] I can add a new filter or feature

### Teaching Others
- [ ] I can explain the project to someone else
- [ ] I can help debug someone else's code
- [ ] I can suggest improvements

---

## 🎯 Learning Goals

Set your own goals:

**Beginner Goal:**
- [ ] Understand what the program does
- [ ] Run it successfully
- [ ] Understand the basic structure

**Intermediate Goal:**
- [ ] Understand how each class works
- [ ] Modify the code successfully
- [ ] Add a simple feature

**Advanced Goal:**
- [ ] Understand all design patterns
- [ ] Refactor or improve the code
- [ ] Add complex features

---

## 📝 Notes Section

Use this space to write down:
- Questions you have
- Concepts you want to learn more about
- Things that confused you
- Ideas for improvements

---

## ✅ Progress Tracker

**Date Started:** _______________

**Current Phase:** Phase _____

**Last Updated:** _______________

**Next Steps:**
1. ________________________________
2. ________________________________
3. ________________________________

---

## 🆘 When You're Stuck

1. **Re-read the code** - Sometimes reading it again helps
2. **Add print statements** - See what values variables have
3. **Draw a diagram** - Visualize the data flow
4. **Ask questions** - Don't be afraid to ask!
5. **Take a break** - Sometimes stepping away helps

---

**Remember:** Learning programming takes time. Don't rush! 🚀

