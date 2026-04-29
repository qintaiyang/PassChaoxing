package n30;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37864a extends ItemTouchHelper.Callback {

    /* renamed from: a */
    public InterfaceC37866c f139825a;

    /* renamed from: b */
    public InterfaceC37865b f139826b;

    /* renamed from: c */
    public InterfaceC37867d f139827c;

    /* renamed from: d */
    public boolean f139828d;

    /* renamed from: e */
    public boolean f139829e;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f11, float f12, int i11, boolean z11) {
        float fAbs;
        int width;
        if (i11 == 1) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            float f13 = 1.0f;
            if (layoutManager instanceof LinearLayoutManager) {
                int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                if (orientation == 0) {
                    fAbs = Math.abs(f12);
                    width = viewHolder.itemView.getHeight();
                } else if (orientation == 1) {
                    fAbs = Math.abs(f11);
                    width = viewHolder.itemView.getWidth();
                }
                f13 = 1.0f - (fAbs / width);
            }
            viewHolder.itemView.setAlpha(f13);
        }
        super.onChildDraw(canvas, recyclerView, viewHolder, f11, f12, i11, z11);
    }

    /* renamed from: a */
    public InterfaceC37865b m155830a() {
        return this.f139826b;
    }

    /* renamed from: b */
    public InterfaceC37866c m155831b() {
        return this.f139825a;
    }

    /* renamed from: c */
    public InterfaceC37867d m155832c() {
        return this.f139827c;
    }

    /* renamed from: d */
    public void m155833d(boolean z11) {
        this.f139828d = z11;
    }

    /* renamed from: e */
    public void m155834e(boolean z11) {
        this.f139829e = z11;
    }

    /* renamed from: f */
    public void m155835f(InterfaceC37865b interfaceC37865b) {
        this.f139826b = interfaceC37865b;
    }

    /* renamed from: g */
    public void m155836g(InterfaceC37866c interfaceC37866c) {
        this.f139825a = interfaceC37866c;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        InterfaceC37866c interfaceC37866c = this.f139825a;
        if (interfaceC37866c != null) {
            return ItemTouchHelper.Callback.makeMovementFlags(interfaceC37866c.m155839b(recyclerView, viewHolder), this.f139825a.m155838a(recyclerView, viewHolder));
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        return layoutManager instanceof GridLayoutManager ? ((LinearLayoutManager) layoutManager).getOrientation() == 0 ? ItemTouchHelper.Callback.makeMovementFlags(15, 3) : ItemTouchHelper.Callback.makeMovementFlags(15, 12) : layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).getOrientation() == 0 ? ItemTouchHelper.Callback.makeMovementFlags(12, 3) : ItemTouchHelper.Callback.makeMovementFlags(3, 12) : ItemTouchHelper.Callback.makeMovementFlags(0, 0);
    }

    /* renamed from: h */
    public void m155837h(InterfaceC37867d interfaceC37867d) {
        this.f139827c = interfaceC37867d;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.f139828d;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return this.f139829e;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        InterfaceC37865b interfaceC37865b = this.f139826b;
        if (interfaceC37865b != null) {
            return interfaceC37865b.mo27100a(viewHolder, viewHolder2);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i11) {
        InterfaceC37865b interfaceC37865b = this.f139826b;
        if (interfaceC37865b != null) {
            interfaceC37865b.mo27101b(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
        InterfaceC37867d interfaceC37867d = this.f139827c;
        if (interfaceC37867d != null) {
            interfaceC37867d.mo27102a(viewHolder, 0);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
        super.onSelectedChanged(viewHolder, i11);
        InterfaceC37867d interfaceC37867d = this.f139827c;
        if (interfaceC37867d != null && i11 != 0) {
            interfaceC37867d.mo27102a(viewHolder, i11);
        }
    }
}
