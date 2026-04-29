package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15854c2 {

    /* renamed from: a */
    public Context f55770a;

    /* renamed from: b */
    public View f55771b;

    /* renamed from: c */
    public RelativeLayout f55772c;

    /* renamed from: d */
    public RelativeLayout f55773d;

    /* renamed from: e */
    public CircleImageView f55774e;

    /* renamed from: f */
    public TextView f55775f;

    /* renamed from: g */
    public TextView f55776g;

    /* renamed from: h */
    public TextView f55777h;

    /* renamed from: a */
    public void m61101a(int id2) {
        this.f55774e.setImageResource(id2);
    }

    /* renamed from: b */
    public void m61102b(String text) {
        this.f55775f.setText(text);
    }

    /* renamed from: c */
    public void m61103c(View.OnClickListener listener) {
        this.f55772c.setOnClickListener(listener);
        this.f55776g.setOnClickListener(listener);
    }

    /* renamed from: d */
    public void m61104d(boolean able) {
        if (able) {
            this.f55777h.setVisibility(0);
        } else {
            this.f55777h.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m61105e(View.OnClickListener listener) {
        this.f55777h.setOnClickListener(listener);
    }

    /* renamed from: f */
    public void m61106f(String text) {
        this.f55776g.setText(text);
    }

    public C15854c2(Context context, View view) {
        this.f55770a = context;
        this.f55771b = view;
        this.f55772c = (RelativeLayout) view.findViewById(C8207R.id.rlLeft);
        this.f55773d = (RelativeLayout) view.findViewById(C8207R.id.rlRight);
        this.f55774e = (CircleImageView) view.findViewById(C8207R.id.ivIcon);
        this.f55775f = (TextView) view.findViewById(C8207R.id.tvLabTo);
        this.f55776g = (TextView) view.findViewById(C8207R.id.tvTo);
        this.f55777h = (TextView) view.findViewById(C8207R.id.tvModify);
    }
}
