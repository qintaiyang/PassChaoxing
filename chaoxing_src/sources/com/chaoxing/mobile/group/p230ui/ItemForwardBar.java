package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ItemForwardBar extends LinearLayout {

    /* renamed from: a */
    public Context f53049a;

    /* renamed from: b */
    public View f53050b;

    /* renamed from: c */
    public Button f53051c;

    /* renamed from: d */
    public TextView f53052d;

    public ItemForwardBar(Context context) {
        super(context);
        m58678a(context);
    }

    /* renamed from: a */
    public final void m58678a(Context context) {
        setOrientation(1);
        this.f53049a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.item_forward_bar, (ViewGroup) null);
        this.f53050b = viewInflate;
        addView(viewInflate);
        this.f53051c = (Button) this.f53050b.findViewById(C8207R.id.btnIcon);
        this.f53052d = (TextView) this.f53050b.findViewById(C8207R.id.tvLabel);
    }

    /* renamed from: b */
    public void m58679b(int icon, String label) {
        this.f53051c.setBackgroundResource(icon);
        this.f53052d.setText(label);
    }

    public ItemForwardBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m58678a(context);
    }
}
