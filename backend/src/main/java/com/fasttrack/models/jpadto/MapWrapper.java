package com.fasttrack.models.jpadto;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Setter
@Getter
public class MapWrapper<L,V> {
    private L label;
    private V value;

    public MapWrapper(L label, V value) {
        this.label = label;
        this.value = value;
    }

    public static <L,V> Map<L,V> toMap(List<MapWrapper<L,V>> data){
        Map<L,V> map = new HashMap<>();
        if(data==null) return map;
        for(MapWrapper<L,V> el : data){
            map.put(el.label,el.value);
        }
        return map;
    }
}
