package cn.aleestar.utils;

public class CheckUtils {

    public static boolean isNullStr(String... str){
        for(String s : str){
            if(s == null || s == "" || "".equals(s)){
                return true;
            }
        }
        return false;
    }

    public static boolean isNullInt(Integer... nums){
        for(Integer num : nums){
            if(num == null || num == 0){
                return true;
            }
        }
        return false;
    }

    public static boolean isNullArr(Integer... nums){
        if(nums == null || nums.length <= 0){
            return true;
        }
        return false;
    }

}
