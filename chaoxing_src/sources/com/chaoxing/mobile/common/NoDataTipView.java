package com.chaoxing.mobile.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6783l;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NoDataTipView extends LinearLayout {

    /* renamed from: a */
    public TextView f36766a;

    /* renamed from: b */
    public TextView f36767b;

    public NoDataTipView(Context context) {
        super(context);
        m41462b();
    }

    /* renamed from: a */
    public void m41461a() {
        this.f36766a.setVisibility(8);
    }

    /* renamed from: c */
    public void m41463c() {
        this.f36766a.setVisibility(0);
    }

    public void setTipText(String text) {
        this.f36767b.setText(text);
    }

    public NoDataTipView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m41462b();
    }

    /* renamed from: b */
    public final void m41462b() {
        LayoutInflater.from(getContext()).inflate(C25727R.layout.view_no_data_tip, this);
        this.f36766a = (TextView) C6783l.m24761k(this, C25727R.id.view_arrow);
        this.f36767b = (TextView) C6783l.m24761k(this, C25727R.id.tv_no_data_tip);
    }
}
