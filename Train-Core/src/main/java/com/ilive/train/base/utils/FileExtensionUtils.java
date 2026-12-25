package com.ilive.train.base.utils;
import java.util.Arrays;
import java.util.List;

/**
 * 文件类型判断工具类 - 支持Excel、PDF、Word、TXT、图片文件
 */
public class FileExtensionUtils {

    // Excel文件后缀
    private static final List<String> EXCEL_EXTENSIONS = Arrays.asList(
        "xls", "xlsx", "xlsm", "xlsb"
    );

    // Word文件后缀
    private static final List<String> WORD_EXTENSIONS = Arrays.asList(
        "doc", "docx", "dot", "dotx"
    );

    // PDF文件后缀
    private static final List<String> PDF_EXTENSIONS = Arrays.asList(
        "pdf"
    );

    // TXT文件后缀
    private static final List<String> TXT_EXTENSIONS = Arrays.asList(
        "txt"
    );

    // 图片文件后缀
    private static final List<String> IMAGE_EXTENSIONS = Arrays.asList(
        "jpg", "jpeg", "png", "gif", "bmp", "webp", "tiff", "svg"
    );

    /**
     * 判断文件URL是否为Excel文件
     * @param fileUrl 文件URL
     * @return 是否为Excel文件
     */
    public static boolean isExcelFile(String fileUrl) {
        return isFileType(fileUrl, EXCEL_EXTENSIONS);
    }

    /**
     * 判断文件URL是否为Word文件
     * @param fileUrl 文件URL
     * @return 是否为Word文件
     */
    public static boolean isWordFile(String fileUrl) {
        return isFileType(fileUrl, WORD_EXTENSIONS);
    }

    /**
     * 判断文件URL是否为PDF文件
     * @param fileUrl 文件URL
     * @return 是否为PDF文件
     */
    public static boolean isPdfFile(String fileUrl) {
        return isFileType(fileUrl, PDF_EXTENSIONS);
    }

    /**
     * 判断文件URL是否为TXT文件
     * @param fileUrl 文件URL
     * @return 是否为TXT文件
     */
    public static boolean isTxtFile(String fileUrl) {
        return isFileType(fileUrl, TXT_EXTENSIONS);
    }

    /**
     * 判断文件URL是否为图片文件
     * @param fileUrl 文件URL
     * @return 是否为图片文件
     */
    public static boolean isImageFile(String fileUrl) {
        return isFileType(fileUrl, IMAGE_EXTENSIONS);
    }

    /**
     * 判断文件URL是否为目标类型的文件
     * @param fileUrl 文件URL
     * @param extensions 目标文件后缀列表
     * @return 是否为目标类型文件
     */
    private static boolean isFileType(String fileUrl, List<String> extensions) {
        if (fileUrl == null || fileUrl.isEmpty()) {
            return false;
        }

        String extension = getFileExtension(fileUrl).toLowerCase();
        return extensions.contains(extension);
    }

    /**
     * 从文件URL中提取文件后缀
     * @param fileUrl 文件URL
     * @return 文件后缀（不包含点号）
     */
    public static String getFileExtension(String fileUrl) {
        if (fileUrl == null || fileUrl.isEmpty()) {
            return "";
        }

        // 获取最后一个斜杠后的文件名部分
        String fileName = fileUrl.substring(fileUrl.lastIndexOf('/') + 1);

        // 获取问号前的部分（去除查询参数）
        if (fileName.contains("?")) {
            fileName = fileName.substring(0, fileName.indexOf('?'));
        }

        // 获取文件后缀
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1);
        }

        return "";
    }

    /**
     * 获取文件类型枚举
     * @param fileUrl 文件URL
     * @return 文件类型
     */
    public static FileType getFileType(String fileUrl) {
        if (isExcelFile(fileUrl)) {
            return FileType.EXCEL;
        } else if (isWordFile(fileUrl)) {
            return FileType.WORD;
        } else if (isPdfFile(fileUrl)) {
            return FileType.PDF;
        } else if (isTxtFile(fileUrl)) {
            return FileType.TXT;
        } else if (isImageFile(fileUrl)) {
            return FileType.IMAGE;
        } else {
            return FileType.OTHER;
        }
    }

    /**
     * 判断是否为支持的文件类型（Excel、PDF、Word、TXT、图片）
     * @param fileUrl 文件URL
     * @return 是否为支持的文件类型
     */
    public static boolean isSupportedFileType(String fileUrl) {
        FileType fileType = getFileType(fileUrl);
        return fileType != FileType.OTHER && fileType!=FileType.IMAGE;
    }

    /**
     * 文件类型枚举
     */
    public enum FileType {
        EXCEL("excel"),
        WORD("word"),
        PDF("pdf"),
        TXT("txt"),
        IMAGE("image"),
        OTHER("other");

        private final String type;

        FileType(String type) {
            this.type = type;
        }

        public String getType() {
            return type;
        }
    }
}
