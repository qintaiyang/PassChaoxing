package com.chaoxing.mobile.study.account;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.UMShareConfig;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33964j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m30.InterfaceC37621c;
import p010a9.C0112b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OtherLoginActivity extends BaseActivity {

    /* renamed from: j */
    public static String f81479j = "机构账号";

    /* renamed from: k */
    public static String f81480k = "微信登录";

    /* renamed from: l */
    public static String f81481l = "QQ登录";

    /* renamed from: a */
    public Button f81482a;

    /* renamed from: b */
    public TextView f81483b;

    /* renamed from: c */
    public SwipeRecyclerView f81484c;

    /* renamed from: d */
    public View f81485d;

    /* renamed from: f */
    public C22077f f81487f;

    /* renamed from: e */
    public List<C22078g> f81486e = new ArrayList();

    /* renamed from: g */
    public View.OnClickListener f81488g = new ViewOnClickListenerC22073b();

    /* renamed from: h */
    public InterfaceC37621c f81489h = new C22074c();

    /* renamed from: i */
    public UMAuthListener f81490i = new C22075d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$a */
    public class C22072a extends C24062c0 {
        public C22072a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            OtherLoginActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$b */
    public class ViewOnClickListenerC22073b implements View.OnClickListener {
        public ViewOnClickListenerC22073b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btnLeft) {
                OtherLoginActivity.this.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$c */
    public class C22074c implements InterfaceC37621c {
        public C22074c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            C22078g c22078gM87993n = OtherLoginActivity.this.f81487f.m87993n(position);
            if (C26117w.m106852d(OtherLoginActivity.f81481l, c22078gM87993n.f81504b)) {
                UMShareAPI uMShareAPI = UMShareAPI.get(OtherLoginActivity.this.getApplication());
                OtherLoginActivity otherLoginActivity = OtherLoginActivity.this;
                SHARE_MEDIA share_media = SHARE_MEDIA.QQ;
                if (!uMShareAPI.isInstall(otherLoginActivity, share_media)) {
                    C6518a.m23606k(OtherLoginActivity.this, "您还未安装QQ，请安装后重试！").m23623s();
                    return;
                }
                UMShareAPI uMShareAPI2 = UMShareAPI.get(OtherLoginActivity.this.getApplication());
                OtherLoginActivity otherLoginActivity2 = OtherLoginActivity.this;
                uMShareAPI2.getPlatformInfo(otherLoginActivity2, share_media, otherLoginActivity2.f81490i);
                return;
            }
            if (C26117w.m106852d(OtherLoginActivity.f81479j, c22078gM87993n.f81504b)) {
                OtherLoginActivity.this.m87984j5();
                return;
            }
            if (C26117w.m106852d(OtherLoginActivity.f81480k, c22078gM87993n.f81504b)) {
                UMShareAPI uMShareAPI3 = UMShareAPI.get(OtherLoginActivity.this.getApplication());
                OtherLoginActivity otherLoginActivity3 = OtherLoginActivity.this;
                SHARE_MEDIA share_media2 = SHARE_MEDIA.WEIXIN;
                if (!uMShareAPI3.isInstall(otherLoginActivity3, share_media2)) {
                    C6518a.m23606k(OtherLoginActivity.this, "您还未安装微信，请安装后重试！").m23623s();
                    return;
                }
                UMShareAPI uMShareAPI4 = UMShareAPI.get(OtherLoginActivity.this.getApplication());
                OtherLoginActivity otherLoginActivity4 = OtherLoginActivity.this;
                uMShareAPI4.getPlatformInfo(otherLoginActivity4, share_media2, otherLoginActivity4.f81490i);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$d */
    public class C22075d implements UMAuthListener {
        public C22075d() {
        }

        @Override // com.umeng.socialize.UMAuthListener
        public void onCancel(SHARE_MEDIA platform, int action) {
            C6518a.m23606k(OtherLoginActivity.this, "授权取消").m23623s();
        }

        @Override // com.umeng.socialize.UMAuthListener
        public void onComplete(SHARE_MEDIA platform, int action, Map<String, String> data) {
            OtherLoginActivity.this.m87992q5(platform, data);
        }

        @Override // com.umeng.socialize.UMAuthListener
        public void onError(SHARE_MEDIA platform, int action, Throwable t11) {
            C6518a.m23606k(OtherLoginActivity.this, "授权失败：" + t11.getMessage()).m23623s();
        }

        @Override // com.umeng.socialize.UMAuthListener
        public void onStart(SHARE_MEDIA platform) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$f */
    public final class C22077f extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public List<C22078g> f81496a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$f$a */
        public class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public View f81498a;

            /* renamed from: b */
            public ImageView f81499b;

            /* renamed from: c */
            public TextView f81500c;

            /* renamed from: d */
            public TextView f81501d;

            public a(View itemView) {
                super(itemView);
                this.f81498a = itemView;
                this.f81499b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
                this.f81500c = (TextView) this.f81498a.findViewById(C8207R.id.tv_title);
                this.f81501d = (TextView) this.f81498a.findViewById(C8207R.id.tv_description);
            }
        }

        public C22077f(List<C22078g> loginItemList) {
            this.f81496a = loginItemList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<C22078g> list = this.f81496a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: n */
        public C22078g m87993n(int position) {
            return this.f81496a.get(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            return new a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_login_adapter, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            C22078g c22078gM87993n = m87993n(position);
            a aVar = (a) holder;
            aVar.f81499b.setImageResource(c22078gM87993n.f81503a);
            aVar.f81500c.setText(c22078gM87993n.f81504b);
            if (C26117w.m106865q(c22078gM87993n.f81505c)) {
                aVar.f81501d.setVisibility(8);
            } else {
                aVar.f81501d.setText(c22078gM87993n.f81505c);
                aVar.f81501d.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$g */
    public static class C22078g {

        /* renamed from: a */
        public int f81503a;

        /* renamed from: b */
        public String f81504b;

        /* renamed from: c */
        public String f81505c;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.OtherLoginActivity$e */
    public static /* synthetic */ class C22076e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f81495a;

        static {
            int[] iArr = new int[SHARE_MEDIA.values().length];
            f81495a = iArr;
            try {
                iArr[SHARE_MEDIA.WEIXIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81495a[SHARE_MEDIA.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f81482a = button;
        button.setOnClickListener(this.f81488g);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f81483b = textView;
        textView.setText(getString(C8207R.string.login_other_login));
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_login);
        this.f81484c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f81484c.setOnItemClickListener(this.f81489h);
        this.f81486e.clear();
        this.f81486e.add(m87988g5());
        if (!C0112b.m561b()) {
            this.f81486e.add(m87986e5());
        }
        C22077f c22077f = new C22077f(this.f81486e);
        this.f81487f = c22077f;
        this.f81484c.setAdapter(c22077f);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f81485d = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m87984j5() {
        C22674c.m90871b(this, getString(C8207R.string.iv_org), C40492a.m164807n2(this));
    }

    /* renamed from: e5 */
    public final C22078g m87986e5() {
        C22078g c22078g = new C22078g();
        c22078g.f81503a = C8207R.drawable.ic_login_qq;
        c22078g.f81504b = f81481l;
        return c22078g;
    }

    /* renamed from: f5 */
    public final C22078g m87987f5() {
        C22078g c22078g = new C22078g();
        c22078g.f81503a = C8207R.drawable.ic_login_unit;
        c22078g.f81504b = f81479j;
        return c22078g;
    }

    /* renamed from: g5 */
    public final C22078g m87988g5() {
        C22078g c22078g = new C22078g();
        c22078g.f81503a = C8207R.drawable.ic_login_wechat;
        c22078g.f81504b = f81480k;
        return c22078g;
    }

    /* renamed from: h5 */
    public final void m87989h5() {
        f81479j = getString(C8207R.string.iv_org);
        f81480k = getString(C8207R.string.iv_weixin);
        f81481l = getString(C8207R.string.iv_qq);
    }

    /* renamed from: i5 */
    public final void m87990i5(String accessToken, String expiresIn, String openId, String unionid) {
        C22674c.m90871b(this, getString(C8207R.string.iv_qq), C21883s.m87126k5(accessToken, expiresIn, "", "", openId, "", C33964j.m137169c(accessToken + C10025l.m38271d(System.currentTimeMillis()) + "1BLkMeSWddddtr1hKBW"), unionid));
    }

    /* renamed from: l5 */
    public final void m87991l5(String accessToken, String unionId) {
        C22674c.m90871b(this, getString(C8207R.string.iv_weixin), C21883s.m87186o5(accessToken, unionId, "", "", C33964j.m137169c(unionId + C10025l.m38271d(System.currentTimeMillis()) + "OPLkMssW15ohKBW")));
        finish();
    }

    /* renamed from: q5 */
    public final void m87992q5(SHARE_MEDIA platform, Map<String, String> data) {
        if (data == null) {
            return;
        }
        int i11 = C22076e.f81495a[platform.ordinal()];
        if (i11 == 1) {
            m87991l5(data.get("access_token"), data.get("unionid"));
        } else {
            if (i11 != 2) {
                return;
            }
            m87990i5(data.get("access_token"), data.get("expires_in"), data.get("openid"), data.get("unionid"));
        }
    }

    /* renamed from: n5 */
    private void m87985n5() {
        AccountManager.m97946E().m98021l(this, new C22072a());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        UMShareAPI.get(getApplication()).onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_other_login);
        m87985n5();
        m87989h5();
        UMShareConfig uMShareConfig = new UMShareConfig();
        uMShareConfig.isNeedAuthOnGetUserInfo(true);
        UMShareAPI.get(getApplication()).setShareConfig(uMShareConfig);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
