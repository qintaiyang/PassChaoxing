package com.chaoxing.mobile.main.branch;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GradationScrollView extends ScrollView {

    /* renamed from: a */
    public InterfaceC16898a f60126a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.GradationScrollView$a */
    public interface InterfaceC16898a {
        /* renamed from: a */
        void m65445a(GradationScrollView scrollView, int x11, int y11, int oldx, int oldy);
    }

    public GradationScrollView(Context context) {
        super(context);
    }

    public GradationScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setScrollViewListener(InterfaceC16898a scrollViewListener) {
        this.f60126a = scrollViewListener;
    }

    public GradationScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
        InterfaceC16898a interfaceC16898a = this.f60126a;
        if (interfaceC16898a != null) {
            interfaceC16898a.m65445a(this, l11, t11, oldl, oldt);
        }
    }
}
