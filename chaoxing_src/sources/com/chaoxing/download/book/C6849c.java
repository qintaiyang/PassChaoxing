package com.chaoxing.download.book;

import com.chaoxing.pathserver.AbstractHandlerC23484a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.book.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6849c {

    /* renamed from: a */
    public static Map<String, AbstractHandlerC23484a> f21455a = new HashMap();

    /* renamed from: a */
    public static boolean m25074a(String id2) {
        return f21455a.containsKey(id2);
    }

    /* renamed from: b */
    public static AbstractHandlerC23484a m25075b(String id2) {
        return f21455a.get(id2);
    }

    /* renamed from: c */
    public static void m25076c(String id2, AbstractHandlerC23484a pathRequtest) {
        f21455a.put(id2, pathRequtest);
    }

    /* renamed from: d */
    public static AbstractHandlerC23484a m25077d(String id2) {
        return f21455a.remove(id2);
    }
}
