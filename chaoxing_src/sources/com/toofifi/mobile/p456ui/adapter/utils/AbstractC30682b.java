package com.toofifi.mobile.p456ui.adapter.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.adapter.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC30682b<T> extends BaseAdapter {

    /* renamed from: a */
    public Context f117320a;

    /* renamed from: b */
    public List<T> f117321b;

    /* renamed from: c */
    public final int f117322c;

    /* renamed from: a */
    public abstract void mo5010a(C30683c c30683c, T t11);

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f117321b.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i11) {
        return this.f117321b.get(i11);
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        C30683c c30683cM124411f = C30683c.m124411f(this.f117320a, view, viewGroup, this.f117322c, i11);
        if (i11 < this.f117321b.size()) {
            mo5010a(c30683cM124411f, this.f117321b.get(i11));
        }
        return c30683cM124411f.m124413b();
    }

    public AbstractC30682b(Context context, List<T> list, int i11) {
        this.f117320a = context;
        LayoutInflater.from(context);
        this.f117321b = list;
        this.f117322c = i11;
    }
}
