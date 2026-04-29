package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22304f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageDividerHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a */
    public TextView f81885a;

    /* renamed from: b */
    public TextView f81886b;

    /* renamed from: c */
    public InterfaceC22206b f81887c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.MainPageDividerHolder$a */
    public class ViewOnClickListenerC22205a implements View.OnClickListener {
        public ViewOnClickListenerC22205a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MainPageDividerHolder.this.f81887c != null) {
                MainPageDividerHolder.this.f81887c.m88423a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.MainPageDividerHolder$b */
    public interface InterfaceC22206b {
        /* renamed from: a */
        void m88423a();
    }

    /* renamed from: l */
    private void m88420l() {
        this.f81885a = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f81886b = (TextView) this.itemView.findViewById(C8207R.id.tv_enter);
    }

    /* renamed from: m */
    public void m88422m(InterfaceC22206b onDividerClickCallback) {
        this.f81887c = onDividerClickCallback;
    }

    public MainPageDividerHolder(View itemView) {
        super(itemView);
        m88420l();
    }

    /* renamed from: k */
    public void m88421k(ResourceLog data, int position) {
        if (C22304f.f82171f.equals(data.getCataid())) {
            this.f81885a.setText(C8207R.string.string_home_micro_app);
            this.f81886b.setText(C8207R.string.string_home_record_all);
            this.f81886b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_home_record_all_arrow, 0);
            this.f81886b.setOnClickListener(new ViewOnClickListenerC22205a());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f81887c == null) {
            NBSActionInstrumentation.onClickEventExit();
        } else {
            v11.getId();
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
