package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import bi.C2979d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BasePersonListFragment;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.NotePraiseUser;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotePraiseUserFragment extends BasePersonListFragment<NotePraiseUser> implements C24467d0.f {

    /* renamed from: H */
    public static final int f65174H = 65059;

    /* renamed from: C */
    public String f65175C;

    /* renamed from: D */
    public int f65176D;

    /* renamed from: E */
    public String f65177E;

    /* renamed from: F */
    public C24179l f65178F;

    /* renamed from: G */
    public C24183b f65179G;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NotePraiseUserFragment$a */
    public class C18118a implements AdapterView.OnItemClickListener {
        public C18118a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NotePraiseUser notePraiseUser = (NotePraiseUser) NotePraiseUserFragment.this.f36668k.getItemAtPosition(position);
            if (notePraiseUser != null) {
                NotePraiseUserFragment.this.m70949F9(notePraiseUser.getUid(), notePraiseUser.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: D9 */
    private List<ContactPersonInfo> m70948D9() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(((C18490a1) this.f36674q).m100058c())) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: G9 */
    private void m70950G9(List<UserFlower> listFlowerData) {
        ArrayList<NotePraiseUser> arrayList = new ArrayList(this.f36665h);
        for (UserFlower userFlower : listFlowerData) {
            for (NotePraiseUser notePraiseUser : arrayList) {
                if (C26117w.m106852d(notePraiseUser.getUid(), userFlower.getUid()) || C26117w.m106852d(notePraiseUser.getPuid(), userFlower.getPuid())) {
                    if (C26117w.m106865q(notePraiseUser.getPuid())) {
                        notePraiseUser.setPuid(userFlower.getPuid());
                    }
                    notePraiseUser.setUserFlowerData(userFlower.getCount());
                }
            }
        }
    }

    /* renamed from: E9 */
    public void m70951E9() {
        this.f36674q.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f65179G.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: s9 */
    public BaseAdapter mo41406s9() {
        C18490a1 c18490a1 = new C18490a1(this.f36677t, this.f36665h);
        c18490a1.m100064i(this);
        c18490a1.m100062g(this.f65179G);
        return c18490a1;
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: t9 */
    public Class<NotePraiseUser> mo41407t9() {
        return NotePraiseUser.class;
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        BaseAdapter baseAdapter = this.f36674q;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void updateFriendList(C37257b followStatusUpdateEvent) {
        BaseAdapter baseAdapter = this.f36674q;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    public void updateTitle() {
        if (this.f65176D == 1) {
            if (C26117w.m106867s(this.f65177E)) {
                this.f36667j.f36798c.setText(this.f65176D + " " + getString(C8207R.string.note_praise_count1));
                return;
            }
            this.f36667j.f36798c.setText(this.f65177E + " " + getString(C8207R.string.note_praise_count1));
            return;
        }
        if (C26117w.m106867s(this.f65177E)) {
            this.f36667j.f36798c.setText(C2979d.m4413d(this.f65176D, this.f65177E) + " " + getString(C8207R.string.note_praise_count));
            return;
        }
        this.f36667j.f36798c.setText(this.f65177E + " " + getString(C8207R.string.note_praise_count));
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: v9 */
    public String mo41409v9(String lastValue, int pageSize, int page) {
        return C21883s.m87127k6(this.f65175C + "", lastValue, pageSize, page);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: y9 */
    public void mo41412y9(int count) {
        this.f65176D = this.f36672o;
        this.f65177E = this.f36673p;
        updateTitle();
        ArrayList arrayList = new ArrayList();
        for (T t11 : this.f36665h) {
            PraiseUser praiseUser = new PraiseUser();
            praiseUser.setUid(t11.getCreaterUserId());
            praiseUser.setPuid(t11.getCreaterPuid());
            if (!C26117w.m106867s(t11.getFid())) {
                praiseUser.setFid(Integer.parseInt(t11.getFid()));
            }
            praiseUser.setSchoolName(t11.getSchoolName());
            praiseUser.setInsertTime(t11.getInsertTime());
            praiseUser.setUname(t11.getCreateUserName());
            praiseUser.setUphoto(t11.getUphoto());
            arrayList.add(praiseUser);
        }
        m70951E9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m70949F9(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100024t5(getActivity(), 65059, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f65175C = getArguments().getString("noteId");
        this.f65176D = getArguments().getInt(C37777n.f139416o);
        this.f65177E = getArguments().getString("s_PraiseUserCount");
        super.onActivityCreated(savedInstanceState);
        updateTitle();
        this.f65178F = new C24179l(this.f36677t);
        this.f65179G = new C24183b(this.f36677t);
        m70951E9();
        this.f36668k.setOnItemClickListener(new C18118a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65059 && resultCode == -1) {
            this.f36674q.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }
}
