# 🔐 Caesar Cipher in Java

> **A tiny encryption tool with a big history.**  
> Shift letters. Hide messages. Decode secrets. 🕵️‍♂️

---

## 📖 About

This project is a Java implementation of the **Caesar Cipher**, one of the oldest and simplest encryption techniques in history. Named after **Julius Caesar**, the cipher works by shifting each letter in a message by a fixed number of positions in the alphabet.

For example, with a shift of **3**:

```text
hello world
↓
khoor zruog
```

Simple? Yes.

Fun? Absolutely!

---

## ✨ Features

- 🔒 Encrypt any text using a custom shift value
- 🔓 Decrypt encrypted messages back to their original form
- 🔤 Supports both **uppercase** and **lowercase** letters
- 💬 Preserves spaces, numbers, and punctuation
- 🚩 Command-line flags for quick encryption and decryption

---

## 🛠️ Technologies

- Java
- StringBuilder
- Character class
- Command-line arguments (`args[]`)

---

## 🚀 Getting Started

### Compile

```bash
javac caesar.java
```

### Encrypt

```bash
java caesar -e "Hello World" 3
```

Output

```text
Encrypted text: Khoor Zruog
```

---

### Decrypt

```bash
java caesar -d "Khoor Zruog" 3
```

Output

```text
Decrypted text: Hello World
```

---

## 🧠 How It Works

Every letter is shifted by a fixed number of positions.

Example with a shift of **3**:

```text
A → D
B → E
C → F
...
X → A
Y → B
Z → C
```

The cipher wraps around the alphabet, so after **Z** it starts again at **A**.

---

## 📂 Project Structure

```text
CaesarCipher.java
└── encrypt()
└── decrypt()
└── main()
```

---

## 🧪 Example

Input

```text
Message : What are strange girl you are. Flung out of space.
Shift   : 3
```

Encrypted

```text
Zkdw duh vwudqjh jluo brx duh. Ioxqj rxw ri vsdfh.
```

Decrypted

```text
What are strange girl you are. Flung out of space.
```

---


## 🤔 Did You Know?

The Caesar Cipher is **not secure by modern standards**—a computer can crack it in milliseconds.

But it's an excellent way to learn:

- Character manipulation
- Modular arithmetic (`%`)
- ASCII/Unicode values
- String processing
- Basic cryptography concepts

Every modern encryption algorithm builds on ideas far more advanced than this, but the Caesar Cipher is where many programmers first explore the world of cryptography.

---


⭐ If you enjoyed this little cryptography project, consider giving it a star!

---

# 👩‍💻 Author


**Ainaa Arissa**

Computer Science Undergraduate


Interested in:

- Software Engineering
- Backend Development
- Cloud Infrastructure
- Enterprise Application Development
- System Deployment
