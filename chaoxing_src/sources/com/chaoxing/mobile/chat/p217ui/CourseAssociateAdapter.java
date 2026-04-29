package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseAssociateAdapter extends RecyclerView.Adapter<C9473d> {

    /* renamed from: a */
    public Context f31727a;

    /* renamed from: b */
    public List<Course> f31728b;

    /* renamed from: c */
    public InterfaceC9472c f31729c;

    /* renamed from: d */
    public boolean f31730d;

    /* renamed from: e */
    public boolean f31731e;

    /* renamed from: f */
    public List<Course> f31732f = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateAdapter$a */
    public class C9470a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Course f31733a;

        public C9470a(final Course val$course) {
            this.f31733a = val$course;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CourseAssociateAdapter.this.f31732f.add(this.f31733a);
            } else {
                CourseAssociateAdapter.this.f31732f.remove(this.f31733a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateAdapter$b */
    public class ViewOnClickListenerC9471b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Course f31735a;

        public ViewOnClickListenerC9471b(final Course val$course) {
            this.f31735a = val$course;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseAssociateAdapter.this.f31729c != null) {
                CourseAssociateAdapter.this.f31729c.mo36503y0(this.f31735a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateAdapter$c */
    public interface InterfaceC9472c {
        /* renamed from: v0 */
        void mo36502v0(Course course);

        /* renamed from: y0 */
        void mo36503y0(Course course);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateAdapter$d */
    public static class C9473d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f31737a;

        /* renamed from: b */
        public CircleImageView f31738b;

        /* renamed from: c */
        public TextView f31739c;

        /* renamed from: d */
        public TextView f31740d;

        /* renamed from: e */
        public ImageView f31741e;

        public C9473d(View itemView) {
            super(itemView);
            this.f31737a = (CheckBox) itemView.findViewById(C8207R.id.cb_selected);
            this.f31738b = (CircleImageView) itemView.findViewById(C8207R.id.ivPhoto);
            this.f31739c = (TextView) itemView.findViewById(C8207R.id.tv_course_name);
            this.f31740d = (TextView) itemView.findViewById(C8207R.id.tv_owner_name);
            this.f31741e = (ImageView) itemView.findViewById(C8207R.id.iv_next);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Course> list = this.f31728b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: q */
    public List<Course> m36525q() {
        return this.f31732f;
    }

    /* renamed from: r */
    public void m36526r(@NonNull C9473d holder, int position) {
        m36529u(holder, this.f31728b.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C9473d onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C9473d(LayoutInflater.from(this.f31727a).inflate(C8207R.layout.item_course_associate, parent, false));
    }

    /* renamed from: t */
    public void m36528t(boolean cancelAssociate) {
        this.f31731e = cancelAssociate;
    }

    /* renamed from: v */
    public void m36530v(InterfaceC9472c itemClickListener) {
        this.f31729c = itemClickListener;
    }

    /* renamed from: w */
    public void m36531w(boolean selectMode) {
        this.f31730d = selectMode;
    }

    public CourseAssociateAdapter(Context context, List<Course> courseList) {
        this.f31727a = context;
        this.f31728b = courseList;
    }

    /* renamed from: n */
    public static /* synthetic */ void m36522n(C9473d c9473d, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        c9473d.f31737a.setChecked(!c9473d.f31737a.isChecked());
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m36526r((C9473d) holder, position);
    }

    /* renamed from: u */
    public final void m36529u(final C9473d viewHolder, Course course) {
        viewHolder.f31739c.setText(course.name);
        viewHolder.f31740d.setText(course.teacherfactor);
        String strM98171b = ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b();
        Context context = this.f31727a;
        CircleImageView circleImageView = viewHolder.f31738b;
        int i11 = C8207R.drawable.ic_default_image;
        C26119y.m106944r(context, strM98171b, circleImageView, i11, i11);
        if (this.f31730d) {
            viewHolder.f31737a.setSelected(this.f31732f.contains(course));
            viewHolder.f31737a.setVisibility(0);
            viewHolder.f31741e.setVisibility(8);
        } else {
            viewHolder.f31741e.setVisibility(0);
            viewHolder.f31737a.setVisibility(8);
        }
        viewHolder.f31737a.setOnCheckedChangeListener(new C9470a(course));
        if (this.f31730d) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.h2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseAssociateAdapter.m36522n(viewHolder, view);
                }
            });
        } else {
            viewHolder.itemView.setOnClickListener(new ViewOnClickListenerC9471b(course));
        }
    }
}
