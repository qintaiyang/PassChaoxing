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
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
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
public class EndClassAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f78605a;

    /* renamed from: b */
    public List<Resource> f78606b = new ArrayList();

    /* renamed from: c */
    public LayoutInflater f78607c;

    /* renamed from: o */
    private void m84377o(ShapeableImageView gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            C26119y.m106944r(this.f78605a, ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), gaIcon, defaultIcon, defaultIcon);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.EndClassAdapter$a */
    public static class C21379a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f78608a;

        /* renamed from: b */
        public View f78609b;

        /* renamed from: c */
        public ShapeableImageView f78610c;

        /* renamed from: d */
        public TextView f78611d;

        /* renamed from: e */
        public TextView f78612e;

        /* renamed from: f */
        public TextView f78613f;

        /* renamed from: g */
        public ImageView f78614g;

        public C21379a(View convertView) {
            super(convertView);
            this.f78608a = convertView.findViewById(C8207R.id.itemContainer);
            this.f78609b = convertView.findViewById(C8207R.id.icon);
            this.f78610c = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f78611d = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f78612e = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f78613f = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f78614g = (ImageView) convertView.findViewById(C8207R.id.iv_wisdom_tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f78606b.size();
    }

    /* renamed from: n */
    public void m84378n(List<Resource> list) {
        this.f78606b.clear();
        this.f78606b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C21379a(this.f78607c.inflate(C8207R.layout.item_end_course, parent, false));
    }

    /* renamed from: p */
    public Resource m84379p(int position) {
        return this.f78606b.get(position);
    }

    /* renamed from: q */
    public final void m84380q(C21379a holder, Resource item, Clazz clazz) {
        holder.f78613f.setVisibility(8);
        m84377o(holder.f78610c, clazz.course.imageurl, C25727R.drawable.ic_chaoxing_default);
        holder.f78611d.setText(clazz.course.name);
        holder.f78611d.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f78612e.setText(str);
            holder.f78612e.setVisibility(0);
        }
        if (clazz.course.smartCourseState == 1) {
            holder.f78614g.setVisibility(0);
        } else {
            holder.f78614g.setVisibility(8);
        }
    }

    /* renamed from: r */
    public final void m84381r(C21379a holder, Resource item, Course course) {
        m84377o(holder.f78610c, course.imageurl, C25727R.drawable.ic_chaoxing_default);
        holder.f78611d.setText(course.name);
        holder.f78611d.setVisibility(0);
        holder.f78612e.setText(course.teacherfactor);
        holder.f78612e.setVisibility(0);
        holder.f78613f.setVisibility(0);
        if (course.smartCourseState == 1) {
            holder.f78614g.setVisibility(0);
        } else {
            holder.f78614g.setVisibility(8);
        }
    }

    public EndClassAdapter(Context context) {
        this.f78605a = context;
        this.f78607c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Resource resourceM84379p = m84379p(position);
        Object objM82675A = ResourceClassBridge.m82675A(resourceM84379p);
        if (objM82675A instanceof Course) {
            m84381r((C21379a) holder, resourceM84379p, (Course) objM82675A);
        } else if (objM82675A instanceof Clazz) {
            m84380q((C21379a) holder, resourceM84379p, (Clazz) objM82675A);
        }
    }
}
