package p246j4;

import android.util.SparseIntArray;
import androidx.annotation.LayoutRes;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6073a<T> {

    /* renamed from: d */
    public static final int f18805d = -255;

    /* renamed from: a */
    public SparseIntArray f18806a;

    /* renamed from: b */
    public boolean f18807b;

    /* renamed from: c */
    public boolean f18808c;

    public AbstractC6073a(SparseIntArray sparseIntArray) {
        this.f18806a = sparseIntArray;
    }

    /* renamed from: d */
    public abstract int m20401d(T t9);

    /* renamed from: f */
    public AbstractC6073a m20403f(int i9, @LayoutRes int i10) {
        this.f18808c = true;
        m20399b(this.f18807b);
        m20398a(i9, i10);
        return this;
    }

    /* renamed from: g */
    public AbstractC6073a m20404g(@LayoutRes int... iArr) {
        this.f18807b = true;
        m20399b(this.f18808c);
        for (int i9 = 0; i9 < iArr.length; i9++) {
            m20398a(i9, iArr[i9]);
        }
        return this;
    }

    /* renamed from: a */
    public final void m20398a(int i9, @LayoutRes int i10) {
        if (this.f18806a == null) {
            this.f18806a = new SparseIntArray();
        }
        this.f18806a.put(i9, i10);
    }

    /* renamed from: b */
    public final void m20399b(boolean z9) {
        if (z9) {
            throw new RuntimeException("Don't mess two register mode");
        }
    }

    /* renamed from: e */
    public final int m20402e(int i9) {
        return this.f18806a.get(i9, -404);
    }

    public AbstractC6073a() {
    }

    /* renamed from: c */
    public final int m20400c(List<T> list, int i9) {
        T t9 = list.get(i9);
        if (t9 != null) {
            return m20401d(t9);
        }
        return -255;
    }
}
