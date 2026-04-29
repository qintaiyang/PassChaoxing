package com.umeng.message.proguard;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.g5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31104g5 {

    /* renamed from: a */
    public static final ConcurrentHashMap f119919a = new ConcurrentHashMap(8);

    /* renamed from: a */
    public static AbstractC31103g4 m126733a(EnumC31232s1 enumC31232s1) {
        AbstractC31103g4 c31106g7;
        ConcurrentHashMap concurrentHashMap = f119919a;
        AbstractC31103g4 abstractC31103g4 = (AbstractC31103g4) concurrentHashMap.get(enumC31232s1);
        if (abstractC31103g4 != null) {
            return abstractC31103g4;
        }
        synchronized (concurrentHashMap) {
            try {
                c31106g7 = (AbstractC31103g4) concurrentHashMap.get(enumC31232s1);
                if (c31106g7 == null) {
                    c31106g7 = new C31106g7(enumC31232s1);
                    concurrentHashMap.put(enumC31232s1, c31106g7);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c31106g7;
    }
}
