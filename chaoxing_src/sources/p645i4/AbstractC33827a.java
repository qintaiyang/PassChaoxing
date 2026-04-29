package p645i4;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.BaseViewHolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC33827a {

    /* renamed from: c */
    public static final int f129209c = 1;

    /* renamed from: d */
    public static final int f129210d = 2;

    /* renamed from: e */
    public static final int f129211e = 3;

    /* renamed from: f */
    public static final int f129212f = 4;

    /* renamed from: a */
    public int f129213a = 1;

    /* renamed from: b */
    public boolean f129214b = false;

    @LayoutRes
    /* renamed from: b */
    public abstract int mo74628b();

    @IdRes
    /* renamed from: c */
    public abstract int mo74629c();

    @IdRes
    /* renamed from: d */
    public abstract int mo74630d();

    @IdRes
    /* renamed from: f */
    public abstract int mo74631f();

    /* renamed from: a */
    public void mo74627a(BaseViewHolder baseViewHolder) {
        int i11 = this.f129213a;
        if (i11 == 1) {
            m136888m(baseViewHolder, false);
            m136887l(baseViewHolder, false);
            m136886k(baseViewHolder, false);
            return;
        }
        if (i11 == 2) {
            m136888m(baseViewHolder, true);
            m136887l(baseViewHolder, false);
            m136886k(baseViewHolder, false);
        } else if (i11 == 3) {
            m136888m(baseViewHolder, false);
            m136887l(baseViewHolder, true);
            m136886k(baseViewHolder, false);
        } else {
            if (i11 != 4) {
                return;
            }
            m136888m(baseViewHolder, false);
            m136887l(baseViewHolder, false);
            m136886k(baseViewHolder, true);
        }
    }

    /* renamed from: e */
    public int m136881e() {
        return this.f129213a;
    }

    @Deprecated
    /* renamed from: g */
    public boolean m136882g() {
        return this.f129214b;
    }

    /* renamed from: i */
    public final void m136884i(boolean z11) {
        this.f129214b = z11;
    }

    /* renamed from: j */
    public void m136885j(int i11) {
        this.f129213a = i11;
    }

    /* renamed from: h */
    public final boolean m136883h() {
        if (mo74629c() == 0) {
            return true;
        }
        return this.f129214b;
    }

    /* renamed from: k */
    public final void m136886k(BaseViewHolder baseViewHolder, boolean z11) {
        int iMo74629c = mo74629c();
        if (iMo74629c != 0) {
            baseViewHolder.m18655C(iMo74629c, z11);
        }
    }

    /* renamed from: l */
    public final void m136887l(BaseViewHolder baseViewHolder, boolean z11) {
        baseViewHolder.m18655C(mo74630d(), z11);
    }

    /* renamed from: m */
    public final void m136888m(BaseViewHolder baseViewHolder, boolean z11) {
        baseViewHolder.m18655C(mo74631f(), z11);
    }
}
