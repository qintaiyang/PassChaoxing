package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeToBeSendHeader extends RelativeLayout {

    /* renamed from: a */
    public View f72216a;

    /* renamed from: b */
    public CircleImageView f72217b;

    /* renamed from: c */
    public TextView f72218c;

    /* renamed from: d */
    public TextView f72219d;

    /* renamed from: e */
    public View f72220e;

    public NoticeToBeSendHeader(Context context) {
        this(context, null);
    }

    public NoticeToBeSendHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m77562a() {
        this.f72220e.setVisibility(8);
    }

    /* renamed from: b */
    public void m77563b() {
        this.f72217b.setVisibility(8);
    }

    /* renamed from: d */
    public boolean m77565d() {
        View view = this.f72220e;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: e */
    public void m77566e() {
        this.f72220e.setVisibility(0);
    }

    public void setIcon(int icon) {
        this.f72217b.setImageResource(icon);
    }

    public void setLabel(String label) {
        this.f72218c.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f72218c.setTextColor(color);
    }

    public void setNumber(String number) {
        this.f72219d.setText(number);
    }

    public NoticeToBeSendHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77564c();
    }

    /* renamed from: c */
    public final void m77564c() {
        this.f72216a = View.inflate(getContext(), C8207R.layout.header_label_drafts, this);
        new RelativeLayout.LayoutParams(-1, -2);
        this.f72220e = findViewById(C8207R.id.ll_view);
        this.f72217b = (CircleImageView) findViewById(C8207R.id.iv_icon);
        this.f72218c = (TextView) findViewById(C8207R.id.tv_label);
        this.f72219d = (TextView) findViewById(C8207R.id.tv_next);
    }
}
