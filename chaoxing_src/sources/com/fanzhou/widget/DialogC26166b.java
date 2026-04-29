package com.fanzhou.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DialogC26166b extends Dialog {

    /* renamed from: a */
    public Context f100716a;

    /* renamed from: b */
    public TextView f100717b;

    public DialogC26166b(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f100716a = context;
        m107244a();
    }

    /* renamed from: a */
    public final void m107244a() {
        setContentView(C25727R.layout.wait_circle_bar_with_text);
        this.f100717b = (TextView) findViewById(C25727R.id.tvLoading);
    }

    /* renamed from: b */
    public void m107245b(int resId) {
        this.f100717b.setText(resId);
    }

    /* renamed from: c */
    public void m107246c(String text) {
        this.f100717b.setText(text);
    }

    public DialogC26166b(Context context, int theme) {
        super(context, theme);
        this.f100716a = context;
        m107244a();
    }

    public DialogC26166b(Context context) {
        super(context);
        this.f100716a = context;
        m107244a();
    }
}
