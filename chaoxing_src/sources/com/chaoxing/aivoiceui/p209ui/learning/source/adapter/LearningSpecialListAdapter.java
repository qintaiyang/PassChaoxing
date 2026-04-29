package com.chaoxing.aivoiceui.p209ui.learning.source.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.model.LearningSpecialTopic;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningDashLineContainer;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningDashLineView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecialListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSpecial> f18663a = new ArrayList();

    /* renamed from: b */
    public final List<LearningSpecial> f18664b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new C6122a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_analysis_special_topic, viewGroup, false)) : new C6123b(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_analysis_special, viewGroup, false));
    }

    /* renamed from: s */
    public final void m21850s(C6122a c6122a, LearningSpecialTopic learningSpecialTopic) {
        int iMin = Math.min(5, learningSpecialTopic.getLevel());
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) c6122a.f18668d.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = c6122a.f18671g.getVisibility() == 0 ? c6122a.f18665a : c6122a.f18665a * 2;
        layoutParams.setMarginStart((c6122a.f18666b * iMin) + ((Math.max(1, iMin) - 1) * c6122a.f18665a));
        c6122a.f18668d.setLayoutParams(layoutParams);
        int i11 = 8;
        c6122a.f18668d.setVisibility(iMin > 0 ? 0 : 8);
        c6122a.f18669e.m21793b(iMin, learningSpecialTopic.isEnd());
        c6122a.f18669e.setVisibility(iMin > 0 ? 0 : 8);
        LearningDashLineView learningDashLineView = c6122a.f18670f;
        if (learningSpecialTopic.isExpand() && c6122a.f18671g.getVisibility() == 0) {
            i11 = 0;
        }
        learningDashLineView.setVisibility(i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSpecialListAdapter$a */
    public static class C6122a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public int f18665a;

        /* renamed from: b */
        public int f18666b;

        /* renamed from: c */
        public View f18667c;

        /* renamed from: d */
        public View f18668d;

        /* renamed from: e */
        public LearningDashLineContainer f18669e;

        /* renamed from: f */
        public LearningDashLineView f18670f;

        /* renamed from: g */
        public ImageView f18671g;

        /* renamed from: h */
        public TextView f18672h;

        /* renamed from: i */
        public ImageView f18673i;

        public C6122a(@NonNull View view) {
            super(view);
            this.f18667c = view.findViewById(C5947R.id.rl_container);
            this.f18668d = view.findViewById(C5947R.id.view_dash_h);
            this.f18669e = (LearningDashLineContainer) view.findViewById(C5947R.id.view_dash_v_container);
            this.f18670f = (LearningDashLineView) view.findViewById(C5947R.id.view_dash_v);
            this.f18671g = (ImageView) view.findViewById(C5947R.id.iv_expand);
            this.f18672h = (TextView) view.findViewById(C5947R.id.tv_title);
            this.f18673i = (ImageView) view.findViewById(C5947R.id.iv_checked);
            this.f18665a = (int) C5659d.m18810a(view.getContext(), 15.0f);
            this.f18666b = (int) C5659d.m18810a(view.getContext(), 6.0f);
            this.f18670f.setOrientation(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSpecialListAdapter$b */
    public static class C6123b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f18674a;

        /* renamed from: b */
        public TextView f18675b;

        /* renamed from: c */
        public TextView f18676c;

        public C6123b(@NonNull View view) {
            super(view);
            this.f18674a = (ImageView) view.findViewById(C5947R.id.iv_check);
            this.f18675b = (TextView) view.findViewById(C5947R.id.tv_title);
            this.f18676c = (TextView) view.findViewById(C5947R.id.tv_time);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18663a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f18663a.get(i11).getSpecialTopic() != null ? 1 : 0;
    }

    /* renamed from: n */
    public final void m21845n(C6123b c6123b, LearningSpecial learningSpecial) {
        c6123b.f18674a.setImageResource(this.f18664b.contains(learningSpecial) ? C5947R.drawable.cxai_ic_learning_checked2 : C5947R.drawable.cxai_ic_learning_unchecked2);
        c6123b.f18675b.setText(learningSpecial.getSpecialData().getTitle());
        c6123b.f18676c.setVisibility(8);
    }

    /* renamed from: p */
    public List<LearningSpecial> m21847p() {
        return this.f18663a;
    }

    /* renamed from: q */
    public LearningSpecial m21848q(int i11) {
        if (i11 < 0 || i11 >= this.f18663a.size()) {
            return null;
        }
        return this.f18663a.get(i11);
    }

    /* renamed from: r */
    public void m21849r(@NonNull List<LearningSpecial> list) {
        this.f18663a.clear();
        this.f18663a.addAll(list);
        notifyDataSetChanged();
    }

    public LearningSpecialListAdapter(List<LearningSpecial> list) {
        this.f18664b = list;
    }

    /* renamed from: o */
    public final void m21846o(C6122a c6122a, LearningSpecial learningSpecial) {
        boolean z11;
        float f11;
        int i11;
        LearningSpecialTopic specialTopic = learningSpecial.getSpecialTopic();
        int i12 = 0;
        if (specialTopic.getChildrenList() != null && !specialTopic.getChildrenList().isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        ImageView imageView = c6122a.f18671g;
        if (specialTopic.isExpand()) {
            f11 = 90.0f;
        } else {
            f11 = 0.0f;
        }
        imageView.setRotation(f11);
        ImageView imageView2 = c6122a.f18671g;
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView2.setVisibility(i11);
        c6122a.f18672h.setText(specialTopic.getTopic());
        boolean zContains = this.f18664b.contains(learningSpecial);
        ImageView imageView3 = c6122a.f18673i;
        if (!zContains) {
            i12 = 4;
        }
        imageView3.setVisibility(i12);
        c6122a.f18667c.setSelected(zContains);
        m21850s(c6122a, specialTopic);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        LearningSpecial learningSpecial = this.f18663a.get(i11);
        if (viewHolder instanceof C6123b) {
            m21845n((C6123b) viewHolder, learningSpecial);
        } else if (viewHolder instanceof C6122a) {
            m21846o((C6122a) viewHolder, learningSpecial);
        }
    }
}
