package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BasePersonListFragment;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.NotePraiseUser;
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
import ml.C37777n;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookPraiseUserFragment extends BasePersonListFragment<NotePraiseUser> implements C24467d0.f {

    /* renamed from: H */
    public static final int f64298H = 65059;

    /* renamed from: C */
    public String f64299C;

    /* renamed from: D */
    public int f64300D;

    /* renamed from: E */
    public String f64301E;

    /* renamed from: F */
    public C24179l f64302F;

    /* renamed from: G */
    public C24183b f64303G;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookPraiseUserFragment$a */
    public class C17891a implements AdapterView.OnItemClickListener {
        public C17891a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NotePraiseUser notePraiseUser = (NotePraiseUser) NoteBookPraiseUserFragment.this.f36668k.getItemAtPosition(position);
            if (notePraiseUser != null) {
                NoteBookPraiseUserFragment.this.m70009D9(notePraiseUser.getUid(), notePraiseUser.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f64303G.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: s9 */
    public BaseAdapter mo41406s9() {
        C18490a1 c18490a1 = new C18490a1(this.f36677t, this.f36665h);
        c18490a1.m100064i(this);
        c18490a1.m100062g(this.f64303G);
        return c18490a1;
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: t9 */
    public Class<NotePraiseUser> mo41407t9() {
        return NotePraiseUser.class;
    }

    public void updateTitle() {
        if (this.f64300D == 1) {
            if (C0117a.m583e(this.f64301E)) {
                this.f36667j.f36798c.setText(this.f64300D + " " + getString(C8207R.string.note_heji_praise_count1));
                return;
            }
            this.f36667j.f36798c.setText(this.f64301E + " " + getString(C8207R.string.note_heji_praise_count1));
            return;
        }
        if (C0117a.m583e(this.f64301E)) {
            this.f36667j.f36798c.setText(this.f64300D + " " + getString(C8207R.string.note_heji_praise_count1));
            return;
        }
        this.f36667j.f36798c.setText(this.f64301E + " " + getString(C8207R.string.note_heji_praise_count1));
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: v9 */
    public String mo41409v9(String lastValue, int pageSize, int page) {
        return C21883s.m87202p6(this.f64299C + "", lastValue, pageSize, page);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment
    /* renamed from: y9 */
    public void mo41412y9(int count) {
        this.f64300D = this.f36672o;
        this.f64301E = this.f36673p;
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
        this.f36674q.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m70009D9(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100024t5(getActivity(), 65059, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.BasePersonListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f64299C = getArguments().getString("noteBookCid");
        this.f64300D = getArguments().getInt(C37777n.f139416o);
        this.f64301E = getArguments().getString("s_praiseCount");
        super.onActivityCreated(savedInstanceState);
        updateTitle();
        this.f64302F = new C24179l(this.f36677t);
        this.f64303G = new C24183b(this.f36677t);
        this.f36668k.setOnItemClickListener(new C17891a());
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
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
