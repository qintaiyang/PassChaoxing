package com.baidu.p121b.p122a;

import com.baidu.p121b.p122a.C4577e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.baidu.b.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4580h extends AbstractC4579g {

    /* renamed from: f */
    private a f9992f;

    /* renamed from: com.baidu.b.a.h$a */
    public static class a {

        /* renamed from: a */
        private Class f9993a;

        /* renamed from: b */
        private Method f9994b;

        /* renamed from: c */
        private Method f9995c;

        private a() {
            m12395a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public long m12393a(Object obj) throws C4577e.a {
            try {
                return ((Long) this.f9995c.invoke(obj, null)).longValue();
            } catch (Exception unused) {
                throw new C4577e.a("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public Object m12398b() throws Exception {
            return this.f9993a.newInstance();
        }

        /* renamed from: a */
        private void m12395a() {
            try {
                this.f9993a = Class.forName(C4577e.m12384a(C4576d.m12376a()), true, Object.class.getClassLoader());
                String strM12384a = C4577e.m12384a(C4576d.m12377b());
                Class cls = this.f9993a;
                Class cls2 = Integer.TYPE;
                this.f9994b = C4577e.m12385a(cls, strM12384a, new Class[]{byte[].class, cls2, cls2});
                this.f9995c = C4577e.m12385a(this.f9993a, C4577e.m12384a(C4576d.m12378c()), null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12397a(Object obj, byte[] bArr, int i11, int i12) throws IllegalAccessException, IllegalArgumentException, C4577e.a, InvocationTargetException {
            try {
                this.f9994b.invoke(obj, bArr, Integer.valueOf(i11), Integer.valueOf(i12));
            } catch (Exception unused) {
                throw new C4577e.a("");
            }
        }
    }

    @Override // com.baidu.p121b.p122a.AbstractC4579g
    /* renamed from: a */
    public C4574b mo12389a(byte[] bArr, int i11, int i12) {
        long jM12393a;
        try {
            Object objM12398b = this.f9992f.m12398b();
            this.f9992f.m12397a(objM12398b, bArr, i11, i12);
            jM12393a = this.f9992f.m12393a(objM12398b);
        } catch (Exception unused) {
            jM12393a = 4294967295L;
        }
        return C4574b.m12348a(new long[]{jM12393a});
    }

    public C4580h(int i11, int i12) {
        this.f9987a = 1099511627775L;
        this.f9988b = 4;
        this.f9989c = 32;
        this.f9990d = i11;
        this.f9991e = i12;
        this.f9992f = new a();
    }
}
