package com.tencent.cloud.stream.tts.core.p444ws;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CommonRequest {
    private Map<String, Object> extendParam;

    public Map<String, Object> getExtendParam() {
        return this.extendParam;
    }

    public void set(String key, Object value) {
        if (this.extendParam == null) {
            this.extendParam = new HashMap();
        }
        this.extendParam.put(key, value);
    }

    public void setExtendParam(Map<String, Object> extendParam) {
        this.extendParam = extendParam;
    }

    public Map<String, Object> toTreeMap() throws SecurityException {
        TreeMap treeMap = new TreeMap();
        for (Field field : getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                if (!field.getName().equals("extendParam") && field.get(this) != null && field.getAnnotation(InterfaceC41491c.class) != null) {
                    treeMap.put(((InterfaceC41491c) field.getAnnotation(InterfaceC41491c.class)).value(), field.get(this));
                }
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            }
        }
        Map<String, Object> map = this.extendParam;
        if (map != null) {
            for (String str : map.keySet()) {
                treeMap.put(str, this.extendParam.get(str));
            }
        }
        return treeMap;
    }
}
