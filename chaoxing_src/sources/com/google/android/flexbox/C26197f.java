package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.android.flexbox.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26197f {

    /* renamed from: e */
    public int f100929e;

    /* renamed from: f */
    public int f100930f;

    /* renamed from: g */
    public int f100931g;

    /* renamed from: h */
    public int f100932h;

    /* renamed from: i */
    public int f100933i;

    /* renamed from: j */
    public float f100934j;

    /* renamed from: k */
    public float f100935k;

    /* renamed from: l */
    public int f100936l;

    /* renamed from: m */
    public int f100937m;

    /* renamed from: o */
    public int f100939o;

    /* renamed from: p */
    public int f100940p;

    /* renamed from: q */
    public boolean f100941q;

    /* renamed from: r */
    public boolean f100942r;

    /* renamed from: a */
    public int f100925a = Integer.MAX_VALUE;

    /* renamed from: b */
    public int f100926b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f100927c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f100928d = Integer.MIN_VALUE;

    /* renamed from: n */
    public List<Integer> f100938n = new ArrayList();

    /* renamed from: a */
    public int m107529a() {
        return this.f100931g;
    }

    /* renamed from: b */
    public int m107530b() {
        return this.f100939o;
    }

    /* renamed from: c */
    public int m107531c() {
        return this.f100932h;
    }

    /* renamed from: d */
    public int m107532d() {
        return this.f100932h - this.f100933i;
    }

    /* renamed from: e */
    public int m107533e() {
        return this.f100929e;
    }

    /* renamed from: f */
    public float m107534f() {
        return this.f100934j;
    }

    /* renamed from: g */
    public float m107535g() {
        return this.f100935k;
    }

    /* renamed from: h */
    public void m107536h(View view, int leftDecoration, int topDecoration, int rightDecoration, int bottomDecoration) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f100925a = Math.min(this.f100925a, (view.getLeft() - flexItem.getMarginLeft()) - leftDecoration);
        this.f100926b = Math.min(this.f100926b, (view.getTop() - flexItem.getMarginTop()) - topDecoration);
        this.f100927c = Math.max(this.f100927c, view.getRight() + flexItem.getMarginRight() + rightDecoration);
        this.f100928d = Math.max(this.f100928d, view.getBottom() + flexItem.getMarginBottom() + bottomDecoration);
    }
}
