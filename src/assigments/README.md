# Print Job Queue Management System

## Description
A Java-based application that simulates a university laboratory's print job management system using a circular array queue.

The system manages print requests in First-In, First-Out (FIFO) order.

## Technologies Used
- Java
- Git and GitHub

## Features
- Add new print jobs.
- Process print jobs in FIFO order.
- Display all waiting print jobs.
- Check queue size.
- Check whether the queue is empty or full.
- Automatically expand queue capacity when full.
- Validate student names, document names, and page numbers.

## Data Structure
This project uses a circular array queue with an initial capacity of 4. It uses modulo arithmetic to reuse available array positions and doubles its capacity when full.