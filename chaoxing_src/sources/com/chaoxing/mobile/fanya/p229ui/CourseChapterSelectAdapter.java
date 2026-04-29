package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterSelectAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public ArrayList<Knowledge> f43564a = new ArrayList<>();

    /* renamed from: b */
    public Context f43565b;

    /* renamed from: c */
    public LayoutInflater f43566c;

    /* renamed from: d */
    public InterfaceC12708d f43567d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectAdapter$a */
    public class C12705a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f43568a;

        public C12705a(final Knowledge val$chapter) {
            this.f43568a = val$chapter;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseChapterSelectAdapter.this.f43567d.mo25736b(isChecked, this.f43568a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectAdapter$b */
    public class C12706b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Knowledge f43570a;

        public C12706b(final Knowledge val$chapter) {
            this.f43570a = val$chapter;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseChapterSelectAdapter.this.f43567d.mo25736b(isChecked, this.f43570a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectAdapter$d */
    public interface InterfaceC12708d {
        /* renamed from: a */
        boolean mo25735a(Knowledge chapter);

        /* renamed from: b */
        void mo25736b(boolean selected, Knowledge chapter);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectAdapter$c */
    public static class C12707c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f43572a;

        /* renamed from: b */
        public TextView f43573b;

        /* renamed from: c */
        public TextView f43574c;

        /* renamed from: d */
        public View f43575d;

        public C12707c(View convertView) {
            super(convertView);
            this.f43572a = (CheckBox) convertView.findViewById(C8207R.id.cbSelector);
            this.f43573b = (TextView) convertView.findViewById(C8207R.id.tv_part_index);
            this.f43574c = (TextView) convertView.findViewById(C8207R.id.tv_part_title);
            this.f43575d = convertView.findViewById(C8207R.id.item_divider);
        }
    }

    public Object getItem(int position) {
        return this.f43564a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f43564a.size();
    }

    /* renamed from: o */
    public void m49247o(List<Knowledge> list) {
        this.f43564a.clear();
        this.f43564a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C12707c(this.f43566c.inflate(C8207R.layout.course_chapter_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public final void m49248p(C12707c holder, final Knowledge chapter) {
        holder.f43572a.setOnCheckedChangeListener(null);
        if (chapter.layer == 1) {
            holder.f43572a.setVisibility(0);
            holder.f43575d.setVisibility(8);
            holder.f43572a.setChecked(this.f43567d.mo25735a(chapter));
            holder.f43572a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f43572a.setOnCheckedChangeListener(new C12705a(chapter));
            holder.f43573b.setText(chapter.label);
            holder.f43573b.setTextColor(this.f43565b.getResources().getColor(C8207R.color.normal_title_color));
            holder.f43574c.setText(chapter.name);
            holder.f43574c.setTextSize(17.0f);
            holder.f43574c.setTextColor(this.f43565b.getResources().getColor(C8207R.color.normal_title_color));
            return;
        }
        holder.f43575d.setVisibility(0);
        holder.f43572a.setVisibility(0);
        holder.f43572a.setChecked(this.f43567d.mo25735a(chapter));
        holder.f43572a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f43572a.setOnCheckedChangeListener(new C12706b(chapter));
        holder.f43573b.setText(chapter.label);
        holder.f43573b.setTextColor(Color.parseColor(WheelView.f45510x));
        holder.f43574c.setText(chapter.name);
        holder.f43574c.setTextSize(16.0f);
        holder.f43574c.setTextColor(Color.parseColor(WheelView.f45510x));
    }

    /* renamed from: q */
    public void m49249q(InterfaceC12708d onItemSelectedListener) {
        this.f43567d = onItemSelectedListener;
    }

    public CourseChapterSelectAdapter(Context context) {
        this.f43565b = context;
        this.f43566c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m49248p((C12707c) holder, (Knowledge) getItem(position));
    }
}
