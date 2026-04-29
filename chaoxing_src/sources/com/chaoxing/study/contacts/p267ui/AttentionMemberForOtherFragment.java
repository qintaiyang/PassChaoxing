package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.view.View;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.TContactDataList;
import com.chaoxing.study.contacts.event.CurrentUserEvent;
import com.chaoxing.study.contacts.manager.DataListLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttentionMemberForOtherFragment extends AttentionMemberFragment {

    /* renamed from: n1 */
    public static int f91527n1 = 88;

    /* renamed from: o1 */
    public static int f91528o1 = 20;

    /* renamed from: h1 */
    public LoaderManager f91529h1;

    /* renamed from: i1 */
    public Account f91530i1;

    /* renamed from: k1 */
    public int f91532k1;

    /* renamed from: j1 */
    public int f91531j1 = 0;

    /* renamed from: l1 */
    public int f91533l1 = 0;

    /* renamed from: m1 */
    public int f91534m1 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberForOtherFragment$a */
    public class C24249a implements LoaderManager.LoaderCallbacks<TContactDataList<ContactPersonInfo>> {
        public C24249a() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TContactDataList<ContactPersonInfo>> loader, TContactDataList<ContactPersonInfo> data) {
            AttentionMemberForOtherFragment.this.f91529h1.destroyLoader(AttentionMemberForOtherFragment.f91527n1);
            AttentionMemberForOtherFragment.this.f91588q.setVisibility(8);
            AttentionMemberForOtherFragment.this.f91586o.m107113g();
            if (data.getResult() == 1) {
                AttentionMemberForOtherFragment.this.f91533l1 = data.getData().getIsadmin();
                if (AttentionMemberForOtherFragment.this.f91533l1 == 1) {
                    AttentionMemberForOtherFragment attentionMemberForOtherFragment = AttentionMemberForOtherFragment.this;
                    attentionMemberForOtherFragment.f91590s.setTipText(attentionMemberForOtherFragment.getResources().getString(C24133R.string.her_attention_hint));
                }
                if (AttentionMemberForOtherFragment.this.f91591t.isEmpty()) {
                    AttentionMemberForOtherFragment.this.f91532k1 = data.getData().getAllCount();
                    AttentionMemberForOtherFragment attentionMemberForOtherFragment2 = AttentionMemberForOtherFragment.this;
                    attentionMemberForOtherFragment2.f91586o.setAdapter((C24493t) attentionMemberForOtherFragment2.f91587p);
                }
                AttentionMemberForOtherFragment.this.m99058ka(data.getData().getList());
                AttentionMemberForOtherFragment attentionMemberForOtherFragment3 = AttentionMemberForOtherFragment.this;
                attentionMemberForOtherFragment3.f91586o.setListPerson(attentionMemberForOtherFragment3.f91591t);
                AttentionMemberForOtherFragment attentionMemberForOtherFragment4 = AttentionMemberForOtherFragment.this;
                attentionMemberForOtherFragment4.m99088G9(attentionMemberForOtherFragment4.f91591t);
                AttentionMemberForOtherFragment attentionMemberForOtherFragment5 = AttentionMemberForOtherFragment.this;
                if (attentionMemberForOtherFragment5.f91575T == 2 && attentionMemberForOtherFragment5.f91534m1 == 1) {
                    AttentionMemberForOtherFragment.this.f91579h.m98827o0(null);
                }
                AttentionMemberForOtherFragment attentionMemberForOtherFragment6 = AttentionMemberForOtherFragment.this;
                if (attentionMemberForOtherFragment6.f91532k1 == 0) {
                    attentionMemberForOtherFragment6.f91573R.setVisibility(8);
                } else {
                    attentionMemberForOtherFragment6.f91573R.setVisibility(0);
                    AttentionMemberForOtherFragment.this.f91573R.setText("人员数量(" + AttentionMemberForOtherFragment.this.f91532k1 + ")");
                }
                int size = AttentionMemberForOtherFragment.this.f91591t.size();
                AttentionMemberForOtherFragment attentionMemberForOtherFragment7 = AttentionMemberForOtherFragment.this;
                if (size >= attentionMemberForOtherFragment7.f91532k1) {
                    attentionMemberForOtherFragment7.f91586o.setHasMoreData(false);
                } else {
                    attentionMemberForOtherFragment7.f91586o.setHasMoreData(true);
                }
                if (data.getData().getCurrentUser() != null) {
                    EventBus.getDefault().post(new CurrentUserEvent(data.getData().getCurrentUser().sex));
                }
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(AttentionMemberForOtherFragment.this.f91578W, errorMsg).m23623s();
            }
            if (AttentionMemberForOtherFragment.this.f91591t.isEmpty()) {
                AttentionMemberForOtherFragment.this.f91590s.setVisibility(0);
            } else {
                AttentionMemberForOtherFragment.this.f91590s.setVisibility(8);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TContactDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            return new DataListLoader(AttentionMemberForOtherFragment.this.f91578W, args, ContactPersonInfo.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TContactDataList<ContactPersonInfo>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m99058ka(List<ContactPersonInfo> list) {
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (this.f91591t.contains(list.get(size))) {
                list.remove(size);
            }
        }
        this.f91591t.addAll(list);
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: H9 */
    public void mo99060H9() {
        if (this.f91575T == 2) {
            super.mo99060H9();
        } else {
            m99065la();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: O9 */
    public void mo99062O9() {
        List<ContactPersonInfo> list = this.f91591t;
        if (list != null && list.size() > 0) {
            this.f91591t.clear();
        }
        m99065la();
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: ba */
    public void mo99064ba() {
        int sex = this.f91530i1.getSex();
        String str = sex == 1 ? "他" : sex == 0 ? "她" : "ta";
        if (this.f91531j1 == 1) {
            this.f91590s.setTipText(str + "还没有关注任何人哦!");
            return;
        }
        this.f91590s.setTipText("还没有任何人关注" + str);
    }

    /* renamed from: la */
    public void m99065la() {
        this.f91588q.setVisibility(0);
        this.f91529h1.destroyLoader(f91527n1);
        this.f91534m1 = (this.f91591t.size() / f91528o1) + 1;
        if (this.f91591t.size() % f91528o1 > 0) {
            this.f91534m1++;
        }
        String strM86781M6 = C21883s.m86781M6(this.f91531j1, -1, this.f91530i1.getPuid(), this.f91530i1.getUid(), this.f91534m1, f91528o1);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86781M6);
        this.f91529h1.initLoader(f91527n1, bundle, new C24249a());
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: I9 */
    public void mo99061I9() {
        m99065la();
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: aa */
    public void mo99063aa() {
        int i11;
        super.mo99063aa();
        if (this.f91561F == 0 && (i11 = this.f91531j1) != 1 && i11 != 0) {
            return;
        }
        this.f91586o.setHasMoreData(true);
        this.f91586o.m107062u(true, null);
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f91529h1 = getLoaderManager();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91530i1 = (Account) arguments.getParcelable("user");
            this.f91531j1 = arguments.getInt("isfollower");
        }
        super.onActivityCreated(savedInstanceState);
        this.f91586o.m107204w(SwipeExpandableListView.f100623a0);
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.tvTitle) {
            C40307a.m163727u().mo63343a(this.f91578W, null, this.f91530i1.getPuid());
        }
        super.onClick(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.AttentionMemberFragment
    /* renamed from: F9 */
    public void mo99059F9() {
    }
}
