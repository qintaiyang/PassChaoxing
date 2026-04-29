package com.toofifi.mobile.p456ui.adapter.utils;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.toofifi.mobile.p456ui.adapter.utils.ImageLoader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.adapter.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30683c {

    /* renamed from: a */
    public final SparseArray<View> f117323a = new SparseArray<>();

    /* renamed from: b */
    public int f117324b;

    /* renamed from: c */
    public View f117325c;

    /* renamed from: f */
    public static C30683c m124411f(Context context, View view, ViewGroup viewGroup, int i11, int i12) {
        if (view == null) {
            return new C30683c(context, viewGroup, i11, i12);
        }
        C30683c c30683c = (C30683c) view.getTag();
        c30683c.f117324b = i12;
        return c30683c;
    }

    /* renamed from: a */
    public int m124412a() {
        return this.f117324b;
    }

    /* renamed from: b */
    public View m124413b() {
        return this.f117325c;
    }

    /* renamed from: c */
    public <T extends View> T m124414c(int i11) {
        T t11 = (T) this.f117323a.get(i11);
        if (t11 != null) {
            return t11;
        }
        T t12 = (T) this.f117325c.findViewById(i11);
        this.f117323a.put(i11, t12);
        return t12;
    }

    /* renamed from: e */
    public C30683c m124416e(int i11, String str) {
        ImageLoader.m124400f(3, ImageLoader.Type.LIFO).m124408m(str, (ImageView) m124414c(i11));
        return this;
    }

    /* renamed from: g */
    public C30683c m124417g(int i11, String str) {
        ImageLoader.m124400f(3, ImageLoader.Type.LIFO).m124409o(str, (ImageView) m124414c(i11));
        return this;
    }

    public C30683c(Context context, ViewGroup viewGroup, int i11, int i12) {
        this.f117324b = i12;
        View viewInflate = LayoutInflater.from(context).inflate(i11, viewGroup, false);
        this.f117325c = viewInflate;
        viewInflate.setTag(this);
    }

    /* renamed from: d */
    public C30683c m124415d(int i11, int i12) {
        ((ImageView) m124414c(i11)).setImageResource(i12);
        return this;
    }

    /* renamed from: h */
    public C30683c m124418h(int i11, String str) {
        ((TextView) m124414c(i11)).setText(str);
        return this;
    }
}
