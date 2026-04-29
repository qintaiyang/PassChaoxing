package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: f */
    public static final int f22790f = -1;

    /* renamed from: g */
    public static final int f22791g = 0;

    /* renamed from: a */
    public Context f22792a;

    /* renamed from: b */
    public List<StudyStatistics> f22793b;

    /* renamed from: c */
    public Clazz f22794c;

    /* renamed from: d */
    public View.OnClickListener f22795d = new ViewOnClickListenerC7188a();

    /* renamed from: e */
    public InterfaceC7190c f22796e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDetailAdapter$a */
    public class ViewOnClickListenerC7188a implements View.OnClickListener {
        public ViewOnClickListenerC7188a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (StudentCourseDetailAdapter.this.f22796e != null) {
                StudentCourseDetailAdapter.this.f22796e.mo26591a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDetailAdapter$b */
    public class C7189b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RelativeLayout f22798a;

        /* renamed from: b */
        public TextView f22799b;

        /* renamed from: c */
        public TextView f22800c;

        /* renamed from: d */
        public TextView f22801d;

        /* renamed from: e */
        public ImageView f22802e;

        /* renamed from: f */
        public ImageView f22803f;

        /* renamed from: g */
        public ImageView f22804g;

        /* renamed from: h */
        public View f22805h;

        /* renamed from: i */
        public View f22806i;

        public /* synthetic */ C7189b(StudentCourseDetailAdapter studentCourseDetailAdapter, View view, ViewOnClickListenerC7188a viewOnClickListenerC7188a) {
            this(view);
        }

        public C7189b(View itemView) {
            super(itemView);
            this.f22799b = (TextView) itemView.findViewById(C8207R.id.categoryTv);
            this.f22800c = (TextView) itemView.findViewById(C8207R.id.ratioTv);
            this.f22801d = (TextView) itemView.findViewById(C8207R.id.percentTv);
            this.f22802e = (ImageView) itemView.findViewById(C8207R.id.iv_bottomLine);
            this.f22803f = (ImageView) itemView.findViewById(C8207R.id.iv_upLine);
            this.f22804g = (ImageView) itemView.findViewById(C8207R.id.categoryIcon);
            this.f22805h = itemView.findViewById(C8207R.id.divider_bottom);
            this.f22806i = itemView.findViewById(C8207R.id.divider_up);
            this.f22798a = (RelativeLayout) itemView.findViewById(C8207R.id.recordLayout);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseDetailAdapter$c */
    public interface InterfaceC7190c {
        /* renamed from: a */
        void mo26591a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22793b.size();
    }

    /* renamed from: o */
    public void m26581o(InterfaceC7190c itemClickListener) {
        this.f22796e = itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C7189b(this, LayoutInflater.from(this.f22792a).inflate(C8207R.layout.item_student_course_study_record, parent, false), null);
    }

    public StudentCourseDetailAdapter(Context context, List<StudyStatistics> statistics, Clazz clazz) {
        this.f22793b = new ArrayList();
        this.f22792a = context;
        this.f22793b = statistics;
        this.f22794c = clazz;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C7189b) {
            C7189b c7189b = (C7189b) holder;
            StudyStatistics studyStatistics = this.f22793b.get(position);
            if (!C26117w.m106867s(studyStatistics.getLeft())) {
                c7189b.f22800c.setText(studyStatistics.getLeft());
            }
            if (!C26117w.m106867s(studyStatistics.getRight())) {
                c7189b.f22801d.setText(studyStatistics.getRight());
            }
            if (!C26117w.m106867s(studyStatistics.getType())) {
                c7189b.f22799b.setText(studyStatistics.type);
            }
            if (!C26117w.m106867s(studyStatistics.getImage())) {
                ComponentCallbacks2C5403c.m17354E(this.f22792a).load(studyStatistics.getImage()).m17547m1(c7189b.f22804g);
            }
            if (position == 0) {
                c7189b.f22803f.setVisibility(8);
            } else if (position > 0) {
                c7189b.f22803f.setVisibility(0);
                c7189b.f22806i.setVisibility(0);
            }
            if (position == this.f22793b.size() - 1) {
                c7189b.f22802e.setVisibility(8);
                c7189b.f22805h.setVisibility(8);
            }
            c7189b.f22798a.setTag(Integer.valueOf(position));
            c7189b.f22798a.setOnClickListener(this.f22795d);
        }
    }
}
