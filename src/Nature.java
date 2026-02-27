public enum Nature {
    HARDY("Fuerte", null, null),
    BOLD("Osada", "baseDefense", "baseAttack"),
    MODEST("Modesta", "baseSpecialAttack", "baseAttack"),
    CALM("Serena", "baseSpecialDefense", "baseAttack"),
    TIMID("Miedosa", "baseSpeed", "baseAttack"),
    LONELY("Huraña", "baseAttack", "baseDefense"),
    DOCILE("Docil", null, null),
    MILD("Afable", "baseSpecialAttack", "baseDefense"),
    GENTLE("Amable", "baseSpecialDefense", "baseDefense"),
    HASTY("Activa", "baseSpeed", "baseDefense"),
    ADAMANT("Firme", "baseAttack", "baseSpecialAttack"),
    IMPISH("Agitada", "baseDefense", "baseSpecialAttack"),
    BASHFUL("Tímida", null, null),
    CAREFUL("Cauta", "baseSpecialDefense", "baseSpecialAttack"),
    JOLLY("Alegre", "baseSpeed", "baseSpecialAttack"),
    NAUGHTY("Pícara", "baseAttack", "baseSpecialDefense"),
    LAX("Floja", "baseDefense", "baseSpecialDefense"),
    RASH("Alocada", "baseSpecialAttack", "baseSpecialDefense"),
    QUIRKY("Rara", null, null),
    NAIVE("Ingenua", "baseSpeed", "baseSpecialDefense"),
    BRAVE("Audaz", "baseAttack", "baseSpeed"),
    RELAXED("Plácida", "baseDefense", "baseSpeed"),
    QUIET("Mansa", "baseSpecialAttack", "baseSpeed"),
    SASSY("Grosera", "baseSpecialDefense", "baseSpeed"),
    SERIOUS("Seria", null, null);

    public final String spanishName;
    public final String upStat;
    public final String downStat;

    Nature(String spanishName, String upStat, String downStat) {
        this.spanishName = spanishName;
        this.upStat = upStat;
        this.downStat = downStat;
    }
}