package com.chaoxing.mobile.group.module;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DefaultItemTouchHelpCallback extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public InterfaceC14186a f48963a;

    /* renamed from: b */
    public boolean f48964b = false;

    /* renamed from: c */
    public boolean f48965c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback$a */
    public interface InterfaceC14186a {
        /* renamed from: a */
        void mo54804a(int adapterPosition);

        boolean onMove(int srcPosition, int targetPosition);
    }

    /* renamed from: a */
    public void m54801a(boolean canDrag) {
        this.f48964b = canDrag;
    }

    /* renamed from: b */
    public void m54802b(InterfaceC14186a onItemTouchCallbackListener) {
        this.f48963a = onItemTouchCallbackListener;
    }

    /* renamed from: c */
    public void m54803c(boolean canSwipe) {
        this.f48965c = canSwipe;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.f48965c;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return this.f48964b;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder srcViewHolder, RecyclerView.ViewHolder targetViewHolder) {
        InterfaceC14186a interfaceC14186a = this.f48963a;
        if (interfaceC14186a != null) {
            return interfaceC14186a.onMove(srcViewHolder.getAdapterPosition(), targetViewHolder.getAdapterPosition());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
        InterfaceC14186a interfaceC14186a = this.f48963a;
        if (interfaceC14186a != null) {
            interfaceC14186a.mo54804a(viewHolder.getAdapterPosition());
        }
    }

    public DefaultItemTouchHelpCallback(InterfaceC14186a onItemTouchCallbackListener) {
        this.f48963a = onItemTouchCallbackListener;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i11 = 0;
        if (layoutManager instanceof GridLayoutManager) {
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0;
        }
        int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
        int i12 = 12;
        if (orientation == 0) {
            i12 = 3;
            i11 = 12;
        } else if (orientation == 1) {
            i11 = 3;
        } else {
            i12 = 0;
        }
        return ItemTouchHelper.Callback.makeMovementFlags(i11, i12);
    }
}
