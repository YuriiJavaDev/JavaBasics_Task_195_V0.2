# File Backup Utility (JavaBasics_Task_195_V0.2)

## 📖 Description
This project demonstrates the process of creating a file backup. It involves reading the raw byte content of an existing binary file and writing that exact data into a new destination file. This ensures a 1:1 replica of the original data using modern Java 11+ syntax.

## 📋 Requirements Compliance
- **Source**: Use the existing `letters.bin` file.
- **Target**: Create a new file named `letters_copy.bin`.
- **Path Handling**: Use `Path.of()` (Java 11+) instead of legacy `Paths.get()`.
- **Reading**: Use `Files.readAllBytes()` to load the source data.
- **Writing**: Use `Files.write()` to save the data to the target file.
- **Goal**: Master manual file copying techniques and modern Path API.

## 🚀 Architectural Stack
- Java 11+

## 🏗️ Implementation Details
The copy process follows a "Read-then-Write" pattern. By using `Path.of()`, we reduce dependencies on the `Paths` helper class. The `Files.readAllBytes` method loads the entire file into memory, which is then immediately persisted to the new location.

## 📋 Expected result
```text
Backup created successfully: letters_copy.bin using Path.of()
```

## 💻 Code Example

Project Structure:

    ├── letters.bin
    ├── letters_copy.bin
    └── src src/com/yurii/pavlenko/
                            └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {

    public static void main(String[] args) {
        Path sourcePath = Path.of("letters.bin");
        Path targetPath = Path.of("letters_copy.bin");

        try {
            byte[] buffer = Files.readAllBytes(sourcePath);
            Files.write(targetPath, buffer);
            System.out.println("Backup created successfully: letters_copy.bin using Path.of()");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```


## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
