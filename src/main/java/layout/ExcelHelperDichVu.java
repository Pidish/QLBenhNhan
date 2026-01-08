/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package layout;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.prefs.InvalidPreferencesFormatException;
import org.apache.poi.ss.usermodel.*;
import com.mycompany.qlbenhnhannoitru.frDichVu;
import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelHelperDichVu {

    public static List<frDichVu.DichVu> docExcel(File file) throws IOException, InvalidPreferencesFormatException {
        List<frDichVu.DichVu> ds = new ArrayList<>();

        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;

            String ma = getCellValueAsString(row.getCell(0));
            String ten = getCellValueAsString(row.getCell(1));
            String mota = getCellValueAsString(row.getCell(2));
            String donGiaStr = getCellValueAsString(row.getCell(3));
            double dongia = Double.parseDouble(donGiaStr);

            ds.add(new frDichVu.DichVu(ma, ten, mota, dongia));
        }

        workbook.close();
        fis.close();

        return ds;
    }
    
    public static void ghiExcel(String filePath, List<frDichVu.DichVu> ds) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("DichVu");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Mã dịch vụ");
        header.createCell(1).setCellValue("Tên dịch vụ");
        header.createCell(2).setCellValue("Mô tả");
        header.createCell(3).setCellValue("Đơn giá");

        int rowNum = 1;
        for (frDichVu.DichVu dv : ds) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(dv.getMaDV());
            row.createCell(1).setCellValue(dv.getTenDV());
            row.createCell(2).setCellValue(dv.getMoTa());
            row.createCell(3).setCellValue(dv.getDonGia());
        }

        FileOutputStream fileOut = new FileOutputStream(filePath);
        workbook.write(fileOut);
        fileOut.close();
        workbook.close();
    }


    // Hàm xử lý an toàn giá trị từ ô Excel
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue()); // nếu cần số thực: cell.getNumericCellValue()
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }
}

