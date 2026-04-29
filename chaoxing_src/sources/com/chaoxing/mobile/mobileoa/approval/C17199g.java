package com.chaoxing.mobile.mobileoa.approval;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17199g implements InterfaceC17196d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.g$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ApprovalInfo f61482a;

        public a(final ApprovalInfo val$approvalInfo) {
            this.f61482a = val$approvalInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6934g.m25647g().m25674q(v11.getContext(), "", 2, this.f61482a.getLinkUrl());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.g$b */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f61484a;

        /* renamed from: b */
        public TextView f61485b;

        /* renamed from: c */
        public TextView f61486c;

        /* renamed from: d */
        public TextView f61487d;

        public b(View view) {
            super(view);
            this.f61484a = (LinearLayout) view.findViewById(C8207R.id.approval_msg_ll_card);
            this.f61485b = (TextView) view.findViewById(C8207R.id.approval_msg_title);
            this.f61486c = (TextView) view.findViewById(C8207R.id.approval_msg_info_time);
            this.f61487d = (TextView) view.findViewById(C8207R.id.approval_msg_go);
        }
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: a */
    public void mo66699a(RecyclerView.ViewHolder holder, int position, final ApprovalInfo approvalInfo) {
        b bVar = (b) holder;
        bVar.f61485b.setText(approvalInfo.getApproveTitle());
        bVar.f61486c.setText(C17202j.m66715c(new Date(approvalInfo.getUpdatetime())));
        bVar.f61484a.setOnClickListener(new a(approvalInfo));
        if (C26117w.m106865q(approvalInfo.getTaskFlag())) {
            return;
        }
        bVar.f61484a.setBackgroundColor(-256);
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: b */
    public RecyclerView.ViewHolder mo66700b(ViewGroup parent, int viewType) {
        return new b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_oa_approval_msg, parent, false));
    }

    @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17196d
    /* renamed from: c */
    public boolean mo66701c(ApprovalInfo info) {
        if (C26117w.m106852d(info.getCurrentUserId(), info.getApplicantUserId()) && info.getAprvStatusTypeId() != 1) {
            return true;
        }
        return false;
    }
}
