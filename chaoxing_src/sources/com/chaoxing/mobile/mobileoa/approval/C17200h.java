package com.chaoxing.mobile.mobileoa.approval;

import ae.C0133a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17200h implements InterfaceC17196d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.h$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ApprovalInfo f61488a;

        public a(final ApprovalInfo val$approvalInfo) {
            this.f61488a = val$approvalInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6934g.m25647g().m25674q(v11.getContext(), "", 2, this.f61488a.getLinkUrl());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.h$b */
    public class b extends C2815a<List<ApprovalSummaryTips>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.h$c */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f61491a;

        /* renamed from: b */
        public TextView f61492b;

        /* renamed from: c */
        public ImageView f61493c;

        /* renamed from: d */
        public TextView f61494d;

        /* renamed from: e */
        public LinearLayout f61495e;

        public c(View view) {
            super(view);
            this.f61491a = (LinearLayout) view.findViewById(C8207R.id.approval_normal_ll_card);
            this.f61492b = (TextView) view.findViewById(C8207R.id.absence_title);
            this.f61493c = (ImageView) view.findViewById(C8207R.id.absence_unread_state);
            this.f61494d = (TextView) view.findViewById(C8207R.id.absence_info_time);
            this.f61495e = (LinearLayout) view.findViewById(C8207R.id.item_oa_absence_summary);
        }
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: a */
    public void mo66699a(RecyclerView.ViewHolder holder, int position, final ApprovalInfo approvalInfo) {
        c cVar = (c) holder;
        cVar.f61492b.setText(approvalInfo.getApproveTitle());
        cVar.f61493c.setVisibility(approvalInfo.isReadStatus() ? 8 : 0);
        cVar.f61494d.setText(C17202j.m66715c(new Date(approvalInfo.getUpdatetime())));
        cVar.f61491a.setOnClickListener(new a(approvalInfo));
        if (!C26117w.m106865q(approvalInfo.getTaskFlag())) {
            cVar.f61491a.setBackgroundColor(-256);
        }
        if (C26117w.m106865q(approvalInfo.getAprvSummary())) {
            return;
        }
        List list = (List) C0133a.m638c(approvalInfo.getAprvSummary(), new b().m2969g());
        for (int i11 = 0; i11 < list.size(); i11++) {
            TextView textView = new TextView(cVar.f61495e.getContext());
            textView.setText(((ApprovalSummaryTips) list.get(i11)).getKey() + Constants.COLON_SEPARATOR + ((ApprovalSummaryTips) list.get(i11)).getValue());
            cVar.f61495e.addView(textView);
        }
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: b */
    public RecyclerView.ViewHolder mo66700b(ViewGroup parent, int viewType) {
        return new c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_oa_approval_absence, parent, false));
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: c */
    public boolean mo66701c(ApprovalInfo info) {
        if (info.getAprvStatusTypeId() == 1) {
            return true;
        }
        return false;
    }
}
