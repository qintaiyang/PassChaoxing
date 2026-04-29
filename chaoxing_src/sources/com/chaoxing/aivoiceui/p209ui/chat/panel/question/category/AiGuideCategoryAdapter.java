package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideCategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: c */
    public static final int f18155c = 100;

    /* renamed from: a */
    public final List<AiGuideCategory> f18156a = new ArrayList();

    /* renamed from: b */
    public int f18157b = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiGuideCategoryAdapter$a */
    public static class C6048a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public FrameLayout f18158a;

        /* renamed from: b */
        public LinearLayout f18159b;

        /* renamed from: c */
        public TextView f18160c;

        /* renamed from: d */
        public ImageView f18161d;

        /* renamed from: j */
        public void m21201j(AiGuideCategory aiGuideCategory) {
            this.f18160c.setText(aiGuideCategory.getTitle());
            this.f18160c.setTextColor(aiGuideCategory.isSelected() ? -1 : -12103847);
            this.f18159b.setSelected(aiGuideCategory.isSelected());
            if (TextUtils.isEmpty(aiGuideCategory.getSelectIcon()) || TextUtils.isEmpty(aiGuideCategory.getUnSelectIcon())) {
                m21202k(aiGuideCategory);
            } else {
                m21203l(aiGuideCategory);
            }
        }

        /* renamed from: l */
        public final void m21203l(AiGuideCategory aiGuideCategory) {
            this.f18161d.setImageBitmap(null);
            ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).load(aiGuideCategory.isSelected() ? aiGuideCategory.getSelectIcon() : aiGuideCategory.getUnSelectIcon()).m17547m1(this.f18161d);
            this.f18161d.setVisibility(0);
        }

        public C6048a(@NonNull View view) {
            super(view);
            this.f18158a = (FrameLayout) view.findViewById(C5947R.id.fl_category_container);
            this.f18159b = (LinearLayout) view.findViewById(C5947R.id.ll_guide_category);
            this.f18160c = (TextView) view.findViewById(C5947R.id.tv_guide_category_title);
            this.f18161d = (ImageView) view.findViewById(C5947R.id.iv_guide_category_tag);
        }

        /* renamed from: k */
        public final void m21202k(AiGuideCategory aiGuideCategory) {
            int iM21195p = AiGuideCategoryAdapter.m21195p(aiGuideCategory.getChannelId(), aiGuideCategory.isSelected());
            if (iM21195p > 0) {
                this.f18161d.setImageResource(iM21195p);
                this.f18161d.setVisibility(0);
            } else {
                this.f18161d.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6048a) {
            m21196n((C6048a) viewHolder, i11);
        }
    }

    /* renamed from: r */
    public void m21199r(List<AiGuideCategory> list) {
        this.f18157b = -1;
        this.f18156a.clear();
        if (list != null) {
            this.f18156a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public static int m21195p(String str, boolean z11) {
        if (TextUtils.equals(str, "1") || TextUtils.equals(str, "5")) {
            return z11 ? C5947R.drawable.cxai_ic_guide_resource_selected : C5947R.drawable.cxai_ic_guide_resource;
        }
        if (TextUtils.equals(str, "2")) {
            return z11 ? C5947R.drawable.cxai_ic_guide_bookshelf_selected : C5947R.drawable.cxai_ic_guide_bookshelf;
        }
        if (TextUtils.equals(str, "3")) {
            return z11 ? C5947R.drawable.cxai_ic_guide_course_selected : C5947R.drawable.cxai_ic_guide_course;
        }
        if (TextUtils.equals(str, "4")) {
            return z11 ? C5947R.drawable.cxai_ic_guide_more_selected : C5947R.drawable.cxai_ic_guide_more;
        }
        if (TextUtils.equals(str, "6")) {
            return C5947R.drawable.cxai_ic_writing;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18156a.size();
    }

    /* renamed from: n */
    public final void m21196n(C6048a c6048a, int i11) {
        int i12;
        c6048a.m21201j(this.f18156a.get(i11));
        int i13 = 4;
        if (i11 == 0) {
            i12 = 4;
            i13 = 0;
        } else {
            i12 = i11 == getItemCount() + (-1) ? 15 : 4;
        }
        c6048a.f18158a.setPadding((int) C5659d.m18810a(c6048a.itemView.getContext(), i13), 0, (int) C5659d.m18810a(c6048a.itemView.getContext(), i12), 0);
    }

    /* renamed from: o */
    public AiGuideCategory m21197o(int i11) {
        if (i11 < 0 || i11 >= this.f18156a.size()) {
            return null;
        }
        return this.f18156a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6048a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_guide_category, viewGroup, false));
    }

    /* renamed from: q */
    public int m21198q() {
        return this.f18157b;
    }

    /* renamed from: s */
    public void m21200s(int i11) {
        int i12 = this.f18157b;
        if (i12 != -1) {
            this.f18156a.get(i12).setSelected(false);
            notifyItemChanged(this.f18157b, 100);
        }
        if (this.f18157b == i11 || i11 < 0 || i11 >= this.f18156a.size()) {
            this.f18157b = -1;
            return;
        }
        this.f18156a.get(i11).setSelected(true);
        notifyItemChanged(i11, 100);
        this.f18157b = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i11);
            return;
        }
        Object obj = list.get(0);
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 100 && (viewHolder instanceof C6048a)) {
            ((C6048a) viewHolder).m21201j(this.f18156a.get(i11));
        }
    }
}
