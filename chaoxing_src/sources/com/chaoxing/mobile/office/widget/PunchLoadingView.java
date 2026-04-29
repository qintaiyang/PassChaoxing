package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchLoadingView extends RelativeLayout {

    /* renamed from: a */
    public ProgressBar f74234a;

    /* renamed from: b */
    public TextView f74235b;

    public PunchLoadingView(Context context) {
        super(context);
    }

    public PunchLoadingView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: b */
    public boolean m79795b() {
        return this.f74234a.getVisibility() == 0;
    }

    /* renamed from: c */
    public PunchLoadingView m79796c(int visible) {
        this.f74235b.setVisibility(visible);
        return this;
    }

    /* renamed from: d */
    public PunchLoadingView m79797d(int visible) {
        this.f74234a.setVisibility(visible);
        return this;
    }

    /* renamed from: e */
    public PunchLoadingView m79798e(int text) {
        this.f74235b.setText(text);
        return this;
    }

    public PunchLoadingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: a */
    public final void m79794a() {
        View.inflate(getContext(), C8207R.layout.view_punch_loading, this);
        this.f74235b = (TextView) findViewById(C8207R.id.emptyTextView);
        this.f74234a = (ProgressBar) findViewById(C8207R.id.progressLoadingView);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m79794a();
    }
}
