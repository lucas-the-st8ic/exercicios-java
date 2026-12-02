/* Given 2 strings, a and b, return
a new string made of the first char of a and
the last char of b, so "yo" and "java" yields "ya".
If either string is length 0,
use '@' for its missing char.

Dadas duas strings, a e b, retorne uma nova string
composta pelo primeiro caractere de a e pelo último
caractere de b; por exemplo,
"yo" e "java" resultam em "ya".
Se alguma das strings tiver comprimento 0, utilize '@'
no lugar do caractere ausente.

*/
void main(String[] args) {
    lastChars("last", "chars"); //→ "ls"
    lastChars("yo", "java"); //→ "ya"
    lastChars("hi", ""); //→ "h@"
}

public String lastChars(String firstWord, String secondWord) {
    String a = "";
    String b = "";

    if (firstWord.length() == 0) {
        a = "@";
    } else  {
        a = firstWord.substring(0,1);
    }

    if (secondWord.length() == 0) {
        b = "@";
    } else {
        b = secondWord.substring(secondWord.length() - 1);
    }

    System.out.println(a + b);

    return a + b;
}