package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.DataListLoaderFragment2;
import com.chaoxing.mobile.notify.bean.DataInfo;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.notify.viewmodel.ExternalReadViewModel;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeOtherReadersFragment extends DataListLoaderFragment2<ContactPersonInfo> {

    /* renamed from: A */
    public String f70769A;

    /* renamed from: B */
    public ExternalReadViewModel f70770B;

    /* renamed from: C */
    public LiveData<TListNewData<ExternalReadListInfo>> f70771C;

    /* renamed from: x */
    public String f70772x;

    /* renamed from: y */
    public C24179l f70773y;

    /* renamed from: z */
    public int f70774z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeOtherReadersFragment$a */
    public class C19353a implements AdapterView.OnItemClickListener {
        public C19353a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo != null) {
                if (contactPersonInfo.getType() == 11) {
                    NoticeOtherReadersFragment.this.m76209M9(contactPersonInfo);
                } else {
                    NoticeOtherReadersFragment.this.m76210N9(contactPersonInfo);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeOtherReadersFragment$b */
    public class C19354b implements Observer<TListNewData<ExternalReadListInfo>> {
        public C19354b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TListNewData<ExternalReadListInfo> pExternalReadListInfoTData) {
            List list;
            if (pExternalReadListInfoTData.getResult() == 1) {
                NoticeOtherReadersFragment.this.f36720l.setVisibility(8);
                DataInfo data = pExternalReadListInfoTData.getData();
                if (data != null && (list = data.getList()) != null && list.size() > 0) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setType(11);
                        contactPersonInfo.setId(((ExternalReadListInfo) list.get(i11)).getId());
                        contactPersonInfo.setPic(((ExternalReadListInfo) list.get(i11)).getIcon());
                        contactPersonInfo.setName(((ExternalReadListInfo) list.get(i11)).getName());
                        contactPersonInfo.setResCount(((ExternalReadListInfo) list.get(i11)).getCount());
                        NoticeOtherReadersFragment.this.f36716h.add(contactPersonInfo);
                    }
                    NoticeOtherReadersFragment.this.f36722n.setVisibility(8);
                    if (NoticeOtherReadersFragment.this.f36724p != null) {
                        NoticeOtherReadersFragment.this.f36724p.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    /* renamed from: K9 */
    private List<ContactPersonInfo> m76205K9() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f36716h)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: O9 */
    private void m76206O9(List<UserFlower> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(this.f36716h);
        for (UserFlower userFlower : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), userFlower.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                    contactPersonInfo.setUserFlowerData(userFlower.getCount());
                    break;
                }
            }
        }
    }

    /* renamed from: J9 */
    public final void m76207J9(int type, String pSid, String needCount) {
        this.f36720l.setVisibility(0);
        LiveData<TListNewData<ExternalReadListInfo>> liveDataM77444b = this.f70770B.m77444b(this.f36727s, type + "", pSid, needCount);
        this.f70771C = liveDataM77444b;
        liveDataM77444b.observe(this, new C19354b());
    }

    /* renamed from: M9 */
    public final void m76209M9(ContactPersonInfo personInfo) {
        Intent intent = new Intent(getActivity(), (Class<?>) ExternalReadActivity.class);
        intent.putExtra("browserType", personInfo.getId() + "");
        intent.putExtra("sName", personInfo.getName());
        intent.putExtra("sid", this.f70772x);
        this.f36727s.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: o9 */
    public BaseAdapter mo34600o9() {
        return new NoticeOtherReadersAdapter(getContext(), this.f36716h);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: p9 */
    public Class<ContactPersonInfo> mo34601p9() {
        return ContactPersonInfo.class;
    }

    /* renamed from: N9 */
    public final void m76210N9(ContactPersonInfo personInfo) {
        startActivity(C24702w.m101055b(getContext(), personInfo.getPuid(), personInfo.getUid()));
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        this.f70773y = new C24179l(getActivity());
        this.f70772x = arguments.getString("sid");
        this.f70774z = arguments.getInt(C33668q.f128738h);
        this.f70769A = arguments.getString("noticeUUID", "");
        this.f36718j.f36798c.setText(C8207R.string.notice_outside_readers);
        super.onActivityCreated(savedInstanceState);
        this.f36719k.setOnItemClickListener(new C19353a());
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f70770B = (ExternalReadViewModel) new ViewModelProvider(this).get(ExternalReadViewModel.class);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: t9 */
    public String mo34603t9(String lastId, int pageSize) {
        return C21883s.m87337y6(getContext(), this.f70774z, this.f70772x, this.f70769A, this.f27011g, lastId, pageSize);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: w9 */
    public void mo41440w9() {
        super.mo41440w9();
        m76208L9();
        if (!this.f36729u) {
            m76207J9(3, this.f70772x, "");
        }
    }

    /* renamed from: L9 */
    public void m76208L9() {
    }
}
