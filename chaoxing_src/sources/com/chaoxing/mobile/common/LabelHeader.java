package com.chaoxing.mobile.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LabelHeader extends RelativeLayout {

    /* renamed from: a */
    public View f36763a;

    /* renamed from: b */
    public CircleImageView f36764b;

    /* renamed from: c */
    public TextView f36765c;

    public LabelHeader(Context context) {
        this(context, null);
    }

    public LabelHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m41454a() {
        this.f36763a.setVisibility(8);
    }

    /* renamed from: b */
    public void m41455b() {
        this.f36763a.findViewById(C8207R.id.view_d8).setVisibility(8);
        this.f36763a.findViewById(C8207R.id.view_d1).setVisibility(0);
    }

    /* renamed from: c */
    public void m41456c() {
        this.f36764b.setVisibility(8);
    }

    /* renamed from: e */
    public void m41458e() {
        this.f36763a.setVisibility(0);
    }

    /* renamed from: f */
    public void m41459f() {
        this.f36763a.findViewById(C8207R.id.view_d8).setVisibility(0);
        this.f36763a.findViewById(C8207R.id.view_d1).setVisibility(8);
    }

    /* renamed from: g */
    public void m41460g() {
        this.f36765c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
    }

    public void setIcon(int icon) {
        this.f36764b.setImageResource(icon);
    }

    public void setLabel(String label) {
        this.f36765c.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f36765c.setTextColor(color);
    }

    public LabelHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m41457d();
    }

    /* renamed from: d */
    public final void m41457d() {
        this.f36763a = View.inflate(getContext(), C8207R.layout.header_label, this);
        new RelativeLayout.LayoutParams(-1, -2);
        this.f36764b = (CircleImageView) findViewById(C8207R.id.iv_icon);
        this.f36765c = (TextView) findViewById(C8207R.id.tv_label);
    }
}
