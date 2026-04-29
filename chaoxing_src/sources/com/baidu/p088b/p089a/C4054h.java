package com.baidu.p088b.p089a;

import com.baidu.p088b.p089a.C4051e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.baidu.b.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4054h extends AbstractC4053g {

    /* renamed from: f */
    private a f8265f;

    /* renamed from: com.baidu.b.a.h$a */
    public static class a {

        /* renamed from: a */
        private Class f8266a;

        /* renamed from: b */
        private Method f8267b;

        /* renamed from: c */
        private Method f8268c;

        private a() {
            m9114a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public long m9112a(Object obj) throws C4051e.a {
            try {
                return ((Long) this.f8268c.invoke(obj, null)).longValue();
            } catch (Exception unused) {
                throw new C4051e.a("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public Object m9117b() throws Exception {
            return this.f8266a.newInstance();
        }

        /* renamed from: a */
        private void m9114a() {
            try {
                this.f8266a = Class.forName(C4051e.m9103a(C4050d.m9095a()), true, Object.class.getClassLoader());
                String strM9103a = C4051e.m9103a(C4050d.m9096b());
                Class cls = this.f8266a;
                Class cls2 = Integer.TYPE;
                this.f8267b = C4051e.m9104a(cls, strM9103a, new Class[]{byte[].class, cls2, cls2});
                this.f8268c = C4051e.m9104a(this.f8266a, C4051e.m9103a(C4050d.m9097c()), null);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m9116a(Object obj, byte[] bArr, int i9, int i10) throws IllegalAccessException, IllegalArgumentException, C4051e.a, InvocationTargetException {
            try {
                this.f8267b.invoke(obj, bArr, Integer.valueOf(i9), Integer.valueOf(i10));
            } catch (Exception unused) {
                throw new C4051e.a("");
            }
        }
    }

    @Override // com.baidu.p088b.p089a.AbstractC4053g
    /* renamed from: a */
    public C4048b mo9108a(byte[] bArr, int i9, int i10) {
        long jM9112a;
        try {
            Object objM9117b = this.f8265f.m9117b();
            this.f8265f.m9116a(objM9117b, bArr, i9, i10);
            jM9112a = this.f8265f.m9112a(objM9117b);
        } catch (Exception unused) {
            jM9112a = 4294967295L;
        }
        return C4048b.m9067a(new long[]{jM9112a});
    }

    public C4054h(int i9, int i10) {
        this.f8260a = 1099511627775L;
        this.f8261b = 4;
        this.f8262c = 32;
        this.f8263d = i9;
        this.f8264e = i10;
        this.f8265f = new a();
    }
}
