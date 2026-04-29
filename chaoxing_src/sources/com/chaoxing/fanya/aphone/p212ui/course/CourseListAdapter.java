package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public List<Course> f22303a;

    /* renamed from: b */
    public Context f22304b;

    /* renamed from: c */
    public SparseBooleanArray f22305c = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseListAdapter$a */
    public class C7045a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ int f22306a;

        public C7045a(final int val$position) {
            this.f22306a = val$position;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseListAdapter.this.f22305c.clear();
            CourseListAdapter.this.f22305c.put(this.f22306a, isChecked);
            CourseListAdapter.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseListAdapter$b */
    public class C7046b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f22308a;

        /* renamed from: b */
        public RoundedImageView f22309b;

        /* renamed from: c */
        public TextView f22310c;

        /* renamed from: d */
        public TextView f22311d;

        /* renamed from: e */
        public TextView f22312e;

        /* renamed from: f */
        public TextView f22313f;

        public C7046b(View convertView) {
            super(convertView);
            this.f22308a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f22309b = (RoundedImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f22310c = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f22311d = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f22312e = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            this.f22313f = (TextView) convertView.findViewById(C8207R.id.tv_content);
        }
    }

    /* renamed from: o */
    public Course m26108o() {
        for (int i11 = 0; i11 < this.f22303a.size(); i11++) {
            if (this.f22305c.get(i11)) {
                return this.f22303a.get(i11);
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22303a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C7046b(LayoutInflater.from(this.f22304b).inflate(C8207R.layout.item_course_list_item, parent, false));
    }

    /* renamed from: p */
    public final void m26109p(C7046b holder, Course course, int position) {
        String strM98171b = ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b();
        Context context = this.f22304b;
        RoundedImageView roundedImageView = holder.f22309b;
        int i11 = C8207R.drawable.ic_default_image;
        C26119y.m106944r(context, strM98171b, roundedImageView, i11, i11);
        holder.f22310c.setText(course.name);
        holder.f22310c.setVisibility(0);
        holder.f22313f.setText(course.teacherfactor);
        holder.f22313f.setVisibility(0);
        holder.f22311d.setVisibility(0);
        holder.f22308a.setOnCheckedChangeListener(null);
        if (this.f22305c.get(position)) {
            holder.f22308a.setChecked(true);
        } else {
            holder.f22308a.setChecked(false);
        }
        holder.f22308a.setOnCheckedChangeListener(null);
        holder.f22308a.setOnCheckedChangeListener(new C7045a(position));
    }

    public CourseListAdapter(Context context, List<Course> list) {
        this.f22303a = list;
        this.f22304b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Course course = this.f22303a.get(position);
        if (holder instanceof C7046b) {
            m26109p((C7046b) holder, course, position);
        }
    }
}
