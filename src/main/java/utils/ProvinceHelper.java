package utils;

import java.text.Normalizer;
import java.util.regex.Pattern;

/**
 * Chuyển đổi tên tỉnh thành Việt Nam sang các định dạng dùng cho hệ thống.
 * Ví dụ: "Hà Nội" -> "ha_noi" (mã đơn vị), "hanoi" (email)
 */
public class ProvinceHelper {

    /**
     * Chuyển tên tỉnh thành sang định dạng slug (ha_noi)
     * Dùng cho Mã đơn vị
     */
    public static String toUnitCode(String provinceName) {
        if (provinceName == null || provinceName.isEmpty()) return "";
        String normalized = removeVietnameseTones(provinceName.trim());
        return normalized.toLowerCase().replaceAll("\\s+", "_");
    }

    /**
     * Chuyển tên tỉnh thành sang định dạng email (hanoi)
     * Dùng cho sokhcn@hanoi.gov.vn, admin_hanoi@stm.mst.gov.vn
     */
    public static String toEmailPart(String provinceName) {
        if (provinceName == null || provinceName.isEmpty()) return "";
        String normalized = removeVietnameseTones(provinceName.trim());
        return normalized.toLowerCase().replaceAll("[\\s_]+", "");
    }

    private static String removeVietnameseTones(String str) {
        if (str == null) return "";
        String normalized = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String result = pattern.matcher(normalized).replaceAll("");
        return result.replace("Đ", "D").replace("đ", "d");
    }
}
