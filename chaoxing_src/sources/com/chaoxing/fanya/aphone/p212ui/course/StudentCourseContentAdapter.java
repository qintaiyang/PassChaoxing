package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.Content;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import h80.C33605b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseContentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f22728a;

    /* renamed from: b */
    public List<Content> f22729b;

    /* renamed from: c */
    public View.OnClickListener f22730c = new ViewOnClickListenerC7170a();

    /* renamed from: d */
    public InterfaceC7173d f22731d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        ITEM_LABEL,
        ITEM_CONTENT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseContentAdapter$a */
    public class ViewOnClickListenerC7170a implements View.OnClickListener {
        public ViewOnClickListenerC7170a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (StudentCourseContentAdapter.this.f22731d != null) {
                StudentCourseContentAdapter.this.f22731d.mo26524a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseContentAdapter$b */
    public class C7171b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f22733a;

        /* renamed from: b */
        public TextView f22734b;

        public /* synthetic */ C7171b(StudentCourseContentAdapter studentCourseContentAdapter, View view, ViewOnClickListenerC7170a viewOnClickListenerC7170a) {
            this(view);
        }

        public C7171b(View itemView) {
            super(itemView);
            this.f22733a = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f22734b = (TextView) itemView.findViewById(C8207R.id.tv_sub_title);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseContentAdapter$c */
    public class C7172c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f22736a;

        /* renamed from: b */
        public TextView f22737b;

        /* renamed from: c */
        public View f22738c;

        /* renamed from: d */
        public TextView f22739d;

        public /* synthetic */ C7172c(StudentCourseContentAdapter studentCourseContentAdapter, View view, ViewOnClickListenerC7170a viewOnClickListenerC7170a) {
            this(view);
        }

        public C7172c(View itemView) {
            super(itemView);
            this.f22736a = (TextView) itemView.findViewById(C8207R.id.tv_left);
            this.f22738c = itemView.findViewById(C8207R.id.right_view);
            this.f22737b = (TextView) itemView.findViewById(C8207R.id.tv_right);
            this.f22739d = (TextView) itemView.findViewById(C8207R.id.tv_right_2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseContentAdapter$d */
    public interface InterfaceC7173d {
        /* renamed from: a */
        void mo26524a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22729b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f22729b.get(position).getItemType() == Content.ItemType.ITEM_LABEL.ordinal() ? ViewType.ITEM_LABEL.ordinal() : ViewType.ITEM_CONTENT.ordinal();
    }

    /* renamed from: o */
    public final void m26519o(C7171b contentHolder, Content content, int position) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(contentHolder.itemView.getLayoutParams());
        int i11 = position + 1;
        if (i11 == this.f22729b.size() || (i11 < this.f22729b.size() && this.f22729b.get(i11).getItemType() == Content.ItemType.ITEM_LABEL.ordinal())) {
            contentHolder.itemView.setBackgroundResource(C8207R.drawable.bg_course_more_content);
            layoutParams.setMargins(C33605b.m135900a(this.f22728a, 10.0d), 0, C33605b.m135900a(this.f22728a, 10.0d), C33605b.m135900a(this.f22728a, 10.0d));
            contentHolder.itemView.setLayoutParams(layoutParams);
        } else {
            contentHolder.itemView.setBackgroundResource(C8207R.color.white);
            layoutParams.setMargins(C33605b.m135900a(this.f22728a, 10.0d), 0, C33605b.m135900a(this.f22728a, 10.0d), 0);
            contentHolder.itemView.setLayoutParams(layoutParams);
        }
        if (C26117w.m106865q(content.getDescribe())) {
            contentHolder.f22733a.setVisibility(8);
        } else {
            contentHolder.f22733a.setText(content.getDescribe());
            contentHolder.f22733a.setVisibility(0);
        }
        contentHolder.f22734b.setText(content.getNeedStyle());
        if (C26117w.m106865q(content.getNeedStyle())) {
            contentHolder.f22734b.setVisibility(8);
        } else {
            contentHolder.f22734b.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewOnClickListenerC7170a viewOnClickListenerC7170a = null;
        return viewType == ViewType.ITEM_LABEL.ordinal() ? new C7172c(this, LayoutInflater.from(this.f22728a).inflate(C8207R.layout.item_course_label, parent, false), viewOnClickListenerC7170a) : new C7171b(this, LayoutInflater.from(this.f22728a).inflate(C8207R.layout.item_detail_content, parent, false), viewOnClickListenerC7170a);
    }

    /* renamed from: p */
    public final void m26520p(C7172c labelHolder, Content content) {
        labelHolder.f22736a.setText(content.getLeft());
        if (C26117w.m106865q(content.getRight())) {
            labelHolder.f22738c.setVisibility(8);
            return;
        }
        labelHolder.f22737b.setText(this.f22728a.getResources().getString(C8207R.string.course_current_score));
        labelHolder.f22739d.setText(content.getRight() + this.f22728a.getResources().getString(C8207R.string.score));
        labelHolder.f22738c.setVisibility(0);
        View.OnClickListener onClickListener = this.f22730c;
        if (onClickListener != null) {
            labelHolder.f22739d.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: q */
    public void m26521q(InterfaceC7173d itemClickListener) {
        this.f22731d = itemClickListener;
    }

    public StudentCourseContentAdapter(Context context, List<Content> statistics) {
        this.f22729b = new ArrayList();
        this.f22728a = context;
        this.f22729b = statistics;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Content content = this.f22729b.get(position);
        if (holder instanceof C7171b) {
            m26519o((C7171b) holder, content, position);
        } else if (holder instanceof C7172c) {
            m26520p((C7172c) holder, content);
        }
    }
}
