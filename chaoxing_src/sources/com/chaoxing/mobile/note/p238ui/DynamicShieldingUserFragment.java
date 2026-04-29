package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.DataListLoaderFragment;
import com.chaoxing.mobile.note.p238ui.C18528k;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import dk.C32606d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicShieldingUserFragment extends DataListLoaderFragment<ContactPersonInfo> implements C18528k.b {

    /* renamed from: x */
    public static final int f63574x = 2;

    /* renamed from: w */
    public C24179l f63575w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.DynamicShieldingUserFragment$a */
    public class C17702a implements AdapterView.OnItemClickListener {
        public C17702a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) DynamicShieldingUserFragment.this.f36699k.getItemAtPosition(position);
            if (contactPersonInfo != null) {
                DynamicShieldingUserFragment.this.m69102j8(contactPersonInfo.getUid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.DynamicShieldingUserFragment$b */
    public class C17703b implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f63577a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new MsgLoader(DynamicShieldingUserFragment.this.f36707s, args, String.class);
            }
            return null;
        }

        public C17703b(ContactPersonInfo contactPersonInfo) {
            this.f63577a = contactPersonInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            DynamicShieldingUserFragment.this.f36697i.destroyLoader(2);
            DynamicShieldingUserFragment.this.f36700l.setVisibility(8);
            if (data != null && data.getResult() == 1) {
                DynamicShieldingUserFragment.this.f36696h.remove(this.f63577a);
                DynamicShieldingUserFragment.this.f36704p.notifyDataSetChanged();
            } else {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "关闭失败了,请重试";
                }
                C6518a.m23606k(DynamicShieldingUserFragment.this.f36707s, errorMsg).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* renamed from: H9 */
    private List<ContactPersonInfo> m69100H9() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f36696h)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: K9 */
    private void m69101K9(List<UserFlower> listFlowerData) {
        ArrayList arrayList = new ArrayList(this.f36696h);
        for (UserFlower userFlower : listFlowerData) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (!TextUtils.isEmpty(contactPersonInfo.getUid()) && contactPersonInfo.getUid().equals(userFlower.getUid())) {
                        contactPersonInfo.setUserFlowerData(userFlower.getCount());
                        break;
                    }
                }
            }
        }
    }

    private void updateTitle() {
        this.f36698j.setVisibility(8);
    }

    /* renamed from: J9 */
    public final void m69105J9(ContactPersonInfo contactPersonInfo, int status) {
        this.f36697i.destroyLoader(2);
        this.f36700l.setVisibility(0);
        String strM86979a8 = C21883s.m86979a8(AccountManager.m97946E().m97969F().getPuid(), contactPersonInfo.getPuid(), status);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86979a8);
        this.f36697i.initLoader(2, bundle, new C17703b(contactPersonInfo));
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18528k.b
    /* renamed from: p7 */
    public void mo69106p7(ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return;
        }
        m69105J9(personInfo, 0);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: p9 */
    public BaseAdapter mo41420p9() {
        C18528k c18528k = new C18528k(this.f36696h, this.f36707s);
        c18528k.m72766c(this);
        return c18528k;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: q9 */
    public Class<ContactPersonInfo> mo41421q9() {
        return ContactPersonInfo.class;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: s9 */
    public String mo41423s9(int pageNo, int pageSize) {
        return C21883s.m87009c8(this.f36707s, pageNo, pageSize);
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        BaseAdapter baseAdapter = this.f36704p;
        if (baseAdapter != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j8 */
    public void m69102j8(String uId) {
        startActivity(C24702w.m101055b(getContext(), null, uId));
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36702n.setTipText("暂无被屏蔽人员");
        updateTitle();
        this.f63575w = new C24179l(this.f36707s);
        this.f36699k.setOnItemClickListener(new C17702a());
        m69104I9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    @Subscribe
    public void refreshNoteList(C32606d event) {
        String strM132554b = event.m132554b();
        String strM132553a = event.m132553a();
        if (!TextUtils.isEmpty(strM132554b) || !TextUtils.isEmpty(strM132553a)) {
            Iterator it = this.f36696h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                if (TextUtils.equals(contactPersonInfo.getPuid(), strM132553a)) {
                    this.f36696h.remove(contactPersonInfo);
                    this.f36704p.notifyDataSetChanged();
                    break;
                }
            }
            for (T t11 : this.f36696h) {
                if (TextUtils.equals(t11.getUid(), strM132554b)) {
                    this.f36696h.remove(t11);
                    this.f36704p.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment
    /* renamed from: v9 */
    public void mo41426v9() {
        updateTitle();
        m69104I9();
    }

    /* renamed from: I9 */
    public void m69104I9() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }
}
