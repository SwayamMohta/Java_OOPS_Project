# Java OOP Hospital Management System

This is a Java Swing-based hospital management system built as an object-oriented programming (OOP) project. The application provides a graphical interface for managing patients, booking appointments, requesting ambulances, and generating prescription summaries.

## Project Overview

The application includes:
- A main application entry point in `Source Code/HospitalSystem.java`
- A graphical user interface implemented in `Source Code/HospitalManageFrame.java`
- Multiple panels for home, patient management, appointments, ambulance requests, and prescription generation
- Live clock display and interactive buttons for user actions

## Features

- Patient information input and update handling
- Appointment booking with department and doctor selection
- Ambulance request form with emergency details
- Prescription form with dosage selection and patient follow-up
- Simple validation for required fields

## Files

- `Source Code/HospitalSystem.java` - Launches the application
- `Source Code/HospitalManageFrame.java` - Implements the application GUI and logic
- `Output/` - Contains project screenshots and visual resources
- Compiled `.class` files are included under `Source Code/`

## Requirements

- Java Development Kit (JDK) installed
- A Java IDE or command-line tools for compiling and running Java code

## Build and Run

To compile and run the project from the command line:

```bash
javac "Source Code/HospitalSystem.java" "Source Code/HospitalManageFrame.java"
java HospitalSystem
```

If using an IDE, import the project and run `HospitalSystem` as a Java application.

## Notes

This repository contains both source files and compiled class files. It is intended as a simple desktop GUI demonstration of OOP concepts using Java Swing and AWT.
