package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5421R;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StickHeaderView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f16152a;

    /* renamed from: b */
    public final RecyclerView.OnScrollListener f16153b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.StickHeaderView$a */
    public class C5486a extends RecyclerView.OnScrollListener {
        public C5486a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i9, int i10) {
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
    public void m17654c(final RecyclerView recyclerView, boolean z9) {
        if (!z9) {
            recyclerView.removeOnScrollListener(this.f16153b);
            setVisibility(8);
        } else {
            recyclerView.addOnScrollListener(this.f16153b);
            recyclerView.post(new Runnable() { // from class: m7.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19203a.setStickHeader(recyclerView);
                }
            });
            setVisibility(0);
        }
    }

    /* renamed from: e */
    public final void m17656e(boolean z9, boolean z10) {
        if (z9) {
            this.f16152a.setImageResource(z10 ? C5421R.drawable.cxai_ic_message_checked : C5421R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f16152a.setImageResource(C5421R.drawable.cxai_ic_message_check_disable);
        }
        this.f16152a.setEnabled(z9);
        this.f16152a.setSelected(z10);
    }

    public StickHeaderView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16153b = new C5486a();
        m17655d();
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
        if (aiBaseViewHolder.mo17617k() < getTop() && childAt.getMeasuredHeight() >= getMeasuredHeight() * 2) {
            if (childAt.getBottom() <= getBottom()) {
                bottom = childAt.getBottom() - getMeasuredHeight();
            } else {
                bottom = 0.0f;
            }
            setTranslationY(bottom);
            if (aiBaseViewHolder.mo17618l() != this.f16152a.isEnabled() || aiBaseViewHolder.mo17619m() != this.f16152a.isSelected()) {
                m17656e(aiBaseViewHolder.mo17618l(), aiBaseViewHolder.mo17619m());
            }
            setVisibility(0);
            return;
        }
        setVisibility(8);
    }

    /* renamed from: d */
    public final void m17655d() {
        this.f16152a = (ImageView) View.inflate(getContext(), C5421R.layout.cxai_view_sticky_header, this).findViewById(C5421R.id.iv_check);
    }

    /* renamed from: f */
    public void m17657f(RecyclerView recyclerView, int i9, AbstractC7384m abstractC7384m) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        int childCount = recyclerView.getChildCount();
        if (childCount > 0 && (viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(recyclerView.getChildAt(childCount - 1))) != null && viewHolderFindContainingViewHolder.getAdapterPosition() == i9) {
            m17656e(abstractC7384m.mo24610H(), abstractC7384m.m24665G());
        }
    }
}
