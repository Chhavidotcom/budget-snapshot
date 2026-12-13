<picture><source media="(prefers-color-scheme: dark)" srcset="https://nextwork.ai/static/nextwork-logo-paper.svg" /><img src="https://nextwork.ai/static/nextwork-logo-leather.svg" alt="NextWork" width="300" /></picture>

# Budget Snapshot: Java Finance Tracker

**Project Link:** [View Project](https://nextwork.ai/projects/84b585b6-0333-4ace-a693-4aa44c245ffd)

**Author:** Chhavi Gupta

---

![](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_9m1emw9k)

## Defining the Goal of Exact Currency Tracking

### Project purpose and currency accuracy

I am building a local dashboard where we can enter incomes and expenses. It displays live updates for your balance, history, and totals.

## Launching the Spring Boot Foundation

### Setting up the Java project

In this step, I'm setting java jdk on widnows ... so that I can create maven project.

![Launching the Spring Boot Foundation](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_qjoz8t6i)

## Designing the Budget Snapshot Dashboard

### Building the initial dashboard experience

In this step, I'm building Budget Snapshot dashboard structure.

![Designing the Budget Snapshot Dashboard](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_ng220te3)

## Creating an In-Memory Finance API

### Adding REST endpoints and transaction storage

In this step, I'm creating a Java REST API for in-memory transactions and double-based summary totals.

### Understanding temporary in-memory data

The transactions remain temporary because... we haven't store in any db yet, it is in computer's RAM.

![Creating an In-Memory Finance API](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_7ytpx6g3)

## Connecting the Dashboard to Live Java Data

### Integrating browser Fetch API requests

In this step, I am creating a Java controller with in-memory storage so that I can build backend API endpoints and check their JSON responses.

### Exposing floating-point precision limitations

It reveals that double-based math creates binary rounding errors, making financial balances inaccurate over time

![Connecting the Dashboard to Live Java Data](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_b9ooomkg)

## Delivering Exact Currency Calculations

### Replacing double with BigDecimal

In this step, I'm replacing the double-based currency calculations with exact decimal calculations.

### Separating backend precision from frontend formatting

BigDecimal handles exact currency calculations on the backend, while formatMoney handles formatting those values with currency symbols in the browser

## Filtering Transaction History by Category

### Keeping summary totals independent of filtered views

In this project extension, the totals stay unchanged because we just added filter in transaction logs

![Filtering Transaction History by Category](https://nextwork.ai/gleeful_teal_beautiful_lime/uploads/84b585b6-0333-4ace-a693-4aa44c245ffd_zu9w2r60)

## Reflecting on the Full-Stack Java Build

### Tools and concepts learned

In this project, I learned to build a Spring Boot REST API, use BigDecimal for exact currency math, and connect it to a JavaScript frontend

### Project timeline and challenges

This project took me approximately 1.5 hours. The most challenging part was javascript code for me.

### Next learning goals

I did this project today to learn how to use springboot, java and frontend together.
