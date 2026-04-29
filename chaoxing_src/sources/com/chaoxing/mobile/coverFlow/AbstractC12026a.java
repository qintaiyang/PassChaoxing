package com.chaoxing.mobile.coverFlow;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.coverFlow.FancyCoverFlow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.coverFlow.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC12026a extends BaseAdapter {
    /* renamed from: a */
    public abstract View mo46354a(int position, View reusableView, ViewGroup parent);

    @Override // android.widget.Adapter
    public final View getView(int i11, View reusableView, ViewGroup viewGroup) {
        C12027b c12027b;
        View childAt;
        FancyCoverFlow fancyCoverFlow = (FancyCoverFlow) viewGroup;
        if (reusableView != null) {
            c12027b = (C12027b) reusableView;
            childAt = c12027b.getChildAt(0);
            c12027b.removeAllViews();
        } else {
            c12027b = new C12027b(viewGroup.getContext());
            c12027b.setGravity(17);
            childAt = null;
        }
        View viewMo46354a = mo46354a(i11, childAt, viewGroup);
        if (viewMo46354a == null) {
            throw new NullPointerException("getCoverFlowItem() was expected to return a view, but null was returned.");
        }
        boolean zM46346c = fancyCoverFlow.m46346c();
        c12027b.m46358d(zM46346c);
        if (zM46346c) {
            c12027b.m46359e(fancyCoverFlow.getReflectionGap());
            c12027b.m46360f(fancyCoverFlow.getReflectionRatio());
        }
        c12027b.setLayoutParams(new FancyCoverFlow.C12023a(-2, -2));
        c12027b.addView(viewMo46354a);
        return c12027b;
    }
}
