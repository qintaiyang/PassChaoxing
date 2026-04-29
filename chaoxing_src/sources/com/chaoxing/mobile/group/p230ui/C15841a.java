package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15841a extends BaseAdapter {

    /* renamed from: a */
    public Context f55695a;

    /* renamed from: b */
    public ArrayList<ContactPersonInfo> f55696b;

    /* renamed from: c */
    public C25836a f55697c = C25836a.m105597h();

    /* renamed from: d */
    public b f55698d;

    /* renamed from: e */
    public C41778e f55699e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f55700a;

        public a(final ContactPersonInfo val$info) {
            this.f55700a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15841a.this.f55698d != null) {
                C15841a.this.f55698d.mo56715a(this.f55700a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.a$b */
    public interface b {
        /* renamed from: a */
        void mo56715a(ContactPersonInfo item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.a$c */
    public class c {

        /* renamed from: a */
        public CircleImageView f55702a;

        /* renamed from: b */
        public TextView f55703b;

        /* renamed from: c */
        public ImageView f55704c;

        /* renamed from: d */
        public TextView f55705d;

        public c() {
        }

        public /* synthetic */ c(C15841a c15841a, a aVar) {
            this();
        }
    }

    /* renamed from: b */
    public void m61085b(b itemListener) {
        this.f55698d = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f55696b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55696b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.f55696b.get(position).getId();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f55695a).inflate(C24133R.layout.item_member, (ViewGroup) null);
            cVar = new c(this, null);
            cVar.f55702a = (CircleImageView) convertView.findViewById(C8207R.id.iv_member);
            cVar.f55703b = (TextView) convertView.findViewById(C8207R.id.tv_member);
            cVar.f55704c = (ImageView) convertView.findViewById(C24133R.id.iv_phone_email);
            cVar.f55705d = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        ContactPersonInfo contactPersonInfo = this.f55696b.get(position);
        if (contactPersonInfo != null) {
            CircleImageView circleImageView = cVar.f55702a;
            if (contactPersonInfo.getType() == 2) {
                circleImageView.setVisibility(8);
                cVar.f55703b.setText(contactPersonInfo.getName() + "  " + contactPersonInfo.getPhone());
                cVar.f55704c.setImageResource(C25727R.drawable.btn_tel);
                cVar.f55704c.setVisibility(0);
            } else if (contactPersonInfo.getType() == 3) {
                circleImageView.setVisibility(8);
                cVar.f55703b.setText(contactPersonInfo.getName() + "  " + contactPersonInfo.getEmail());
                cVar.f55704c.setImageResource(C24133R.drawable.btn_email);
                cVar.f55704c.setVisibility(0);
            } else if (contactPersonInfo.getType() == 1) {
                circleImageView.setVisibility(8);
                cVar.f55704c.setVisibility(8);
                cVar.f55703b.setText(contactPersonInfo.getName() + "（部门）");
            } else {
                cVar.f55704c.setVisibility(8);
                cVar.f55703b.setText(contactPersonInfo.getName());
                circleImageView.setVisibility(0);
                C26119y.m106942q(this.f55695a, contactPersonInfo.getPic(), circleImageView, C25727R.drawable.icon_user_head_portrait);
            }
        }
        TextView textView = cVar.f55705d;
        if (textView != null) {
            textView.setOnClickListener(new a(contactPersonInfo));
        }
        return convertView;
    }

    public C15841a(Context context, ArrayList<ContactPersonInfo> list) {
        this.f55695a = context;
        this.f55696b = list;
        this.f55699e = new C41778e(context.getResources().getInteger(C8207R.integer.avatar_width), this.f55695a.getResources().getInteger(C8207R.integer.avatar_height));
    }
}
