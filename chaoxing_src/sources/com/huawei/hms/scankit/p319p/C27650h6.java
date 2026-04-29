package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27650h6 {

    /* renamed from: a */
    private EnumC27774u4 f104238a;

    /* renamed from: b */
    private EnumC27587b3 f104239b;

    /* renamed from: c */
    private C27592b8 f104240c;

    /* renamed from: d */
    private int f104241d = -1;

    /* renamed from: e */
    private C27594c0 f104242e;

    /* renamed from: a */
    public static boolean m111412a(int i11) {
        return i11 >= 0 && i11 < 8;
    }

    /* renamed from: a */
    public C27594c0 m111413a() {
        return this.f104242e;
    }

    /* renamed from: b */
    public void m111418b(int i11) {
        this.f104241d = i11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f104238a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f104239b);
        sb2.append("\n version: ");
        sb2.append(this.f104240c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f104241d);
        sb2.append(">>\n");
        return sb2.toString();
    }

    /* renamed from: a */
    public void m111417a(EnumC27774u4 enumC27774u4) {
        this.f104238a = enumC27774u4;
    }

    /* renamed from: a */
    public void m111414a(EnumC27587b3 enumC27587b3) {
        this.f104239b = enumC27587b3;
    }

    /* renamed from: a */
    public void m111415a(C27592b8 c27592b8) {
        this.f104240c = c27592b8;
    }

    /* renamed from: a */
    public void m111416a(C27594c0 c27594c0) {
        this.f104242e = c27594c0;
    }
}
