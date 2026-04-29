package com.unicom.online.account.kernel;

/* renamed from: com.unicom.online.account.kernel.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31561w extends Exception {

    /* renamed from: a */
    private final int f121123a;

    /* renamed from: b */
    private final String f121124b;

    public C31561w(EnumC31555q enumC31555q) {
        super(enumC31555q.f121118A);
        this.f121123a = Integer.parseInt(enumC31555q.f121119z);
        this.f121124b = enumC31555q.f121118A;
    }

    public C31561w(EnumC31555q enumC31555q, Exception exc) {
        super(enumC31555q.f121118A);
        this.f121123a = Integer.parseInt(enumC31555q.f121119z);
        this.f121124b = enumC31555q.f121118A + " case by : " + exc.getMessage();
    }
}
