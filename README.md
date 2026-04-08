# First-Day Setup Checklist: JavaFX Maven Project

Use this checklist **before you start working** on the project.  
If all items pass, your environment is correctly set up.

---

## 1. Required Software

Confirm you have **all** of the following:

- ✅ **JDK 25** installed
- ✅ **IntelliJ IDEA** (Community or Ultimate)
- ✅ Git installed

> ⚠ **IntelliJ is the expected IDE for this course.**  
> Students using any other IDE may encounter setup and collaboration issues when working in groups that use IntelliJ exclusively.  
> If you use something other than IntelliJ, you are responsible for resolving any IDE-specific issues.

---

## 2. Clone the Repository

Clone the starter repository using Git (HTTPS or SSH):

```
git clone <repo-url>
cd <repo-directory>
```

Do not copy files manually between machines.

---

## 3. Open the Project in IntelliJ

1. Open IntelliJ IDEA
2. Choose Open
3. Select the root folder of the repository
4. When prompted:
    - Trust the project
    - Allow IntelliJ to import the Maven project

IntelliJ should detect this as a Maven project automatically.

---

## 4. Verify the JDK in IntelliJ

In IntelliJ:

1. File -> Project Structure -> Project
2. Confirm:
    - Project SDK: JDK 25
    - Language level: 25

If this is incorrect, fix it before continuing.

---

## 5. Do NOT Run MainApp Directly

Do not click the green Run button on MainApp.

Doing so will result in the following error:

```
JavaFX runtime components are missing
```

This project must be run using Maven, which correctly configures JavaFX.

---

## 6. Run the Server 

The server must be run before you run anything in your IDE. 
You must run the program within 2-3 minutes of setting up the server, otherwise it times out. 

To run the server: 
1. Open your terminal (in your IDE or elsewhere is fine)
2. Go to Docs in the repo and look for this file: ssh-key-2026-04-03.key
3. Download that ssh key file. 
4. Paste the following into terminal: 

   Whatever directory you've saved the private key in from docs, titled "ssh-key-2026-04-03.key",
   Followed by ubuntu@155.248.221.156:
   
   Windows:
   ```
   ssh -i "C:\Users(youruser)\Downloads\ssh-key-2026-04-03.key" ubuntu@155.248.221.156
   ```

   Mac:
   ```
   ssh -i "/Users/yourusername/Downloads/ssh-key-2026-04-03.key" ubuntu@155.248.221.156
   ```

5. Paste this:

   Windows:
   ```
   cd seng300-202601-pg-2
   ./mvnw -DskipTests compile exec:java -Dexec.mainClass=ca.ucalgary.seng300.ServerMain
   ```

   Mac:
   ```
   cd ~/seng300-202601-pg-2
   chmod +x mvnw
   ./mvnw -DskipTests compile exec:java -Dexec.mainClass=ca.ucalgary.seng300.ServerMain
   ```

You should get the following message: 

   Server started on port 12345

## 7. Run the Project (Choose One Method)

### Option A - Run in IntelliJ (recommended)

1. Open the Maven tool window
2. Expand:
   Project
   -> Plugins
   -> javafx
3. Double-click:
   javafx:run

A JavaFX window should open.

---

### Option B - Run from the Terminal (Maven Wrapper)

This project uses the Maven Wrapper.
You do not need to install Maven.

Windows (PowerShell):

```
.\mvnw.cmd javafx:run
```

macOS or Linux:

```
./mvnw javafx:run
```

First run note:
The first run may take one to two minutes while dependencies download. This is normal.

---

## 8. Expected Result

If everything is correct:
- A JavaFX window opens
- No JavaFX runtime errors appear
- No additional setup is required

You are ready to start the project.

---

## 9. Common Problems (Quick Check)

If something goes wrong, check these first:

- Running MainApp directly instead of javafx:run
- Wrong JDK selected in IntelliJ
- Installing JavaFX manually
- Using mvn instead of mvnw or mvnw.cmd

If the JavaFX window opens, your setup is correct.

---

## Summary

If the project runs using javafx:run, your setup is correct and you may begin work.

---
# SENG 300 T02 - [Unpaid Interns]

> Multiplayer Server demo with Sample Games


## 📋 Table of Contents
- [About](#about)
- [Team Structure](#team-structure)
- [Getting Started](#getting-started)
- [Development Workflow](#development-workflow)
- [Communication](#communication)
- [Contributing](#contributing)


## 👥 Team Structure

Our team is organized into specialized groups, each responsible for different aspects of the project:

| Group | Responsibility | Members |
|-------|---------------|----------|
| **Platform Core** | Backend architecture, database slugs, core logic 
| **Client UI** | Frontend interface, user experience 
| **Rules & Validation** | Business logic, data validation 
| **Quality & Testing** | Test automation, QA, code quality 
| **Integration & Release** | CI/CD, deployment, integration |

## 🚀 Getting Started

### Prerequisites

- **JDK 25**
- **Maven** (or use the included Maven Wrapper — no install needed)
- **MongoDB** running locally on `localhost:27017`, or a remote Atlas URI

### Installation

1. **Clone the repository**
```bash
git clone <repo-url>
cd <repo-directory>
```

2. **Install dependencies** (Maven downloads everything automatically on first run)
```bash
./mvnw install       # macOS / Linux
.\mvnw.cmd install   # Windows
```

### Environment Setup

The app reads the database connection string from the `MONGODB_URI` environment variable.
If the variable is not set, it defaults to `mongodb://localhost:27017`.

To use a custom URI (e.g. MongoDB Atlas), create a `.env` file in the project root:
```
MONGODB_URI=mongodb+srv://<user>:<password>@<cluster>.mongodb.net/
```

Then set it in your shell before running, or configure it in your IDE's run configuration:
```bash
export MONGODB_URI=mongodb+srv://...   # macOS / Linux
$env:MONGODB_URI="mongodb+srv://..."   # Windows PowerShell
```

### Run the Project

**Option A — IntelliJ (recommended)**
1. Open the Maven tool window
2. Expand: Project → Plugins → javafx
3. Double-click **javafx:run**

**Option B — Terminal (Maven Wrapper)**
```bash
./mvnw javafx:run       # macOS / Linux
.\mvnw.cmd javafx:run   # Windows
```

> Do **not** run `GameApp` directly via the green play button — JavaFX must be launched through Maven to load correctly.

## 🔄 Development Workflow

### Branch Naming Convention

All branches must follow this format:
```
<type>/<team>/<description>

Examples:
✅ feature/client-ui/add-login-page
✅ bugfix/platform-core/fix-database-connection
✅ docs/integration/update-deployment-guide
```

**Valid types:**
- `feature` - New functionality
- `bugfix` - Bug fixes
- `hotfix` - Urgent production fixes
- `docs` - Documentation updates
- `refactor` - Code improvements
- `test` - Test additions/updates
- `chore` - Maintenance Updates

**Valid teams:**
- `platform-core`
- `client-ui`
- `rules-validation`
- `quality-testing`
- `integration-release`
- `general` (for cross-team work)

### Merge Request Process

1. **Create your branch** following the naming convention
```bash
   git checkout -b feature/client-ui/add-login-page
```

2. **Make your changes** and commit regularly
```bash
   git add .
   git commit -m "feat(ui): add login form component"
```

3. **Push to GitLab**
```bash
   git push origin feature/client-ui/add-login-page
```

4. **Create Merge Request**
   - Use the MR template
   - Title format: `[Type] Brief description`
   - Link related issues
   - Request review from team members

5. **Address feedback** and update your MR

6. **Merge** once approved (requires at least 1 approval)

### Commit Message Convention

Follow [Conventional Commits](https://www.conventionalcommits.org/):
```
<type>(<scope>): <description>

Examples:
feat(auth): add JWT authentication
fix(db): resolve connection timeout
docs(readme): update installation steps
test(api): add unit tests for user service
```

## 💬 Communication

### Discord Server
Join our team Discord for real-time communication and updates.

**Invite:** Contact kaedan.buckler@ucalgary.ca for server invite

**Channels:**
- `#general` - General discussion
- `#platform-core`, `#client-ui`, etc. - Team-specific channels
- `#gitlab` - Automated GitLab notifications
- `#standup` - standups and sprint planning
- `#help` - Questions and support

### GitLab Notifications

Our Discord server receives automatic updates for:
- 🔀 Merge requests (created, approved, merged)
- 🐛 Issues (created, updated, closed)
- 📋 Scrum board updates
- ✅ Pipeline status (pass/fail)

### Communication Guidelines
- Keep discussion respectful and professional
- Use appropriate channels for topics
- Respond to mentions within 24 hours
- Tag relevant team members for important updates

## 🤝 Contributing

### Code of Conduct
- Be respectful and inclusive
- Provide constructive feedback
- Help teammates when needed
- Keep code reviews professional

### Before Submitting
- [ ] Code follows project style guidelines
- [ ] All tests pass locally
- [ ] Documentation updated (if needed)
- [ ] MR template completed
- [ ] Linked to related issue(s)

### Need Help?
- Check existing documentation
- Ask in Discord `#help` channel
- Contact your team lead
- Email: kaedan.buckler@ucalgary.ca


**Maintained by Team T02** | SENG 300 | University of Calgary