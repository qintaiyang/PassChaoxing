package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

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
import com.baidu.geofence.GeoFence;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideCategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: c */
    public static final int f16428c = 100;

    /* renamed from: a */
    public final List<AiGuideCategory> f16429a = new ArrayList();

    /* renamed from: b */
    public int f16430b = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiGuideCategoryAdapter$a */
    public static class C5522a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public FrameLayout f16431a;

        /* renamed from: b */
        public LinearLayout f16432b;

        /* renamed from: c */
        public TextView f16433c;

        /* renamed from: d */
        public ImageView f16434d;

        /* renamed from: j */
        public void m17950j(AiGuideCategory aiGuideCategory) {
            this.f16433c.setText(aiGuideCategory.getTitle());
            this.f16433c.setTextColor(aiGuideCategory.isSelected() ? -1 : -12103847);
            this.f16432b.setSelected(aiGuideCategory.isSelected());
            if (TextUtils.isEmpty(aiGuideCategory.getSelectIcon()) || TextUtils.isEmpty(aiGuideCategory.getUnSelectIcon())) {
                m17951k(aiGuideCategory);
            } else {
                m17952l(aiGuideCategory);
            }
        }

        /* renamed from: l */
        public final void m17952l(AiGuideCategory aiGuideCategory) {
            this.f16434d.setImageBitmap(null);
            ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).load(aiGuideCategory.isSelected() ? aiGuideCategory.getSelectIcon() : aiGuideCategory.getUnSelectIcon()).m14277m1(this.f16434d);
            this.f16434d.setVisibility(0);
        }

        public C5522a(@NonNull View view) {
            super(view);
            this.f16431a = (FrameLayout) view.findViewById(C5421R.id.fl_category_container);
            this.f16432b = (LinearLayout) view.findViewById(C5421R.id.ll_guide_category);
            this.f16433c = (TextView) view.findViewById(C5421R.id.tv_guide_category_title);
            this.f16434d = (ImageView) view.findViewById(C5421R.id.iv_guide_category_tag);
        }

        /* renamed from: k */
        public final void m17951k(AiGuideCategory aiGuideCategory) {
            int iM17944p = AiGuideCategoryAdapter.m17944p(aiGuideCategory.getChannelId(), aiGuideCategory.isSelected());
            if (iM17944p > 0) {
                this.f16434d.setImageResource(iM17944p);
                this.f16434d.setVisibility(0);
            } else {
                this.f16434d.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5522a) {
            m17945n((C5522a) viewHolder, i9);
        }
    }

    /* renamed from: r */
    public void m17948r(List<AiGuideCategory> list) {
        this.f16430b = -1;
        this.f16429a.clear();
        if (list != null) {
            this.f16429a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public static int m17944p(String str, boolean z9) {
        if (TextUtils.equals(str, "1") || TextUtils.equals(str, GeoFence.BUNDLE_KEY_FENCE)) {
            return z9 ? C5421R.drawable.cxai_ic_guide_resource_selected : C5421R.drawable.cxai_ic_guide_resource;
        }
        if (TextUtils.equals(str, "2")) {
            return z9 ? C5421R.drawable.cxai_ic_guide_bookshelf_selected : C5421R.drawable.cxai_ic_guide_bookshelf;
        }
        if (TextUtils.equals(str, "3")) {
            return z9 ? C5421R.drawable.cxai_ic_guide_course_selected : C5421R.drawable.cxai_ic_guide_course;
        }
        if (TextUtils.equals(str, GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
            return z9 ? C5421R.drawable.cxai_ic_guide_more_selected : C5421R.drawable.cxai_ic_guide_more;
        }
        if (TextUtils.equals(str, AiChannelData.channel_writing)) {
            return C5421R.drawable.cxai_ic_writing;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16429a.size();
    }

    /* renamed from: n */
    public final void m17945n(C5522a c5522a, int i9) {
        int i10;
        c5522a.m17950j(this.f16429a.get(i9));
        int i11 = 4;
        if (i9 == 0) {
            i10 = 4;
            i11 = 0;
        } else {
            i10 = i9 == getItemCount() + (-1) ? 15 : 4;
        }
        c5522a.f16431a.setPadding((int) C5133d.m15540a(c5522a.itemView.getContext(), i11), 0, (int) C5133d.m15540a(c5522a.itemView.getContext(), i10), 0);
    }

    /* renamed from: o */
    public AiGuideCategory m17946o(int i9) {
        if (i9 < 0 || i9 >= this.f16429a.size()) {
            return null;
        }
        return this.f16429a.get(i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5522a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_guide_category, viewGroup, false));
    }

    /* renamed from: q */
    public int m17947q() {
        return this.f16430b;
    }

    /* renamed from: s */
    public void m17949s(int i9) {
        int i10 = this.f16430b;
        if (i10 != -1) {
            this.f16429a.get(i10).setSelected(false);
            notifyItemChanged(this.f16430b, 100);
        }
        if (this.f16430b == i9 || i9 < 0 || i9 >= this.f16429a.size()) {
            this.f16430b = -1;
            return;
        }
        this.f16429a.get(i9).setSelected(true);
        notifyItemChanged(i9, 100);
        this.f16430b = i9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i9);
            return;
        }
        Object obj = list.get(0);
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 100 && (viewHolder instanceof C5522a)) {
            ((C5522a) viewHolder).m17950j(this.f16429a.get(i9));
        }
    }
}
