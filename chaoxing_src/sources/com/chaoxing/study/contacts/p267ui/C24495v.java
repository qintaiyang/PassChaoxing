package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24495v extends C24493t {

    /* renamed from: R */
    public boolean f93056R;

    /* renamed from: S */
    public ArrayList<ContactPersonInfo> f93057S;

    /* renamed from: T */
    public boolean f93058T;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.v$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93059a;

        public a(final ContactPersonInfo val$personInfo) {
            this.f93059a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24495v.this.f93010m;
            if (pVar != null) {
                pVar.mo99110e4(this.f93059a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.v$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93061a;

        public b(final ContactPersonInfo val$personInfo) {
            this.f93061a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24495v.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f93061a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.v$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93063a;

        public c(final ContactPersonInfo val$personInfo) {
            this.f93063a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24495v.this.f93010m;
            if (pVar != null) {
                pVar.mo99110e4(this.f93063a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.v$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93065a;

        public d(final ContactPersonInfo val$personInfo) {
            this.f93065a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t.p pVar = C24495v.this.f93010m;
            if (pVar != null) {
                pVar.mo99083C3(this.f93065a);
            }
            NBSActionInstrumentation.onClickEventExit();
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
        } else if (!TextUtils.isEmpty(uid) && (arrayList = this.f93057S) != null) {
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
        this.f93057S = mSelectedFixedItemList;
    }

    /* renamed from: c0 */
    public void m100163c0(boolean attentionsFragment) {
        this.f93056R = attentionsFragment;
    }

    /* renamed from: d0 */
    public void m100164d0(boolean search) {
        this.f93058T = search;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t
    /* renamed from: i */
    public View mo72667i(final ContactPersonInfo personInfo, View convertView) {
        if (convertView == null || !(convertView instanceof FriendItemView)) {
            convertView = LayoutInflater.from(this.f92998a).inflate(C24133R.layout.activity_myfriends_item, (ViewGroup) null);
        }
        FriendItemView friendItemView = (FriendItemView) convertView;
        friendItemView.f93234j.setText(C25727R.string.common_move);
        friendItemView.m100272g(personInfo, true);
        if (TextUtils.isEmpty(personInfo.getShowDesc()) && this.f93056R) {
            friendItemView.setShowAttentionDelButton(true);
        }
        friendItemView.f93232h.setVisibility(8);
        int i11 = this.f92988G;
        if (i11 == 0 || i11 == 1) {
            friendItemView.f93236l.setVisibility(0);
            if (TextUtils.isEmpty(personInfo.getSchoolname())) {
                friendItemView.f93232h.setVisibility(8);
            } else {
                friendItemView.f93232h.setText(personInfo.getSchoolname());
            }
        } else {
            if (TextUtils.isEmpty(personInfo.getShowDesc())) {
                friendItemView.f93232h.setVisibility(8);
            } else {
                friendItemView.f93232h.setText(personInfo.getShowDesc());
            }
            friendItemView.f93236l.setVisibility(8);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(personInfo.getInsertTime());
        String str = "";
        sb2.append("");
        if (!TextUtils.isEmpty(sb2.toString())) {
            friendItemView.f93236l.setText(C22785o0.m91434a(personInfo.getInsertTime()));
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
                    TextView textView = friendItemView.f93239o;
                    if (personInfo.getResCount() > 0) {
                        str = personInfo.getResCount() + "";
                    }
                    textView.setText(str);
                }
            }
        }
        if (this.f93058T && !this.f93002e) {
            friendItemView.f93237m.setVisibility(8);
            friendItemView.f93244t.setVisibility(8);
            friendItemView.f93239o.setVisibility(8);
            friendItemView.f93238n.setVisibility(8);
            String strM98807V = this.f93014q.m98807V(personInfo.getGid());
            if (!TextUtils.isEmpty(strM98807V)) {
                friendItemView.f93240p.setVisibility(0);
                friendItemView.f93240p.setText(strM98807V);
            }
            friendItemView.m100273h();
        }
        friendItemView.f93234j.setOnClickListener(new a(personInfo));
        friendItemView.f93233i.setOnClickListener(new b(personInfo));
        friendItemView.f93235k.setOnClickListener(new c(personInfo));
        int i13 = this.f93004g;
        if (i13 == C10883e.f36851e || i13 == C10883e.f36855g) {
            friendItemView.f93230f.setOnClickListener(new d(personInfo));
        }
        if (this.f93004g == C10883e.f36861j) {
            friendItemView.f93230f.setClickable(false);
        }
        return convertView;
    }

    public C24495v(Context mContext) {
        super(mContext);
        this.f93056R = false;
        this.f93057S = new ArrayList<>();
        this.f93058T = false;
    }
}
