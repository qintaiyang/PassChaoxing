package com.chaoxing.mobile.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupListHeader extends RelativeLayout {

    /* renamed from: a */
    public Context f36757a;

    /* renamed from: b */
    public View f36758b;

    /* renamed from: c */
    public GroupAvatar f36759c;

    /* renamed from: d */
    public TextView f36760d;

    /* renamed from: e */
    public TextView f36761e;

    /* renamed from: f */
    public View f36762f;

    public GroupListHeader(Context context) {
        this(context, null);
    }

    public GroupListHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m41451a() {
        this.f36758b.setVisibility(8);
    }

    /* renamed from: b */
    public final void m41452b() {
        this.f36758b = LayoutInflater.from(this.f36757a).inflate(C8207R.layout.group_list_header_label, (ViewGroup) null);
        addView(this.f36758b, new RelativeLayout.LayoutParams(-1, -2));
        this.f36759c = (GroupAvatar) this.f36758b.findViewById(C8207R.id.iv_icon);
        this.f36760d = (TextView) this.f36758b.findViewById(C8207R.id.tv_label);
        this.f36761e = (TextView) this.f36758b.findViewById(C8207R.id.tv_right_arrow);
        this.f36762f = this.f36758b.findViewById(C8207R.id.rlContainer);
    }

    /* renamed from: c */
    public void m41453c() {
        this.f36758b.setVisibility(0);
    }

    public void setIcon(int icon) {
        this.f36759c.setImageResource(icon);
    }

    public void setLabel(String label) {
        this.f36760d.setText(label);
    }

    public void setNoteNumber(String number) {
        this.f36761e.setText(number);
    }

    public void setTextSize(int size) {
        this.f36760d.setTextSize(size);
    }

    public GroupListHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f36757a = context;
        m41452b();
    }
}
