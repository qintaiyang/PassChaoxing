package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import bi.C2979d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BasePersonListFragment;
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
import dk.C32621s;
import java.util.ArrayList;
import java.util.List;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37257b;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteReaderFragment extends BasePersonListFragment<ContactPersonInfo> implements C24467d0.f {

    /* renamed from: H */
    public static final int f65181H = 65075;

    /* renamed from: C */
    public String f65182C;

    /* renamed from: D */
    public int f65183D;

    /* renamed from: E */
    public String f65184E;

    /* renamed from: F */
    public C24179l f65185F;

    /* renamed from: G */
    public C24183b f65186G;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteReaderFragment$a */
    public class C18119a implements AdapterView.OnItemClickListener {
        public C18119a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) NoteReaderFragment.this.f36668k.getItemAtPosition(position);
            if (contactPersonInfo != null) {
                NoteReaderFragment.this.m70955F9(contactPersonInfo.getUid(), contactPersonInfo.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: D9 */
    private List<ContactPersonInfo> m70954D9() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f36665h)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: G9 */
    private void m70956G9(List<UserFlower> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(this.f36665h);
        for (UserFlower userFlower : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), userFlower.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                    contactPersonInfo.setUserFlowerData(userFlower.getCount());
                    break;
                }
            }
        }
    }

    private void updateTitle() {
        if (this.f65183D == 1) {
            if (TextUtils.isEmpty(this.f65184E)) {
                this.f36667j.f36798c.setText(this.f65183D + " " + getString(C8207R.string.note_reader_count1));
                return;
            }
            this.f36667j.f36798c.setText(this.f65183D + " " + getString(C8207R.string.note_reader_count1));
            return;
        }
        if (TextUtils.isEmpty(this.f65184E)) {
            this.f36667j.f36798c.setText(C2979d.m4413d(this.f65183D, this.f65184E) + " " + getString(C8207R.string.note_reader_count));
            return;
        }
        this.f36667j.f36798c.setText(this.f65184E + " " + getString(C8207R.string.note_reader_count));
    }

    /* renamed from: E9 */
    public void m70957E9() {
        this.f36674q.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f65186G.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: s9 */
    public BaseAdapter mo41406s9() {
        C18490a1 c18490a1 = new C18490a1(this.f36677t, this.f36665h);
        c18490a1.m100064i(this);
        c18490a1.m100062g(this.f65186G);
        return c18490a1;
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: t9 */
    public Class<ContactPersonInfo> mo41407t9() {
        return ContactPersonInfo.class;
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

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: v9 */
    public String mo41409v9(String lastValue, int pageSize, int page) {
        return C21883s.m87142l6(this.f65182C, lastValue, pageSize, page);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: y9 */
    public void mo41412y9(int count) {
        this.f65183D = this.f36672o;
        this.f65184E = this.f36673p;
        updateTitle();
        EventBus.getDefault().postSticky(new C32621s(this.f65183D, this.f65182C, 2, this.f65184E));
        m70957E9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m70955F9(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100024t5(getActivity(), 65075, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f65182C = getArguments().getString("noteId");
        this.f65183D = getArguments().getInt(C37777n.f139418q);
        this.f65184E = getArguments().getString("s_readcount");
        super.onActivityCreated(savedInstanceState);
        updateTitle();
        this.f65185F = new C24179l(this.f36677t);
        this.f65186G = new C24183b(this.f36677t);
        m70957E9();
        this.f36668k.setOnItemClickListener(new C18119a());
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
