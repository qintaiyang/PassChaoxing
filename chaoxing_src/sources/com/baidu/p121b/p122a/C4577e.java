package com.baidu.p121b.p122a;

import com.baidu.p121b.p124c.p125a.C4595c;
import com.baidu.p121b.p124c.p125a.C4599g;
import java.lang.reflect.Method;

/* renamed from: com.baidu.b.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4577e {

    /* renamed from: com.baidu.b.a.e$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(Throwable th2) {
            super(th2);
        }
    }

    /* renamed from: a */
    public static String m12384a(byte[] bArr) throws Exception {
        byte[] bArrM12494a = C4599g.m12494a();
        return new String(C4595c.m12478a(bArrM12494a, bArrM12494a, bArr));
    }

    /* renamed from: a */
    public static Method m12385a(Class cls, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
