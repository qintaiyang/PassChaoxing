package com.chaoxing.mobile.fanya;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType;
import com.chaoxing.mobile.main.C16970h;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12278l extends PopupWindow {

    /* renamed from: a */
    public List<HasPermissionTeacherAndType.Teacher> f42220a;

    /* renamed from: b */
    public String f42221b;

    /* renamed from: c */
    public c f42222c;

    /* renamed from: d */
    public Context f42223d;

    /* renamed from: e */
    public RecyclerView f42224e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12278l.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.l$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ HasPermissionTeacherAndType.Teacher f42226a;

        public b(final HasPermissionTeacherAndType.Teacher val$teacher) {
            this.f42226a = val$teacher;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C12278l.this.f42222c != null) {
                C12278l.this.f42222c.mo47421a(this.f42226a);
                C12278l.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.l$c */
    public interface c {
        /* renamed from: a */
        void mo47421a(HasPermissionTeacherAndType.Teacher teacher);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.l$d */
    public class d extends RecyclerView.Adapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.l$d$a */
        public class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f42229a;

            /* renamed from: b */
            public LinearLayout f42230b;

            public a(View view) {
                super(view);
                this.f42229a = (TextView) view.findViewById(C8207R.id.tv_item);
                this.f42230b = (LinearLayout) view.findViewById(C8207R.id.ll_container);
            }
        }

        public d() {
        }

        public /* synthetic */ d(C12278l c12278l, a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return C12278l.this.f42220a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new a(LayoutInflater.from(C12278l.this.f42223d).inflate(C8207R.layout.popupwindow_item_select_active_by_type_teacher, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof a) {
                C12278l.this.m47420m((a) holder, position);
            }
        }
    }

    /* renamed from: g */
    public final void m47414g() {
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
        setBackgroundDrawable(new BitmapDrawable());
    }

    /* renamed from: e */
    public void m47412e() {
        this.f42224e.setBackgroundResource(C16970h.m65785g(this.f42223d, C8207R.color.background));
    }

    /* renamed from: h */
    public final void m47415h(View view) {
        view.findViewById(C8207R.id.rlcontainer).setOnClickListener(new a());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_list);
        this.f42224e = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f42223d, 3));
        this.f42224e.setAdapter(new d(this, null));
        m47412e();
    }

    /* renamed from: i */
    public void m47416i() {
        RecyclerView recyclerView = this.f42224e;
        if (recyclerView == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.f42224e.getAdapter().notifyDataSetChanged();
    }

    /* renamed from: j */
    public void m47417j(List<HasPermissionTeacherAndType.Teacher> teachers) {
        this.f42220a.clear();
        this.f42220a.addAll(teachers);
        m47416i();
    }

    /* renamed from: k */
    public void m47418k(c listener) {
        this.f42222c = listener;
    }

    /* renamed from: l */
    public void m47419l(String selTeacherId) {
        this.f42221b = selTeacherId;
        m47416i();
    }

    /* renamed from: m */
    public final void m47420m(d.a holder, int position) {
        holder.f42229a.setTextColor(C16970h.m65782d(this.f42223d, C8207R.color.CommentTextColor));
        if (position < this.f42220a.size()) {
            HasPermissionTeacherAndType.Teacher teacher = this.f42220a.get(position);
            holder.f42229a.setText(teacher.getUsername());
            holder.f42230b.setOnClickListener(new b(teacher));
            if (m47413f(teacher.getUserid(), this.f42221b)) {
                holder.f42229a.setTextColor(this.f42223d.getResources().getColor(C8207R.color.blue_0099ff));
            } else {
                holder.f42229a.setTextColor(this.f42223d.getResources().getColor(C8207R.color.normal_gray));
            }
        }
    }

    public C12278l(Context context) {
        super(context);
        this.f42220a = new ArrayList();
        this.f42223d = context;
        m47414g();
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.dialog_select_task, (ViewGroup) null);
        setContentView(viewInflate);
        m47415h(viewInflate);
    }

    /* renamed from: f */
    public final boolean m47413f(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }
}
