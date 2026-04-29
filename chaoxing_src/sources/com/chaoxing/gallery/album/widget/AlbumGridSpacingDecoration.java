package com.chaoxing.gallery.album.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumGridSpacingDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f23705a;

    /* renamed from: b */
    public int f23706b;

    /* renamed from: c */
    public boolean f23707c;

    public AlbumGridSpacingDecoration(int i11, int i12, boolean z11) {
        this.f23705a = i11;
        this.f23706b = i12;
        this.f23707c = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i11 = this.f23705a;
        int i12 = childAdapterPosition % i11;
        if (this.f23707c) {
            int i13 = this.f23706b;
            rect.left = i13 - ((i12 * i13) / i11);
            rect.right = ((i12 + 1) * i13) / i11;
            if (childAdapterPosition < i11) {
                rect.top = i13;
            }
            rect.bottom = i13;
            return;
        }
        int i14 = this.f23706b;
        rect.left = (i12 * i14) / i11;
        rect.right = i14 - (((i12 + 1) * i14) / i11);
        if (childAdapterPosition >= i11) {
            rect.top = i14;
        }
    }
}
