package com.ilive.train.base.utils;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

/**
 * Excel操作工具类
 */
@Slf4j
public class ExcelUtils {
    /**
     * 往现有的Workbook中添加一个新的带样式的Sheet
     *
     * @param workbook   已存在的Workbook对象
     * @param headers    表头数组
     * @param data       数据列表 (Object[])
     * @param sheetName  新Sheet的名称
     */
    public static void addStyledSheetToWorkbook(Workbook workbook, String[] headers, List<Object[]> data, String sheetName) {
        try {
            // 创建新的Sheet
            Sheet sheet = workbook.createSheet(sheetName != null ? sheetName : "Sheet" + (workbook.getNumberOfSheets() + 1));

            // 创建样式
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle dataStyle = createDataStyle(workbook);

            // 创建表头行
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // 填充数据行
            for (int i = 0; i < data.size(); i++) {
                Object[] rowData = data.get(i);
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < rowData.length; j++) {
                    Cell cell = row.createCell(j);
                    setCellValue(cell, rowData[j]);
                    cell.setCellStyle(dataStyle);
                }
            }

            // 自动调整列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

        } catch (Exception e) {
            log.error("向Workbook添加新Sheet失败", e);
            throw new RuntimeException("添加Sheet失败", e);
        }
    }

    /**
     * 创建带样式的Excel
     * @param headers 表头数组
     * @param data 数据列表
     * @param sheetName 工作表名称
     * @return Workbook
     */
    public static Workbook createStyledExcel(String[] headers, List<Object[]> data, String sheetName) {
        try {
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet(sheetName != null ? sheetName : "Sheet1");

            // 创建样式
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle dataStyle = createDataStyle(workbook);

            // 创建表头
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // 填充数据
            for (int i = 0; i < data.size(); i++) {
                Object[] rowData = data.get(i);
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < rowData.length; j++) {
                    Cell cell = row.createCell(j);
                    setCellValue(cell, rowData[j]);
                    cell.setCellStyle(dataStyle);
                }
            }

            // 自动调整列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            return workbook;

        } catch (Exception e) {
            log.error("创建Excel失败", e);
            throw new RuntimeException("创建Excel失败", e);
        }
    }

    /**
     * 将对象列表转换为Excel
     * @param dataList 对象列表
     * @param sheetName 工作表名称
     * @param <T> 对象类型
     * @return Workbook
     */
    public static <T> Workbook createExcelFromObjects(List<T> dataList, String sheetName) {
        if (dataList == null || dataList.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try {
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet(sheetName != null ? sheetName : "Sheet1");

            // 获取对象的字段信息
            Class<?> clazz = dataList.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();

            // 创建表头
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = createHeaderStyle(workbook);

            for (int i = 0; i < fields.length; i++) {
                Field field = fields[i];
                field.setAccessible(true);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(getFieldName(field));
                cell.setCellStyle(headerStyle);
            }

            // 填充数据
            CellStyle dataStyle = createDataStyle(workbook);
            for (int i = 0; i < dataList.size(); i++) {
                T obj = dataList.get(i);
                Row row = sheet.createRow(i + 1);

                for (int j = 0; j < fields.length; j++) {
                    Field field = fields[j];
                    field.setAccessible(true);
                    Cell cell = row.createCell(j);

                    try {
                        Object value = field.get(obj);
                        setCellValue(cell, value);
                        cell.setCellStyle(dataStyle);
                    } catch (IllegalAccessException e) {
                        log.warn("获取字段值失败: {}", field.getName(), e);
                        cell.setCellValue("");
                    }
                }
            }

            // 自动调整列宽
            for (int i = 0; i < fields.length; i++) {
                sheet.autoSizeColumn(i);
            }

            return workbook;

        } catch (Exception e) {
            log.error("从对象列表创建Excel失败", e);
            throw new RuntimeException("创建Excel失败", e);
        }
    }

    /**
     * 将Workbook转换为字节数组
     * @param workbook Workbook对象
     * @return 字节数组
     */
    public static byte[] workbookToBytes(Workbook workbook) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            workbook.write(outputStream);
            workbook.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            log.error("Workbook转换字节数组失败", e);
            throw new RuntimeException("Workbook转换失败", e);
        }
    }

    /**
     * 创建表头样式
     */
    public static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }

    /**
     * 创建数据样式
     */
    public static CellStyle createDataStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setWrapText(true);
        return style;
    }

    /**
     * 设置单元格值
     */
    private static void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            cell.setCellValue(value.toString());
        }
    }

    /**
     * 获取字段名称
     */
    private static String getFieldName(Field field) {
        return field.getName();
    }

    /**
     * 合并单元格
     *
     * @param sheet       要操作的Sheet
     * @param firstRow    起始行（0-based）
     * @param lastRow     结束行（0-based）
     * @param firstCol    起始列（0-based）
     * @param lastCol     结束列（0-based）
     */
    public static void mergeCells(Sheet sheet, int firstRow, int lastRow, int firstCol, int lastCol) {
        try {
            // 如果起始和结束位置相同，则不需要合并
            if (firstRow == lastRow && firstCol == lastCol) {
                log.debug("跳过单个单元格的合并: row={}, col={}", firstRow, firstCol);
                return;
            }
            
            // 验证参数合法性
            if (firstRow > lastRow || firstCol > lastCol) {
                log.warn("无效的合并参数: firstRow={}, lastRow={}, firstCol={}, lastCol={}", 
                    firstRow, lastRow, firstCol, lastCol);
                return;
            }
            
            CellRangeAddress region = new CellRangeAddress(firstRow, lastRow, firstCol, lastCol);
            sheet.addMergedRegion(region);
        } catch (Exception e) {
            log.error("合并单元格失败: {} - {}",
                new CellRangeAddress(firstRow, lastRow, firstCol, lastCol), e.getMessage());
            throw new RuntimeException("合并单元格失败", e);
        }
    }

    /**
     * 创建新的Workbook对象
     * @return Workbook实例
     */
    public static Workbook createWorkbook() {
        try {
            return new XSSFWorkbook();
        } catch (Exception e) {
            log.error("创建Workbook失败", e);
            throw new RuntimeException("创建Workbook失败", e);
        }
    }

    /**
     * 创建新的Workbook对象（可指定格式）
     * @param isXlsx true为xlsx格式(.xlsx)，false为xls格式(.xls)
     * @return Workbook实例
     */
    public static Workbook createWorkbook(boolean isXlsx) {
        try {
            if (isXlsx) {
                return new XSSFWorkbook();
            } else {
                return new HSSFWorkbook();
            }
        } catch (Exception e) {
            log.error("创建Workbook失败", e);
            throw new RuntimeException("创建Workbook失败", e);
        }
    }

    /**
     * 根据文件名后缀自动创建对应格式的Workbook
     * @param fileName 文件名
     * @return Workbook实例
     */
    public static Workbook createWorkbookByFileName(String fileName) {
        try {
            if (fileName != null && fileName.toLowerCase().endsWith(".xls")) {
                return new HSSFWorkbook();
            } else {
                return new XSSFWorkbook();
            }
        } catch (Exception e) {
            log.error("根据文件名创建Workbook失败: {}", fileName, e);
            throw new RuntimeException("创建Workbook失败", e);
        }
    }
    /**
     * 往Workbook中添加新的Sheet
     * @param workbook 已存在的Workbook对象
     * @param sheetName Sheet名称
     * @return 新创建的Sheet
     */
    public static Sheet addSheetToWorkbook(Workbook workbook, String sheetName) {
        try {
            if (workbook == null) {
                throw new IllegalArgumentException("Workbook不能为空");
            }

            String name = sheetName != null ? sheetName : "Sheet" + (workbook.getNumberOfSheets() + 1);
            // 确保Sheet名称唯一且符合规范
            name = getValidSheetName(workbook, name);

            return workbook.createSheet(name);
        } catch (Exception e) {
            log.error("添加Sheet失败", e);
            throw new RuntimeException("添加Sheet失败", e);
        }
    }

    /**
     * 往Workbook中添加新的带数据的Sheet
     * @param workbook 已存在的Workbook对象
     * @param headers 表头数组
     * @param data 数据列表
     * @param sheetName Sheet名称
     */
    public static void addDataSheetToWorkbook(Workbook workbook, String[] headers, List<Object[]> data, String sheetName) {
        try {
            if (workbook == null) {
                throw new IllegalArgumentException("Workbook不能为空");
            }
            if (headers == null || data == null) {
                throw new IllegalArgumentException("表头和数据不能为空");
            }

            Sheet sheet = addSheetToWorkbook(workbook, sheetName);

            // 创建样式
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle dataStyle = createDataStyle(workbook);

            // 创建表头行
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // 填充数据行
            for (int i = 0; i < data.size(); i++) {
                Object[] rowData = data.get(i);
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < rowData.length; j++) {
                    Cell cell = row.createCell(j);
                    setCellValue(cell, rowData[j]);
                    cell.setCellStyle(dataStyle);
                }
            }

            // 自动调整列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

        } catch (Exception e) {
            log.error("添加数据Sheet失败", e);
            throw new RuntimeException("添加数据Sheet失败", e);
        }
    }

    /**
     * 往Workbook中添加基于对象列表的Sheet
     * @param workbook 已存在的Workbook对象
     * @param dataList 对象列表
     * @param sheetName Sheet名称
     * @param <T> 对象类型
     */
    public static <T> void addObjectSheetToWorkbook(Workbook workbook, List<T> dataList, String sheetName) {
        if (workbook == null) {
            throw new IllegalArgumentException("Workbook不能为空");
        }
        if (dataList == null || dataList.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try {
            Sheet sheet = addSheetToWorkbook(workbook, sheetName);

            // 获取对象的字段信息
            Class<?> clazz = dataList.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();

            // 创建表头
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = createHeaderStyle(workbook);

            for (int i = 0; i < fields.length; i++) {
                Field field = fields[i];
                field.setAccessible(true);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(getFieldName(field));
                cell.setCellStyle(headerStyle);
            }

            // 填充数据
            CellStyle dataStyle = createDataStyle(workbook);
            for (int i = 0; i < dataList.size(); i++) {
                T obj = dataList.get(i);
                Row row = sheet.createRow(i + 1);

                for (int j = 0; j < fields.length; j++) {
                    Field field = fields[j];
                    field.setAccessible(true);
                    Cell cell = row.createCell(j);

                    try {
                        Object value = field.get(obj);
                        setCellValue(cell, value);
                        cell.setCellStyle(dataStyle);
                    } catch (IllegalAccessException e) {
                        log.warn("获取字段值失败: {}", field.getName(), e);
                        cell.setCellValue("");
                    }
                }
            }

            // 自动调整列宽
            for (int i = 0; i < fields.length; i++) {
                sheet.autoSizeColumn(i);
            }

        } catch (Exception e) {
            log.error("添加对象Sheet失败", e);
            throw new RuntimeException("添加对象Sheet失败", e);
        }
    }

    /**
     * 确保Sheet名称唯一且符合规范
     * @param workbook Workbook对象
     * @param sheetName 建议的Sheet名称
     * @return 合法的Sheet名称
     */
    private static String getValidSheetName(Workbook workbook, String sheetName) {
        // Excel Sheet名称不能超过31个字符
        if (sheetName.length() > 31) {
            sheetName = sheetName.substring(0, 31);
        }

        // 替换非法字符
        sheetName = sheetName.replaceAll("[\\\\/*?\\[\\]]", "_");

        // 确保名称唯一
        String finalName = sheetName;
        int index = 1;
        while (workbook.getSheet(finalName) != null) {
            String suffix = "(" + index + ")";
            if (sheetName.length() + suffix.length() > 31) {
                finalName = sheetName.substring(0, 31 - suffix.length()) + suffix;
            } else {
                finalName = sheetName + suffix;
            }
            index++;
        }

        return finalName;
    }

    /**
     * 往Sheet中添加表头和数据
     * @param sheet 目标Sheet
     * @param headers 表头数组
     * @param data 数据列表
     */
    public static void addDataToSheet(Sheet sheet, String[] headers, List<Object[]> data) {
        try {
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet不能为空");
            }
            if (headers == null || data == null) {
                throw new IllegalArgumentException("表头和数据不能为空");
            }

            Workbook workbook = sheet.getWorkbook();

            // 创建样式
            CellStyle headerStyle = createHeaderStyle(workbook);
            CellStyle dataStyle = createDataStyle(workbook);

            // 创建表头行（如果还没有数据）
            int startRow = 0;
            if (sheet.getLastRowNum() >= 0) {
                startRow = sheet.getLastRowNum() + 1;
            }

            if (startRow == 0) { // 如果是空Sheet，添加表头
                Row headerRow = sheet.createRow(startRow);
                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                    cell.setCellStyle(headerStyle);
                }
                startRow++;
            }

            // 填充数据行
            for (int i = 0; i < data.size(); i++) {
                Object[] rowData = data.get(i);
                Row row = sheet.createRow(startRow + i);
                for (int j = 0; j < rowData.length; j++) {
                    Cell cell = row.createCell(j);
                    setCellValue(cell, rowData[j]);
                    cell.setCellStyle(dataStyle);
                }
            }

            // 自动调整列宽（只在添加表头时调整）
            if (sheet.getLastRowNum() <= data.size() + 1) {
                for (int i = 0; i < headers.length; i++) {
                    sheet.autoSizeColumn(i);
                }
            }

        } catch (Exception e) {
            log.error("往Sheet添加数据失败", e);
            throw new RuntimeException("往Sheet添加数据失败", e);
        }
    }
    /**
     * 往Sheet中添加单行数据并智能设置列宽
     * @param sheet 目标Sheet
     * @param rowData 行数据
     * @param rowIndex 行索引（-1表示追加到末尾）
     */
    public static void addRowToSheet(Sheet sheet, Object[] rowData, int rowIndex) {
        try {
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet不能为空");
            }
            if (rowData == null) {
                throw new IllegalArgumentException("行数据不能为空");
            }

            Workbook workbook = sheet.getWorkbook();
            // 使用新的居中样式
            CellStyle dataStyle = createCenteredDataStyle(workbook);

            int targetRowIndex = rowIndex >= 0 ? rowIndex : sheet.getLastRowNum() + 1;
            Row row = sheet.getRow(targetRowIndex);
            if (row == null) {
                row = sheet.createRow(targetRowIndex);
            }

            for (int i = 0; i < rowData.length; i++) {
                Cell cell = row.getCell(i);
                if (cell == null) {
                    cell = row.createCell(i);
                }
                setCellValue(cell, rowData[i]);
                cell.setCellStyle(dataStyle);

                // 智能设置列宽 - 根据内容长度
                autoSizeColumnWidth(sheet, i, rowData[i]);
            }

        } catch (Exception e) {
            log.error("往Sheet添加行数据失败", e);
            throw new RuntimeException("往Sheet添加行数据失败", e);
        }
    }

    /**
     * 创建居中对齐的数据样式
     * @param workbook 工作簿
     * @return 居中对齐的单元格样式
     */
    private static CellStyle createCenteredDataStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();

        // 设置水平居中
        style.setAlignment(HorizontalAlignment.CENTER);

        // 设置垂直居中
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        // 如果原来有createDataStyle方法，可以复制其中的其他样式设置
        // 例如边框、背景色等样式
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        return style;
    }

    /**
     * 自动调整列宽
     * @param sheet Sheet对象
     * @param columnIndex 列索引
     * @param cellValue 单元格值
     */
    private static void autoSizeColumnWidth(Sheet sheet, int columnIndex, Object cellValue) {
        int columnWidth = sheet.getColumnWidth(columnIndex);

        if (cellValue != null) {
            String valueStr = cellValue.toString();
            // 计算所需宽度（每个字符约256单位，额外增加一些空间）
            int requiredWidth = (valueStr.length() + 5) * 256;

            // 如果当前宽度不够，则调整宽度
            if (requiredWidth > columnWidth) {
                // 设置最大宽度限制，避免过宽
                int maxWidth = 50 * 256; // 最大50个字符宽度
                sheet.setColumnWidth(columnIndex, Math.min(requiredWidth, maxWidth));
            }
        }
    }

    /**
     * 往Sheet中添加基于对象的数据
     * @param sheet 目标Sheet
     * @param dataList 对象列表
     * @param <T> 对象类型
     */
    public static <T> void addObjectDataToSheet(Sheet sheet, List<T> dataList) {
        if (sheet == null) {
            throw new IllegalArgumentException("Sheet不能为空");
        }
        if (dataList == null || dataList.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try {
            Workbook workbook = sheet.getWorkbook();

            // 获取对象的字段信息
            Class<?> clazz = dataList.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();

            // 确定起始行
            int startRow = 0;
            if (sheet.getLastRowNum() >= 0) {
                startRow = sheet.getLastRowNum() + 1;
            }

            // 如果是空Sheet，添加表头
            if (startRow == 0) {
                Row headerRow = sheet.createRow(startRow);
                CellStyle headerStyle = createHeaderStyle(workbook);

                for (int i = 0; i < fields.length; i++) {
                    Field field = fields[i];
                    field.setAccessible(true);
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(getFieldName(field));
                    cell.setCellStyle(headerStyle);
                }
                startRow++;
            }

            // 填充数据
            CellStyle dataStyle = createDataStyle(workbook);
            for (int i = 0; i < dataList.size(); i++) {
                T obj = dataList.get(i);
                Row row = sheet.createRow(startRow + i);

                for (int j = 0; j < fields.length; j++) {
                    Field field = fields[j];
                    field.setAccessible(true);
                    Cell cell = row.createCell(j);

                    try {
                        Object value = field.get(obj);
                        setCellValue(cell, value);
                        cell.setCellStyle(dataStyle);
                    } catch (IllegalAccessException e) {
                        log.warn("获取字段值失败: {}", field.getName(), e);
                        cell.setCellValue("");
                    }
                }
            }

            // 自动调整列宽（只在添加表头时调整）
            if (sheet.getLastRowNum() <= dataList.size() + 1) {
                for (int i = 0; i < fields.length; i++) {
                    sheet.autoSizeColumn(i);
                }
            }

        } catch (Exception e) {
            log.error("往Sheet添加对象数据失败", e);
            throw new RuntimeException("往Sheet添加对象数据失败", e);
        }
    }

    /**
     * 在指定位置设置单元格值
     * @param sheet 目标Sheet
     * @param rowIndex 行索引
     * @param colIndex 列索引
     * @param value 单元格值
     */
    public static void setCellValue(Sheet sheet, int rowIndex, int colIndex, Object value) {
        try {
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet不能为空");
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                row = sheet.createRow(rowIndex);
            }

            Cell cell = row.getCell(colIndex);
            if (cell == null) {
                cell = row.createCell(colIndex);
            }

            setCellValue(cell, value);

            // 应用默认数据样式
            Workbook workbook = sheet.getWorkbook();
            CellStyle dataStyle = createDataStyle(workbook);
            cell.setCellStyle(dataStyle);

        } catch (Exception e) {
            log.error("设置单元格值失败: [{}][{}]", rowIndex, colIndex, e);
            throw new RuntimeException("设置单元格值失败", e);
        }
    }

    /**
     * 在指定位置设置单元格值（可自定义样式）
     * @param sheet 目标Sheet
     * @param rowIndex 行索引
     * @param colIndex 列索引
     * @param value 单元格值
     * @param cellStyle 单元格样式（可为空）
     */
    public static void setCellValue(Sheet sheet, int rowIndex, int colIndex, Object value, CellStyle cellStyle) {
        try {
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet不能为空");
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                row = sheet.createRow(rowIndex);
            }

            Cell cell = row.getCell(colIndex);
            if (cell == null) {
                cell = row.createCell(colIndex);
            }

            setCellValue(cell, value);

            if (cellStyle != null) {
                cell.setCellStyle(cellStyle);
            }

        } catch (Exception e) {
            log.error("设置单元格值失败: [{}][{}]", rowIndex, colIndex, e);
            throw new RuntimeException("设置单元格值失败", e);
        }
    }


}
