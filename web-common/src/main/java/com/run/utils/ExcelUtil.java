package com.run.utils;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.SneakyThrows;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.util.FileCopyUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * poi版本 4.1.1
 * CSVPrinter版本 1.8
 */
public class ExcelUtil {

    static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 数据导出
     *
     * @param params    参数条件
     * @param pojoClass 实体对象
     * @param server    导出数据查询
     */
    public static void PoiExcel(HttpServletResponse response, Map<String, Object> params, String fileName, Class<?> pojoClass, MyExcelExportServer server) {
        //判断是否为导出全部,为导出全部时调分页数量
        if (!StrUtil.isEmptyIfStr(params.get("exportType")) && params.get("exportType").toString().equals("1")) {
            IPage iPage = server.selectListForExcelExport(params, 1);
            long total = iPage.getTotal();
            if (total < 200) {
                params.put("size", 50);
            } else if (total < 800) {
                params.put("size", 200);
            } else if (total < 4000) {
                params.put("size", 1000);
            } else {
                params.put("size", 2000);
            }
            params.put("current", 1);
        }
        params.put("current", 1);//如果要做导出当前页，需要把这行删除 从前端传进来
        //判断导出文件类型
        if (!StrUtil.isEmptyIfStr(params.get("bookType")) && params.get("bookType").toString().equals("xlsx")) {
            //导出excel
            exportBigExcel(response, params, fileName, pojoClass, server);
        } else {
            //导出csv
            exportCsv(response, params, fileName, pojoClass, server);
        }
    }

    /**
     * 导出excel-分页查询数据
     *
     * @param response
     * @param params
     * @param fileName
     * @param entityClass
     * @param server
     */
    @SneakyThrows
    public static void exportBigExcel(HttpServletResponse response, Map<String, Object> params, String fileName, Class<?> entityClass, MyExcelExportServer server) {
        //这样表示SXSSFWorkbook只会保留100条数据在内存中，其它的数据都会写到磁盘里，这样的话占用的内存就会很少
        SXSSFWorkbook workbook = new SXSSFWorkbook(100);
        //创建Excel的sheet
        SXSSFSheet sheet = workbook.createSheet(fileName);
        //自适用宽度
        sheet.trackAllColumnsForAutoSizing();
        //设置表头信息
        workbookExcelHeader(sheet, entityClass);
        //从list取第一行到最后一行的内容并放到对应的Excel里，若记录里某字段值没有会有问题
        int rowNum = 1;//行数
        int page = (int) params.get("current");//当前页数
        int var6 = page + 1;

        for (List list = server.selectListForExcelExport(params, page).getRecords(); list != null && list.size() > 0; list = server.selectListForExcelExport(params, var6++).getRecords()) {
            for (Object data : list) {
                Object entity = BeanCopyUtil.properties(data, entityClass);
                SXSSFRow row = sheet.createRow(rowNum);//创建sheet的第rownum+1行
                int n = 0;//列数
                Map<String, Object> map = BeanUtil.beanToMap(entity);
                for (String key : map.keySet()) {
                    row.createCell(n).setCellValue(map.get(key) != null ? map.get(key).toString() : "");
                    n++;
                }
                rowNum++;
            }
            //判断是否为只导出当前有页面 0为当前页，1为全部
            if (!StrUtil.isEmptyIfStr(params.get("exportType")) && params.get("exportType").toString().equals("0")) {
                break;
            }
        }
        //输出文件
        try (OutputStream out = response.getOutputStream();) {
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
            workbook.write(out);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        } finally {
            workbook.close();
        }

    }

    //设置表头信息
    private static SXSSFSheet workbookExcelHeader(SXSSFSheet sheet, Class<?> entityClass) {
        int n = 0;
        //获取属性
        Field[] fields = entityClass.getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            //获取属性上注解
            Excel annotation = field.getAnnotation(Excel.class);
            //列名
            String name = annotation.name();
            SXSSFRow first = sheet.createRow(0);//创建sheet的第一行
            //设置列名名称
            first.createCell(n).setCellValue(name);
            //设置列宽度
            double width = annotation.width();
            if (width != 0) {
                sheet.setColumnWidth(i, (int) width);
            }

            n++;
        }
        return sheet;
    }

    /**
     * 导出csv-分页查询数据
     *
     * @param response
     * @param params
     * @param fileName
     * @param entityClass
     * @param server
     */
    @SneakyThrows
    public static void exportCsv(HttpServletResponse response, Map<String, Object> params, String fileName, Class<?> entityClass, MyExcelExportServer server) {
        //使用临时文件
        File file = File.createTempFile(fileName, ".csv");
        FileWriter writer = null;
        CSVPrinter printer = null;
        FileInputStream inputStream = null;
        try (OutputStream out = response.getOutputStream()) {
            out.write(new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF});//处理中文乱码问题
            writer = new FileWriter(file);
            printer = CSVFormat.EXCEL.print(writer);
            List<Object> tempList = new ArrayList<>();
            //设置表头
            workbookCsvHeader(printer, entityClass);
            //从list取第一行到最后一行的内容并放到对应的Excel里，若记录里某字段值没有会有问题
            int rowNum = 1;//行数
            int page = (int) params.get("current");//当前页数
            int var6 = page + 1;

            for (List list = server.selectListForExcelExport(params, page).getRecords(); list != null && list.size() > 0; list = server.selectListForExcelExport(params, var6++).getRecords()) {
                for (Object data : list) {
                    Object entity = BeanCopyUtil.properties(data, entityClass);
                    Map<String, Object> map = BeanUtil.beanToMap(entity);
                    for (String key : map.keySet()) {
                        tempList.add(map.get(key) != null ? map.get(key).toString() : "");
                    }
                    //写入数据
                    printer.printRecord(tempList);
                    tempList.clear();
                    rowNum++;
                }
            }
            printer.flush();//必须执行，否则会出现丢失末尾数据的问题
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName + ".csv", "UTF-8"));
            response.setContentType("text/csv");
            inputStream = new FileInputStream(file);
            FileCopyUtils.copy(inputStream, out);
        } finally {
            if (writer != null) {
                writer.close();
            }
            if (printer != null) {
                printer.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            file.delete();
            System.err.println("删除临时文件:" + file.getName());
        }
    }

    @SneakyThrows
    private static CSVPrinter workbookCsvHeader(CSVPrinter printer, Class<?> entityClass) {
        List<Object> tempList = new ArrayList<>();
        //获取属性
        Field[] fields = entityClass.getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            //获取属性上注解
            Excel annotation = field.getAnnotation(Excel.class);
            //列名
            String name = annotation.name();
            tempList.addAll(Collections.singleton(name));
        }
        //写入数据
        printer.printRecord(tempList);
        return printer;
    }

//======================================== 私有方法 ========================================


    private Object getCellValue(Cell cell) {
        CellType cellType = cell.getCellType();
        Object cellValue = null;

        if (cellType == CellType._NONE) {

        } else if (cellType == CellType.NUMERIC) {
            // 数值型
            if (DateUtil.isCellDateFormatted(cell)) {
                // 日期类型
                Date d = cell.getDateCellValue();
                cellValue = dateTimeFormatter.format(LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault()));
            } else {
                double numericCellValue = cell.getNumericCellValue();
                BigDecimal bdVal = new BigDecimal(numericCellValue);
                if ((bdVal + ".0").equals(Double.toString(numericCellValue))) {
                    // 整型
                    cellValue = bdVal;
                } else if (String.valueOf(numericCellValue).contains("E10")) {
                    // 科学记数法
                    cellValue = new BigDecimal(numericCellValue).toPlainString();
                } else {
                    // 浮点型
                    cellValue = numericCellValue;
                }
            }
        } else if (cellType == CellType.STRING) {
            // 字符串型
            cellValue = cell.getStringCellValue();
            if (cellValue != null) {
                cellValue = cellValue.toString().trim();
            }
        } else if (cellType == CellType.FORMULA) {
            // 公式型
        } else if (cellType == CellType.BLANK) {
            // 空值
        } else if (cellType == CellType.BOOLEAN) {
            // 布尔型
            cellValue = cell.getBooleanCellValue();
        } else if (cellType == CellType.ERROR) {
            // 错误
            cellValue = cell.getErrorCellValue();
        }

        return cellValue;
    }


    //======================================== 接口 ========================================
    public interface MyExcelExportServer {

        IPage selectListForExcelExport(Map<String, Object> var1, int page);
    }


}
