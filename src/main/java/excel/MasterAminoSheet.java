package excel;

import domain.AminoAcid;
import org.apache.poi.ss.usermodel.*;
import java.util.EnumMap;
import java.util.Map;

public class MasterAminoSheet {

    private static final int HEADER_ROW_INDEX = 0;          // "Amino Acid" 행
    private static final int FIRST_PROPERTY_ROW_INDEX = 1;  // "MW(Da)" 행

    private final Sheet sheet;
    private final Map<AminoAcid, Integer> columnIndexByAmino;

    public MasterAminoSheet(Sheet sheet) {
        this.sheet = sheet;
        this.columnIndexByAmino = buildColumnIndexMap(sheet);
    }

    private Map<AminoAcid, Integer> buildColumnIndexMap(Sheet sheet) {
        Map<AminoAcid, Integer> map = new EnumMap<>(AminoAcid.class);
        Row headerRow = sheet.getRow(HEADER_ROW_INDEX); // 첫 행

        for (Cell cell : headerRow) {
            int colIdx = cell.getColumnIndex();
            if (colIdx == 0) continue; // A열은 "Amino Acid" 텍스트

            String text = cell.getStringCellValue().trim();
            if (text.isEmpty()) continue;

            AminoAcid aa = AminoAcid.fromCode(text.charAt(0));
            map.put(aa, colIdx);
        }
        return map;
    }

    public int getLastRowNum() {
        return sheet.getLastRowNum();
    }

    /**
     * A열에 있는 속성 이름(MW, pI, ...)을
     * targetSheet의 targetStartRow부터 targetColIndex에 세로로 복사
     */
    public void copyPropertyNamesTo(Sheet targetSheet, int targetStartRow, int targetColIndex) {
        for (int r = FIRST_PROPERTY_ROW_INDEX; r <= getLastRowNum(); r++) {
            Row srcRow = sheet.getRow(r);
            if (srcRow == null) continue;

            int dstRowIndex = targetStartRow + (r - FIRST_PROPERTY_ROW_INDEX);
            Row dstRow = targetSheet.getRow(dstRowIndex);
            if (dstRow == null) {
                dstRow = targetSheet.createRow(dstRowIndex);
            }

            Cell srcCell = srcRow.getCell(0); // 0열: 속성 이름
            Cell dstCell = dstRow.createCell(targetColIndex);
            copyCellValue(srcCell, dstCell);
        }
    }

    /**
     * 특정 아미노산의 열을 targetSheet의
     * targetStartRow ~ 에 세로로 복사
     */
    public void copyAminoColumnTo(
            AminoAcid aa,
            Sheet targetSheet,
            int targetStartRow,
            int targetColIndex
    ) {
        Integer srcColIndex = columnIndexByAmino.get(aa);
        if (srcColIndex == null) {
            throw new IllegalArgumentException("Column not defined for amino acid: " + aa);
        }

        for (int r = FIRST_PROPERTY_ROW_INDEX; r <= getLastRowNum(); r++) {
            Row srcRow = sheet.getRow(r);
            if (srcRow == null) continue;

            int dstRowIndex = targetStartRow + (r - FIRST_PROPERTY_ROW_INDEX);
            Row dstRow = targetSheet.getRow(dstRowIndex);
            if (dstRow == null) {
                dstRow = targetSheet.createRow(dstRowIndex);
            }

            Cell srcCell = srcRow.getCell(srcColIndex);
            Cell dstCell = dstRow.createCell(targetColIndex);
            copyCellValue(srcCell, dstCell);
        }
    }

    private void copyCellValue(Cell src, Cell dst) {
        if (src == null) {
            dst.setBlank();
            return;
        }

        switch (src.getCellType()) {
            case STRING -> dst.setCellValue(src.getStringCellValue());
            case NUMERIC -> dst.setCellValue(src.getNumericCellValue());
            case BOOLEAN -> dst.setCellValue(src.getBooleanCellValue());
            case FORMULA -> dst.setCellFormula(src.getCellFormula());
            case BLANK -> dst.setBlank();
            default -> dst.setBlank();
        }
    }
}
