package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20187b1 extends PopupWindow {

    /* renamed from: a */
    public TextView f74429a;

    /* renamed from: a */
    public final void m80023a(View view) {
        this.f74429a = (TextView) view.findViewById(C8207R.id.nameTv);
    }

    public C20187b1(Context context) {
        if (((LayoutInflater) context.getSystemService("layout_inflater")) != null) {
            View viewInflate = View.inflate(context, C8207R.layout.ds_work_hours_name_popup_window, null);
            setContentView(viewInflate);
            setWidth(-2);
            setHeight(-2);
            setFocusable(false);
            m80023a(viewInflate);
            setAnimationStyle(C25727R.style.popup_window);
        }
    }

    /* renamed from: b */
    public void m80024b(String name) {
        if (!C26117w.m106865q(name)) {
            this.f74429a.setText(name);
        }
    }
}
