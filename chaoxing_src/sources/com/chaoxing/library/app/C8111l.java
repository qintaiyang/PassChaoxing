package com.chaoxing.library.app;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8111l {

    /* renamed from: a */
    public static CopyOnWriteArrayList<InterfaceC8110k> f26386a = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static void m31062a(InterfaceC8110k listener) {
        if (listener == null || f26386a.contains(listener)) {
            return;
        }
        f26386a.add(listener);
    }

    /* renamed from: b */
    public static void m31063b() {
        Iterator<InterfaceC8110k> it = f26386a.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo30994a();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m31064c(InterfaceC8110k listener) {
        f26386a.remove(listener);
    }
}
