package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3840d implements InterfaceC3855s {

    /* renamed from: a */
    private b f7545a = b.NORMAL;

    /* renamed from: a */
    private final C3842f f7546a;

    /* renamed from: a */
    private final C3854r f7547a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.d$b */
    public enum b {
        NORMAL,
        PRE_DISABLE,
        DISABLE
    }

    /* renamed from: a */
    public InterfaceC3845i m8302a() {
        return this.f7545a == b.DISABLE ? this.f7547a : this.f7546a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f7548a;

        static {
            int[] iArr = new int[b.values().length];
            f7548a = iArr;
            try {
                iArr[b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7548a[b.PRE_DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p070l.InterfaceC3855s
    /* renamed from: a */
    public void mo8303a() {
        b bVar;
        int i9 = a.f7548a[this.f7545a.ordinal()];
        if (i9 == 1) {
            bVar = b.PRE_DISABLE;
        } else if (i9 != 2) {
            return;
        } else {
            bVar = b.DISABLE;
        }
        this.f7545a = bVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.p070l.InterfaceC3855s
    /* renamed from: b */
    public void mo8304b() {
        this.f7545a = b.NORMAL;
    }

    /* renamed from: c */
    public void m8305c() {
        this.f7545a = b.NORMAL;
        this.f7547a.m8380a();
    }

    public C3840d(C3800b c3800b, C3859d c3859d) {
        this.f7546a = new C3842f(c3800b, c3859d, this);
        this.f7547a = new C3854r(c3800b, c3859d, this);
    }
}
