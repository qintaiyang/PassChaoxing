package com.huawei.hms.scankit.p319p;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27669j5 implements InterfaceC27628f4 {

    /* renamed from: a */
    private final int f104347a;

    /* renamed from: b */
    private final int f104348b;

    /* renamed from: c */
    private final long f104349c;

    /* renamed from: d */
    private final long f104350d;

    /* renamed from: e */
    private final float f104351e;

    /* renamed from: f */
    private final Interpolator f104352f;

    /* renamed from: a */
    private int m111566a(@NonNull C27793w5 c27793w5) {
        int i11 = this.f104348b;
        return i11 == -1 ? c27793w5.m112285e() : i11;
    }

    /* renamed from: b */
    private int m111567b(@NonNull C27793w5 c27793w5) {
        int i11 = this.f104347a;
        return i11 == -1 ? c27793w5.m112275a() : i11;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27628f4
    /* renamed from: a */
    public void mo111338a(@NonNull C27793w5 c27793w5, long j11) {
        if (j11 < this.f104349c || j11 > this.f104350d || Float.compare(this.f104351e, 0.0f) == 0) {
            return;
        }
        c27793w5.m112277a((int) (m111567b(c27793w5) + (m111568c(c27793w5) * this.f104352f.getInterpolation((j11 - this.f104349c) / this.f104351e))));
    }

    public C27669j5(int i11, int i12, long j11, long j12, @NonNull Interpolator interpolator) {
        this.f104347a = i11;
        this.f104348b = i12;
        this.f104349c = j11;
        this.f104350d = j12;
        this.f104351e = j12 - j11;
        this.f104352f = interpolator;
    }

    /* renamed from: c */
    private int m111568c(@NonNull C27793w5 c27793w5) {
        return m111566a(c27793w5) - m111567b(c27793w5);
    }
}
