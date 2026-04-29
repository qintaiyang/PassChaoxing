package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4366d implements InterfaceC4381s {

    /* renamed from: a */
    private b f9272a = b.NORMAL;

    /* renamed from: a */
    private final C4368f f9273a;

    /* renamed from: a */
    private final C4380r f9274a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.d$b */
    public enum b {
        NORMAL,
        PRE_DISABLE,
        DISABLE
    }

    /* renamed from: a */
    public InterfaceC4371i m11584a() {
        return this.f9272a == b.DISABLE ? this.f9274a : this.f9273a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f9275a;

        static {
            int[] iArr = new int[b.values().length];
            f9275a = iArr;
            try {
                iArr[b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9275a[b.PRE_DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p103l.InterfaceC4381s
    /* renamed from: a */
    public void mo11585a() {
        b bVar;
        int i11 = a.f9275a[this.f9272a.ordinal()];
        if (i11 == 1) {
            bVar = b.PRE_DISABLE;
        } else if (i11 != 2) {
            return;
        } else {
            bVar = b.DISABLE;
        }
        this.f9272a = bVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.p103l.InterfaceC4381s
    /* renamed from: b */
    public void mo11586b() {
        this.f9272a = b.NORMAL;
    }

    /* renamed from: c */
    public void m11587c() {
        this.f9272a = b.NORMAL;
        this.f9274a.m11662a();
    }

    public C4366d(C4326b c4326b, C4385d c4385d) {
        this.f9273a = new C4368f(c4326b, c4385d, this);
        this.f9274a = new C4380r(c4326b, c4385d, this);
    }
}
