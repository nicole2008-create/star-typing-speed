# Star Typing Speed Test (Java)

A console-based typing speed test written in Java featuring star-styled borders, a 1-to-5 star performance rating, WPM calculation, and accuracy tracking.

## Features
- Built-in sample prompts with manual selection or random choice
- High-precision timer using `System.nanoTime()`
- Net WPM and Gross WPM calculation (5 characters per word standard)
- Character-by-character accuracy percentage and 1–5 star rating

## Prerequisites
- Java Development Kit (JDK) 11 or higher (uses `String.repeat`)

## How to Run

1. Compile the source code:
   ```bash
   javac StarTypingSpeed.java