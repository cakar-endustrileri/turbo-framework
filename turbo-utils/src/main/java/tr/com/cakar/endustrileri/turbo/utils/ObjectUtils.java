package tr.com.cakar.endustrileri.turbo.utils;

public class ObjectUtils {

    public static boolean isEmpty(Object o){
        return o == null;
    }

    public static boolean isNotEmpty(Object o){
        return o != null;
    }

    public static boolean isEmpty(Object[] arr){
        return arr == null || arr.length == 0;
    }

    public static boolean isNotEmpty(Object[] arr){
        return arr != null && arr.length != 0;
    }
}
