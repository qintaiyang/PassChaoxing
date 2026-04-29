package p673j4;

import android.util.SparseIntArray;
import androidx.annotation.LayoutRes;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC35038a<T> {

    /* renamed from: d */
    public static final int f132525d = -255;

    /* renamed from: a */
    public SparseIntArray f132526a;

    /* renamed from: b */
    public boolean f132527b;

    /* renamed from: c */
    public boolean f132528c;

    public AbstractC35038a(SparseIntArray sparseIntArray) {
        this.f132526a = sparseIntArray;
    }

    /* renamed from: d */
    public abstract int mo102894d(T t11);

    /* renamed from: f */
    public AbstractC35038a m139067f(int i11, @LayoutRes int i12) {
        this.f132528c = true;
        m139064b(this.f132527b);
        m139063a(i11, i12);
        return this;
    }

    /* renamed from: g */
    public AbstractC35038a m139068g(@LayoutRes int... iArr) {
        this.f132527b = true;
        m139064b(this.f132528c);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            m139063a(i11, iArr[i11]);
        }
        return this;
    }

    /* renamed from: a */
    public final void m139063a(int i11, @LayoutRes int i12) {
        if (this.f132526a == null) {
            this.f132526a = new SparseIntArray();
        }
        this.f132526a.put(i11, i12);
    }

    /* renamed from: b */
    public final void m139064b(boolean z11) {
        if (z11) {
            throw new RuntimeException("Don't mess two register mode");
        }
    }

    /* renamed from: e */
    public final int m139066e(int i11) {
        return this.f132526a.get(i11, -404);
    }

    public AbstractC35038a() {
    }

    /* renamed from: c */
    public final int m139065c(List<T> list, int i11) {
        T t11 = list.get(i11);
        if (t11 != null) {
            return mo102894d(t11);
        }
        return -255;
    }
}
