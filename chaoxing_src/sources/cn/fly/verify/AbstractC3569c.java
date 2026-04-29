package cn.fly.verify;

import cn.fly.verify.common.exception.VerifyException;

/* renamed from: cn.fly.verify.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3569c<T> {

    /* renamed from: a */
    private T f6516a;

    /* renamed from: b */
    private Throwable f6517b;

    /* renamed from: d */
    public abstract T mo8761d() throws VerifyException;

    /* renamed from: b */
    public T m8772b() {
        return this.f6516a;
    }

    /* renamed from: c */
    public Throwable m8773c() {
        return this.f6517b;
    }

    /* renamed from: a */
    public T m8771a() {
        try {
            this.f6516a = mo8761d();
        } catch (VerifyException e11) {
            this.f6517b = e11;
        }
        return this.f6516a;
    }
}
