/* Given a string, return a string length 2
made of its first 2 chars. If the string length
is less than 2, use '@' for the missing chars.

Dada uma string, retorne uma string de comprimento 2
composta pelos seus 2 primeiros caracteres.
Se o comprimento da string for menor que 2,
utilize '@' para os caracteres que faltam.
*/

void main(String[] args) {
    atFirst("hello"); //→ "he"
    atFirst("hi"); //→ "hi"
    atFirst("h"); //→ "h@"
}

public String atFirst(String string) {
    if (string.isEmpty()) {
        return "@@";
    } else if (string.length() == 1) { // ou < 2, já que o 0 já foi filtrado acima
        return string.concat("@");
    } else {
        return string.substring(0, 2);
    }
}

