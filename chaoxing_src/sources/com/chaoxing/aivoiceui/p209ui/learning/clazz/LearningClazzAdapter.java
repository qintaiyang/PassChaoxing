package com.chaoxing.aivoiceui.p209ui.learning.clazz;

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
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningClazz> f18580a = new ArrayList();

    /* renamed from: b */
    public final List<LearningClazz> f18581b;

    /* renamed from: c */
    public String f18582c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzAdapter$a */
    public static class C6111a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f18583a;

        /* renamed from: b */
        public TextView f18584b;

        /* renamed from: c */
        public TextView f18585c;

        public C6111a(@NonNull View view) {
            super(view);
            this.f18583a = (ImageView) view.findViewById(C5947R.id.iv_check);
            this.f18584b = (TextView) view.findViewById(C5947R.id.tv_clazz);
            this.f18585c = (TextView) view.findViewById(C5947R.id.tv_student_count);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18580a.size();
    }

    /* renamed from: n */
    public LearningClazz m21722n(int i11) {
        if (i11 < 0 || i11 >= this.f18580a.size()) {
            return null;
        }
        return this.f18580a.get(i11);
    }

    /* renamed from: o */
    public int m21723o(LearningClazz learningClazz) {
        return this.f18580a.indexOf(learningClazz);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6111a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_analysis_clazz, viewGroup, false));
    }

    /* renamed from: q */
    public void m21725q(@NonNull List<LearningClazz> list) {
        this.f18580a.clear();
        this.f18580a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m21726r(String str) {
        this.f18582c = str;
    }

    public LearningClazzAdapter(List<LearningClazz> list) {
        this.f18581b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        int i12;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        LearningClazz learningClazz = this.f18580a.get(i11);
        C6111a c6111a = (C6111a) viewHolder;
        ImageView imageView = c6111a.f18583a;
        if (this.f18581b.contains(learningClazz)) {
            i12 = C5947R.drawable.cxai_ic_learning_checked;
        } else {
            i12 = C5947R.drawable.cxai_ic_learning_unchecked;
        }
        imageView.setImageResource(i12);
        m21724p(c6111a.f18584b, learningClazz.getClazzName());
        c6111a.f18585c.setText(String.format(c6111a.itemView.getContext().getString(C5947R.string.cxai_people_number), Integer.valueOf(learningClazz.getStudentCount())));
    }

    /* renamed from: p */
    public final void m21724p(TextView textView, String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f18582c)) {
            int iIndexOf = str.indexOf(this.f18582c);
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(-16737793), iIndexOf, this.f18582c.length() + iIndexOf, 33);
            }
            textView.setText(spannableString);
            return;
        }
        textView.setText(str);
    }
}
