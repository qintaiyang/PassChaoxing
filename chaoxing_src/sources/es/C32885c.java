package es;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32885c {

    /* renamed from: a */
    public static volatile C32885c f126735a = null;

    /* renamed from: b */
    public static final String f126736b = "cxtime";

    /* renamed from: c */
    public static final String f126737c = "cxcid";

    /* renamed from: a */
    public static C32885c m133699a() {
        if (f126735a == null) {
            synchronized (C32885c.class) {
                try {
                    if (f126735a == null) {
                        f126735a = new C32885c();
                    }
                } finally {
                }
            }
        }
        return f126735a;
    }

    /* renamed from: b */
    public String m133700b(@NonNull InterfaceC32884b interfaceC32884b, @NonNull InterfaceC32897o interfaceC32897o, String str, Map<String, String> map) {
        map.put("cxtime", str);
        map.put("cxcid", interfaceC32884b.get());
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String str3 = map.get(str2);
            sb2.append(str2);
            if (str3 == null) {
                str3 = "";
            }
            sb2.append(str3);
        }
        sb2.append(interfaceC32897o.get());
        try {
            return C32899q.m133726b(sb2.toString());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
