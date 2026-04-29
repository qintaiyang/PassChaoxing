package com.chaoxing.bookshelf;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookShelfTouchHelpCallback extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public InterfaceC6541a f20180a;

    /* renamed from: b */
    public boolean f20181b = false;

    /* renamed from: c */
    public boolean f20182c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookShelfTouchHelpCallback$a */
    public interface InterfaceC6541a {
        /* renamed from: a */
        void mo23757a(int adapterPosition);

        boolean onMove(int srcPosition, int targetPosition);
    }

    /* renamed from: a */
    public void m23754a(boolean canDrag) {
        this.f20181b = canDrag;
    }

    /* renamed from: b */
    public void m23755b(InterfaceC6541a onItemTouchCallbackListener) {
        this.f20180a = onItemTouchCallbackListener;
    }

    /* renamed from: c */
    public void m23756c(boolean canSwipe) {
        this.f20182c = canSwipe;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.f20182c;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return this.f20181b;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder srcViewHolder, RecyclerView.ViewHolder targetViewHolder) {
        InterfaceC6541a interfaceC6541a = this.f20180a;
        if (interfaceC6541a != null) {
            return interfaceC6541a.onMove(srcViewHolder.getAdapterPosition(), targetViewHolder.getAdapterPosition());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
        InterfaceC6541a interfaceC6541a = this.f20180a;
        if (interfaceC6541a != null) {
            interfaceC6541a.mo23757a(viewHolder.getAdapterPosition());
        }
    }

    public BookShelfTouchHelpCallback(InterfaceC6541a onItemTouchCallbackListener) {
        this.f20180a = onItemTouchCallbackListener;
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
