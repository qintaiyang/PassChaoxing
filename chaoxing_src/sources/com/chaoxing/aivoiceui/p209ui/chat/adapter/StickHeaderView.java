package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5947R;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StickHeaderView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f17879a;

    /* renamed from: b */
    public final RecyclerView.OnScrollListener f17880b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.StickHeaderView$a */
    public class C6012a extends RecyclerView.OnScrollListener {
        public C6012a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            StickHeaderView.this.setStickHeader(recyclerView);
        }
    }

    public StickHeaderView(Context context) {
        this(context, null);
    }

    public StickHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m20913c(final RecyclerView recyclerView, boolean z11) {
        if (!z11) {
            recyclerView.removeOnScrollListener(this.f17880b);
            setVisibility(8);
        } else {
            recyclerView.addOnScrollListener(this.f17880b);
            recyclerView.post(new Runnable() { // from class: m7.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f138778a.setStickHeader(recyclerView);
                }
            });
            setVisibility(0);
        }
    }

    /* renamed from: e */
    public final void m20915e(boolean z11, boolean z12) {
        if (z11) {
            this.f17879a.setImageResource(z12 ? C5947R.drawable.cxai_ic_message_checked : C5947R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f17879a.setImageResource(C5947R.drawable.cxai_ic_message_check_disable);
        }
        this.f17879a.setEnabled(z11);
        this.f17879a.setSelected(z12);
    }

    public StickHeaderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17880b = new C6012a();
        m20914d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStickHeader(RecyclerView recyclerView) {
        float bottom;
        int childCount = recyclerView.getChildCount();
        if (childCount == 0) {
            setVisibility(8);
            return;
        }
        View childAt = recyclerView.getChildAt(childCount - 1);
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(childAt);
        if (!(viewHolderFindContainingViewHolder instanceof AiBaseViewHolder)) {
            setVisibility(8);
            return;
        }
        AiBaseViewHolder aiBaseViewHolder = (AiBaseViewHolder) viewHolderFindContainingViewHolder;
        if (aiBaseViewHolder.mo20876k() < getTop() && childAt.getMeasuredHeight() >= getMeasuredHeight() * 2) {
            if (childAt.getBottom() <= getBottom()) {
                bottom = childAt.getBottom() - getMeasuredHeight();
            } else {
                bottom = 0.0f;
            }
            setTranslationY(bottom);
            if (aiBaseViewHolder.mo20877l() != this.f17879a.isEnabled() || aiBaseViewHolder.mo20878m() != this.f17879a.isSelected()) {
                m20915e(aiBaseViewHolder.mo20877l(), aiBaseViewHolder.mo20878m());
            }
            setVisibility(0);
            return;
        }
        setVisibility(8);
    }

    /* renamed from: d */
    public final void m20914d() {
        this.f17879a = (ImageView) View.inflate(getContext(), C5947R.layout.cxai_view_sticky_header, this).findViewById(C5947R.id.iv_check);
    }

    /* renamed from: f */
    public void m20916f(RecyclerView recyclerView, int i11, AbstractC40454m abstractC40454m) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        int childCount = recyclerView.getChildCount();
        if (childCount > 0 && (viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(recyclerView.getChildAt(childCount - 1))) != null && viewHolderFindContainingViewHolder.getAdapterPosition() == i11) {
            m20915e(abstractC40454m.mo164388H(), abstractC40454m.m164443G());
        }
    }
}
