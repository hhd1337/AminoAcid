package domain;

public class ProteinSequence {

    private final String sequence; // 예: "MDAQWEFG"

    private ProteinSequence(String sequence) {
        this.sequence = sequence;
    }

    public static ProteinSequence of(String raw) {
        String trimmed = raw.replaceAll("\\s+", ""); // 공백 제거
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Protein sequence is empty");
        }
        // 모든 문자가 유효한 아미노산인지 검증
        for (char c : trimmed.toCharArray()) {
            AminoAcid.fromCode(c); // 없으면 예외
        }
        return new ProteinSequence(trimmed);
    }

    public int length() {
        return sequence.length();
    }

    public AminoAcid aminoAcidAt(int index) {
        char c = sequence.charAt(index);
        return AminoAcid.fromCode(c);
    }

    public String getSequence() {
        return sequence;
    }
}

