package com.chaoxing.mobile.study.home.record.adapter;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import fo.InterfaceC33120d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordItemTouchHelperCallback extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public InterfaceC33120d f83590a;

    /* renamed from: b */
    public int f83591b;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    /* renamed from: a */
    public void m90549a(int headerCount) {
        this.f83591b = headerCount;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(@NonNull RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        return this.f83590a.mo90538g(viewHolder.getAdapterPosition() - this.f83591b, target.getAdapterPosition() - this.f83591b);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
        if (actionState != 0 && (viewHolder instanceof RecordViewHolder)) {
            ((RecordViewHolder) viewHolder).mo90740p();
        }
        super.onSelectedChanged(viewHolder, actionState);
    }

    public RecordItemTouchHelperCallback(InterfaceC33120d moveAdapter, int headerCount) {
        this.f83590a = moveAdapter;
        this.f83591b = headerCount;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        if (viewHolder instanceof RecordViewHolder) {
            ((RecordViewHolder) viewHolder).mo90739o();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
    }
}
