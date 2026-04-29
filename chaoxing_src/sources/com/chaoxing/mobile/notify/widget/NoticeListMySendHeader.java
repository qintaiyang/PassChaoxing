package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeListMySendHeader extends RelativeLayout {

    /* renamed from: a */
    public View f72193a;

    /* renamed from: b */
    public CircleImageView f72194b;

    /* renamed from: c */
    public TextView f72195c;

    /* renamed from: d */
    public TextView f72196d;

    /* renamed from: e */
    public View f72197e;

    /* renamed from: f */
    public ImageView f72198f;

    public NoticeListMySendHeader(Context context) {
        this(context, null);
    }

    public NoticeListMySendHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m77541a() {
        this.f72197e.setVisibility(8);
    }

    /* renamed from: b */
    public void m77542b() {
        this.f72198f.setVisibility(8);
    }

    /* renamed from: c */
    public void m77543c() {
        this.f72194b.setVisibility(8);
    }

    /* renamed from: d */
    public void m77544d() {
        this.f72195c.setVisibility(8);
    }

    /* renamed from: e */
    public void m77545e() {
        this.f72196d.setVisibility(8);
    }

    /* renamed from: g */
    public boolean m77547g() {
        View view = this.f72197e;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: h */
    public void m77548h() {
        this.f72197e.setVisibility(0);
    }

    /* renamed from: i */
    public void m77549i() {
        this.f72198f.setVisibility(0);
    }

    public void setIcon(int icon) {
        this.f72194b.setImageResource(icon);
    }

    public void setLabel(String label) {
        this.f72195c.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f72195c.setTextColor(color);
    }

    public void setTvTime(String time) {
        this.f72196d.setText(time);
    }

    public NoticeListMySendHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77546f();
    }

    /* renamed from: f */
    public final void m77546f() {
        this.f72193a = View.inflate(getContext(), C8207R.layout.header_label_showtime, this);
        this.f72197e = findViewById(C8207R.id.ll_view);
        this.f72194b = (CircleImageView) findViewById(C8207R.id.iv_icon);
        this.f72195c = (TextView) findViewById(C8207R.id.tv_label);
        this.f72196d = (TextView) findViewById(C8207R.id.tv_time);
        this.f72198f = (ImageView) findViewById(C8207R.id.iv_next);
    }
}
