package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BorderItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: d */
    public static final /* synthetic */ boolean f124475d = false;

    /* renamed from: a */
    public final int f124476a;

    /* renamed from: b */
    public final int f124477b;

    /* renamed from: c */
    public final C32264b f124478c;

    public BorderItemDecoration(@ColorInt int i11) {
        this(i11, 4, 4);
    }

    public BorderItemDecoration(@ColorInt int i11, int i12, int i13) {
        int iRound = Math.round(i12 / 2.0f);
        this.f124476a = iRound;
        int iRound2 = Math.round(i13 / 2.0f);
        this.f124477b = iRound2;
        this.f124478c = new C32263a(i11, iRound, iRound2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i11 = this.f124476a;
        int i12 = this.f124477b;
        rect.set(i11, i12, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        canvas.save();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = layoutManager.getChildAt(i11);
            this.f124478c.m131516b(childAt, canvas);
            this.f124478c.m131518d(childAt, canvas);
            this.f124478c.m131517c(childAt, canvas);
            this.f124478c.m131515a(childAt, canvas);
        }
        canvas.restore();
    }
}
