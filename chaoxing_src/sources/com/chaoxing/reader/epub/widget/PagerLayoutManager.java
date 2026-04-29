package com.chaoxing.reader.epub.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public boolean f88262a;

    /* renamed from: b */
    public boolean f88263b;

    public PagerLayoutManager(Context context) {
        super(context);
        this.f88262a = true;
        this.f88263b = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f88262a) {
            return super.canScrollHorizontally();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f88263b) {
            return super.canScrollVertically();
        }
        return false;
    }

    /* renamed from: n */
    public void m95723n(boolean scroll) {
        this.f88262a = scroll;
        this.f88263b = scroll;
    }

    /* renamed from: o */
    public void m95724o(boolean canScrollHorizontal) {
        this.f88262a = canScrollHorizontal;
    }

    /* renamed from: p */
    public void m95725p(boolean canScrollVertical) {
        this.f88263b = canScrollVertical;
    }

    public PagerLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
        this.f88262a = true;
        this.f88263b = true;
    }

    public PagerLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f88262a = true;
        this.f88263b = true;
    }
}
