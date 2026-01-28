package excel;

import domain.AminoAcid;
import domain.ProteinSequence;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.ss.usermodel.*;

public class ProteinSheetWriter {

    private final MasterAminoSheet master;

    public ProteinSheetWriter(MasterAminoSheet master) {
        this.master = master;
    }

    public Sheet writeProteinSheet(Workbook wb, ProteinSequence sequence, String sheetName) {
        Sheet sheet = wb.createSheet(sheetName);

        // ----- 1. 0행: No. 행 -----
        Row noRow = sheet.createRow(0);
        noRow.createCell(0).setCellValue("No.");
        for (int i = 0; i < sequence.length(); i++) {
            noRow.createCell(i + 1).setCellValue(i + 1); // 1, 2, 3, ...
        }

        // ----- 2. 1행: Sequence 행 -----
        Row seqRow = sheet.createRow(1);
        seqRow.createCell(0).setCellValue("Sequence");
        for (int i = 0; i < sequence.length(); i++) {
            char code = sequence.aminoAcidAt(i).getCode();
            seqRow.createCell(i + 1).setCellValue(String.valueOf(code));
        }

        // ----- 3. 2행부터: 속성 이름 + 각 아미노산 특성 -----
        int propertyStartRow = 2; // 0-based: 엑셀에서 3행에 해당

        // A열: 속성 이름(MW, pI, ...) 복사
        master.copyPropertyNamesTo(sheet, propertyStartRow, 0);

        // B열~: 각 위치 아미노산의 열 복사
        for (int i = 0; i < sequence.length(); i++) {
            AminoAcid aa = sequence.aminoAcidAt(i);
            int targetColIndex = i + 1; // 0=A열(속성), 1부터 서열
            master.copyAminoColumnTo(aa, sheet, propertyStartRow, targetColIndex);
        }

        return sheet;
    }
}

