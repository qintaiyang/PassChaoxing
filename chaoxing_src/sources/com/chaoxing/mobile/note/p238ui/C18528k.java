package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18528k extends BaseAdapter {

    /* renamed from: a */
    public List<ContactPersonInfo> f66933a;

    /* renamed from: b */
    public Context f66934b;

    /* renamed from: c */
    public b f66935c;

    /* renamed from: d */
    public C24207u f66936d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.k$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f66937a;

        public a(final ContactPersonInfo val$contactPersonInfo) {
            this.f66937a = val$contactPersonInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18528k.this.f66935c != null) {
                C18528k.this.f66935c.mo69106p7(this.f66937a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.k$b */
    public interface b {
        /* renamed from: p7 */
        void mo69106p7(ContactPersonInfo contactPersonInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.k$c */
    public class c {

        /* renamed from: a */
        public CircleImageView f66939a;

        /* renamed from: b */
        public TextView f66940b;

        /* renamed from: c */
        public TextView f66941c;

        /* renamed from: d */
        public StatisUserDataView f66942d;

        /* renamed from: e */
        public TextView f66943e;

        public c() {
        }
    }

    /* renamed from: b */
    public final void m72765b(ContactPersonInfo contactPersonInfo, CircleImageView iv_icon) {
        C26119y.m106942q(this.f66934b, contactPersonInfo.getPic(), iv_icon, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: c */
    public void m72766c(b cancelShieldListener) {
        this.f66935c = cancelShieldListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ContactPersonInfo> list = this.f66933a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<ContactPersonInfo> list = this.f66933a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f66934b).inflate(C8207R.layout.item_dynamic_user_shield, (ViewGroup) null);
            cVar.f66939a = (CircleImageView) viewInflate.findViewById(C8207R.id.iv_icon);
            cVar.f66940b = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
            cVar.f66943e = (TextView) viewInflate.findViewById(C8207R.id.tv_unit);
            cVar.f66942d = (StatisUserDataView) viewInflate.findViewById(C8207R.id.userFlower);
            cVar.f66941c = (TextView) viewInflate.findViewById(C8207R.id.tv_attention);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        ContactPersonInfo contactPersonInfo = this.f66933a.get(position);
        m72765b(contactPersonInfo, cVar.f66939a);
        cVar.f66940b.setText(contactPersonInfo.getName());
        cVar.f66943e.setText(contactPersonInfo.getSchoolname());
        cVar.f66942d.setVisibility(8);
        cVar.f66941c.setOnClickListener(new a(contactPersonInfo));
        cVar.f66942d.setVisibility(8);
        return viewInflate;
    }

    public C18528k(List<ContactPersonInfo> list_person, Context context) {
        this.f66933a = list_person;
        this.f66934b = context;
        this.f66936d = C24207u.m98746M(context);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
