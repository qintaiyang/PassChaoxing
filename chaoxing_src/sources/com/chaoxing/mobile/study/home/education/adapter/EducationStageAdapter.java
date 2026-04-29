package com.chaoxing.mobile.study.home.education.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.mobile.study.home.education.bean.EducationStage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationStageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f81611a;

    /* renamed from: b */
    public List<Object> f81612b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.adapter.EducationStageAdapter$a */
    public static class C22129a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f81613a;

        /* renamed from: j */
        public void m88137j(EducationStage stage) {
            this.f81613a.setText(stage.getCateName());
        }

        public C22129a(View itemView) {
            super(itemView);
            this.f81613a = (TextView) itemView.findViewById(C8207R.id.tv_education_stage);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.adapter.EducationStageAdapter$b */
    public static class C22130b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f81614a;

        /* renamed from: j */
        public void m88138j(Education education) {
            this.f81614a.setTextColor(Color.parseColor(education.isSelected() ? "#FFFFFF" : "#666666"));
            this.f81614a.setSelected(education.isSelected());
            this.f81614a.setText(education.getEducationName());
        }

        public C22130b(View itemView) {
            super(itemView);
            this.f81614a = (TextView) itemView.findViewById(C8207R.id.tv_education);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new C22129a(LayoutInflater.from(this.f81611a).inflate(C8207R.layout.item_main_page_education_stage, parent, false)) : new C22130b(LayoutInflater.from(this.f81611a).inflate(C8207R.layout.item_main_page_education, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f81612b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f81612b.get(i11) instanceof EducationStage ? 1 : 0;
    }

    public EducationStageAdapter(Context context, List<Object> educationList) {
        this.f81611a = context;
        this.f81612b = educationList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C22129a) {
            ((C22129a) holder).m88137j((EducationStage) this.f81612b.get(position));
        } else if (holder instanceof C22130b) {
            ((C22130b) holder).m88138j((Education) this.f81612b.get(position));
        }
    }
}
