package com.chaoxing.mobile.chat.util;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10023k {

    /* renamed from: a */
    public static final Map<String, SimpleDateFormat> f33520a = new HashMap();

    /* renamed from: a */
    public static SimpleDateFormat m38261a(String format) {
        Map<String, SimpleDateFormat> map = f33520a;
        if (!map.containsKey(format)) {
            synchronized (map) {
                try {
                    if (!map.containsKey(format)) {
                        map.put(format, new SimpleDateFormat(format));
                    }
                } finally {
                }
            }
        }
        return map.get(format);
    }
}
