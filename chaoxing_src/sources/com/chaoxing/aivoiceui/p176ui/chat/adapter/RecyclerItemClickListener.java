package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {

    /* renamed from: a */
    public GestureDetector f16149a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.RecyclerItemClickListener$a */
    public class C5485a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView f16150a;

        public C5485a(RecyclerView recyclerView) {
            this.f16150a = recyclerView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NonNull MotionEvent motionEvent) {
            View viewFindChildViewUnder;
            RecyclerView recyclerView = this.f16150a;
            if (((recyclerView instanceof AiChatRecyclerView) && ((AiChatRecyclerView) recyclerView).m18343o()) || (viewFindChildViewUnder = this.f16150a.findChildViewUnder(motionEvent.getX(), motionEvent.getY())) == null) {
                return;
            }
            RecyclerItemClickListener.this.mo17440b(viewFindChildViewUnder, this.f16150a.getChildAdapterPosition(viewFindChildViewUnder));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            View viewFindChildViewUnder = this.f16150a.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (viewFindChildViewUnder == null) {
                return true;
            }
            RecyclerItemClickListener.this.mo17440b(viewFindChildViewUnder, this.f16150a.getChildAdapterPosition(viewFindChildViewUnder));
            return true;
        }
    }

    /* renamed from: b */
    public abstract void mo17440b(View view, int i9);

    /* renamed from: a */
    public final void m17651a(RecyclerView recyclerView) {
        this.f16149a = new GestureDetector(recyclerView.getContext(), new C5485a(recyclerView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f16149a == null) {
            m17651a(recyclerView);
        }
        return recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY()) != null && this.f16149a.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z9) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
    }
}
