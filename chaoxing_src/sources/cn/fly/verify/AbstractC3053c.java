package cn.fly.verify;

import cn.fly.verify.common.exception.VerifyException;

/* renamed from: cn.fly.verify.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3053c<T> {

    /* renamed from: a */
    private T f4809a;

    /* renamed from: b */
    private Throwable f4810b;

    /* renamed from: d */
    public abstract T mo5470d() throws VerifyException;

    /* renamed from: b */
    public T m5481b() {
        return this.f4809a;
    }

    /* renamed from: c */
    public Throwable m5482c() {
        return this.f4810b;
    }

    /* renamed from: a */
    public T m5480a() {
        try {
            this.f4809a = mo5470d();
        } catch (VerifyException e10) {
            this.f4810b = e10;
        }
        return this.f4809a;
    }
}
