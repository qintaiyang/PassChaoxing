package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter;
import com.chaoxing.mobile.clouddisk.service.CloudDownService;
import com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDownCenterActivity extends BaseActivity {

    /* renamed from: n */
    public static final String f35600n = "params";

    /* renamed from: a */
    public CToolbar f35601a;

    /* renamed from: b */
    public SwipeRecyclerView f35602b;

    /* renamed from: c */
    public View f35603c;

    /* renamed from: d */
    public CloudCenterDownAdapter f35604d;

    /* renamed from: e */
    public CloudDownViewModel f35605e;

    /* renamed from: f */
    public CloudDownService f35606f;

    /* renamed from: g */
    public InterfaceC37621c f35607g = new C10535a();

    /* renamed from: h */
    public Observer<Result<List<DownCloudData>>> f35608h = new C10538d();

    /* renamed from: i */
    public Observer<CloudBaseResponse> f35609i = new C10539e();

    /* renamed from: j */
    public Observer<ArrayList<DownCloudData>> f35610j = new C10540f();

    /* renamed from: k */
    public Observer<ArrayList<DownCloudData>> f35611k = new C10541g();

    /* renamed from: l */
    public CloudCenterDownAdapter.InterfaceC10483i f35612l = new C10542h();

    /* renamed from: m */
    public CToolbar.InterfaceC8173c f35613m = new C10543i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10534a();
        private MirrorConfig mirrorConfig;
        private String resId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$Params$a */
        public class C10534a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.resId = in2.readString();
            this.mirrorConfig = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
        }

        public MirrorConfig getMirrorConfig() {
            return this.mirrorConfig;
        }

        public String getResId() {
            return this.resId;
        }

        public Params setMirrorConfig(MirrorConfig mirrorConfig) {
            this.mirrorConfig = mirrorConfig;
            return this;
        }

        public Params setResId(String resId) {
            this.resId = resId;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.resId);
            dest.writeParcelable(this.mirrorConfig, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$a */
    public class C10535a implements InterfaceC37621c {
        public C10535a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            DownCloudData downCloudDataM39990p = CloudDownCenterActivity.this.f35604d.m39990p(adapterPosition);
            if (downCloudDataM39990p == null || "-1000".equals(downCloudDataM39990p.getResId()) || CloudFragment.f35803o1.equals(downCloudDataM39990p.getResId()) || downCloudDataM39990p.getDownState() != DownCloudData.DownState.STATE_COMPLETE.ordinal()) {
                return;
            }
            try {
                C10355f0.m39439C0(CloudDownCenterActivity.this, C33960f.m137137m(downCloudDataM39990p.getContent()) ? (CloudDiskFile1) C0133a.m637b(downCloudDataM39990p.getContent(), CloudDiskFile1.class) : C10355f0.m39474d(downCloudDataM39990p), downCloudDataM39990p.getLocalPath(), downCloudDataM39990p.getName().substring(downCloudDataM39990p.getName().lastIndexOf(C3734b.f7400h) + 1), null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$b */
    public class C10536b implements InterfaceC37456e {
        public C10536b() {
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            CloudDownCenterActivity.this.m40206e5();
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$c */
    public class C10537c implements CloudDownService.InterfaceC10406f {
        public C10537c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.service.CloudDownService.InterfaceC10406f
        /* renamed from: a */
        public void mo39754a(DownCloudData data) {
            CloudDownCenterActivity.this.f35604d.m39988A(data);
            CloudDownCenterActivity.this.f35605e.m41286u(data);
        }

        @Override // com.chaoxing.mobile.clouddisk.service.CloudDownService.InterfaceC10406f
        /* renamed from: b */
        public void mo39755b(DownCloudData data) {
            CloudDownCenterActivity.this.f35604d.m39989B(data.getObjectId(), data.getDownSize(), data.getSpeed());
        }

        @Override // com.chaoxing.mobile.clouddisk.service.CloudDownService.InterfaceC10406f
        /* renamed from: c */
        public void mo39756c(DownCloudData data) {
            CloudDownCenterActivity.this.f35604d.m40000z(data);
            CloudDownCenterActivity.this.f35605e.m41286u(data);
        }

        @Override // com.chaoxing.mobile.clouddisk.service.CloudDownService.InterfaceC10406f
        /* renamed from: d */
        public void mo39757d(DownCloudData data) {
            CloudDownCenterActivity.this.f35604d.m39999y(data);
            CloudDownCenterActivity.this.f35605e.m41286u(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$d */
    public class C10538d implements Observer<Result<List<DownCloudData>>> {
        public C10538d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<List<DownCloudData>> result) {
            if (result != null) {
                if (result.getResult() == 1) {
                    CloudDownCenterActivity.this.f35604d.m39993s(result.getStatus() == 1);
                    if (result.getData() != null) {
                        CloudDownCenterActivity.this.f35604d.m39994t(result.getData());
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$e */
    public class C10539e implements Observer<CloudBaseResponse> {
        public C10539e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            if (response == null || !response.getResult()) {
                return;
            }
            CloudDownCenterActivity.this.f35605e.m41279n();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$f */
    public class C10540f implements Observer<ArrayList<DownCloudData>> {
        public C10540f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ArrayList<DownCloudData> list) {
            if (list == null || CloudDownCenterActivity.this.f35606f == null) {
                return;
            }
            C37453b.m153853k().m153861o(CloudDownCenterActivity.this, list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$g */
    public class C10541g implements Observer<ArrayList<DownCloudData>> {
        public C10541g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ArrayList<DownCloudData> list) {
            if (list != null) {
                CloudDownCenterActivity.this.f35604d.m39994t(list);
                CloudDownCenterActivity.this.f35605e.m41285t(CloudDownCenterActivity.this.f35606f == null ? new ArrayList<>() : CloudDownCenterActivity.this.f35606f.m39735q(), CloudDownCenterActivity.this.f35605e.m41274i().getValue());
                if (list.isEmpty()) {
                    CloudDownCenterActivity.this.f35603c.setVisibility(0);
                } else {
                    CloudDownCenterActivity.this.f35603c.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$h */
    public class C10542h implements CloudCenterDownAdapter.InterfaceC10483i {
        public C10542h() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter.InterfaceC10483i
        /* renamed from: a */
        public void mo40012a(DownCloudData item, int downState, boolean pauseAll) {
            CloudDownCenterActivity.this.f35606f.m39742x(item, pauseAll);
            CloudDownCenterActivity.this.f35605e.m41283r(item, downState, pauseAll);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter.InterfaceC10483i
        /* renamed from: b */
        public void mo40013b(boolean pauseAll) {
            if (pauseAll) {
                CloudDownCenterActivity.this.f35606f.m39741w();
            } else {
                CloudDownCenterActivity.this.f35606f.m39728A(CloudDownCenterActivity.this.f35605e.m41274i().getValue());
            }
            CloudDownCenterActivity.this.f35605e.m41282q(pauseAll);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter.InterfaceC10483i
        /* renamed from: c */
        public void mo40014c(DownCloudData item) {
            CloudDownCenterActivity.this.m40209c5(item);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter.InterfaceC10483i
        /* renamed from: d */
        public void mo40015d() {
            CloudDownCenterActivity.this.f35605e.m41271f();
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudCenterDownAdapter.InterfaceC10483i
        /* renamed from: e */
        public boolean mo40016e() {
            return CloudDownCenterActivity.this.f35606f != null && CloudDownCenterActivity.this.f35606f.m39735q().size() > 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDownCenterActivity$i */
    public class C10543i implements CToolbar.InterfaceC8173c {
        public C10543i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                CloudDownCenterActivity.this.onBackPressed();
            }
        }
    }

    /* renamed from: g5 */
    public static void m40207g5(Context context, String resId, MirrorConfig mirrorConfig) {
        Params params = new Params();
        params.setResId(resId);
        if (mirrorConfig == null) {
            mirrorConfig = new MirrorConfig();
        }
        params.setMirrorConfig(mirrorConfig);
        Intent intent = new Intent(context, (Class<?>) CloudDownCenterActivity.class);
        intent.putExtra("params", params);
        context.startActivity(intent);
    }

    /* renamed from: i5 */
    private void m40208i5() {
        this.f35605e.m41274i().observe(this, this.f35611k);
        this.f35605e.m41273h().observe(this, this.f35609i);
        this.f35605e.m41276k().observe(this, this.f35609i);
        this.f35605e.m41277l().observe(this, this.f35608h);
        this.f35605e.m41275j().observe(this, this.f35610j);
    }

    private void initData() {
        this.f35602b.setLayoutManager(new LinearLayoutManager(this));
        this.f35602b.setOnItemClickListener(this.f35607g);
        this.f35604d = new CloudCenterDownAdapter(this);
        ((SimpleItemAnimator) this.f35602b.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f35604d.m39998x(this.f35612l);
        this.f35602b.setAdapter(this.f35604d);
        this.f35605e.m41280o();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f35601a = cToolbar;
        cToolbar.setTitle(C8207R.string.cloud_down_center);
        this.f35601a.setOnActionClickListener(this.f35613m);
        this.f35602b = (SwipeRecyclerView) findViewById(C8207R.id.rv_list);
        View viewFindViewById = findViewById(C8207R.id.empty_view);
        this.f35603c = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: c5 */
    public final void m40209c5(DownCloudData item) {
        this.f35606f.m39730l(item.getObjectId());
        this.f35605e.m41272g(item);
    }

    /* renamed from: h5 */
    public final void m40211h5() {
        if (C33960f.m137141q(this.f35606f.m39735q())) {
            this.f35604d.m39993s(true);
        } else {
            this.f35604d.m39993s(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m40206e5() {
        C6335d.m22919d().mo22952m("cloud_down init service listener");
        this.f35605e.m41281p();
        CloudDownService cloudDownServiceM153855h = C37453b.m153853k().m153855h();
        this.f35606f = cloudDownServiceM153855h;
        if (cloudDownServiceM153855h != null) {
            m40211h5();
            this.f35606f.m39729B(new C10537c());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m40210f5() {
        MirrorConfig mirrorConfig;
        C37453b c37453bM153853k = C37453b.m153853k();
        if (this.f35605e.m41278m() != null) {
            mirrorConfig = this.f35605e.m41278m().getMirrorConfig();
        } else {
            mirrorConfig = new MirrorConfig();
        }
        c37453bM153853k.m153859m(mirrorConfig);
        if (!C37453b.m153853k().m153858l()) {
            C6335d.m22919d().mo22952m("cloud_down bind service");
            C37453b.m153853k().m153854g(this, new C10536b());
        } else {
            m40206e5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_down_center);
        Params params = (Params) getIntent().getParcelableExtra("params");
        CloudDownViewModel cloudDownViewModel = (CloudDownViewModel) new ViewModelProvider(this).get(CloudDownViewModel.class);
        this.f35605e = cloudDownViewModel;
        cloudDownViewModel.m41284s(params);
        initView();
        initData();
        m40208i5();
        m40210f5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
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
        CloudDownService cloudDownService = this.f35606f;
        if (cloudDownService != null && C33960f.m137131g(cloudDownService.m39735q())) {
            this.f35606f.stopForeground(true);
        }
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
