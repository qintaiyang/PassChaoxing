package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassGroupManageAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: j */
    public static final int f42572j = 0;

    /* renamed from: k */
    public static final int f42573k = 1;

    /* renamed from: f */
    public final Context f42574f;

    /* renamed from: g */
    public final LayoutInflater f42575g;

    /* renamed from: h */
    public List<ClassManageGroup> f42576h;

    /* renamed from: i */
    public ClassManageInfo f42577i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupManageAdapter$a */
    public class C12384a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f42578a;

        /* renamed from: b */
        public TextView f42579b;

        /* renamed from: c */
        public TextView f42580c;

        /* renamed from: d */
        public View f42581d;

        /* renamed from: e */
        public View f42582e;

        public C12384a(View itemView) {
            super(itemView);
            this.f42579b = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f42580c = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f42581d = itemView.findViewById(C8207R.id.viewSp);
            this.f42582e = itemView.findViewById(C8207R.id.rlContainer);
            this.f42578a = itemView.findViewById(C8207R.id.ivDelteGroup);
        }
    }

    /* renamed from: C */
    private void m47947C(RecyclerView.ViewHolder holder, ClassManageGroup classManageGroup) {
        if (holder == null || !(holder instanceof C12384a) || classManageGroup == null) {
            return;
        }
        C12384a c12384a = (C12384a) holder;
        c12384a.f42578a.setVisibility(8);
        c12384a.f42579b.setText(classManageGroup.getGroupName());
        c12384a.f42580c.setText(classManageGroup.getGroupStudentCount() + "");
    }

    /* renamed from: A */
    public ClassManageGroup m47948A(int position) {
        return this.f42576h.get(position);
    }

    /* renamed from: B */
    public void m47949B(ClassManageInfo classInfo) {
        this.f42577i = classInfo;
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        return this.f42576h.size();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) {
        m47947C(holder, this.f42576h.get(position));
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return new C12384a(this.f42575g.inflate(C8207R.layout.item_class_manage_group_new, (ViewGroup) null));
    }

    public ClassGroupManageAdapter(Context context, List<ClassManageGroup> groupList) {
        this.f42574f = context;
        this.f42575g = LayoutInflater.from(context);
        this.f42576h = groupList;
        if (groupList == null) {
            this.f42576h = new ArrayList();
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        ClassManageGroup classManageGroupM47948A = m47948A(position);
        ClassManageInfo classManageInfo = this.f42577i;
        if ((classManageInfo != null && classManageInfo.getGroupPower() == 0) || classManageGroupM47948A.getGroupId() == 0) {
            return 1;
        }
        return 0;
    }
}
