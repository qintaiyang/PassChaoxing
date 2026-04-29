package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f78352a;

    /* renamed from: b */
    public List<Resource> f78353b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        RESOURCE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListAdapter$a */
    public class C21316a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f78354a;

        /* renamed from: b */
        public RoundedImageView f78355b;

        /* renamed from: c */
        public TextView f78356c;

        public C21316a(View view) {
            super(view);
            this.f78354a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f78355b = (RoundedImageView) view.findViewById(C8207R.id.iv_logo);
            this.f78356c = (TextView) view.findViewById(C8207R.id.tv_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CourseListAdapter$b */
    public class C21317b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f78358a;

        /* renamed from: b */
        public RoundedImageView f78359b;

        /* renamed from: c */
        public TextView f78360c;

        /* renamed from: d */
        public View f78361d;

        /* renamed from: e */
        public TextView f78362e;

        public C21317b(View view) {
            super(view);
            this.f78358a = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f78359b = (RoundedImageView) view.findViewById(C8207R.id.iv_logo);
            this.f78360c = (TextView) view.findViewById(C8207R.id.tv_content);
            this.f78361d = view.findViewById(C8207R.id.tag);
            this.f78362e = (TextView) view.findViewById(C8207R.id.tv_tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f78353b.size();
    }

    /* renamed from: n */
    public Resource m84128n(int position) {
        return this.f78353b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ViewType.FOLDER.ordinal() ? new C21316a(LayoutInflater.from(this.f78352a).inflate(C8207R.layout.item_course_folder_item, parent, false)) : new C21317b(LayoutInflater.from(this.f78352a).inflate(C8207R.layout.item_course_item, parent, false));
    }

    public CourseListAdapter(Context context, List<Resource> courseList) {
        this.f78352a = context;
        this.f78353b = courseList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(m84128n(position).getCataid(), "100000017")) {
            return ViewType.FOLDER.ordinal();
        }
        return ViewType.RESOURCE.ordinal();
    }

    /* renamed from: o */
    public final void m84129o(C21316a holder, Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            holder.f78355b.setImageResource(C25727R.drawable.ic_folder_private);
            holder.f78354a.setText(((FolderInfo) contents).getFolderName());
            holder.f78356c.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Resource resourceM84128n = m84128n(position);
        if (holder instanceof C21316a) {
            m84129o((C21316a) holder, resourceM84128n);
        } else {
            m84130p((C21317b) holder, resourceM84128n);
        }
    }

    /* renamed from: p */
    public final void m84130p(C21317b holder, Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof Clazz) {
            Clazz clazz = (Clazz) contents;
            C26119y.m106942q(this.f78352a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f78359b, C8207R.drawable.ic_default_image);
            holder.f78358a.setText(clazz.course.name);
            String str = clazz.course.teacherfactor;
            if (!C26117w.m106867s(str)) {
                holder.f78360c.setText(str);
                holder.f78360c.setVisibility(0);
            } else {
                holder.f78360c.setVisibility(8);
            }
            holder.f78361d.setVisibility(8);
            return;
        }
        if (contents instanceof Course) {
            Course course = (Course) contents;
            C26119y.m106942q(this.f78352a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f78359b, C8207R.drawable.ic_default_image);
            holder.f78358a.setText(course.name);
            String str2 = course.teacherfactor;
            if (!C26117w.m106867s(str2)) {
                holder.f78360c.setText(str2);
                holder.f78360c.setVisibility(0);
            } else {
                holder.f78360c.setVisibility(8);
            }
            holder.f78361d.setVisibility(0);
            holder.f78362e.setVisibility(0);
        }
    }
}
