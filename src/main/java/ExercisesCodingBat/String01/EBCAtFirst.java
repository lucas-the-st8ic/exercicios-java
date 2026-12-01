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

