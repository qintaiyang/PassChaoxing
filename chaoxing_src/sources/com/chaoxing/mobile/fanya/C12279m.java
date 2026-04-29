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
/* renamed from: com.chaoxing.mobile.fanya.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12279m extends PopupWindow {

    /* renamed from: a */
    public List<HasPermissionTeacherAndType.ActiveType> f42232a;

    /* renamed from: b */
    public String f42233b;

    /* renamed from: c */
    public c f42234c;

    /* renamed from: d */
    public Context f42235d;

    /* renamed from: e */
    public RecyclerView f42236e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.m$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C12279m.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.m$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ HasPermissionTeacherAndType.ActiveType f42238a;

        public b(final HasPermissionTeacherAndType.ActiveType val$activeType) {
            this.f42238a = val$activeType;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C12279m.this.f42234c != null) {
                C12279m.this.f42234c.mo47435a(this.f42238a);
                C12279m.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.m$c */
    public interface c {
        /* renamed from: a */
        void mo47435a(HasPermissionTeacherAndType.ActiveType activeType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.m$d */
    public class d extends RecyclerView.Adapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.m$d$a */
        public class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f42241a;

            /* renamed from: b */
            public LinearLayout f42242b;

            public a(View view) {
                super(view);
                this.f42241a = (TextView) view.findViewById(C8207R.id.tv_item);
                this.f42242b = (LinearLayout) view.findViewById(C8207R.id.ll_container);
            }
        }

        public d() {
        }

        public /* synthetic */ d(C12279m c12279m, a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return C12279m.this.f42232a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new a(LayoutInflater.from(C12279m.this.f42235d).inflate(C8207R.layout.popupwindow_item_select_active_by_type_teacher, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (holder instanceof a) {
                C12279m.this.m47434m((a) holder, position);
            }
        }
    }

    /* renamed from: g */
    public final void m47428g() {
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
        setBackgroundDrawable(new BitmapDrawable());
    }

    /* renamed from: e */
    public void m47426e() {
        this.f42236e.setBackgroundResource(C16970h.m65785g(this.f42235d, C8207R.color.background));
    }

    /* renamed from: h */
    public final void m47429h(View view) {
        view.findViewById(C8207R.id.rlcontainer).setOnClickListener(new a());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_list);
        this.f42236e = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f42235d, 3));
        this.f42236e.setAdapter(new d(this, null));
        m47426e();
    }

    /* renamed from: i */
    public void m47430i() {
        RecyclerView recyclerView = this.f42236e;
        if (recyclerView == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.f42236e.getAdapter().notifyDataSetChanged();
    }

    /* renamed from: j */
    public void m47431j(List<HasPermissionTeacherAndType.ActiveType> activeTypes) {
        this.f42232a.clear();
        this.f42232a.addAll(activeTypes);
        m47430i();
    }

    /* renamed from: k */
    public void m47432k(c listener) {
        this.f42234c = listener;
    }

    /* renamed from: l */
    public void m47433l(String selTaskType) {
        this.f42233b = selTaskType;
        m47430i();
    }

    /* renamed from: m */
    public final void m47434m(d.a holder, int position) {
        holder.f42241a.setTextColor(C16970h.m65782d(this.f42235d, C8207R.color.CommentTextColor));
        if (position < this.f42232a.size()) {
            HasPermissionTeacherAndType.ActiveType activeType = this.f42232a.get(position);
            holder.f42241a.setText(activeType.getTexts());
            holder.f42242b.setOnClickListener(new b(activeType));
            if (m47427f(activeType.getActiveType(), this.f42233b)) {
                holder.f42241a.setTextColor(this.f42235d.getResources().getColor(C8207R.color.blue_0099ff));
            } else {
                holder.f42241a.setTextColor(this.f42235d.getResources().getColor(C8207R.color.normal_gray));
            }
        }
    }

    public C12279m(Context context) {
        super(context);
        this.f42232a = new ArrayList();
        this.f42235d = context;
        m47428g();
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.dialog_select_task, (ViewGroup) null);
        setContentView(viewInflate);
        m47429h(viewInflate);
    }

    /* renamed from: f */
    public final boolean m47427f(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }
}
