package com.chad.library.adapter.base.callback;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chaychan.adapter.C25197R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemDragAndSwipeCallback extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public BaseItemDraggableAdapter f16769a;

    /* renamed from: b */
    public float f16770b = 0.1f;

    /* renamed from: c */
    public float f16771c = 0.7f;

    /* renamed from: d */
    public int f16772d = 15;

    /* renamed from: e */
    public int f16773e = 32;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
        if (i11 == 2 && !m18695a(viewHolder)) {
            this.f16769a.m18491h2(viewHolder);
            viewHolder.itemView.setTag(C25197R.id.BaseQuickAdapter_dragging_support, Boolean.TRUE);
        } else if (i11 == 1 && !m18695a(viewHolder)) {
            this.f16769a.m18493j2(viewHolder);
            viewHolder.itemView.setTag(C25197R.id.BaseQuickAdapter_swiping_support, Boolean.TRUE);
        }
        super.onSelectedChanged(viewHolder, i11);
    }

    /* renamed from: b */
    public void m18696b(int i11) {
        this.f16772d = i11;
    }

    /* renamed from: c */
    public void m18697c(float f11) {
        this.f16770b = f11;
    }

    /* renamed from: d */
    public void m18698d(int i11) {
        this.f16773e = i11;
    }

    /* renamed from: e */
    public void m18699e(float f11) {
        this.f16771c = f11;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getMoveThreshold(RecyclerView.ViewHolder viewHolder) {
        return this.f16770b;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
        return this.f16771c;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.f16769a.m18488e2();
    }

    public ItemDragAndSwipeCallback(BaseItemDraggableAdapter baseItemDraggableAdapter) {
        this.f16769a = baseItemDraggableAdapter;
    }

    /* renamed from: a */
    public final boolean m18695a(RecyclerView.ViewHolder viewHolder) {
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType != 273 && itemViewType != 546 && itemViewType != 819 && itemViewType != 1365) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        if (!m18695a(viewHolder)) {
            if (viewHolder.itemView.getTag(C25197R.id.BaseQuickAdapter_dragging_support) != null && ((Boolean) viewHolder.itemView.getTag(C25197R.id.BaseQuickAdapter_dragging_support)).booleanValue()) {
                this.f16769a.m18489f2(viewHolder);
                viewHolder.itemView.setTag(C25197R.id.BaseQuickAdapter_dragging_support, Boolean.FALSE);
            }
            if (viewHolder.itemView.getTag(C25197R.id.BaseQuickAdapter_swiping_support) != null && ((Boolean) viewHolder.itemView.getTag(C25197R.id.BaseQuickAdapter_swiping_support)).booleanValue()) {
                this.f16769a.m18492i2(viewHolder);
                viewHolder.itemView.setTag(C25197R.id.BaseQuickAdapter_swiping_support, Boolean.FALSE);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        if (m18695a(viewHolder)) {
            return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
        }
        return ItemTouchHelper.Callback.makeMovementFlags(this.f16772d, this.f16773e);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f11, float f12, int i11, boolean z11) {
        super.onChildDrawOver(canvas, recyclerView, viewHolder, f11, f12, i11, z11);
        if (i11 == 1 && !m18695a(viewHolder)) {
            View view = viewHolder.itemView;
            canvas.save();
            if (f11 > 0.0f) {
                canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f11, view.getBottom());
                canvas.translate(view.getLeft(), view.getTop());
            } else {
                canvas.clipRect(view.getRight() + f11, view.getTop(), view.getRight(), view.getBottom());
                canvas.translate(view.getRight() + f11, view.getTop());
            }
            this.f16769a.m18495l2(canvas, viewHolder, f11, f12, z11);
            canvas.restore();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() == viewHolder2.getItemViewType()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i11, RecyclerView.ViewHolder viewHolder2, int i12, int i13, int i14) {
        super.onMoved(recyclerView, viewHolder, i11, viewHolder2, i12, i13, i14);
        this.f16769a.m18490g2(viewHolder, viewHolder2);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i11) {
        if (!m18695a(viewHolder)) {
            this.f16769a.m18494k2(viewHolder);
        }
    }
}
