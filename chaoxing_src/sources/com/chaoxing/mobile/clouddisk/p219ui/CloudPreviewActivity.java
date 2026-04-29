package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudDownloadAuditResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import p047bk.C2987b;
import p065ce.C3185a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p930rr.InterfaceC39606e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudPreviewActivity extends BaseActivity {

    /* renamed from: a */
    public WebAppViewerFragment f36026a;

    /* renamed from: b */
    public CToolbar f36027b;

    /* renamed from: c */
    public CloudDiskFile1 f36028c;

    /* renamed from: d */
    public File f36029d;

    /* renamed from: e */
    public YunPanAnalysis f36030e;

    /* renamed from: f */
    public InterfaceC39606e f36031f;

    /* renamed from: g */
    public ProgressBar f36032g;

    /* renamed from: h */
    public TextView f36033h;

    /* renamed from: i */
    public View f36034i;

    /* renamed from: j */
    public TextView f36035j;

    /* renamed from: k */
    public TextView f36036k;

    /* renamed from: m */
    public CloudUserAuthResponse.Data.UserAuth f36038m;

    /* renamed from: n */
    public MirrorConfig f36039n;

    /* renamed from: l */
    public boolean f36037l = false;

    /* renamed from: o */
    public View.OnClickListener f36040o = new ViewOnClickListenerC10679a();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f36041p = new C10680b();

    /* renamed from: q */
    public C3185a.c f36042q = new C10681c();

    /* renamed from: r */
    public InterfaceC39606e.a f36043r = new C10684f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$a */
    public class ViewOnClickListenerC10679a implements View.OnClickListener {
        public ViewOnClickListenerC10679a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.tv_delete) {
                CloudPreviewActivity.this.f36031f.cancel();
                CloudPreviewActivity.this.f36031f.mo153874d(null);
                CloudPreviewActivity.this.f36034i.setVisibility(8);
            } else if (v11.getId() == C8207R.id.tv_pause) {
                if (CloudPreviewActivity.this.f36037l) {
                    CloudPreviewActivity.this.f36037l = false;
                    CloudPreviewActivity.this.f36035j.setText("暂停");
                    CloudPreviewActivity.this.m40765t5();
                } else {
                    CloudPreviewActivity.this.f36035j.setText("开始");
                    CloudPreviewActivity.this.f36031f.mo153874d(null);
                    CloudPreviewActivity.this.f36037l = true;
                    CloudPreviewActivity.this.f36031f.cancel();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$b */
    public class C10680b implements CToolbar.InterfaceC8173c {
        public C10680b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view != CloudPreviewActivity.this.f36027b.getRightAction()) {
                if (view == CloudPreviewActivity.this.f36027b.getLeftAction()) {
                    CloudPreviewActivity.this.onBackPressed();
                }
            } else if (C10355f0.m39483h0(CloudPreviewActivity.this.f36028c)) {
                CloudPreviewActivity.this.m40772A5();
            } else {
                CloudPreviewActivity.this.m40771z5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$c */
    public class C10681c implements C3185a.c {
        public C10681c() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String s11) {
            if (Objects.equals(CloudPreviewActivity.this.getString(C8207R.string.personal_cloud_open_other_app), s11)) {
                CloudPreviewActivity.this.m40771z5();
            } else if (Objects.equals(CloudPreviewActivity.this.getString(C8207R.string.personal_cloud_add_recent), s11)) {
                CloudPreviewActivity.this.m40773s5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$d */
    public class C10682d implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f36047a;

        public C10682d(final Context val$appContext) {
            this.f36047a = val$appContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer state) {
            if (state == null) {
                return;
            }
            if (state.intValue() == 1) {
                C6518a.m23606k(this.f36047a, "添加成功").m23623s();
            } else if (state.intValue() == 2) {
                C6518a.m23606k(this.f36047a, "已经加为常用了").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$e */
    public class C10683e implements Observer<C32518b<CloudDownloadAuditResponse>> {
        public C10683e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDownloadAuditResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                CloudPreviewActivity.this.m40768w5(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudPreviewActivity$f */
    public class C10684f implements InterfaceC39606e.a {
        public C10684f() {
        }

        @Override // p930rr.InterfaceC39606e.a
        /* renamed from: b */
        public void mo40182b(File file) {
            CloudPreviewActivity.this.f36034i.setVisibility(8);
            CloudPreviewActivity cloudPreviewActivity = CloudPreviewActivity.this;
            cloudPreviewActivity.m40770y5(cloudPreviewActivity.f36029d.getAbsolutePath());
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onError(String s11) {
            CloudPreviewActivity.this.f36033h.setVisibility(8);
            CloudPreviewActivity cloudPreviewActivity = CloudPreviewActivity.this;
            if (C33960f.m137127c(s11)) {
                s11 = "下载失败";
            }
            C6518a.m23606k(cloudPreviewActivity, s11).m23623s();
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onProgress(long existLength, long totalLength) {
            if (existLength <= totalLength) {
                String strM41364a = C10849w.m41364a(existLength);
                String strM41364a2 = C10849w.m41364a(totalLength);
                CloudPreviewActivity.this.f36033h.setText(strM41364a + "/" + strM41364a2);
                CloudPreviewActivity.this.f36032g.setProgress((int) ((existLength * 100) / totalLength));
            }
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onStart() {
            if (C33960f.m137136l(CloudPreviewActivity.this) || C33960f.m137142r(CloudPreviewActivity.this)) {
                CloudPreviewActivity.this.f36033h.setVisibility(0);
                CloudPreviewActivity.this.f36032g.setVisibility(0);
                return;
            }
            if (C33960f.m137142r(CloudPreviewActivity.this) && C33960f.m137136l(CloudPreviewActivity.this)) {
                return;
            }
            if (!C33960f.m137142r(CloudPreviewActivity.this)) {
                CloudPreviewActivity.this.f36033h.setText("");
                C6518a.m23606k(CloudPreviewActivity.this, "WiFi连接失败").m23623s();
            } else if (C33960f.m137136l(CloudPreviewActivity.this)) {
                CloudPreviewActivity.this.f36033h.setText("");
                C6518a.m23606k(CloudPreviewActivity.this, "网络连接异常").m23623s();
            } else {
                CloudPreviewActivity.this.f36033h.setText("");
                C6518a.m23606k(CloudPreviewActivity.this, "移动数据无法连接").m23623s();
            }
        }
    }

    private void initView() {
        CloudUserAuthResponse.Data.UserAuth userAuth;
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f36027b = cToolbar;
        cToolbar.setTitle(this.f36028c.getName());
        this.f36027b.setOnActionClickListener(this.f36041p);
        this.f36027b.getRightAction().setActionIcon(this.f36027b.getIconMore());
        this.f36027b.getLeftAction().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
        if (C10355f0.m39483h0(this.f36028c) || (userAuth = this.f36038m) == null || userAuth.getDownload() != 0) {
            this.f36027b.getRightAction().setVisibility(0);
        } else {
            this.f36027b.getRightAction().setVisibility(8);
        }
        View viewFindViewById = findViewById(C8207R.id.progress_view);
        this.f36034i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f36032g = (ProgressBar) findViewById(C8207R.id.progress_bar);
        this.f36033h = (TextView) findViewById(C8207R.id.tv_progress);
        TextView textView = (TextView) findViewById(C8207R.id.tv_pause);
        this.f36035j = textView;
        textView.setOnClickListener(this.f36040o);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_delete);
        this.f36036k = textView2;
        textView2.setOnClickListener(this.f36040o);
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM40767v5 = m40767v5();
        if (!strM40767v5.contains("t=")) {
            if (strM40767v5.contains("?")) {
                strM40767v5 = strM40767v5 + "&t=" + System.currentTimeMillis();
            } else {
                strM40767v5 = strM40767v5 + "?t=" + System.currentTimeMillis();
            }
        }
        webViewerParams.setUrl(strM40767v5);
        if (this.f36030e != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, this.f36030e.getExt());
            webViewerParams.setPostFields(map);
        }
        webViewerParams.setUseClientTool(0);
        this.f36026a = WebAppViewerFragment.m93488qa(webViewerParams);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f36026a).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m40765t5() {
        if (C26117w.m106865q(this.f36028c.getObjectId())) {
            this.f36028c.getResid();
        }
        if (C33960f.m137129e(this.f36028c.getDownUrl())) {
            C6518a.m23606k(this, "文件下载地址不存在!!!").m23623s();
            return;
        }
        File directory = C10362m.m39539b(this, this.f36028c.getObjectId()).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            this.f36029d = new File(directory, this.f36028c.getName());
        }
        this.f36031f.mo153871a(this.f36028c.getDownUrl());
        this.f36031f.mo153873c(directory.getAbsolutePath());
        this.f36031f.mo153872b(this.f36028c.getName());
        this.f36031f.mo153874d(this.f36043r);
    }

    /* renamed from: u5 */
    private void m40766u5() {
        if (this.f36039n == null) {
            this.f36039n = new MirrorConfig(this.f36028c.getFid(), this.f36028c.getIsMirror(), this.f36028c.getMirrorConfig());
        }
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36039n.getFid(), this.f36039n.getIsMirror(), this.f36039n.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36039n.getFid(), this.f36039n.getIsMirror(), this.f36039n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140501D(this.f36039n.getFid(), AccountManager.m97946E().m97969F().getPuid(), this.f36028c.getResid(), Integer.MAX_VALUE).observe(this, new C10683e());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v5 */
    private String m40767v5() {
        String preview = this.f36028c.getPreview();
        StringBuilder sb2 = new StringBuilder();
        if (preview.contains("?")) {
            int iIndexOf = preview.indexOf("?");
            String strSubstring = preview.substring(0, iIndexOf);
            String strSubstring2 = preview.substring(iIndexOf + 1);
            sb2.append(strSubstring);
            sb2.append("?t=" + System.currentTimeMillis());
            sb2.append("&" + strSubstring2);
        } else if (preview.contains(C23296s.f85914c)) {
            int iIndexOf2 = preview.indexOf("#");
            String strSubstring3 = preview.substring(0, iIndexOf2);
            String strSubstring4 = preview.substring(iIndexOf2);
            sb2.append(strSubstring3);
            sb2.append("&t=" + System.currentTimeMillis());
            sb2.append(strSubstring4);
        } else {
            sb2.append(preview);
            sb2.append("?t=" + System.currentTimeMillis());
        }
        return sb2.toString();
    }

    /* renamed from: x5 */
    private boolean m40769x5() {
        File directory = C10362m.m39539b(this, this.f36028c.getObjectId()).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            if (C26117w.m106867s(this.f36028c.getName())) {
                return false;
            }
            this.f36029d = new File(directory, this.f36028c.getName());
        } else {
            if (C26117w.m106867s(this.f36028c.getName())) {
                return false;
            }
            File file = new File(directory, this.f36028c.getName());
            this.f36029d = file;
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m40770y5(String filePath) {
        this.f36029d = new File(filePath);
        String suffix = this.f36028c.getSuffix();
        if (C26117w.m106865q(suffix)) {
            String name = this.f36029d.getName();
            suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
        }
        this.f36028c.setLocal_path(filePath);
        if (this.f36030e == null) {
            this.f36030e = new YunPanAnalysis();
        }
        this.f36030e.setObjectId(this.f36028c.getObjectId());
        C10355f0.m39443E0(this, this.f36029d.getAbsolutePath(), suffix, this.f36030e);
    }

    /* renamed from: A5 */
    public final void m40772A5() {
        String string = getString(C8207R.string.personal_cloud_add_recent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        CloudUserAuthResponse.Data.UserAuth userAuth = this.f36038m;
        if (userAuth == null || userAuth.getDownload() != 0) {
            arrayList.add(getString(C8207R.string.personal_cloud_open_other_app));
        }
        CToolbar cToolbar = this.f36027b;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f36042q);
    }

    /* renamed from: s5 */
    public final void m40773s5() {
        Resource resourceM39500q = C10355f0.m39500q(this.f36028c, AccountManager.m97946E().m97969F());
        Context applicationContext = getApplicationContext();
        C20740h.m82046l().m82056j(applicationContext, resourceM39500q).observe(this, new C10682d(applicationContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m40768w5(CloudDownloadAuditResponse data) {
        if (data.getResult()) {
            C6518a.m23606k(this, "已申请下载，可在申请记录中查看").m23623s();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m40771z5() {
        if (!m40769x5()) {
            CloudUserAuthResponse.Data.UserAuth userAuth = this.f36038m;
            if (userAuth != null && userAuth.getDownload() == 2) {
                m40766u5();
                return;
            } else {
                this.f36034i.setVisibility(0);
                m40765t5();
                return;
            }
        }
        m40770y5(this.f36029d.getAbsolutePath());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_preview);
        this.f36031f = ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39761d();
        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) getIntent().getParcelableExtra("cloudFile");
        this.f36028c = cloudDiskFile1;
        if (cloudDiskFile1.getIsMirror() == 1) {
            if (C33960f.m137139o(this.f36028c.getFid()) && !C2987b.m4480a(this.f36028c.getFid())) {
                C6518a.m23606k(this, "暂不支持打开非当前单位的云盘资源").m23623s();
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            C2987b.m4497r(this.f36028c.getFid(), this.f36028c.getIsMirror(), this.f36028c.getMirrorConfig());
        }
        this.f36038m = (CloudUserAuthResponse.Data.UserAuth) getIntent().getParcelableExtra("mUserAuth");
        this.f36030e = (YunPanAnalysis) getIntent().getParcelableExtra("cloud_analysis");
        this.f36039n = (MirrorConfig) getIntent().getParcelableExtra("mirrorConfig");
        if (this.f36028c == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        InterfaceC39606e interfaceC39606e = this.f36031f;
        if (interfaceC39606e != null) {
            interfaceC39606e.cancel();
        }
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
