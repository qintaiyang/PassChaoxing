package com.chaoxing.aivoiceui.p176ui.learning.source.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.model.LearningSpecialTopic;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningDashLineContainer;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningDashLineView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecialListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSpecial> f16936a = new ArrayList();

    /* renamed from: b */
    public final List<LearningSpecial> f16937b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return i9 == 1 ? new C5596a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_analysis_special_topic, viewGroup, false)) : new C5597b(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_analysis_special, viewGroup, false));
    }

    /* renamed from: s */
    public final void m18604s(C5596a c5596a, LearningSpecialTopic learningSpecialTopic) {
        int iMin = Math.min(5, learningSpecialTopic.getLevel());
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) c5596a.f16941d.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = c5596a.f16944g.getVisibility() == 0 ? c5596a.f16938a : c5596a.f16938a * 2;
        layoutParams.setMarginStart((c5596a.f16939b * iMin) + ((Math.max(1, iMin) - 1) * c5596a.f16938a));
        c5596a.f16941d.setLayoutParams(layoutParams);
        int i9 = 8;
        c5596a.f16941d.setVisibility(iMin > 0 ? 0 : 8);
        c5596a.f16942e.m18547b(iMin, learningSpecialTopic.isEnd());
        c5596a.f16942e.setVisibility(iMin > 0 ? 0 : 8);
        LearningDashLineView learningDashLineView = c5596a.f16943f;
        if (learningSpecialTopic.isExpand() && c5596a.f16944g.getVisibility() == 0) {
            i9 = 0;
        }
        learningDashLineView.setVisibility(i9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSpecialListAdapter$a */
    public static class C5596a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public int f16938a;

        /* renamed from: b */
        public int f16939b;

        /* renamed from: c */
        public View f16940c;

        /* renamed from: d */
        public View f16941d;

        /* renamed from: e */
        public LearningDashLineContainer f16942e;

        /* renamed from: f */
        public LearningDashLineView f16943f;

        /* renamed from: g */
        public ImageView f16944g;

        /* renamed from: h */
        public TextView f16945h;

        /* renamed from: i */
        public ImageView f16946i;

        public C5596a(@NonNull View view) {
            super(view);
            this.f16940c = view.findViewById(C5421R.id.rl_container);
            this.f16941d = view.findViewById(C5421R.id.view_dash_h);
            this.f16942e = (LearningDashLineContainer) view.findViewById(C5421R.id.view_dash_v_container);
            this.f16943f = (LearningDashLineView) view.findViewById(C5421R.id.view_dash_v);
            this.f16944g = (ImageView) view.findViewById(C5421R.id.iv_expand);
            this.f16945h = (TextView) view.findViewById(C5421R.id.tv_title);
            this.f16946i = (ImageView) view.findViewById(C5421R.id.iv_checked);
            this.f16938a = (int) C5133d.m15540a(view.getContext(), 15.0f);
            this.f16939b = (int) C5133d.m15540a(view.getContext(), 6.0f);
            this.f16943f.setOrientation(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSpecialListAdapter$b */
    public static class C5597b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f16947a;

        /* renamed from: b */
        public TextView f16948b;

        /* renamed from: c */
        public TextView f16949c;

        public C5597b(@NonNull View view) {
            super(view);
            this.f16947a = (ImageView) view.findViewById(C5421R.id.iv_check);
            this.f16948b = (TextView) view.findViewById(C5421R.id.tv_title);
            this.f16949c = (TextView) view.findViewById(C5421R.id.tv_time);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16936a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i9) {
        return this.f16936a.get(i9).getSpecialTopic() != null ? 1 : 0;
    }

    /* renamed from: n */
    public final void m18599n(C5597b c5597b, LearningSpecial learningSpecial) {
        c5597b.f16947a.setImageResource(this.f16937b.contains(learningSpecial) ? C5421R.drawable.cxai_ic_learning_checked2 : C5421R.drawable.cxai_ic_learning_unchecked2);
        c5597b.f16948b.setText(learningSpecial.getSpecialData().getTitle());
        c5597b.f16949c.setVisibility(8);
    }

    /* renamed from: p */
    public List<LearningSpecial> m18601p() {
        return this.f16936a;
    }

    /* renamed from: q */
    public LearningSpecial m18602q(int i9) {
        if (i9 < 0 || i9 >= this.f16936a.size()) {
            return null;
        }
        return this.f16936a.get(i9);
    }

    /* renamed from: r */
    public void m18603r(@NonNull List<LearningSpecial> list) {
        this.f16936a.clear();
        this.f16936a.addAll(list);
        notifyDataSetChanged();
    }

    public LearningSpecialListAdapter(List<LearningSpecial> list) {
        this.f16937b = list;
    }

    /* renamed from: o */
    public final void m18600o(C5596a c5596a, LearningSpecial learningSpecial) {
        boolean z9;
        float f10;
        int i9;
        LearningSpecialTopic specialTopic = learningSpecial.getSpecialTopic();
        int i10 = 0;
        if (specialTopic.getChildrenList() != null && !specialTopic.getChildrenList().isEmpty()) {
            z9 = true;
        } else {
            z9 = false;
        }
        ImageView imageView = c5596a.f16944g;
        if (specialTopic.isExpand()) {
            f10 = 90.0f;
        } else {
            f10 = 0.0f;
        }
        imageView.setRotation(f10);
        ImageView imageView2 = c5596a.f16944g;
        if (z9) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        imageView2.setVisibility(i9);
        c5596a.f16945h.setText(specialTopic.getTopic());
        boolean zContains = this.f16937b.contains(learningSpecial);
        ImageView imageView3 = c5596a.f16946i;
        if (!zContains) {
            i10 = 4;
        }
        imageView3.setVisibility(i10);
        c5596a.f16940c.setSelected(zContains);
        m18604s(c5596a, specialTopic);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        LearningSpecial learningSpecial = this.f16936a.get(i9);
        if (viewHolder instanceof C5597b) {
            m18599n((C5597b) viewHolder, learningSpecial);
        } else if (viewHolder instanceof C5596a) {
            m18600o((C5596a) viewHolder, learningSpecial);
        }
    }
}
