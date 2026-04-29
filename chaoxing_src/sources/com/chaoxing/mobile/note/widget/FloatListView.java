package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.fanzhou.widget.SearchListView;
import dk.C32609g;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FloatListView extends SearchListView {
    public FloatListView(Context context) {
        super(context);
    }

    public FloatListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
        super.onScrollChanged(l11, t11, oldl, oldt);
        EventBus.getDefault().post(new C32609g(getContext()));
    }
}
