package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.NetworkUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.group.bean.GroupAdMapBean;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import java.util.HashMap;
import okhttp3.MultipartBody;
import p047bk.C2986a;
import p1119yd.C41628a;
import p1157zh.InterfaceC41941b;
import p509d9.InterfaceC32467c;
import p716kf.C35308d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditHDItemFragment extends ChangeAvatarBaseFragmet implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: T */
    public static final String f51426T = "EditHDItemFragment";

    /* renamed from: A */
    public RelativeLayout f51427A;

    /* renamed from: B */
    public CToolbar f51428B;

    /* renamed from: C */
    public String f51429C;

    /* renamed from: D */
    public String f51430D;

    /* renamed from: E */
    public TopicDetailViewModel f51431E;

    /* renamed from: F */
    public GroupAdMapBean f51432F;

    /* renamed from: G */
    public String f51433G;

    /* renamed from: H */
    public String f51434H;

    /* renamed from: I */
    public int f51435I;

    /* renamed from: J */
    public InterfaceC39530d<TData<CloudDiskFile1>> f51436J;

    /* renamed from: K */
    public MediatorLiveData<TData<CloudDiskFile1>> f51437K = new MediatorLiveData<>();

    /* renamed from: L */
    public MediatorLiveData<TData<CloudDiskFile1>> f51438L = new MediatorLiveData<>();

    /* renamed from: M */
    public ViewOnClickListenerC19730f f51439M;

    /* renamed from: N */
    public String f51440N;

    /* renamed from: O */
    public String f51441O;

    /* renamed from: P */
    public String f51442P;

    /* renamed from: Q */
    public String f51443Q;

    /* renamed from: R */
    public String f51444R;

    /* renamed from: S */
    public int f51445S;

    /* renamed from: s */
    public EditText f51446s;

    /* renamed from: t */
    public EditText f51447t;

    /* renamed from: u */
    public EditText f51448u;

    /* renamed from: v */
    public Button f51449v;

    /* renamed from: w */
    public Button f51450w;

    /* renamed from: x */
    public ShapeableImageView f51451x;

    /* renamed from: y */
    public ShapeableImageView f51452y;

    /* renamed from: z */
    public RelativeLayout f51453z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$a */
    public class C14812a implements Observer<C32518b<TMsg<TData<GroupAdMapBean>>>> {
        public C14812a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<TData<GroupAdMapBean>>> tDataApiResponse) {
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity isError");
                C6518a.m23606k(EditHDItemFragment.this.getContext(), "操作失败").m23623s();
                return;
            }
            if (tDataApiResponse.m132376g()) {
                TMsg<TData<GroupAdMapBean>> tMsg = tDataApiResponse.f125855c;
                if (tMsg == null) {
                    C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity tMsg is null");
                    return;
                }
                if (tMsg.getResult() != 1) {
                    C6518a.m23606k(EditHDItemFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                    C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity tMsg error-" + tMsg.getErrorMsg());
                    return;
                }
                TData<GroupAdMapBean> msg = tMsg.getMsg();
                if (msg == null) {
                    C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity tData is null");
                    return;
                }
                if (msg.getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22909i(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity...Result 1111");
                    C6518a.m23606k(EditHDItemFragment.this.getContext(), msg.getMsg()).m23623s();
                    Intent intent = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("groupAdMapBean", msg.getData());
                    bundle.putBoolean("isNeedUpdate", true);
                    intent.putExtra("data", bundle);
                    EditHDItemFragment.this.f50677i.setResult(-1, intent);
                    EditHDItemFragment.this.f50677i.finish();
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "addOrUpdateCircleActivity tData -" + msg.getErrorMsg());
                C6518a.m23606k(EditHDItemFragment.this.getContext(), msg.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$b */
    public class C14813b implements ViewOnClickListenerC19730f.a {
        public C14813b() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: b */
        public void mo57226b() {
            EditHDItemFragment.this.m57216K9("2");
            EditHDItemFragment.this.getActivity().finish();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: c */
        public void mo57227c() {
            EditHDItemFragment.this.getActivity().finish();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: a */
        public void mo57225a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$c */
    public class C14814c implements InterfaceC39534f<TData<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f51456a;

        public C14814c(final MediatorLiveData val$liveData) {
            this.f51456a = val$liveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<CloudDiskFile1>> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "uploadImage onFailure...");
            TData tData = new TData();
            tData.setErrorMsg(C41628a.m168537a(t11));
            this.f51456a.postValue(tData);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<CloudDiskFile1>> call, C39533e0<TData<CloudDiskFile1>> response) {
            if (response.m160417g()) {
                C6335d.m22919d().m23008u().mo22909i(EditHDItemFragment.f51426T, "uploadImage onResponse is sus");
                this.f51456a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$d */
    public class C14815d implements Observer<UriFile> {
        public C14815d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            EditHDItemFragment editHDItemFragment = EditHDItemFragment.this;
            editHDItemFragment.f51437K = editHDItemFragment.m57222V9(uriFile);
            EditHDItemFragment editHDItemFragment2 = EditHDItemFragment.this;
            editHDItemFragment2.m57219R9(editHDItemFragment2.f51437K, true, EditHDItemFragment.this.f51451x);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$e */
    public class C14816e implements Observer<UriFile> {
        public C14816e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            EditHDItemFragment editHDItemFragment = EditHDItemFragment.this;
            editHDItemFragment.f51438L = editHDItemFragment.m57222V9(uriFile);
            EditHDItemFragment editHDItemFragment2 = EditHDItemFragment.this;
            editHDItemFragment2.m57219R9(editHDItemFragment2.f51438L, false, EditHDItemFragment.this.f51452y);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.EditHDItemFragment$f */
    public class C14817f implements Observer<TData<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f51460a;

        /* renamed from: b */
        public final /* synthetic */ ShapeableImageView f51461b;

        public C14817f(final boolean val$isFromApp, final ShapeableImageView val$imgView) {
            this.f51460a = val$isFromApp;
            this.f51461b = val$imgView;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<CloudDiskFile1> tData) {
            if (tData == null) {
                C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "observeImgLiveData tData is null,return");
                return;
            }
            if (!TextUtils.equals(tData.getMsg(), "success")) {
                C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "observeImgLiveData Failure..." + tData.getErrorMsg());
                return;
            }
            CloudDiskFile1 data = tData.getData();
            if (data == null) {
                C6335d.m22919d().m23008u().mo22911w(EditHDItemFragment.f51426T, "observeImgLiveData diskFile is null,return");
                return;
            }
            String previewUrl = data.getPreviewUrl();
            if (TextUtils.isEmpty(previewUrl)) {
                return;
            }
            if (this.f51460a) {
                EditHDItemFragment.this.f51433G = previewUrl;
            } else {
                EditHDItemFragment.this.f51434H = previewUrl;
            }
            ComponentCallbacks2C5403c.m17354E(EditHDItemFragment.this.getContext()).mo17592t().load(previewUrl).m17547m1(this.f51461b);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return false;
    }

    /* renamed from: M9 */
    private void m57209M9() {
        Activity activity = this.f50677i;
        if (activity == null || activity.getCurrentFocus() == null) {
            return;
        }
        ((InputMethodManager) this.f50677i.getSystemService("input_method")).hideSoftInputFromWindow(this.f50677i.getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: O9 */
    private void m57211O9(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f51428B = cToolbar;
        cToolbar.getTitleView().setText(C8207R.string.group_profile_hd_manager);
        this.f51428B.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f51428B.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.group.ui.s
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view2) {
                EditHDItemFragment.m57214y9(this.f56591a, cToolbar2, view2);
            }
        });
    }

    /* renamed from: Q9 */
    public static EditHDItemFragment m57212Q9(Bundle args) {
        EditHDItemFragment editHDItemFragment = new EditHDItemFragment();
        editHDItemFragment.setArguments(args);
        return editHDItemFragment;
    }

    /* renamed from: S9 */
    private void m57213S9() {
        if (this.f51439M == null) {
            ViewOnClickListenerC19730f viewOnClickListenerC19730f = new ViewOnClickListenerC19730f(getContext());
            this.f51439M = viewOnClickListenerC19730f;
            viewOnClickListenerC19730f.m77714a(new C14813b());
        }
        this.f51439M.showAtLocation(this.f51428B, 80, 0, 0);
    }

    /* renamed from: L9 */
    public final String m57217L9(EditText editText) {
        return (editText == null || editText.getText() == null) ? "" : editText.getText().toString();
    }

    /* renamed from: P9 */
    public final boolean m57218P9() {
        if (TextUtils.isEmpty(this.f51440N) && TextUtils.isEmpty(this.f51441O) && TextUtils.isEmpty(this.f51442P) && TextUtils.isEmpty(this.f51443Q) && TextUtils.isEmpty(this.f51444R)) {
            return false;
        }
        return (TextUtils.equals(this.f51440N, m57217L9(this.f51446s)) && TextUtils.equals(this.f51443Q, m57217L9(this.f51447t)) && TextUtils.equals(this.f51444R, m57217L9(this.f51448u)) && TextUtils.equals(this.f51441O, this.f51433G) && TextUtils.equals(this.f51442P, this.f51434H)) ? false : true;
    }

    /* renamed from: V9 */
    public final MediatorLiveData<TData<CloudDiskFile1>> m57222V9(UriFile file) {
        MediatorLiveData<TData<CloudDiskFile1>> mediatorLiveData = new MediatorLiveData<>();
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51426T, "uploadImage --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用-").m23623s();
            return mediatorLiveData;
        }
        C10818m c10818m = null;
        try {
            c10818m = new C10818m(file, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c10818m == null) {
            C6518a.m23606k(getContext(), "图片数据不可用").m23623s();
            return mediatorLiveData;
        }
        InterfaceC39530d<TData<CloudDiskFile1>> interfaceC39530dM169820y0 = ((InterfaceC41941b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC41941b.class)).m169820y0(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build());
        this.f51436J = interfaceC39530dM169820y0;
        interfaceC39530dM169820y0.mo160392i(new C14814c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: W9 */
    public final boolean m57223W9() {
        if (TextUtils.isEmpty(this.f51433G)) {
            C6518a.m23606k(getContext(), "请上传移动端宣传图").m23623s();
            return false;
        }
        if (TextUtils.isEmpty(this.f51434H)) {
            C6518a.m23606k(getContext(), "请上传PC端宣传图").m23623s();
            return false;
        }
        if (!TextUtils.isEmpty(m57217L9(this.f51446s))) {
            return true;
        }
        C6518a.m23606k(getContext(), "请填写宣传图名称").m23623s();
        return false;
    }

    /* renamed from: N9 */
    private void m57210N9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            C6335d.m22919d().m23008u().mo22909i(f51426T, "initParams empty..finish...");
            getActivity().finish();
            return;
        }
        GroupAdMapBean groupAdMapBean = (GroupAdMapBean) arguments.getParcelable("adMapBean");
        this.f51432F = groupAdMapBean;
        if (groupAdMapBean != null) {
            this.f51433G = groupAdMapBean.getAppImgUrl();
            this.f51434H = this.f51432F.getPcImgUrl();
            this.f51429C = this.f51432F.getUuid();
            this.f51430D = this.f51432F.getBbsid();
            this.f51440N = this.f51432F.getTitle();
            this.f51441O = this.f51432F.getAppImgUrl();
            this.f51442P = this.f51432F.getPcImgUrl();
            this.f51443Q = this.f51432F.getActiveLinkAPP();
            this.f51444R = this.f51432F.getActiveLink();
            this.f51445S = this.f51432F.getOnlineOrNot();
        }
        if (TextUtils.isEmpty(this.f51430D)) {
            this.f51430D = arguments.getString("bbsId");
        }
    }

    private void initView(View view) {
        m57211O9(view);
        this.f51446s = (EditText) view.findViewById(C8207R.id.editHdName);
        this.f51453z = (RelativeLayout) view.findViewById(C8207R.id.rl_mob_title);
        this.f51451x = (ShapeableImageView) view.findViewById(C8207R.id.iv_logo_mob);
        this.f51447t = (EditText) view.findViewById(C8207R.id.et_mob_content);
        this.f51453z.setOnClickListener(this);
        this.f51427A = (RelativeLayout) view.findViewById(C8207R.id.rl_pc_title);
        this.f51452y = (ShapeableImageView) view.findViewById(C8207R.id.iv_logo_pc);
        this.f51448u = (EditText) view.findViewById(C8207R.id.et_pc_content);
        this.f51427A.setOnClickListener(this);
        this.f51449v = (Button) view.findViewById(C8207R.id.btn_send_on_hd);
        this.f51450w = (Button) view.findViewById(C8207R.id.btn_send_off_hd);
        this.f51449v.setOnClickListener(this);
        this.f51450w.setOnClickListener(this);
        GroupAdMapBean groupAdMapBean = this.f51432F;
        if (groupAdMapBean != null) {
            this.f51446s.setText(groupAdMapBean.getTitle());
            this.f51447t.setText(this.f51432F.getActiveLinkAPP());
            this.f51448u.setText(this.f51432F.getActiveLink());
            if (this.f51445S == 1) {
                this.f51450w.setText("保存");
                this.f51449v.setText("立即下线");
            }
            if (!TextUtils.isEmpty(this.f51433G)) {
                ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(this.f51433G).m17547m1(this.f51451x);
            }
            if (!TextUtils.isEmpty(this.f51434H)) {
                ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(this.f51434H).m17547m1(this.f51452y);
            }
        }
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m57214y9(EditHDItemFragment editHDItemFragment, CToolbar cToolbar, View view) {
        editHDItemFragment.getClass();
        if (view == cToolbar.getLeftAction()) {
            editHDItemFragment.onBackPressed();
        }
    }

    /* renamed from: K9 */
    public final void m57216K9(String onlineOrNot) {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C6335d.m22919d().m23008u().mo22911w(f51426T, "addOrUpdateCircleActivity --!NetworkAvailable.");
            C6518a.m23606k(getContext(), "网络不可用,操作失败").m23623s();
            return;
        }
        if (TextUtils.equals(onlineOrNot, "1") && !m57223W9()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        String str = this.f51430D;
        if (str == null) {
            str = "";
        }
        map.put("bbsid", str);
        map.put("moduleType", "1");
        map.put("onlineOrNot", onlineOrNot);
        map.put("title", m57217L9(this.f51446s));
        String str2 = this.f51433G;
        if (str2 == null) {
            str2 = "";
        }
        map.put("appBannerUrl", str2);
        map.put("appBannerHeight", String.valueOf(this.f51451x.getHeight()));
        map.put("appBannerWidth", String.valueOf(this.f51451x.getWidth()));
        String str3 = this.f51434H;
        if (str3 == null) {
            str3 = "";
        }
        map.put("pcBannerUrl", str3);
        map.put("pcBannerHeight", String.valueOf(this.f51452y.getHeight()));
        map.put("pcBannerWidth", String.valueOf(this.f51452y.getWidth()));
        map.put("activeLinkPC", m57217L9(this.f51448u));
        map.put("activeLinkAPP", m57217L9(this.f51447t));
        String str4 = this.f51429C;
        if (str4 == null) {
            str4 = "";
        }
        map.put("uuid", str4);
        map.put("sortValue", "");
        this.f51431E.m61659e(map, this.f51430D).observe(this, new C14812a());
    }

    /* renamed from: R9 */
    public final void m57219R9(MediatorLiveData<TData<CloudDiskFile1>> liveData, boolean isFromApp, ShapeableImageView imgView) {
        C6335d.m22919d().m23008u().mo22909i(f51426T, "observeImgLiveData isFromApp--" + isFromApp);
        liveData.observe(this, new C14817f(isFromApp, imgView));
    }

    /* renamed from: T9 */
    public final void m57220T9(Uri uri) {
        UriFile.factory().mo22841d().mo22828a(getContext(), uri).observe(this, new C14815d());
    }

    /* renamed from: U9 */
    public final void m57221U9(Uri uri) {
        UriFile.factory().mo22841d().mo22828a(getContext(), uri).observe(this, new C14816e());
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (m57218P9()) {
            m57209M9();
            m57213S9();
            return true;
        }
        getActivity().finish();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rl_mob_title) {
            this.f51435I = 1;
            m57209M9();
            m56488s9(1);
            this.f50674f = 23;
            this.f50675g = 8;
            m56489t9(this.f51433G);
        } else if (id2 == C8207R.id.rl_pc_title) {
            this.f51435I = 2;
            m57209M9();
            m56488s9(1);
            this.f50674f = 84;
            this.f50675g = 13;
            m56489t9(this.f51434H);
        } else if (id2 == C8207R.id.btn_send_on_hd) {
            if (this.f51445S == 1) {
                m57216K9("2");
            } else {
                m57216K9("1");
            }
        } else if (id2 == C8207R.id.btn_send_off_hd) {
            if (this.f51445S == 1) {
                m57216K9("1");
            } else {
                m57216K9("2");
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        C6335d.m22919d().m23008u().mo22909i(f51426T, "onCreateView...");
        this.f51431E = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_hd_item_edit, container, false);
        m57210N9();
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet
    /* renamed from: w9 */
    public void mo53564w9(Uri uri) {
        C6335d.m22919d().m23008u().mo22909i(f51426T, "updateGroupAvatar selImgFrom--" + this.f51435I);
        int i11 = this.f51435I;
        if (i11 == 1) {
            m57220T9(uri);
        } else if (i11 == 2) {
            m57221U9(uri);
        }
        this.f51435I = 0;
    }
}
