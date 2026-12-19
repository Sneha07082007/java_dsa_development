# 01 - Java Basics (Revision Notes)

Is folder mein Java ke basic concepts, GeeksforGeeks (GFG) ke questions, aur mere practice programs hain. Ye file quick revision ke liye hai taaki baar-baar Google na karna pade.

---

## 1. Is Topic Mein Kya Seekha?
- Basic Java program ka structure (`class`, `main` method)
- Variables aur 8 primitive data types
- User se input lena (`Scanner` aur `BufferedReader`)
- Operators aur type casting (ek data type ko dusre mein badalna)
- Case-sensitivity ka dhyan rakhna (jaise `nextFloat()` mein `F` capital hota hai)

---

## 2. Variables & Data Types

**Variable** memory mein ek naam wala container hai jismein hum data store karte hain. Java ek case-sensitive language hai aur har variable ka data type pehle batana padta hai.

| Data Type | Size | Default Value | Use / Example |
| :--- | :--- | :--- | :--- |
| `byte` | 1 byte | `0` | Chhote numbers (`-128` to `127`) |
| `short` | 2 bytes | `0` | Medium-small integers |
| `int` | 4 bytes | `0` | Normal integers (`int age = 19;`) |
| `long` | 8 bytes | `0L` | Bade integers, peeche `L` lagana zaroori hai (`long n = 100000L;`) |
| `float` | 4 bytes | `0.0f` | Decimal numbers, peeche `f` lagana zaroori hai (`float pi = 3.14f;`) |
| `double` | 8 bytes | `0.0d` | Zyada precision wale decimal numbers (`double d = 99.99;`) |
| `char` | 2 bytes | `'\u0000'` | Single character, single quotes mein (`char ch = 'A';`) |
| `boolean` | 1 bit | `false` | Sirf `true` ya `false` |

---

## 3. Input & Output Syntax

### Output print karna
- `System.out.print("Hello");` - same line mein print karega
- `System.out.println("Hello");` - print karke nayi line par jayega

### Scanner se Input lena
```java
import java.util.Scanner;
Scanner sc = new Scanner(System.in);

Type             syntax                   Dhyan rakhein 
int              sc.nextInt();            I capital 
float            sc.nextFloat();          F capital (nextfloat() galat hai)
double           sc.nextDouble();         D capital
long             sc.nextLong();           L capital
boolean          sc.nextBoolean();        B capital
String(word)     sc.next();               Space aate hi ruk jata hai 
String(line)     sc.nextLine();           L capital
char             sc.next().charAt(0);     Seedha nextChar() nahi hota

Tip: nextInt() ke turant baad nextLine() use karna ho, toh pehle ek extra sc.nextLine(); likhein.

B. BufferedReader
import java.io.*;
// main method ke aage `throws IOException` lagayein
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
String s = br.readLine();
int n = Integer.parseInt(br.readLine());
```
---

#### 4. Operators

| Category | Operators | Kaam |
| :--- | :--- | :--- |
| Arithmetic | `+`, `-`, `*`, `/`, `%` | Math calculation (`%` remainder deta hai) |
| Relational | `==`, `!=`, `>`, `<`, `>=`, `<=` | Compare karna (`true` ya `false`) |
| Logical | `&&`, `\|\|`, `!` | Conditions jodna (AND, OR, NOT) |
| Assignment | `=`, `+=`, `-=`, `*=`, `/=` | Value store/update karna |
| Unary | `++`, `--` | Value ko 1 badhana ya ghatana |

##### 5.Type Casting

Widening (Automatic): Chhote type se bada type apne aap convert ho jata hai (int se double).

int a = 10;

double b = a; // 10.0

Narrowing (Manual): Bade type ko chhote type mein khud convert karna padta hai, ismein decimal part kat jata hai.

double x = 9.78; 

int y = (int) x; // 9

###### 6.Mere Programs 
GeeksforGeeks (gfg_platform/)

 Gfg_01_PrintHelloWorld.java - basic output print karna

 Gfg_02_TakeInputBufferedReader.java - BufferedReader se input lena

Lecture Notes / Practice (lecture_notes/)

 P01_SwapNumbers.java - do numbers ko swap karna

 P02_Sum.java - do numbers ka sum nikalna

 P03_CheckEvenOdd.java - number even hai ya odd check karna

 P04_GreeingMessage.java - user ke naam ke saath greeting message print karna

 P06_CheckVowelConsonantAlpha.java - character vowel, consonant ya alphabet check karna