package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ScrollView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SmilesScrollView extends ScrollView {

    /* renamed from: a */
    public SmilesView f34253a;

    public SmilesScrollView(Context context) {
        this(context, null);
    }

    public SmilesScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34253a = new SmilesView(getContext());
        addView(this.f34253a, new ViewGroup.LayoutParams(-1, -2));
    }

    public SmilesView getSmilesView() {
        return this.f34253a;
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
        this.f34253a.setViewTop(t11);
    }
}
