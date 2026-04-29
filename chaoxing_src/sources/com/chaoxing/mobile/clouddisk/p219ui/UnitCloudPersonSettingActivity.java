package com.chaoxing.mobile.clouddisk.p219ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.AuthSetting;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UnitPerson;
import com.chaoxing.mobile.clouddisk.p219ui.AuthorityListAdapter;
import com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudEditAuthViewModel;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitCloudPersonSettingActivity extends BaseActivity {

    /* renamed from: h */
    public static final String f36192h = "params";

    /* renamed from: i */
    public static final int f36193i = 34934;

    /* renamed from: a */
    public CToolbar f36194a;

    /* renamed from: b */
    public SwipeRecyclerView f36195b;

    /* renamed from: c */
    public View f36196c;

    /* renamed from: d */
    public AuthorityListAdapter f36197d;

    /* renamed from: e */
    public UnitCloudEditAuthViewModel f36198e;

    /* renamed from: f */
    public AuthorityListAdapter.InterfaceC10416c f36199f = new C10734b();

    /* renamed from: g */
    public CToolbar.InterfaceC8173c f36200g = new C10735c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10732a();
        public String fid;
        public CloudDiskFile1 folder;
        public MirrorConfig mirrorConfig;
        public UnitPerson person;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudPersonSettingActivity$Params$a */
        public class C10732a implements Parcelable.Creator<Params> {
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
            this.person = (UnitPerson) in2.readParcelable(UnitPerson.class.getClassLoader());
            this.fid = in2.readString();
            this.folder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
            this.mirrorConfig = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
        }

        public Params setFid(String fid) {
            this.fid = fid;
            return this;
        }

        public Params setFolder(CloudDiskFile1 folder) {
            this.folder = folder;
            return this;
        }

        public Params setMirrorConfig(MirrorConfig mirrorConfig) {
            this.mirrorConfig = mirrorConfig;
            return this;
        }

        public Params setPerson(UnitPerson person) {
            this.person = person;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.person, flags);
            dest.writeString(this.fid);
            dest.writeParcelable(this.folder, flags);
            dest.writeParcelable(this.mirrorConfig, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudPersonSettingActivity$a */
    public class C10733a implements Observer<List<AuthSetting>> {
        public C10733a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AuthSetting> authSettings) {
            if (UnitCloudPersonSettingActivity.this.f36197d != null) {
                UnitCloudPersonSettingActivity.this.f36197d.m39795r(authSettings);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudPersonSettingActivity$b */
    public class C10734b implements AuthorityListAdapter.InterfaceC10416c {
        public C10734b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.AuthorityListAdapter.InterfaceC10416c
        /* renamed from: a */
        public void mo39805a(int authorStatus, AuthSetting item) {
            if (C26117w.m106852d("download", item.getOptions())) {
                AuthSetting authSetting = new AuthSetting("保存/转发", "forward", false, false);
                if (authorStatus == 1) {
                    authSetting.setOperable(true);
                } else {
                    authSetting.setOperable(false);
                }
                UnitCloudPersonSettingActivity.this.f36198e.m41362o(false, authSetting);
            }
            UnitCloudPersonSettingActivity.this.f36198e.m41361n(authorStatus, item);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.AuthorityListAdapter.InterfaceC10416c
        /* renamed from: b */
        public void mo39806b(boolean isChecked, AuthSetting item) {
            UnitCloudPersonSettingActivity.this.f36198e.m41362o(isChecked, item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudPersonSettingActivity$c */
    public class C10735c implements CToolbar.InterfaceC8173c {
        public C10735c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                UnitCloudPersonSettingActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                UnitCloudPersonSettingActivity.this.f36198e.m41360m();
            }
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m40929W4(UnitCloudPersonSettingActivity unitCloudPersonSettingActivity, Boolean bool) {
        unitCloudPersonSettingActivity.f36194a.getRightAction().setText(unitCloudPersonSettingActivity.getResources().getString(C8207R.string.positive));
        unitCloudPersonSettingActivity.f36194a.getRightAction().setTextColor(ContextCompat.getColor(unitCloudPersonSettingActivity, C8207R.color.chaoxing_blue));
        unitCloudPersonSettingActivity.f36194a.getRightAction().setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* renamed from: b5 */
    private void m40932b5() {
        this.f36194a.setTitle(getResources().getString(C8207R.string.setting));
        this.f36194a.getRightAction().setVisibility(8);
    }

    /* renamed from: c5 */
    public static void m40933c5(Activity context, UnitPerson person, MirrorConfig mirror, CloudDiskFile1 folder, String fid, int requestCode) {
        Params fid2 = new Params().setPerson(person).setMirrorConfig(mirror).setFolder(folder).setFid(fid);
        Intent intent = new Intent(context, (Class<?>) UnitCloudPersonSettingActivity.class);
        intent.putExtra("params", fid2);
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: e5 */
    private void m40934e5() {
        this.f36198e.m41352e().observe(this, new C10733a());
        this.f36198e.m41357j().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudPersonSettingActivity.m40928U4(this.f36291a, (String) obj);
            }
        });
        this.f36198e.m41355h().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36293a.f36196c.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
            }
        });
        this.f36198e.m41356i().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudPersonSettingActivity.m40929W4(this.f36295a, (Boolean) obj);
            }
        });
    }

    private void initData() {
        this.f36198e.m41354g();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f36194a = cToolbar;
        cToolbar.setOnActionClickListener(this.f36200g);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f36196c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f36195b = (SwipeRecyclerView) findViewById(C8207R.id.rv_list);
        AuthorityListAdapter authorityListAdapter = new AuthorityListAdapter(this);
        this.f36197d = authorityListAdapter;
        authorityListAdapter.m39796s(this.f36199f);
        this.f36195b.setLayoutManager(new LinearLayoutManager(this));
        this.f36195b.setAdapter(this.f36197d);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f36198e.m41358k()) {
            Intent intent = new Intent();
            intent.putExtra("auth", this.f36198e.m41353f().person);
            setResult(f36193i, intent);
        }
        super.onBackPressed();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m40928U4(UnitCloudPersonSettingActivity unitCloudPersonSettingActivity, String str) {
        unitCloudPersonSettingActivity.getClass();
        C6518a.m23606k(unitCloudPersonSettingActivity, str).m23623s();
    }

    private void init() {
        m40932b5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_unit_cloud_edit_auth);
        Params params = (Params) getIntent().getParcelableExtra("params");
        UnitCloudEditAuthViewModel unitCloudEditAuthViewModel = (UnitCloudEditAuthViewModel) new ViewModelProvider(this).get(UnitCloudEditAuthViewModel.class);
        this.f36198e = unitCloudEditAuthViewModel;
        unitCloudEditAuthViewModel.m41359l(params);
        initView();
        init();
        initData();
        m40934e5();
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
