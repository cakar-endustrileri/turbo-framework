package tr.com.cakar.endustrileri.turbo.utils;

import java.util.*;

public class StreamUtils {

    public static <K,V> Map<K, List<V>> groupBy(Collection<V> collection, Value2KeyFunction<K,V> function){
        Map<K,List<V>> result = new HashMap<>();
        for(V value : collection){
            K key = function.toKey(value);
            if(!result.containsKey(key)){
                result.put(key,new ArrayList<>());
            }
            result.get(key).add(value);
        }
        return result;
    }

    public static <K,V> Map<K,V> mappedBy(Collection<V> collection, Value2KeyFunction<K,V> function){
        Map<K,V> result = new HashMap<>();
        for(V value : collection){
            result.put(function.toKey(value),value);
        }
        return result;
    }


    public interface Value2KeyFunction<K,V> {
        K toKey(V v);
    }
}
