package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;
import p614h4.InterfaceC33539b;
import p614h4.InterfaceC33540c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseMultiItemQuickAdapter<T extends InterfaceC33540c, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {

    /* renamed from: W */
    public static final int f16701W = -255;

    /* renamed from: X */
    public static final int f16702X = -404;

    /* renamed from: V */
    public SparseIntArray f16703V;

    /* renamed from: W1 */
    public void m18501W1(int i11, @LayoutRes int i12) {
        if (this.f16703V == null) {
            this.f16703V = new SparseIntArray();
        }
        this.f16703V.put(i11, i12);
    }

    /* renamed from: X1 */
    public final int m18502X1(int i11) {
        return this.f16703V.get(i11, -404);
    }

    /* renamed from: a2 */
    public void m18505a2(@LayoutRes int i11) {
        m18501W1(-255, i11);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b0 */
    public int mo18506b0(int i11) {
        T t11 = this.f16714A.get(i11);
        if (t11 != null) {
            return t11.m135766a();
        }
        return -255;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: e1 */
    public void mo18507e1(@IntRange(from = 0) int i11) {
        List<T> list = this.f16714A;
        if (list == null || i11 < 0 || i11 >= list.size()) {
            return;
        }
        T t11 = this.f16714A.get(i11);
        if (t11 instanceof InterfaceC33539b) {
            m18503Y1((InterfaceC33539b) t11, i11);
        }
        m18504Z1(t11);
        super.mo18507e1(i11);
    }

    public BaseMultiItemQuickAdapter(List<T> list) {
        super(list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: U0 */
    public K mo18500U0(ViewGroup viewGroup, int i11) {
        return m18559P(viewGroup, m18502X1(i11));
    }

    /* renamed from: Y1 */
    public void m18503Y1(InterfaceC33539b interfaceC33539b, int i11) {
        List listMo135756a;
        if (interfaceC33539b.isExpanded() && (listMo135756a = interfaceC33539b.mo135756a()) != null && listMo135756a.size() != 0) {
            int size = listMo135756a.size();
            for (int i12 = 0; i12 < size; i12++) {
                mo18507e1(i11 + 1);
            }
        }
    }

    /* renamed from: Z1 */
    public void m18504Z1(T t11) {
        int iM18638y0 = m18638y0(t11);
        if (iM18638y0 >= 0) {
            ((InterfaceC33539b) this.f16714A.get(iM18638y0)).mo135756a().remove(t11);
        }
    }
}
