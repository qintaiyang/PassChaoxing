package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC23859a extends PopupWindow {

    /* renamed from: a */
    public Context f89469a;

    /* renamed from: a */
    public abstract int mo96754a();

    /* renamed from: b */
    public abstract void mo96755b();

    /* renamed from: c */
    public abstract void mo96756c();

    /* renamed from: d */
    public abstract void mo96757d(View root);

    public AbstractC23859a(Context context) {
        super(context);
        this.f89469a = context;
        mo96755b();
        View viewInflate = LayoutInflater.from(context).inflate(mo96754a(), (ViewGroup) null);
        setContentView(viewInflate);
        mo96757d(viewInflate);
        mo96756c();
    }
}
