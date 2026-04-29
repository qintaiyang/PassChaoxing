package com.mobeta.android.dslv;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import com.mobeta.android.dslv.DragSortListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.mobeta.android.dslv.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29082c implements DragSortListView.InterfaceC29072k {

    /* renamed from: a */
    public Bitmap f109548a;

    /* renamed from: b */
    public ImageView f109549b;

    /* renamed from: c */
    public int f109550c = -16777216;

    /* renamed from: d */
    public ListView f109551d;

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29072k
    /* renamed from: a */
    public void mo116617a(View floatView) {
        ((ImageView) floatView).setImageDrawable(null);
        this.f109548a.recycle();
        this.f109548a = null;
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29072k
    /* renamed from: b */
    public View mo116618b(int position) {
        ListView listView = this.f109551d;
        View childAt = listView.getChildAt((position + listView.getHeaderViewsCount()) - this.f109551d.getFirstVisiblePosition());
        if (childAt == null) {
            return null;
        }
        childAt.setPressed(false);
        childAt.setDrawingCacheEnabled(true);
        this.f109548a = Bitmap.createBitmap(childAt.getDrawingCache());
        childAt.setDrawingCacheEnabled(false);
        if (this.f109549b == null) {
            this.f109549b = new ImageView(this.f109551d.getContext());
        }
        this.f109549b.setBackgroundColor(this.f109550c);
        this.f109549b.setPadding(0, 0, 0, 0);
        this.f109549b.setImageBitmap(this.f109548a);
        this.f109549b.setLayoutParams(new ViewGroup.LayoutParams(childAt.getWidth(), childAt.getHeight()));
        return this.f109549b;
    }

    /* renamed from: d */
    public void m116650d(int color) {
        this.f109550c = color;
    }

    public C29082c(ListView lv2) {
        this.f109551d = lv2;
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29072k
    /* renamed from: c */
    public void mo116619c(View floatView, Point position, Point touch) {
    }
}
