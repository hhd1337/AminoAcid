package domain;

public enum AminoAcid {
    A('A'),
    R('R'),
    N('N'),
    D('D'),
    C('C'),
    Q('Q'),
    E('E'),
    G('G'),
    H('H'),
    I('I'),
    L('L'),
    K('K'),
    M('M'),
    F('F'),
    P('P'),
    S('S'),
    T('T'),
    W('W'),
    Y('Y'),
    V('V');

    private final char code;

    AminoAcid(char code) {
        this.code = code;
    }

    public char getCode() {
        return code;
    }

    public static AminoAcid fromCode(char c) {
        char upper = Character.toUpperCase(c);
        for (AminoAcid aa : values()) {
            if (aa.code == upper) {
                return aa;
            }
        }
        throw new IllegalArgumentException("Unknown amino acid code: " + c);
    }
}

