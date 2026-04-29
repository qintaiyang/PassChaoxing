package com.fanzhou.p295ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC26085a<T> extends BaseAdapter {

    /* renamed from: a */
    public Context f100181a;

    /* renamed from: b */
    public List<T> f100182b;

    /* renamed from: c */
    public LayoutInflater f100183c;

    @Override // android.widget.Adapter
    public abstract View getView(int position, View convertView, ViewGroup parent);

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f100182b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f100182b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    public AbstractC26085a(Context context, List<T> dataList) {
        this.f100181a = context;
        this.f100182b = dataList;
        this.f100183c = LayoutInflater.from(context);
    }
}
