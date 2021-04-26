package cn.alees.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CommonUtils {

    /**
     * 将原来的文件名拼接上时间日期
     * @param fileName
     * @return
     */
    public static String format(String fileName){
        StringBuffer sb = new StringBuffer(fileName);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss");
        return sb.replace(sb.indexOf("."), sb.indexOf(".") + 1, sdf.format(new Date()) + ".").toString();
    }

    public static String getString(String s){
        return getString(s, "");
    }

    public static String getString(String s, String defval) {
        if (isEmpty(s)) {
            return (defval);
        }
        return (s.trim());
    }

    public static boolean isEmpty(Object object) {
        if (object == null) {
            return (true);
        }
        if ("".equals(object)) {
            return (true);
        }
        if ("null".equals(object)) {
            return (true);
        }
        return (false);
    }

}
