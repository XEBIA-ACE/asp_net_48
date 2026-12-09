# My .NET Framework 4.8 Web Application

## Overview
This is a sample ASP.NET Web Application built using .NET Framework 4.8.

## Features
- REST APIs
- Service Layer + Repository Pattern
- Dependency Injection
- Swagger Integration

## 🛠️ Tech Stack
- .NET Framework 4.8
- ASP.NET Web API
- SQL Server
- Unity DI

## ▶️ How to Run
1. Open solution in Visual Studio
2. Restore NuGet packages
3. Run the project

## 📂 Project Structure
- Controllers/
- Services/
- Repositories/
- Models/

## 👨‍💻 Author
Satya Sai
## Characterization tests

`MicroProjectApplication.Tests` (xUnit, net48) captures current behavior as a baseline for the .NET 8 migration.
Run non-interactively on Windows (VS Build Tools / .NET SDK):

    nuget restore MicroProjectApplication.sln
    dotnet test MicroProjectApplication.Tests/MicroProjectApplication.Tests.csproj

The exit code is the single pass/fail outcome.
