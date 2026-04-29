package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.SubjectData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21582v extends BaseAdapter {

    /* renamed from: a */
    public Context f79422a;

    /* renamed from: b */
    public List<SubjectData> f79423b;

    /* renamed from: c */
    public boolean f79424c;

    /* renamed from: d */
    public c f79425d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.v$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SubjectData f79426a;

        public a(final SubjectData val$subjectData) {
            this.f79426a = val$subjectData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21582v.this.f79425d != null) {
                C21582v.this.f79425d.mo84747b(this.f79426a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.v$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SubjectData f79428a;

        public b(final SubjectData val$subjectData) {
            this.f79428a = val$subjectData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21582v.this.f79425d != null) {
                C21582v.this.f79425d.mo84746a(this.f79428a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.v$c */
    public interface c {
        /* renamed from: a */
        void mo84746a(SubjectData subjectData);

        /* renamed from: b */
        void mo84747b(SubjectData subjectData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.v$d */
    public class d {

        /* renamed from: a */
        public RoundedImageView f79430a;

        /* renamed from: b */
        public TextView f79431b;

        /* renamed from: c */
        public TextView f79432c;

        /* renamed from: d */
        public TextView f79433d;

        /* renamed from: e */
        public TextView f79434e;

        public d() {
        }
    }

    /* renamed from: c */
    public final void m85161c(final SubjectData subjectData, TextView btnSubscri) {
        btnSubscri.setVisibility(0);
        if (C37773j.m155402w(this.f79422a).m155416p(AccountManager.m97946E().m97969F().getUid(), "100000001", subjectData.getMooc_courseId())) {
            btnSubscri.setText(C8207R.string.bookCollections_added_favor);
            btnSubscri.setTextColor(-6710887);
            btnSubscri.setBackgroundResource(C8207R.drawable.border_radius_gray);
            btnSubscri.setOnClickListener(new a(subjectData));
            return;
        }
        btnSubscri.setText(C8207R.string.bookCollections_add_favor);
        btnSubscri.setTextColor(-16737793);
        btnSubscri.setBackgroundResource(C8207R.drawable.border_radius_blue);
        btnSubscri.setOnClickListener(new b(subjectData));
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final String m85160b(long time) {
        if (time <= 0) {
            return "";
        }
        String string = new SimpleDateFormat(C37317b.f137893b).format(new Date(time)).toString();
        int i11 = Calendar.getInstance().get(1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
        return string.startsWith(sb2.toString()) ? new SimpleDateFormat(C17202j.f61500e).format(new Date(time)).toString() : string;
    }

    /* renamed from: d */
    public final void m85162d(RoundedImageView ivLogo, String imageUrl) {
        C26119y.m106942q(this.f79422a, imageUrl, ivLogo, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: e */
    public void m85163e(c listener) {
        this.f79425d = listener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<SubjectData> list = this.f79423b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f79423b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        d dVar;
        if (convertView == null) {
            dVar = new d();
            viewInflate = LayoutInflater.from(this.f79422a).inflate(C8207R.layout.myandhis_subject_item, (ViewGroup) null);
            dVar.f79430a = (RoundedImageView) viewInflate.findViewById(C8207R.id.ivLogo);
            dVar.f79431b = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            dVar.f79433d = (TextView) viewInflate.findViewById(C8207R.id.tvSubCount);
            dVar.f79432c = (TextView) viewInflate.findViewById(C8207R.id.tvCreateDate);
            dVar.f79434e = (TextView) viewInflate.findViewById(C8207R.id.tvSubscri);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        SubjectData subjectData = this.f79423b.get(position);
        m85162d(dVar.f79430a, subjectData.getCover());
        dVar.f79431b.setText(subjectData.getName());
        dVar.f79433d.setText("收藏量:" + subjectData.getSubCount());
        dVar.f79432c.setText(m85160b(subjectData.getCreatetime()));
        if (this.f79424c) {
            m85161c(subjectData, dVar.f79434e);
        }
        return viewInflate;
    }

    public C21582v(Context mContext, List<SubjectData> subjectDatas, boolean isShowSubcriBtn) {
        this.f79422a = mContext;
        this.f79423b = subjectDatas;
        this.f79424c = isShowSubcriBtn;
    }
}
