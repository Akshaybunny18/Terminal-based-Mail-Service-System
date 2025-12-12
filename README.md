# Voicemail System

> A simple terminal-based voicemail messaging system built with Java

## About This Project

This isn't a big project, but it holds special meaning for me. I created this just **2-3 days after starting to learn Java** - the idea just came to me while learning the basics, and I wanted to bring it to life.

It's completely terminal-based and demonstrates fundamental Java concepts I was learning at the time.

## Features

- **User Registration & Login** - Create new mailbox accounts with unique numbers and passwords
- **Message System** - Leave messages for other users
- **Message Retrieval** - Check and read messages in your mailbox
- **Customizable Greetings** - Set personalized greeting messages
- **Password Management** - Change your mailbox password
- **Persistent Storage** - User data and messages saved to file

## How to Run

1. Compile the Java file:
   ```bash
   javac VoicemailSystem.java
   ```

2. Run the program:
   ```bash
   java VoicemailSystem
   ```

## Usage

### Main Menu
1. **Enter** - Access the system (login or register)
2. **Exit/Shutdown** - Close the application

### For New Users
- Choose "New User" option
- Set a unique mailbox number
- Create a password
- You're logged in automatically

### For Existing Users
- Choose "Existing User" option
- Enter your mailbox number
- Enter your password

### Operations
Once logged in, you can:
1. **Leave a message** - Send a message to another mailbox
2. **Retrieve messages** - View all messages in your inbox
3. **Change Passcode** - Update your password
4. **Check/Change Greeting** - View or modify your greeting message
5. **Logout** - Exit to main menu

## Data Storage

User data is automatically saved to `users.txt` in the format:
```
mailboxNumber,password,greetingMessage,message1|message2|...
```

## What I Learned

Through this project, I practiced:
- Object-oriented programming (classes, objects)
- Data structures (HashMap, Queue)
- File I/O operations
- User input handling with Scanner
- Basic authentication logic
- Menu-driven program design

## Project Structure

```
VoicemailSystem/
├── VoicemailSystem.java   # Main program file
├── README.md              # This file
├── .gitignore             # Git ignore rules
└── users.txt              # User data (auto-generated, not tracked)
```

## Future Ideas

If I continue this project, I might add:
- Message timestamps
- Delete specific messages
- Mark messages as read/unread
- Search functionality
- Better error handling
- GUI interface

---

**Note:** This is a learning project created as a beginner. The code might not follow all best practices, but it works and represents my early journey with Java!

Chanda Akshay Kumar - 2024102014

## License

This project_application is for educational purposes.
