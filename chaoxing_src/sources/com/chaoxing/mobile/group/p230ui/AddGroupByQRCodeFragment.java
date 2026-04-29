package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.mobile.secrets.Keys;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import org.android.agoo.message.MessageService;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddGroupByQRCodeFragment extends Fragment implements View.OnClickListener {

    /* renamed from: q */
    public static final int f50264q = 9;

    /* renamed from: r */
    public static final int f50265r = 10;

    /* renamed from: d */
    public TextView f50266d;

    /* renamed from: e */
    public TextView f50267e;

    /* renamed from: f */
    public GroupHead f50268f;

    /* renamed from: g */
    public Button f50269g;

    /* renamed from: h */
    public Button f50270h;

    /* renamed from: i */
    public Group f50271i;

    /* renamed from: j */
    public Activity f50272j;

    /* renamed from: k */
    public Bundle f50273k;

    /* renamed from: l */
    public LoaderManager f50274l;

    /* renamed from: m */
    public View f50275m;

    /* renamed from: n */
    public TextView f50276n;

    /* renamed from: o */
    public RelativeLayout f50277o;

    /* renamed from: p */
    public View f50278p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddGroupByQRCodeFragment$a */
    public class C14543a implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(AddGroupByQRCodeFragment.this.f50272j, msg).m23623s();
        }

        public C14543a() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(AddGroupByQRCodeFragment.this.f50272j, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddGroupByQRCodeFragment$b */
    public class C14544b implements LoaderManager.LoaderCallbacks<TData<Group>> {
        public C14544b() {
        }

        public /* synthetic */ C14544b(AddGroupByQRCodeFragment addGroupByQRCodeFragment, C14543a c14543a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            AddGroupByQRCodeFragment.this.f50274l.destroyLoader(10);
            if (data.getResult() == 1) {
                AddGroupByQRCodeFragment.this.f50271i = data.getData();
                AddGroupByQRCodeFragment.this.m56106q9();
            } else {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，验证失败了";
                }
                C6518a.m23606k(AddGroupByQRCodeFragment.this.f50272j, errorMsg).m23623s();
                AddGroupByQRCodeFragment.this.f50272j.finish();
            }
            AddGroupByQRCodeFragment.this.f50275m.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 10) {
                return new DepDataLoader(AddGroupByQRCodeFragment.this.f50272j, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AddGroupByQRCodeFragment$c */
    public class C14545c implements LoaderManager.LoaderCallbacks<TData<String>> {
        public /* synthetic */ C14545c(AddGroupByQRCodeFragment addGroupByQRCodeFragment, C14543a c14543a) {
            this();
        }

        public C14545c() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            AddGroupByQRCodeFragment.this.getLoaderManager().destroyLoader(9);
            AddGroupByQRCodeFragment.this.f50275m.setVisibility(8);
            if (data.getResult() == 1) {
                AddGroupByQRCodeFragment.this.f50271i.setStatus_join(1);
                AddGroupByQRCodeFragment.this.f50271i.setMem_count(AddGroupByQRCodeFragment.this.f50271i.getMem_count() + 1);
                AddGroupByQRCodeFragment.this.f50271i.addS_memcount(1);
                C14125v.m54295j(AddGroupByQRCodeFragment.this.getActivity(), AddGroupByQRCodeFragment.this.f50271i);
                AddGroupByQRCodeFragment.this.f50272j.finish();
                C6518a.m23606k(AddGroupByQRCodeFragment.this.f50272j, data.getMsg()).m23623s();
            } else {
                C6518a.m23606k(AddGroupByQRCodeFragment.this.f50272j, data.getErrorMsg()).m23623s();
            }
            AddGroupByQRCodeFragment.this.f50275m.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 9) {
                return new DepDataLoader(AddGroupByQRCodeFragment.this.f50272j, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    private void initView(View view) {
        this.f50266d = (TextView) view.findViewById(C8207R.id.tvGroupName);
        this.f50267e = (TextView) view.findViewById(C8207R.id.tvGroupMemb);
        this.f50268f = (GroupHead) view.findViewById(C8207R.id.ivGroupAvatar);
        this.f50270h = (Button) view.findViewById(C8207R.id.btnAddGroup);
        this.f50269g = (Button) view.findViewById(C8207R.id.btnLeft);
        View viewFindViewById = view.findViewById(C8207R.id.vLoading);
        this.f50275m = viewFindViewById;
        this.f50276n = (TextView) viewFindViewById.findViewById(C8207R.id.tvLoading);
        this.f50277o = (RelativeLayout) view.findViewById(C8207R.id.rlContent);
        this.f50278p = view.findViewById(C8207R.id.viewContainer);
        this.f50270h.setOnClickListener(this);
        this.f50269g.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m56106q9() {
        if (this.f50271i.getLogo_img() == null) {
            this.f50268f.setPhotoList(this.f50271i.getPhotoList());
        } else {
            this.f50268f.setUrl(this.f50271i.getLogo_img().getLitimg());
        }
        this.f50266d.setText(this.f50271i.getName());
        if (this.f50271i.isShowMemberCount()) {
            this.f50267e.setText("（共" + this.f50271i.getS_memCount2() + "人）");
        }
        if (this.f50271i.getStatus_join() == 1) {
            this.f50270h.setClickable(false);
            this.f50270h.setText(C8207R.string.hasAddGroupTip);
            this.f50270h.setBackgroundResource(C8207R.drawable.gray_corner_bg_btn);
        }
        this.f50277o.setVisibility(0);
    }

    /* renamed from: r9 */
    private void m56107r9() {
        if (this.f50271i.getIsCheck() == 1) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", this.f50271i);
            JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
            joinGroupWithDialogHelperM52169t9.m52171v9(new C14543a());
            joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
            return;
        }
        getLoaderManager().destroyLoader(9);
        this.f50276n.setText(C8207R.string.joining_group);
        this.f50275m.setVisibility(0);
        Bundle bundle2 = new Bundle();
        Group group = this.f50271i;
        bundle2.putString("url", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), this.f50271i.getId(), (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f50271i.getBbsid()));
        getLoaderManager().initLoader(9, bundle2, new C14545c(this, null));
    }

    /* renamed from: i9 */
    public final void m56108i9(String groupId, String nowTime) {
        this.f50274l.destroyLoader(10);
        this.f50276n.setText("正在验证二维码，请稍候…");
        this.f50275m.setVisibility(0);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("circleId", groupId));
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        arrayList.add(new BasicNameValuePair("nowTime", nowTime));
        arrayList.add(new BasicNameValuePair("maxW", MessageService.MSG_DB_COMPLETE));
        bundle.putString("url", C21883s.m87305w4(arrayList));
        this.f50274l.initLoader(10, bundle, new C14544b(this, null));
    }

    /* renamed from: p9 */
    public final void m56109p9() {
        String str;
        String string = this.f50273k.getString("CaptureIsbn");
        if (C26117w.m106867s(string)) {
            C6518a.m23605j(this.f50272j, C8207R.string.message_scan_error).m23623s();
            return;
        }
        try {
            str = new String(C26119y.m106932l(Keys.INF_ENC_KEY_5b002b42, C26119y.m106909Z(string.substring(string.indexOf("d=") + 2))));
        } catch (Exception e11) {
            e11.printStackTrace();
            str = null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m56108i9(jSONObject.optString("c"), jSONObject.optString("t"));
        } catch (Exception e12) {
            e12.printStackTrace();
            C6518a.m23606k(this.f50272j, "二维码出错了").m23623s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f50272j = activity;
        this.f50274l = getLoaderManager();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f50269g)) {
            this.f50272j.finish();
        } else if (v11.equals(this.f50270h)) {
            m56107r9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f50273k = getArguments();
        View viewInflate = inflater.inflate(C8207R.layout.activity_add_group_byqrcode, container, false);
        initView(viewInflate);
        m56109p9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
