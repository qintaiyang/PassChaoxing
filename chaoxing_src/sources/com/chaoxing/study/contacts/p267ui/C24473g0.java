package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import androidx.activity.C0264s;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24473g0 extends BaseAdapter {

    /* renamed from: a */
    public Context f92900a;

    /* renamed from: b */
    public SelPersonInfo f92901b;

    /* renamed from: c */
    public C25836a f92902c = C25836a.m105597h();

    /* renamed from: d */
    public b f92903d;

    /* renamed from: e */
    public C41778e f92904e;

    /* renamed from: f */
    public List<ContactPersonInfo> f92905f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.g0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f92906a;

        public a(final Object val$info) {
            this.f92906a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24473g0.this.f92903d != null) {
                C24473g0.this.f92903d.mo98983P(this.f92906a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.g0$b */
    public interface b {
        /* renamed from: P */
        void mo98983P(Object item);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.g0$c */
    public static class c {

        /* renamed from: a */
        public View f92908a;

        /* renamed from: b */
        public CircleImageView f92909b;

        /* renamed from: c */
        public CircleImageView f92910c;

        /* renamed from: d */
        public LinearLayout f92911d;

        public c(View rootView) {
            this.f92908a = rootView;
            this.f92909b = (CircleImageView) rootView.findViewById(C24133R.id.ivAvatar);
            this.f92910c = (CircleImageView) rootView.findViewById(C24133R.id.ivTag);
            this.f92911d = (LinearLayout) rootView.findViewById(C24133R.id.ivDelete);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactPersonInfo getItem(int position) {
        return this.f92905f.get(position);
    }

    /* renamed from: c */
    public final void m100083c() {
        this.f92905f = m100084d(this.f92901b.getPersonList(11));
    }

    /* renamed from: d */
    public final List<ContactPersonInfo> m100084d(List<ContactPersonInfo> orderList) {
        return new ArrayList(new LinkedHashSet(orderList));
    }

    /* renamed from: e */
    public void m100085e(b itemListener) {
        this.f92903d = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f92905f.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f92900a).inflate(C24133R.layout.item_sel_search_person, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        ContactPersonInfo item = getItem(position);
        if (C0264s.m968a(item)) {
            C26119y.m106942q(this.f92900a, item.getPic(), cVar.f92909b, C25727R.drawable.icon_user_head_portrait);
        }
        LinearLayout linearLayout = cVar.f92911d;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new a(item));
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f92901b.updateData(true);
        m100083c();
        super.notifyDataSetChanged();
    }

    public C24473g0(Context context, SelPersonInfo selPersonInfo) {
        this.f92900a = context;
        this.f92901b = selPersonInfo;
        this.f92904e = new C41778e(context.getResources().getInteger(C25727R.integer.avatar_width), this.f92900a.getResources().getInteger(C25727R.integer.avatar_height));
        if (selPersonInfo != null) {
            selPersonInfo.updateData(true);
            m100083c();
        }
    }
}
