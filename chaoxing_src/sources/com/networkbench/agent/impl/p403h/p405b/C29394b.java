package com.networkbench.agent.impl.p403h.p405b;

import com.networkbench.agent.impl.util.Logger;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29394b {

    /* renamed from: a */
    private static final String f111049a = "NBSAgent.NBSWindowParser";

    /* renamed from: b */
    private Object f111050b;

    public C29394b(Object obj) {
        this.f111050b = m118327a(obj, "mGlobal");
    }

    /* renamed from: a */
    private Object m118327a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e11) {
            Logger.error(f111049a, "get mGlobal failed", e11);
            return null;
        }
    }
}
