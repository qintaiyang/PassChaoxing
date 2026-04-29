package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.BaseAdapter;
import bi.C2979d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BasePersonListFragment;
import com.chaoxing.mobile.note.p238ui.C18490a1;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.util.C26117w;
import dk.C32621s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReaderFragment extends BasePersonListFragment<ContactPersonInfo> implements C24467d0.f {

    /* renamed from: J */
    public static final int f54725J = 65075;

    /* renamed from: C */
    public String f54726C;

    /* renamed from: D */
    public String f54727D;

    /* renamed from: E */
    public int f54728E;

    /* renamed from: F */
    public String f54729F;

    /* renamed from: G */
    public C24179l f54730G;

    /* renamed from: H */
    public C24183b f54731H;

    /* renamed from: I */
    public String f54732I;

    /* renamed from: B9 */
    private List<ContactPersonInfo> m60371B9() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f36665h)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: E9 */
    private void m60372E9(List<UserFlower> listFlowerData) {
        ArrayList arrayList = new ArrayList(this.f36665h);
        for (UserFlower userFlower : listFlowerData) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                        if (C26117w.m106865q(contactPersonInfo.getPuid())) {
                            contactPersonInfo.setPuid(userFlower.getPuid());
                        }
                        contactPersonInfo.setUserFlowerData(userFlower.getCount());
                    }
                }
            }
        }
    }

    /* renamed from: C9 */
    public void m60373C9() {
        this.f36674q.notifyDataSetChanged();
    }

    /* renamed from: D9 */
    public void m60374D9(int allPerson) {
        this.f36667j.f36798c.setText(C2979d.m4413d(allPerson, this.f54729F) + " " + getString(C8207R.string.topiclist_code_readcount));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100022q5(this.f36677t, 65075, personInfo.getUid(), !add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f54731H.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: s9 */
    public BaseAdapter mo41406s9() {
        C18490a1 c18490a1 = new C18490a1(this.f36677t, this.f36665h);
        c18490a1.m100064i(this);
        c18490a1.m100062g(this.f54731H);
        return c18490a1;
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: t9 */
    public Class<ContactPersonInfo> mo41407t9() {
        return ContactPersonInfo.class;
    }

    @Subscribe
    public void updateFollowState(C37257b followState) {
        BaseAdapter baseAdapter = this.f36674q;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        BaseAdapter baseAdapter = this.f36674q;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: v9 */
    public String mo41409v9(String lastValue, int pageSize, int page) {
        return C21883s.m86709H8(this.f54726C, this.f54727D, lastValue, pageSize, page, this.f54732I);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: y9 */
    public void mo41412y9(int allPerson) {
        this.f54728E = this.f36672o;
        this.f54729F = this.f36673p;
        if (allPerson != 0) {
            m60374D9(allPerson);
        }
        EventBus.getDefault().post(new C32621s(this.f54728E, this.f54726C, 1, this.f54729F));
        m60373C9();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f54726C = getArguments().getString("topicId");
        this.f54727D = getArguments().getString("uuid");
        this.f54728E = getArguments().getInt(C37777n.f139418q);
        this.f54729F = getArguments().getString("s_readCount");
        this.f54732I = getArguments().getString("bbsid");
        m60374D9(this.f54728E);
        this.f54730G = new C24179l(this.f36677t);
        this.f54731H = new C24183b(this.f36677t);
        super.onActivityCreated(savedInstanceState);
        m60373C9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65075 && resultCode == -1) {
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
