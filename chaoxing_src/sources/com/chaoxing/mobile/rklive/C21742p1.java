package com.chaoxing.mobile.rklive;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.DecimalFormat;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21742p1 extends RecyclerView.Adapter<a> {

    /* renamed from: a */
    public List<RkChapterEntity> f80228a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.p1$a */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f80229a;

        /* renamed from: b */
        public TextView f80230b;

        /* renamed from: c */
        public TextView f80231c;

        /* renamed from: d */
        public TextView f80232d;

        public a(View itemView) {
            super(itemView);
            this.f80229a = (TextView) itemView.findViewById(C8207R.id.chapter_index);
            this.f80230b = (TextView) itemView.findViewById(C8207R.id.chapter_title);
            this.f80231c = (TextView) itemView.findViewById(C8207R.id.teacher_name);
            this.f80232d = (TextView) itemView.findViewById(C8207R.id.size);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RkChapterEntity> list = this.f80228a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m86051o(@NonNull a holder, int position) {
        RkChapterEntity rkChapterEntity = this.f80228a.get(position);
        holder.f80229a.setText(String.valueOf(rkChapterEntity.getChapterIndex()));
        holder.f80230b.setText(rkChapterEntity.getChapterName());
        holder.f80232d.setText(m86050n(rkChapterEntity) + "M");
        try {
            holder.f80231c.setText(new JSONObject(rkChapterEntity.getTeacher()).getString("teacherName"));
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
    }

    public C21742p1(List<RkChapterEntity> datas) {
        this.f80228a = datas;
    }

    /* renamed from: n */
    public final String m86050n(RkChapterEntity entity) {
        return new DecimalFormat("#0.0").format((entity.getTotalSize() / 1024.0d) / 1024.0d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m86051o((a) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_rk_offline_download_chapter, (ViewGroup) null));
    }
}
