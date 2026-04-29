package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BasePersonListFragment;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import dk.C32621s;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p011aa.C0117a;
import p723ks.C37257b;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookReaderFragment extends BasePersonListFragment<ContactPersonInfo> implements C24467d0.f {

    /* renamed from: G */
    public static final int f64305G = 65075;

    /* renamed from: C */
    public String f64306C;

    /* renamed from: D */
    public int f64307D;

    /* renamed from: E */
    public String f64308E;

    /* renamed from: F */
    public C24183b f64309F;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookReaderFragment$a */
    public class C17892a implements AdapterView.OnItemClickListener {
        public C17892a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) NoteBookReaderFragment.this.f36668k.getItemAtPosition(position);
            if (contactPersonInfo != null) {
                NoteBookReaderFragment.this.m70012E9(contactPersonInfo.getUid(), contactPersonInfo.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    private void updateTitle() {
        if (this.f64307D == 1) {
            if (C0117a.m583e(this.f64308E)) {
                this.f36667j.f36798c.setText(this.f64307D + " " + getString(C8207R.string.heji_reader_count1));
                return;
            }
            this.f36667j.f36798c.setText(this.f64308E + " " + getString(C8207R.string.heji_reader_count1));
            return;
        }
        if (C0117a.m583e(this.f64308E)) {
            this.f36667j.f36798c.setText(this.f64307D + " " + getString(C8207R.string.heji_reader_count1));
            return;
        }
        this.f36667j.f36798c.setText(this.f64308E + " " + getString(C8207R.string.heji_reader_count1));
    }

    /* renamed from: D9 */
    public void m70013D9() {
        this.f36674q.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f64309F.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: s9 */
    public BaseAdapter mo41406s9() {
        C18490a1 c18490a1 = new C18490a1(this.f36677t, this.f36665h);
        c18490a1.m100064i(this);
        c18490a1.m100062g(this.f64309F);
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
        return C21883s.m87217q6(this.f64306C, lastValue, pageSize, page);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: y9 */
    public void mo41412y9(int count) {
        this.f64307D = this.f36672o;
        this.f64308E = this.f36673p;
        updateTitle();
        EventBus.getDefault().postSticky(new C32621s(this.f64307D, this.f64306C, 2, this.f64308E));
        m70013D9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m70012E9(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100024t5(getActivity(), 65075, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f64306C = getArguments().getString("noteBookCid");
        this.f64307D = getArguments().getInt(C37777n.f139418q);
        this.f64308E = getArguments().getString("s_readCount");
        this.f36678u = "";
        super.onActivityCreated(savedInstanceState);
        updateTitle();
        this.f64309F = new C24183b(this.f36677t);
        m70013D9();
        this.f36668k.setOnItemClickListener(new C17892a());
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
