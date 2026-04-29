package com.chad.library.adapter.base;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.listener.InterfaceC5643a;
import com.chad.library.adapter.base.listener.InterfaceC5644b;
import com.chaychan.adapter.C25197R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseItemDraggableAdapter<T, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {

    /* renamed from: P0 */
    public static final int f16688P0 = 0;

    /* renamed from: V0 */
    public static final String f16689V0 = "Item drag and item swipe should pass the same ItemTouchHelper";

    /* renamed from: C0 */
    public View.OnLongClickListener f16690C0;

    /* renamed from: V */
    public int f16691V;

    /* renamed from: W */
    public ItemTouchHelper f16692W;

    /* renamed from: X */
    public boolean f16693X;

    /* renamed from: Y */
    public boolean f16694Y;

    /* renamed from: Z */
    public InterfaceC5643a f16695Z;

    /* renamed from: a0 */
    public InterfaceC5644b f16696a0;

    /* renamed from: b0 */
    public boolean f16697b0;

    /* renamed from: c0 */
    public View.OnTouchListener f16698c0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseItemDraggableAdapter$a */
    public class ViewOnLongClickListenerC5623a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC5623a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            BaseItemDraggableAdapter baseItemDraggableAdapter = BaseItemDraggableAdapter.this;
            ItemTouchHelper itemTouchHelper = baseItemDraggableAdapter.f16692W;
            if (itemTouchHelper != null && baseItemDraggableAdapter.f16693X) {
                itemTouchHelper.startDrag((RecyclerView.ViewHolder) view.getTag(C25197R.id.BaseQuickAdapter_viewholder_support));
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseItemDraggableAdapter$b */
    public class ViewOnTouchListenerC5624b implements View.OnTouchListener {
        public ViewOnTouchListenerC5624b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (MotionEventCompat.getActionMasked(motionEvent) == 0) {
                BaseItemDraggableAdapter baseItemDraggableAdapter = BaseItemDraggableAdapter.this;
                if (!baseItemDraggableAdapter.f16697b0) {
                    ItemTouchHelper itemTouchHelper = baseItemDraggableAdapter.f16692W;
                    if (itemTouchHelper != null && baseItemDraggableAdapter.f16693X) {
                        itemTouchHelper.startDrag((RecyclerView.ViewHolder) view.getTag(C25197R.id.BaseQuickAdapter_viewholder_support));
                        return true;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public BaseItemDraggableAdapter(List<T> list) {
        super(list);
        this.f16691V = 0;
        this.f16693X = false;
        this.f16694Y = false;
        this.f16697b0 = true;
    }

    /* renamed from: W1 */
    public void m18480W1() {
        this.f16693X = false;
        this.f16692W = null;
    }

    /* renamed from: X1 */
    public void m18481X1() {
        this.f16694Y = false;
    }

    /* renamed from: Y1 */
    public void m18482Y1(@NonNull ItemTouchHelper itemTouchHelper) {
        m18483Z1(itemTouchHelper, 0, true);
    }

    /* renamed from: Z1 */
    public void m18483Z1(@NonNull ItemTouchHelper itemTouchHelper, int i11, boolean z11) {
        this.f16693X = true;
        this.f16692W = itemTouchHelper;
        m18499p2(i11);
        m18498o2(z11);
    }

    /* renamed from: a2 */
    public void m18484a2() {
        this.f16694Y = true;
    }

    /* renamed from: c2 */
    public final boolean m18486c2(int i11) {
        return i11 >= 0 && i11 < this.f16714A.size();
    }

    /* renamed from: d2 */
    public boolean m18487d2() {
        return this.f16693X;
    }

    /* renamed from: e2 */
    public boolean m18488e2() {
        return this.f16694Y;
    }

    /* renamed from: f2 */
    public void m18489f2(RecyclerView.ViewHolder viewHolder) {
        InterfaceC5643a interfaceC5643a = this.f16695Z;
        if (interfaceC5643a == null || !this.f16693X) {
            return;
        }
        interfaceC5643a.m18720a(viewHolder, m18485b2(viewHolder));
    }

    /* renamed from: h2 */
    public void m18491h2(RecyclerView.ViewHolder viewHolder) {
        InterfaceC5643a interfaceC5643a = this.f16695Z;
        if (interfaceC5643a == null || !this.f16693X) {
            return;
        }
        interfaceC5643a.m18722c(viewHolder, m18485b2(viewHolder));
    }

    /* renamed from: i2 */
    public void m18492i2(RecyclerView.ViewHolder viewHolder) {
        InterfaceC5644b interfaceC5644b = this.f16696a0;
        if (interfaceC5644b == null || !this.f16694Y) {
            return;
        }
        interfaceC5644b.m18724b(viewHolder, m18485b2(viewHolder));
    }

    /* renamed from: j2 */
    public void m18493j2(RecyclerView.ViewHolder viewHolder) {
        InterfaceC5644b interfaceC5644b = this.f16696a0;
        if (interfaceC5644b == null || !this.f16694Y) {
            return;
        }
        interfaceC5644b.m18726d(viewHolder, m18485b2(viewHolder));
    }

    /* renamed from: k2 */
    public void m18494k2(RecyclerView.ViewHolder viewHolder) {
        InterfaceC5644b interfaceC5644b = this.f16696a0;
        if (interfaceC5644b != null && this.f16694Y) {
            interfaceC5644b.m18723a(viewHolder, m18485b2(viewHolder));
        }
        int iM18485b2 = m18485b2(viewHolder);
        if (m18486c2(iM18485b2)) {
            this.f16714A.remove(iM18485b2);
            notifyItemRemoved(viewHolder.getAdapterPosition());
        }
    }

    /* renamed from: l2 */
    public void m18495l2(Canvas canvas, RecyclerView.ViewHolder viewHolder, float f11, float f12, boolean z11) {
        InterfaceC5644b interfaceC5644b = this.f16696a0;
        if (interfaceC5644b == null || !this.f16694Y) {
            return;
        }
        interfaceC5644b.m18725c(canvas, viewHolder, f11, f12, z11);
    }

    /* renamed from: m2 */
    public void m18496m2(InterfaceC5643a interfaceC5643a) {
        this.f16695Z = interfaceC5643a;
    }

    /* renamed from: n2 */
    public void m18497n2(InterfaceC5644b interfaceC5644b) {
        this.f16696a0 = interfaceC5644b;
    }

    /* renamed from: o2 */
    public void m18498o2(boolean z11) {
        this.f16697b0 = z11;
        if (z11) {
            this.f16698c0 = null;
            this.f16690C0 = new ViewOnLongClickListenerC5623a();
        } else {
            this.f16698c0 = new ViewOnTouchListenerC5624b();
            this.f16690C0 = null;
        }
    }

    /* renamed from: p2 */
    public void m18499p2(int i11) {
        this.f16691V = i11;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: T0 */
    public void mo18479T0(K k11, int i11) {
        super.mo18479T0(k11, i11);
        int itemViewType = k11.getItemViewType();
        if (this.f16692W != null && this.f16693X && itemViewType != 546 && itemViewType != 273 && itemViewType != 1365 && itemViewType != 819) {
            int i12 = this.f16691V;
            if (i12 != 0) {
                View viewM18688t = k11.m18688t(i12);
                if (viewM18688t != null) {
                    viewM18688t.setTag(C25197R.id.BaseQuickAdapter_viewholder_support, k11);
                    if (this.f16697b0) {
                        viewM18688t.setOnLongClickListener(this.f16690C0);
                        return;
                    } else {
                        viewM18688t.setOnTouchListener(this.f16698c0);
                        return;
                    }
                }
                return;
            }
            k11.itemView.setTag(C25197R.id.BaseQuickAdapter_viewholder_support, k11);
            k11.itemView.setOnLongClickListener(this.f16690C0);
        }
    }

    /* renamed from: b2 */
    public int m18485b2(RecyclerView.ViewHolder viewHolder) {
        return viewHolder.getAdapterPosition() - m18604k0();
    }

    /* renamed from: g2 */
    public void m18490g2(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int iM18485b2 = m18485b2(viewHolder);
        int iM18485b22 = m18485b2(viewHolder2);
        if (m18486c2(iM18485b2) && m18486c2(iM18485b22)) {
            if (iM18485b2 < iM18485b22) {
                int i11 = iM18485b2;
                while (i11 < iM18485b22) {
                    int i12 = i11 + 1;
                    Collections.swap(this.f16714A, i11, i12);
                    i11 = i12;
                }
            } else {
                for (int i13 = iM18485b2; i13 > iM18485b22; i13--) {
                    Collections.swap(this.f16714A, i13, i13 - 1);
                }
            }
            notifyItemMoved(viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        }
        InterfaceC5643a interfaceC5643a = this.f16695Z;
        if (interfaceC5643a != null && this.f16693X) {
            interfaceC5643a.m18721b(viewHolder, iM18485b2, viewHolder2, iM18485b22);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        mo18479T0((BaseViewHolder) viewHolder, i11);
    }

    public BaseItemDraggableAdapter(int i11, List<T> list) {
        super(i11, list);
        this.f16691V = 0;
        this.f16693X = false;
        this.f16694Y = false;
        this.f16697b0 = true;
    }
}
