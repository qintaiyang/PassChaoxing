package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExtListViewFooter extends LinearLayout {

    /* renamed from: e */
    public static final int f86274e = 0;

    /* renamed from: f */
    public static final int f86275f = 1;

    /* renamed from: g */
    public static final int f86276g = 2;

    /* renamed from: a */
    public Context f86277a;

    /* renamed from: b */
    public View f86278b;

    /* renamed from: c */
    public View f86279c;

    /* renamed from: d */
    public TextView f86280d;

    public ExtListViewFooter(Context context) {
        super(context);
        m93749b(context);
    }

    /* renamed from: a */
    public void m93748a() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f86278b.getLayoutParams();
        layoutParams.height = 0;
        this.f86278b.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public final void m93749b(Context context) {
        this.f86277a = context;
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C8207R.layout.extlistview_footer, (ViewGroup) null);
        addView(linearLayout);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f86278b = linearLayout.findViewById(C8207R.id.xlistview_footer_content);
        this.f86279c = linearLayout.findViewById(C8207R.id.xlistview_footer_progressbar);
        this.f86280d = (TextView) linearLayout.findViewById(C8207R.id.xlistview_footer_hint_textview);
    }

    /* renamed from: c */
    public void m93750c() {
        this.f86280d.setVisibility(8);
        this.f86279c.setVisibility(0);
    }

    /* renamed from: d */
    public void m93751d() {
        this.f86280d.setVisibility(0);
        this.f86279c.setVisibility(8);
    }

    /* renamed from: e */
    public void m93752e() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f86278b.getLayoutParams();
        layoutParams.height = -2;
        this.f86278b.setLayoutParams(layoutParams);
    }

    public int getBottomMargin() {
        return ((LinearLayout.LayoutParams) this.f86278b.getLayoutParams()).bottomMargin;
    }

    public void setBottomMargin(int height) {
        if (height < 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f86278b.getLayoutParams();
        layoutParams.bottomMargin = height;
        this.f86278b.setLayoutParams(layoutParams);
        this.f86278b.invalidate();
    }

    public void setState(int state) {
        this.f86280d.setVisibility(4);
        this.f86279c.setVisibility(4);
        this.f86280d.setVisibility(4);
        if (state == 1) {
            this.f86280d.setVisibility(0);
            this.f86280d.setText(C8207R.string.extlistview_footer_hint_ready);
        } else if (state != 2) {
            this.f86280d.setVisibility(0);
            this.f86280d.setText(C8207R.string.extlistview_footer_hint_normal);
        } else {
            this.f86279c.setVisibility(0);
            this.f86280d.setVisibility(0);
            this.f86280d.setText(C8207R.string.extlistview_footer_hint_loading);
        }
    }

    public ExtListViewFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m93749b(context);
    }
}
