package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24492s extends C24493t {

    /* renamed from: R */
    public boolean f92956R;

    /* renamed from: S */
    public ArrayList<ContactPersonInfo> f92957S;

    /* renamed from: T */
    public boolean f92958T;

    /* renamed from: U */
    public int f92959U;

    /* renamed from: V */
    public int f92960V;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92961a;

        public a(final ContactPersonInfo val$personInfo) {
            this.f92961a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f92961a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92963a;

        public b(final ContactPersonInfo val$personInfo) {
            this.f92963a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            boolean z11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24492s c24492s = C24492s.this;
            C24493t.p pVar = c24492s.f93010m;
            if (pVar != null) {
                ContactPersonInfo contactPersonInfo = this.f92963a;
                if (c24492s.f93014q.m98819g0(contactPersonInfo.getUid()) == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                pVar.mo99113n3(contactPersonInfo, z11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92965a;

        public c(final ContactPersonInfo val$personInfo) {
            this.f92965a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            boolean z11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24492s c24492s = C24492s.this;
            C24493t.p pVar = c24492s.f93010m;
            if (pVar != null) {
                ContactPersonInfo contactPersonInfo = this.f92965a;
                if (c24492s.f93014q.m98819g0(contactPersonInfo.getUid()) == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                pVar.mo99113n3(contactPersonInfo, z11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92967a;

        public d(final ContactPersonInfo val$personInfo) {
            this.f92967a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99113n3(this.f92967a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92969a;

        public e(final ContactPersonInfo val$personInfo) {
            this.f92969a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f92969a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92971a;

        public f(final ContactPersonInfo val$personInfo) {
            this.f92971a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99110e4(this.f92971a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92973a;

        public g(final ContactPersonInfo val$personInfo) {
            this.f92973a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99083C3(this.f92973a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92975a;

        public h(final ContactPersonInfo val$personInfo) {
            this.f92975a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f92975a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92977a;

        public i(final ContactPersonInfo val$personInfo) {
            this.f92977a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f92977a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.s$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92979a;

        public j(final ContactPersonInfo val$personInfo) {
            this.f92979a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134600a()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            C24493t.p pVar = C24492s.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f92979a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public C24492s(Context mContext) {
        super(mContext);
        this.f92956R = false;
        this.f92957S = new ArrayList<>();
        this.f92958T = false;
        this.f92959U = 3;
        this.f92960V = 0;
    }

    /* renamed from: e0 */
    public void m100103e0(FriendItemView itemView, final ContactPersonInfo personInfo, int followStatus) {
        if (followStatus == 2 || followStatus == 3) {
            if (followStatus == 2) {
                itemView.f93237m.setText(this.f92998a.getString(C25727R.string.pcenter_message_addfirend_Added));
            } else {
                itemView.f93237m.setText(C25727R.string.persioninfo_added_friend);
            }
            itemView.f93237m.setOnClickListener(new h(personInfo));
            itemView.f93244t.setOnClickListener(new i(personInfo));
            itemView.f93237m.setBackgroundResource(C24133R.drawable.gray_btn_border_5);
            itemView.f93237m.setTextColor(this.f92998a.getResources().getColor(C24133R.color.color_cccccc));
        } else {
            if (this.f92960V == 2) {
                itemView.f93237m.setText(this.f92998a.getString(C25727R.string.pcenter_message_addfirend_Added));
                itemView.f93237m.setBackgroundResource(C24133R.drawable.gray_btn_border_5);
                itemView.f93237m.setTextColor(this.f92998a.getResources().getColor(C24133R.color.color_cccccc));
            } else {
                itemView.f93237m.setText(this.f92998a.getString(C25727R.string.pcenter_message_addfirend_addFriend));
                itemView.f93237m.setBackgroundResource(C24133R.drawable.blue_btn_border_5);
                itemView.f93237m.setTextColor(this.f92998a.getResources().getColor(C24133R.color.blue_0099ff));
            }
            itemView.f93237m.setOnClickListener(new j(personInfo));
            itemView.f93244t.setOnClickListener(new a(personInfo));
        }
        if (followStatus != 1) {
            itemView.f93241q.setVisibility(8);
        } else if (this.f92959U == 0) {
            itemView.f93241q.setVisibility(8);
        } else {
            itemView.f93241q.setVisibility(0);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t
    /* renamed from: m */
    public boolean mo100104m(String uid, int falg) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(uid) || (arrayList2 = this.f93011n) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (uid.equals(it.next().getUid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(uid) && (arrayList = this.f92957S) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (uid.equals(it2.next().getUid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t
    /* renamed from: V */
    public void mo100100V(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f92957S = mSelectedFixedItemList;
    }

    /* renamed from: c0 */
    public void m100101c0(boolean attentionsFragment) {
        this.f92956R = attentionsFragment;
    }

    /* renamed from: d0 */
    public void m100102d0(boolean search) {
        this.f92958T = search;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t
    /* renamed from: i */
    public View mo72667i(final ContactPersonInfo personInfo, View convertView) {
        if (convertView == null || !(convertView instanceof FriendItemView)) {
            convertView = LayoutInflater.from(this.f92998a).inflate(C24133R.layout.activity_myfriends_item, (ViewGroup) null);
        }
        FriendItemView friendItemView = (FriendItemView) convertView;
        friendItemView.m100272g(personInfo, true);
        if (!TextUtils.isEmpty(personInfo.getShowDesc())) {
            friendItemView.f93232h.setText(personInfo.getShowDesc());
        }
        if (this.f92988G >= 2) {
            friendItemView.m100270e(true);
        } else {
            friendItemView.m100270e(false);
        }
        int i11 = this.f92988G;
        if (i11 == 0 || i11 == 1) {
            friendItemView.f93236l.setVisibility(0);
        } else {
            friendItemView.f93236l.setVisibility(8);
        }
        if (!TextUtils.isEmpty(personInfo.getInsertTime() + "")) {
            if (personInfo.getInsertTime() > 0) {
                friendItemView.f93236l.setText(personInfo.getInsertTime() == 0 ? "" : C22785o0.m91434a(personInfo.getInsertTime()));
            } else {
                friendItemView.f93236l.setText(personInfo.getAttentionTime() == 0 ? "" : C22785o0.m91434a(personInfo.getAttentionTime()));
            }
        }
        friendItemView.f93237m.setVisibility(8);
        friendItemView.f93244t.setVisibility(8);
        if (this.f93002e) {
            friendItemView.f93229e.setVisibility(0);
            if (mo100104m(personInfo.getUid(), 0)) {
                friendItemView.f93229e.setChecked(true);
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
            } else if (mo100104m(personInfo.getUid(), 1)) {
                friendItemView.f93229e.setChecked(true);
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            } else {
                friendItemView.f93229e.setChecked(false);
                friendItemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
            }
        } else {
            friendItemView.f93229e.setVisibility(8);
            int i12 = this.f93004g;
            if (i12 == C10883e.f36851e || i12 == C10883e.f36855g) {
                friendItemView.f93238n.setVisibility(0);
                if (personInfo.getResCount() < 0) {
                    friendItemView.f93239o.setText("");
                } else {
                    friendItemView.f93239o.setVisibility(0);
                    friendItemView.f93239o.setText(personInfo.getResCount() + "");
                }
            }
        }
        if (this.f92958T && !this.f93002e) {
            friendItemView.f93239o.setVisibility(8);
            friendItemView.f93238n.setVisibility(8);
            this.f93014q.m98807V(personInfo.getGid());
            friendItemView.m100273h();
        }
        friendItemView.f93244t.setOnClickListener(new b(personInfo));
        friendItemView.f93237m.setOnClickListener(new c(personInfo));
        friendItemView.f93234j.setOnClickListener(new d(personInfo));
        friendItemView.f93233i.setOnClickListener(new e(personInfo));
        friendItemView.f93235k.setOnClickListener(new f(personInfo));
        int i13 = this.f93004g;
        if (i13 == C10883e.f36851e || i13 == C10883e.f36855g) {
            friendItemView.f93230f.setOnClickListener(new g(personInfo));
        }
        if (this.f93004g == C10883e.f36861j) {
            friendItemView.f93230f.setClickable(false);
        }
        return convertView;
    }

    public C24492s(Context mContext, int fromFlag) {
        super(mContext);
        this.f92956R = false;
        this.f92957S = new ArrayList<>();
        this.f92958T = false;
        this.f92960V = 0;
        this.f92959U = fromFlag;
    }

    public C24492s(Context mContext, int fromFlag, int default_state) {
        super(mContext);
        this.f92956R = false;
        this.f92957S = new ArrayList<>();
        this.f92958T = false;
        this.f92959U = fromFlag;
        this.f92960V = default_state;
    }
}
