package com.prolificinteractive.materialcalendarview;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.prolificinteractive.materialcalendarview.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29897i {

    /* renamed from: b */
    public Drawable f113341b = null;

    /* renamed from: c */
    public Drawable f113342c = null;

    /* renamed from: d */
    public final LinkedList<a> f113343d = new LinkedList<>();

    /* renamed from: e */
    public boolean f113344e = false;

    /* renamed from: a */
    public boolean f113340a = false;

    /* renamed from: h */
    public void m120985h() {
        this.f113341b = null;
        this.f113342c = null;
        this.f113343d.clear();
        this.f113340a = false;
        this.f113344e = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.i$a */
    public static class a {

        /* renamed from: a */
        public final Object f113345a;

        public a(Object obj) {
            this.f113345a = obj;
        }
    }

    /* renamed from: a */
    public void m120978a(@NonNull Object obj) {
        LinkedList<a> linkedList = this.f113343d;
        if (linkedList != null) {
            linkedList.add(new a(obj));
            this.f113340a = true;
        }
    }

    /* renamed from: b */
    public void m120979b(C29897i c29897i) {
        Drawable drawable = this.f113342c;
        if (drawable != null) {
            c29897i.m120988k(drawable);
        }
        Drawable drawable2 = this.f113341b;
        if (drawable2 != null) {
            c29897i.m120986i(drawable2);
        }
        c29897i.f113343d.addAll(this.f113343d);
        c29897i.f113340a |= this.f113340a;
        c29897i.f113344e = this.f113344e;
    }

    /* renamed from: c */
    public boolean m120980c() {
        return this.f113344e;
    }

    /* renamed from: d */
    public Drawable m120981d() {
        return this.f113341b;
    }

    /* renamed from: e */
    public Drawable m120982e() {
        return this.f113342c;
    }

    /* renamed from: f */
    public List<a> m120983f() {
        return Collections.unmodifiableList(this.f113343d);
    }

    /* renamed from: g */
    public boolean m120984g() {
        return this.f113340a;
    }

    /* renamed from: i */
    public void m120986i(@NonNull Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        this.f113341b = drawable;
        this.f113340a = true;
    }

    /* renamed from: j */
    public void m120987j(boolean z11) {
        this.f113344e = z11;
        this.f113340a = true;
    }

    /* renamed from: k */
    public void m120988k(@NonNull Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        this.f113342c = drawable;
        this.f113340a = true;
    }
}
