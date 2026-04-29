package com.baidu.p088b.p089a;

import com.baidu.p088b.p091c.p092a.C4069c;
import com.baidu.p088b.p091c.p092a.C4073g;
import java.lang.reflect.Method;

/* renamed from: com.baidu.b.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4051e {

    /* renamed from: com.baidu.b.a.e$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(Throwable th) {
            super(th);
        }
    }

    /* renamed from: a */
    public static String m9103a(byte[] bArr) throws Exception {
        byte[] bArrM9213a = C4073g.m9213a();
        return new String(C4069c.m9197a(bArrM9213a, bArrM9213a, bArr));
    }

    /* renamed from: a */
    public static Method m9104a(Class cls, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
