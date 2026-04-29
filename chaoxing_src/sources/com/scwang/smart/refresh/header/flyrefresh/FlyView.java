package com.scwang.smart.refresh.header.flyrefresh;

import android.content.Context;
import android.util.AttributeSet;
import com.scwang.smart.drawable.view.PathsView;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlyView extends PathsView {
    public FlyView(Context context) {
        this(context, null);
    }

    public FlyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.m121639a(-1);
        if (!this.f113883a.m166195g("M2.01,21L23,12 2.01,3 2,10l15,2 -15,2z")) {
            this.f113883a.m166191c(2, 3, 20, 18);
        }
        int iM140257c = InterpolatorC35245b.m140257c(25.0f);
        this.f113883a.setBounds(0, 0, iM140257c, iM140257c);
    }
}
