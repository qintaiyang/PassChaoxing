package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GroupHeader extends RelativeLayout {

    /* renamed from: a */
    public View f77635a;

    /* renamed from: b */
    public ImageView f77636b;

    /* renamed from: c */
    public TextView f77637c;

    /* renamed from: d */
    public TextView f77638d;

    public GroupHeader(Context context) {
        super(context);
        m83511c(context);
    }

    /* renamed from: a */
    public void m83509a() {
        this.f77635a.setVisibility(8);
    }

    /* renamed from: b */
    public void m83510b() {
        this.f77638d.setVisibility(8);
    }

    /* renamed from: d */
    public void m83512d() {
        this.f77635a.setVisibility(0);
    }

    /* renamed from: e */
    public void m83513e() {
        this.f77638d.setVisibility(0);
    }

    public void setIcon(int resId) {
        this.f77636b.setImageResource(resId);
    }

    public void setRedCount(int redCount) {
        this.f77638d.setText(redCount + "");
    }

    public void setText(String text) {
        this.f77637c.setText(text);
    }

    public void setTextColor(int color) {
        this.f77637c.setTextColor(color);
    }

    public GroupHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m83511c(context);
    }

    /* renamed from: c */
    public final void m83511c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.item_group_header, (ViewGroup) this, true);
        this.f77635a = viewInflate.findViewById(C8207R.id.icon);
        this.f77636b = (ImageView) viewInflate.findViewById(C8207R.id.iv_icon);
        this.f77637c = (TextView) viewInflate.findViewById(C8207R.id.tv_text);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_red_count);
        this.f77638d = textView;
        textView.setVisibility(8);
    }

    public GroupHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m83511c(context);
    }
}
