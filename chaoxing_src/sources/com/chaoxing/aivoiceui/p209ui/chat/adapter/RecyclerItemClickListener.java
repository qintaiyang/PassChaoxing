package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {

    /* renamed from: a */
    public GestureDetector f17876a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.RecyclerItemClickListener$a */
    public class C6011a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView f17877a;

        public C6011a(RecyclerView recyclerView) {
            this.f17877a = recyclerView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NonNull MotionEvent motionEvent) {
            View viewFindChildViewUnder;
            RecyclerView recyclerView = this.f17877a;
            if (((recyclerView instanceof AiChatRecyclerView) && ((AiChatRecyclerView) recyclerView).m21592o()) || (viewFindChildViewUnder = this.f17877a.findChildViewUnder(motionEvent.getX(), motionEvent.getY())) == null) {
                return;
            }
            RecyclerItemClickListener.this.mo20699b(viewFindChildViewUnder, this.f17877a.getChildAdapterPosition(viewFindChildViewUnder));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            View viewFindChildViewUnder = this.f17877a.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (viewFindChildViewUnder == null) {
                return true;
            }
            RecyclerItemClickListener.this.mo20699b(viewFindChildViewUnder, this.f17877a.getChildAdapterPosition(viewFindChildViewUnder));
            return true;
        }
    }

    /* renamed from: b */
    public abstract void mo20699b(View view, int i11);

    /* renamed from: a */
    public final void m20910a(RecyclerView recyclerView) {
        this.f17876a = new GestureDetector(recyclerView.getContext(), new C6011a(recyclerView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f17876a == null) {
            m20910a(recyclerView);
        }
        return recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY()) != null && this.f17876a.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
    }
}
