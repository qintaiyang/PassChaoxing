package com.chaoxing.aivoiceui.p176ui.learning.clazz;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningClazz> f16853a = new ArrayList();

    /* renamed from: b */
    public final List<LearningClazz> f16854b;

    /* renamed from: c */
    public String f16855c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzAdapter$a */
    public static class C5585a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f16856a;

        /* renamed from: b */
        public TextView f16857b;

        /* renamed from: c */
        public TextView f16858c;

        public C5585a(@NonNull View view) {
            super(view);
            this.f16856a = (ImageView) view.findViewById(C5421R.id.iv_check);
            this.f16857b = (TextView) view.findViewById(C5421R.id.tv_clazz);
            this.f16858c = (TextView) view.findViewById(C5421R.id.tv_student_count);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16853a.size();
    }

    /* renamed from: n */
    public LearningClazz m18473n(int i9) {
        if (i9 < 0 || i9 >= this.f16853a.size()) {
            return null;
        }
        return this.f16853a.get(i9);
    }

    /* renamed from: o */
    public int m18474o(LearningClazz learningClazz) {
        return this.f16853a.indexOf(learningClazz);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5585a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_analysis_clazz, viewGroup, false));
    }

    /* renamed from: q */
    public void m18476q(@NonNull List<LearningClazz> list) {
        this.f16853a.clear();
        this.f16853a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m18477r(String str) {
        this.f16855c = str;
    }

    public LearningClazzAdapter(List<LearningClazz> list) {
        this.f16854b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        int i10;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        LearningClazz learningClazz = this.f16853a.get(i9);
        C5585a c5585a = (C5585a) viewHolder;
        ImageView imageView = c5585a.f16856a;
        if (this.f16854b.contains(learningClazz)) {
            i10 = C5421R.drawable.cxai_ic_learning_checked;
        } else {
            i10 = C5421R.drawable.cxai_ic_learning_unchecked;
        }
        imageView.setImageResource(i10);
        m18475p(c5585a.f16857b, learningClazz.getClazzName());
        c5585a.f16858c.setText(String.format(c5585a.itemView.getContext().getString(C5421R.string.cxai_people_number), Integer.valueOf(learningClazz.getStudentCount())));
    }

    /* renamed from: p */
    public final void m18475p(TextView textView, String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f16855c)) {
            int iIndexOf = str.indexOf(this.f16855c);
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, this.f16855c.length() + iIndexOf, 33);
            }
            textView.setText(spannableString);
            return;
        }
        textView.setText(str);
    }
}
