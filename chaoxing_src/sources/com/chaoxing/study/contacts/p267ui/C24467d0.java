package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24467d0 extends BaseAdapter {

    /* renamed from: a */
    public Context f92833a;

    /* renamed from: b */
    public List<ContactPersonInfo> f92834b;

    /* renamed from: c */
    public String f92835c;

    /* renamed from: d */
    public f f92836d;

    /* renamed from: e */
    public C24207u f92837e;

    /* renamed from: f */
    public C24183b f92838f;

    /* renamed from: k */
    public int f92843k;

    /* renamed from: l */
    public String f92844l;

    /* renamed from: g */
    public ArrayList<ContactPersonInfo> f92839g = new ArrayList<>();

    /* renamed from: h */
    public boolean f92840h = false;

    /* renamed from: m */
    public ArrayList<ContactPersonInfo> f92845m = new ArrayList<>();

    /* renamed from: i */
    public String f92841i = AccountManager.m97946E().m97969F().getUid();

    /* renamed from: j */
    public String f92842j = AccountManager.m97946E().m97969F().getPuid();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.d0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.d0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92847a;

        public b(final ContactPersonInfo val$personInfo) {
            this.f92847a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24467d0.this.f92836d;
            if (fVar != null) {
                fVar.mo37239c(this.f92847a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.d0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92849a;

        public c(final ContactPersonInfo val$personInfo) {
            this.f92849a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24467d0.this.f92836d;
            if (fVar != null) {
                fVar.mo37239c(this.f92849a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.d0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92851a;

        public d(final ContactPersonInfo val$personInfo) {
            this.f92851a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24467d0.this.f92836d;
            if (fVar != null) {
                fVar.mo37239c(this.f92851a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.d0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92853a;

        public e(final ContactPersonInfo val$personInfo) {
            this.f92853a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24467d0.this.f92836d;
            if (fVar != null) {
                fVar.mo37239c(this.f92853a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.d0$f */
    public interface f {
        /* renamed from: c */
        void mo37239c(ContactPersonInfo personInfo, boolean add);
    }

    /* renamed from: d */
    public boolean m100059d(String puid, int falg) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(puid) || (arrayList2 = this.f92839g) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (puid.equals(it.next().getPuid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(puid) && (arrayList = this.f92845m) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (puid.equals(it2.next().getPuid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: n */
    public final void m100069n(FriendItemView itemView, final ContactPersonInfo personInfo, int followStatus) {
        if (followStatus == 2 || followStatus == 3) {
            if (followStatus == 2) {
                itemView.f93237m.setText(this.f92833a.getString(C25727R.string.pcenter_message_addfirend_Added));
            } else {
                itemView.f93237m.setText(C25727R.string.persioninfo_added_friend);
            }
            itemView.f93237m.setOnClickListener(new b(personInfo));
            itemView.f93244t.setOnClickListener(new c(personInfo));
            itemView.f93237m.setBackgroundResource(C24133R.drawable.gray_btn_border_5);
            itemView.f93237m.setTextColor(this.f92833a.getResources().getColor(C24133R.color.account_gray));
        } else {
            itemView.f93237m.setText(this.f92833a.getString(C25727R.string.pcenter_message_addfirend_addFriend));
            itemView.f93237m.setOnClickListener(new d(personInfo));
            itemView.f93244t.setOnClickListener(new e(personInfo));
            itemView.f93237m.setBackgroundResource(C24133R.drawable.blue_btn_border_5);
            itemView.f93237m.setTextColor(this.f92833a.getResources().getColor(C24133R.color.normal_blue));
        }
        if (followStatus == 1) {
            itemView.f93241q.setVisibility(0);
        } else {
            itemView.f93241q.setVisibility(8);
        }
    }

    /* renamed from: a */
    public boolean m100056a(ContactPersonInfo personInfo) {
        Iterator<ContactPersonInfo> it = this.f92839g.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (C26117w.m106852d(next.getUid(), personInfo.getUid()) || C26117w.m106852d(next.getPuid(), personInfo.getPuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactPersonInfo getItem(int position) {
        return this.f92834b.get(position);
    }

    /* renamed from: c */
    public List<ContactPersonInfo> m100058c() {
        return this.f92834b;
    }

    /* renamed from: e */
    public void m100060e(boolean choiceModel) {
        this.f92840h = choiceModel;
    }

    /* renamed from: f */
    public void m100061f(String pContrastFrom) {
        this.f92844l = pContrastFrom;
    }

    /* renamed from: g */
    public void m100062g(C24183b mFollowStatusManager) {
        this.f92838f = mFollowStatusManager;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ContactPersonInfo> list = this.f92834b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView instanceof FriendItemView)) {
            convertView = LayoutInflater.from(this.f92833a).inflate(C24133R.layout.activity_myfriends_item, (ViewGroup) null);
        }
        FriendItemView friendItemView = (FriendItemView) convertView;
        ContactPersonInfo item = getItem(position);
        friendItemView.m100272g(item, false);
        if ("contrast".equals(this.f92844l)) {
            friendItemView.f93227c.setVisibility(0);
            friendItemView.f93228d.setVisibility(8);
            friendItemView.f93229e.setVisibility(8);
            friendItemView.f93237m.setVisibility(0);
            friendItemView.f93244t.setVisibility(0);
            if (this.f92841i.equals(item.getUid()) || this.f92843k == C10883e.f36859i) {
                friendItemView.f93237m.setVisibility(8);
            }
        } else if (this.f92840h) {
            friendItemView.f93227c.setVisibility(8);
            friendItemView.f93228d.setVisibility(0);
            friendItemView.f93229e.setVisibility(0);
            friendItemView.f93237m.setVisibility(8);
            friendItemView.f93244t.setVisibility(8);
            if (m100059d(item.getPuid(), 1)) {
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            } else if (m100059d(item.getPuid(), 0)) {
                friendItemView.f93229e.setChecked(true);
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
            } else {
                friendItemView.f93229e.setChecked(false);
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
            }
        } else {
            friendItemView.f93227c.setVisibility(0);
            friendItemView.f93228d.setVisibility(8);
            friendItemView.f93229e.setVisibility(8);
            friendItemView.f93237m.setVisibility(0);
            friendItemView.f93244t.setVisibility(0);
            if (this.f92841i.equals(item.getUid()) || this.f92843k == C10883e.f36859i) {
                friendItemView.f93237m.setVisibility(8);
            }
        }
        friendItemView.f93237m.setVisibility(8);
        friendItemView.f93244t.setVisibility(8);
        friendItemView.f93233i.setOnClickListener(new a());
        return convertView;
    }

    /* renamed from: h */
    public void m100063h(int from) {
        this.f92843k = from;
    }

    /* renamed from: i */
    public void m100064i(f itemListener) {
        this.f92836d = itemListener;
    }

    /* renamed from: j */
    public void m100065j(String kw2) {
        this.f92835c = kw2;
    }

    /* renamed from: k */
    public void m100066k(List<ContactPersonInfo> list_person) {
        this.f92834b = list_person;
    }

    /* renamed from: l */
    public void m100067l(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f92845m = mSelectedFixedItemList;
    }

    /* renamed from: m */
    public void m100068m(ArrayList<ContactPersonInfo> mSelectedItemList) {
        this.f92839g = mSelectedItemList;
    }

    public C24467d0(Context context, List<ContactPersonInfo> list_person) {
        this.f92833a = context;
        this.f92837e = C24207u.m98746M(context);
        this.f92834b = list_person;
    }
}
