package p236i4;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.BaseViewHolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6027a {

    /* renamed from: c */
    public static final int f18749c = 1;

    /* renamed from: d */
    public static final int f18750d = 2;

    /* renamed from: e */
    public static final int f18751e = 3;

    /* renamed from: f */
    public static final int f18752f = 4;

    /* renamed from: a */
    public int f18753a = 1;

    /* renamed from: b */
    public boolean f18754b = false;

    @LayoutRes
    /* renamed from: b */
    public abstract int mo20312b();

    @IdRes
    /* renamed from: c */
    public abstract int mo20313c();

    @IdRes
    /* renamed from: d */
    public abstract int mo20314d();

    @IdRes
    /* renamed from: f */
    public abstract int mo20316f();

    /* renamed from: a */
    public void m20311a(BaseViewHolder baseViewHolder) {
        int i9 = this.f18753a;
        if (i9 == 1) {
            m20323m(baseViewHolder, false);
            m20322l(baseViewHolder, false);
            m20321k(baseViewHolder, false);
            return;
        }
        if (i9 == 2) {
            m20323m(baseViewHolder, true);
            m20322l(baseViewHolder, false);
            m20321k(baseViewHolder, false);
        } else if (i9 == 3) {
            m20323m(baseViewHolder, false);
            m20322l(baseViewHolder, true);
            m20321k(baseViewHolder, false);
        } else {
            if (i9 != 4) {
                return;
            }
            m20323m(baseViewHolder, false);
            m20322l(baseViewHolder, false);
            m20321k(baseViewHolder, true);
        }
    }

    /* renamed from: e */
    public int m20315e() {
        return this.f18753a;
    }

    @Deprecated
    /* renamed from: g */
    public boolean m20317g() {
        return this.f18754b;
    }

    /* renamed from: i */
    public final void m20319i(boolean z9) {
        this.f18754b = z9;
    }

    /* renamed from: j */
    public void m20320j(int i9) {
        this.f18753a = i9;
    }

    /* renamed from: h */
    public final boolean m20318h() {
        if (mo20313c() == 0) {
            return true;
        }
        return this.f18754b;
    }

    /* renamed from: k */
    public final void m20321k(BaseViewHolder baseViewHolder, boolean z9) {
        int iMo20313c = mo20313c();
        if (iMo20313c != 0) {
            baseViewHolder.m15385C(iMo20313c, z9);
        }
    }

    /* renamed from: l */
    public final void m20322l(BaseViewHolder baseViewHolder, boolean z9) {
        baseViewHolder.m15385C(mo20314d(), z9);
    }

    /* renamed from: m */
    public final void m20323m(BaseViewHolder baseViewHolder, boolean z9) {
        baseViewHolder.m15385C(mo20316f(), z9);
    }
}
