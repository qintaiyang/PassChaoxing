package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeBatchEditingHeader extends RelativeLayout {

    /* renamed from: a */
    public View f72159a;

    /* renamed from: b */
    public View f72160b;

    /* renamed from: c */
    public TextView f72161c;

    public NoticeBatchEditingHeader(Context context) {
        this(context, null);
    }

    public NoticeBatchEditingHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m77523a() {
        this.f72160b.setVisibility(8);
    }

    /* renamed from: c */
    public void m77525c() {
        this.f72160b.setVisibility(0);
    }

    public NoticeBatchEditingHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77524b();
    }

    /* renamed from: b */
    public final void m77524b() {
        this.f72159a = View.inflate(getContext(), C8207R.layout.header_label_edit, this);
        new RelativeLayout.LayoutParams(-1, -2);
        this.f72161c = (TextView) findViewById(C8207R.id.tv_label);
        this.f72160b = findViewById(C8207R.id.ll_view);
    }
}
