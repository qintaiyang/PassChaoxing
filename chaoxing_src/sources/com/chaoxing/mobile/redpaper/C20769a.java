package com.chaoxing.mobile.redpaper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.redpaper.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20769a extends ArrayAdapter<RedPaper> {

    /* renamed from: a */
    public Context f76279a;

    /* renamed from: b */
    public LayoutInflater f76280b;

    /* renamed from: c */
    public C24207u f76281c;

    /* renamed from: d */
    public b f76282d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RedPaper f76283a;

        public a(final RedPaper val$redPaper) {
            this.f76283a = val$redPaper;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C20769a.this.f76282d.mo82134d(this.f76283a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.a$b */
    public interface b {
        /* renamed from: a */
        void mo82131a(RedPaper redPaper);

        /* renamed from: b */
        boolean mo82132b(RedPaper redPaper);

        /* renamed from: c */
        UserFlower mo82133c(RedPaper redPaper);

        /* renamed from: d */
        void mo82134d(RedPaper redPaper);

        /* renamed from: e */
        void mo82135e(RedPaper redPaper);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.a$c */
    public static class c {

        /* renamed from: a */
        public CircleImageView f76285a;

        /* renamed from: b */
        public StatisUserDataView f76286b;

        /* renamed from: c */
        public TextView f76287c;

        /* renamed from: d */
        public TextView f76288d;

        /* renamed from: e */
        public Button f76289e;
    }

    public C20769a(Context context, List<RedPaper> redPaperList) {
        super(context, C8207R.layout.item_red_paper, redPaperList);
        this.f76279a = context;
        this.f76280b = LayoutInflater.from(context);
        this.f76281c = C24207u.m98746M(context);
    }

    /* renamed from: b */
    public void m82156b(b onOperationListener) {
        this.f76282d = onOperationListener;
    }

    /* renamed from: c */
    public final void m82157c(c holder, final RedPaper redPaper) {
        holder.f76289e.setVisibility(8);
    }

    /* renamed from: d */
    public final void m82158d(c holder, RedPaper redPaper) {
        holder.f76286b.setVisibility(8);
        UserFlower userFlowerMo82133c = this.f76282d.mo82133c(redPaper);
        if (userFlowerMo82133c == null) {
            return;
        }
        Account account = new Account();
        account.setUid(redPaper.getUid());
        account.setPuid(redPaper.getPuid());
        account.setName(redPaper.getName());
        if (holder.f76286b.m83334k(userFlowerMo82133c.getCount(), account) == 1) {
            holder.f76286b.setVisibility(0);
        }
        holder.f76286b.setVisibility(8);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f76280b.inflate(C8207R.layout.item_red_paper, (ViewGroup) null);
            cVar = new c();
            cVar.f76285a = (CircleImageView) convertView.findViewById(C8207R.id.iv_avatar);
            cVar.f76287c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            cVar.f76286b = (StatisUserDataView) convertView.findViewById(C8207R.id.view_star);
            cVar.f76288d = (TextView) convertView.findViewById(C8207R.id.tv_content);
            cVar.f76289e = (Button) convertView.findViewById(C8207R.id.btn_option);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        RedPaper redPaper = (RedPaper) getItem(position);
        C26119y.m106942q(this.f76279a, redPaper.getPhoto(), cVar.f76285a, C25727R.drawable.icon_user_head_portrait);
        cVar.f76285a.setOnClickListener(new a(redPaper));
        cVar.f76287c.setText(redPaper.getName());
        m82158d(cVar, redPaper);
        String dstime = C26117w.m106865q(redPaper.getDstime()) ? "" : redPaper.getDstime();
        this.f76279a.getString(C8207R.string.had_reward);
        if (!C26117w.m106865q(redPaper.getFee())) {
            redPaper.getFee();
        }
        cVar.f76288d.setText(dstime);
        m82157c(cVar, redPaper);
        return convertView;
    }
}
