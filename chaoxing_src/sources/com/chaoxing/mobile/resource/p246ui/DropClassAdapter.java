package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DropClassAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f78554a;

    /* renamed from: b */
    public List<Resource> f78555b = new ArrayList();

    /* renamed from: c */
    public LayoutInflater f78556c;

    /* renamed from: o */
    private void m84330o(ShapeableImageView gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            C26119y.m106944r(this.f78554a, ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), gaIcon, defaultIcon, defaultIcon);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.DropClassAdapter$a */
    public static class C21367a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f78557a;

        /* renamed from: b */
        public View f78558b;

        /* renamed from: c */
        public ShapeableImageView f78559c;

        /* renamed from: d */
        public TextView f78560d;

        /* renamed from: e */
        public TextView f78561e;

        /* renamed from: f */
        public TextView f78562f;

        /* renamed from: g */
        public ImageView f78563g;

        public C21367a(View convertView) {
            super(convertView);
            this.f78557a = convertView.findViewById(C8207R.id.itemContainer);
            this.f78558b = convertView.findViewById(C8207R.id.icon);
            this.f78559c = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f78560d = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f78561e = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f78562f = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f78563g = (ImageView) convertView.findViewById(C8207R.id.iv_wisdom_tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f78555b.size();
    }

    /* renamed from: n */
    public void m84331n(List<Resource> list) {
        this.f78555b.clear();
        this.f78555b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C21367a(this.f78556c.inflate(C8207R.layout.item_end_course, parent, false));
    }

    /* renamed from: p */
    public Resource m84332p(int position) {
        return this.f78555b.get(position);
    }

    public DropClassAdapter(Context context) {
        this.f78554a = context;
        this.f78556c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m84333q((C21367a) holder, m84332p(position));
    }

    /* renamed from: q */
    public final void m84333q(C21367a holder, Resource dropCourse) {
        Object contents = dropCourse.getContents();
        if (contents instanceof Clazz) {
            Clazz clazz = (Clazz) contents;
            m84330o(holder.f78559c, clazz.course.imageurl, C25727R.drawable.ic_chaoxing_default);
            holder.f78560d.setText(clazz.course.name);
            holder.f78560d.setVisibility(0);
            holder.f78561e.setText(clazz.course.teacherfactor);
            holder.f78561e.setVisibility(0);
            holder.f78562f.setVisibility(8);
            if (clazz.course.smartCourseState == 1) {
                holder.f78563g.setVisibility(0);
            } else {
                holder.f78563g.setVisibility(8);
            }
        }
    }
}
