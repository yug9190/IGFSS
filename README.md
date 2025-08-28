# Intergenerational Family Support System (IGFSS)

## 📌 Overview

The **Intergenerational Family Support System (IGFSS)** is a Java-based **multi-client, single-server application** designed to register and manage intergenerational family data such as **Older Couples** and **Young Families**.

* The **Server** (`IGFSServer`) manages business logic, handles multiple client connections using threads, and stores data through the `FileManager`.
* The **Client** (`IGFSSClientGUI`) provides a graphical user interface (JavaFX) that allows users to register families, view Family Identification Numbers (FIDNs), and retrieve member details.
* Communication is handled over **TCP/IP sockets** using `ObjectInputStream` and `ObjectOutputStream`.

---

## ⚙️ Prerequisites

* **Java JDK 21** or later installed
* Basic knowledge of using **Command Prompt (CMD)**
* Project source files organized in the following structure:

```
IGFSS/
│── server/
│   ├── IGFSServer.java
│   ├── ClientHandler.java
│   └── FileManager.java
│
│── client/
│   ├── IGFSSClientGUI.java
│   └── (other client classes)
│
│── model/
│   ├── Member.java
│   ├── OlderCouple.java
│   ├── YoungFamily.java
│   └── Child.java
│
│── net/
│   ├── Request.java
│   ├── Response.java
│   └── RequestType.java
```

---

## ▶️ How to Run the Project (CMD)

### 1. Compile the Source Files

Open **CMD** in the root folder of the project and compile all `.java` files:

```bash
javac server/*.java client/*.java model/*.java net/*.java
```

---

### 2. Start the Server

Run the server from the **server** package:

```bash
java server.IGFSServer
```

You should see a message like:

```
Server is listening on port 8080...
```

---

### 3. Start the Client

In a **new CMD window**, run the client:

```bash
java client.IGFSSClientGUI
```

The **GUI window** will appear for user interaction.

---

### 4. Running Multiple Clients

To run more than one client instance, open additional CMD windows and execute:

```bash
java client.IGFSSClientGUI
```

All clients will connect to the same server.

---

## 🧪 Features Tested

* Registering **Older Couples** with spouse details & years married
* Registering **Young Families** with spouse details & children information
* Viewing **FIDN lists** of all registered members
* Fetching **details of a specific member** using FIDN
* Handling **invalid FIDN lookups** with error messages

---

## 📂 Data Persistence

* Registered **Older Couples** are stored in `older_couples.dat`
* Registered **Young Families** are stored in `young_families.dat`
* Data is serialized and managed by the **FileManager** class

---

<img width="975" height="515" alt="image" src="https://github.com/user-attachments/assets/67a56d9d-526b-470e-9990-63e02013e0dd" />
