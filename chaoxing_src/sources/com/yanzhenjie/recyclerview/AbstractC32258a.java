package com.yanzhenjie.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yanzhenjie.recyclerview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32258a {

    /* renamed from: a */
    public int f124468a;

    /* renamed from: b */
    public View f124469b;

    /* renamed from: c */
    public a f124470c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.a$a */
    public static final class a {

        /* renamed from: a */
        public int f124471a;

        /* renamed from: b */
        public int f124472b;

        /* renamed from: c */
        public boolean f124473c;
    }

    /* renamed from: a */
    public abstract void mo131458a(OverScroller overScroller, int i11, int i12);

    /* renamed from: b */
    public abstract void mo131459b(OverScroller overScroller, int i11, int i12);

    /* renamed from: d */
    public abstract a mo131461d(int i11, int i12);

    /* renamed from: h */
    public abstract boolean mo131465h(int i11, float f11);

    /* renamed from: j */
    public abstract boolean mo131467j(int i11);

    /* renamed from: k */
    public abstract boolean mo131468k(int i11);

    /* renamed from: c */
    public boolean m131460c() {
        View view = this.f124469b;
        return (view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0;
    }

    /* renamed from: e */
    public int m131462e() {
        return this.f124468a;
    }

    /* renamed from: f */
    public View m131463f() {
        return this.f124469b;
    }

    /* renamed from: g */
    public int m131464g() {
        return this.f124469b.getWidth();
    }

    public AbstractC32258a(int i11, View view) {
        this.f124468a = i11;
        this.f124469b = view;
    }

    /* renamed from: i */
    public boolean m131466i(int i11) {
        int iM131462e = (-m131463f().getWidth()) * m131462e();
        if (i11 == 0 && iM131462e != 0) {
            return true;
        }
        return false;
    }
}
