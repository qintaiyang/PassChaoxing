package com.yarolegovich.discretescrollview;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yarolegovich.discretescrollview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32280c {

    /* renamed from: a */
    public RecyclerView.LayoutManager f124543a;

    /* renamed from: a */
    public int m131574a() {
        return this.f124543a.getChildCount();
    }

    /* renamed from: c */
    public View m131576c(int i11) {
        return this.f124543a.getChildAt(i11);
    }

    /* renamed from: e */
    public void m131578e() {
        this.f124543a.removeAllViews();
    }

    /* renamed from: f */
    public void m131579f(int i11) {
        this.f124543a.offsetChildrenHorizontal(i11);
    }

    /* renamed from: g */
    public void m131580g(View view) {
        this.f124543a.attachView(view);
    }

    /* renamed from: h */
    public void m131581h(View view, int i11, int i12, int i13, int i14) {
        this.f124543a.layoutDecoratedWithMargins(view, i11, i12, i13, i14);
    }

    /* renamed from: i */
    public void m131582i(View view, RecyclerView.Recycler recycler) {
        this.f124543a.detachAndScrapView(view, recycler);
    }

    /* renamed from: j */
    public void m131583j(RecyclerView.Recycler recycler) {
        this.f124543a.detachAndScrapAttachedViews(recycler);
    }

    /* renamed from: k */
    public void m131584k(RecyclerView.SmoothScroller smoothScroller) {
        this.f124543a.startSmoothScroll(smoothScroller);
    }

    /* renamed from: l */
    public int m131585l() {
        return this.f124543a.getHeight();
    }

    /* renamed from: n */
    public void m131587n() {
        this.f124543a.requestLayout();
    }

    /* renamed from: o */
    public void m131588o(int i11) {
        this.f124543a.offsetChildrenVertical(i11);
    }

    /* renamed from: p */
    public void m131589p(View view) {
        this.f124543a.detachView(view);
    }

    /* renamed from: q */
    public void m131590q(RecyclerView.Recycler recycler) {
        this.f124543a.removeAndRecycleAllViews(recycler);
    }

    /* renamed from: r */
    public int m131591r() {
        return this.f124543a.getItemCount();
    }

    /* renamed from: s */
    public int m131592s(View view) {
        return this.f124543a.getPosition(view);
    }

    /* renamed from: t */
    public int m131593t() {
        return this.f124543a.getWidth();
    }

    public C32280c(@NonNull RecyclerView.LayoutManager layoutManager) {
        this.f124543a = layoutManager;
    }

    /* renamed from: b */
    public int m131575b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return this.f124543a.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: d */
    public View m131577d(int i11, RecyclerView.Recycler recycler) {
        View viewForPosition = recycler.getViewForPosition(i11);
        this.f124543a.addView(viewForPosition);
        this.f124543a.measureChildWithMargins(viewForPosition, 0, 0);
        return viewForPosition;
    }

    /* renamed from: m */
    public int m131586m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return this.f124543a.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }
}
