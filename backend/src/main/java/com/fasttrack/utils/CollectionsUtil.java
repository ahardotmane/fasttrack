package com.fasttrack.utils;

import lombok.experimental.UtilityClass;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Collections.emptyList;


@UtilityClass
public class CollectionsUtil {
    public static <T> List<T> getDiff(List<T> original,List<T> desired){
        if(isEmpty(original)) return emptyList();
        if(isEmpty(desired)) return original;
        return original
                .stream()
                .filter(e->!desired.contains(e))
                .collect(Collectors.toList());
    }

    public static boolean hasSameSize(Collection<?> collection1,Collection<?> collection2){
        return getSize(collection1).equals(getSize(collection2));
    }

    public static Integer getSize(Collection<?> collection){
        return collection==null?0:collection.size();
    }
    
    public static <T> Set<T> setOf(T ...args)
    {
        Set<T> instance = new HashSet<>();
        Collections.addAll(instance, args);
        return instance;
    }

    public static <T> List<T> toList(Set<T> list){
        return new ArrayList<>(list);
    }

    public static <T> List<T> listOf(T ...args)
    {
        List<T> instance = new ArrayList<>();
        Collections.addAll(instance, args);
        return instance;
    }

    public static <T> Map<T,T> mapOf(T... args)
    {
        Map<T,T> map = new HashMap<>();
        if(args.length%2==1)
            throw new IllegalArgumentException("Argument should be even number");
        for(int i=0;i< args.length;i+=2)
        {
            map.put(args[i],args[i+1]);
        }
        return map;
    }

    public static Map<String,Object> mapOfObject(Object... args){
        Map<String,Object> map = new HashMap<>();
        if(args.length%2==1)
            throw new IllegalArgumentException("Argument should be even number");
        for(int i=0;i< args.length;i+=2)
        {
            if(args[i]==null) continue;
            map.put(args[i].toString(),args[i+1]);
        }
        return map;
    }


    public static Map<String,Long> fillZero(Map<String,Long> data, List<String> keys)
    {
        for(String cm : keys)
            if(!data.containsKey(cm))
                data.put(cm,0l);
        return data;
    }

    public static <T> Stream<T> streamOf(Collection<T>... lists)
    {
        List<T> global = new ArrayList<>();
        for(Collection<T> list : lists)
            global.addAll(list);
        return global
                .stream();
    }

    public static <T> List<T> append(List<T>... lists)
    {
        List<T> global = new ArrayList<>();
        for(Collection<T> list : lists)
        {
            if(list!=null)
                global.addAll(list);
        }
        return global;
    }

    public static boolean isEmpty(Collection<?> collection){
        return collection==null||collection.isEmpty();
    }

    public static boolean isEmpty(Map<?,?> map){
        return map==null||map.isEmpty();
    }

    public static boolean isNotEmpty(Collection<?> collection){
        return !isEmpty(collection);
    }

    public static boolean hasUserRoles(String[] roles, Set<String> userRoles) {
		if(roles != null && userRoles != null) {
			for (String role : roles) {
				if (userRoles.contains(role)) {
					return true;
				}
			}
		}
		return false;
	}

    public static <T> Set<T> toSet(Collection<T> collection){
        if(collection==null) return null;
        return collection.stream().collect(Collectors.toSet());
    }
}
