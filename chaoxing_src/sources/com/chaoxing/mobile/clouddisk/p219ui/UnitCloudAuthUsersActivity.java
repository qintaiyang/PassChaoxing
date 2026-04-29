package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UnitPerson;
import com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudAuthViewModel;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitCloudAuthUsersActivity extends BaseActivity {

    /* renamed from: j */
    public static final String f36174j = "params";

    /* renamed from: k */
    public static final int f36175k = 33801;

    /* renamed from: l */
    public static final int f36176l = 33809;

    /* renamed from: a */
    public CToolbar f36177a;

    /* renamed from: b */
    public SwipeRecyclerView f36178b;

    /* renamed from: c */
    public AuthPersonListAdapter f36179c;

    /* renamed from: d */
    public UnitCloudAuthViewModel f36180d;

    /* renamed from: e */
    public View f36181e;

    /* renamed from: f */
    public InterfaceC37626h f36182f = new C10727a();

    /* renamed from: g */
    public InterfaceC37623e f36183g = new C10728b();

    /* renamed from: h */
    public Paint f36184h = new Paint();

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f36185i = new C10731e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10726a();
        public String fid;
        public CloudDiskFile1 folder;
        public MirrorConfig mirrorConfig;
        public CloudDiskFile1 parentFolder;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$Params$a */
        public class C10726a implements Parcelable.Creator<Params> {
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
            this.mirrorConfig = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
            this.folder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
            this.fid = in2.readString();
            this.parentFolder = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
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

        public Params setParent(CloudDiskFile1 parentFolder) {
            this.parentFolder = parentFolder;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.mirrorConfig, flags);
            dest.writeParcelable(this.folder, flags);
            dest.writeString(this.fid);
            dest.writeParcelable(this.parentFolder, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$a */
    public class C10727a implements InterfaceC37626h {
        public C10727a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            UnitPerson unitPersonM39782n = UnitCloudAuthUsersActivity.this.f36179c.m39782n(position);
            if (unitPersonM39782n == null) {
                return;
            }
            if (unitPersonM39782n.getRole() == UnitPerson.RoleType.WFW_MANAGER.ordinal() || unitPersonM39782n.getRole() == UnitPerson.RoleType.UNIT_MEMBER.ordinal()) {
                UnitCloudAuthUsersActivity unitCloudAuthUsersActivity = UnitCloudAuthUsersActivity.this;
                swipeRightMenu.m154641a(unitCloudAuthUsersActivity.m40915i5(unitCloudAuthUsersActivity.getString(C8207R.string.public_settings), ContextCompat.getColor(UnitCloudAuthUsersActivity.this, C8207R.color.common_stick)));
            } else {
                UnitCloudAuthUsersActivity unitCloudAuthUsersActivity2 = UnitCloudAuthUsersActivity.this;
                swipeRightMenu.m154641a(unitCloudAuthUsersActivity2.m40915i5(unitCloudAuthUsersActivity2.getString(C8207R.string.public_settings), ContextCompat.getColor(UnitCloudAuthUsersActivity.this, C8207R.color.common_stick)));
                UnitCloudAuthUsersActivity unitCloudAuthUsersActivity3 = UnitCloudAuthUsersActivity.this;
                swipeRightMenu.m154641a(unitCloudAuthUsersActivity3.m40915i5(unitCloudAuthUsersActivity3.getString(C25727R.string.common_delete), ContextCompat.getColor(UnitCloudAuthUsersActivity.this, C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$b */
    public class C10728b implements InterfaceC37623e {
        public C10728b() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            UnitPerson unitPersonM39782n;
            if (CommonUtils.isFastClick() || (unitPersonM39782n = UnitCloudAuthUsersActivity.this.f36179c.m39782n(position)) == null) {
                return;
            }
            int iM154651c = menuBridge.m154651c();
            if (iM154651c == 0) {
                UnitCloudAuthUsersActivity.this.m40922q5(unitPersonM39782n);
            } else if (iM154651c == 1) {
                UnitCloudAuthUsersActivity.this.m40923s5(unitPersonM39782n);
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$c */
    public class DialogInterfaceOnClickListenerC10729c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10729c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$d */
    public class DialogInterfaceOnClickListenerC10730d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitPerson f36189a;

        public DialogInterfaceOnClickListenerC10730d(final UnitPerson val$info) {
            this.f36189a = val$info;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            UnitCloudAuthUsersActivity.this.f36180d.m41337g(this.f36189a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UnitCloudAuthUsersActivity$e */
    public class C10731e implements CToolbar.InterfaceC8173c {
        public C10731e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                UnitCloudAuthUsersActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                UnitCloudAuthUsersActivity.this.m40921h5();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public C37627i m40915i5(String menu, int backgroundColor) {
        this.f36184h.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f36184h.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    private void initData() {
        this.f36180d.m41339i();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f36177a = cToolbar;
        cToolbar.setOnActionClickListener(this.f36185i);
        this.f36178b = (SwipeRecyclerView) findViewById(C8207R.id.rv_list);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f36181e = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: j5 */
    private void m40916j5() {
        this.f36178b.setSwipeMenuCreator(this.f36182f);
        this.f36178b.setOnItemMenuClickListener(this.f36183g);
        this.f36179c = new AuthPersonListAdapter(this);
        this.f36178b.setLayoutManager(new LinearLayoutManager(this));
        this.f36178b.setAdapter(this.f36179c);
    }

    /* renamed from: l5 */
    private void m40917l5() {
        this.f36177a.setTitle(getResources().getString(C8207R.string.unit_auth_title));
        this.f36177a.getRightAction().setActionIcon(this.f36177a.getIconPlus());
        if (this.f36180d.m41340j().parentFolder == null) {
            this.f36177a.getRightAction().setVisibility(0);
        } else {
            this.f36177a.getRightAction().setVisibility(8);
        }
    }

    /* renamed from: n5 */
    public static void m40918n5(Fragment fragment, Params params) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UnitCloudAuthUsersActivity.class);
        intent.putExtra("params", params);
        fragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m40919t5() {
        if (this.f36180d.m41342l().getValue().booleanValue()) {
            this.f36181e.setVisibility(0);
        } else {
            this.f36181e.setVisibility(8);
        }
    }

    /* renamed from: u5 */
    private void m40920u5() {
        this.f36180d.m41344n().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36321a.m40924v5();
            }
        });
        this.f36180d.m41342l().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36285a.m40919t5();
            }
        });
        this.f36180d.m41341k().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f36287a.f36180d.m41339i();
            }
        });
        this.f36180d.m41343m().observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudAuthUsersActivity.m40908X4(this.f36289a, (String) obj);
            }
        });
    }

    /* renamed from: q5 */
    public final void m40922q5(UnitPerson info) {
        UnitCloudPersonSettingActivity.m40933c5(this, info, this.f36180d.m41340j().mirrorConfig, this.f36180d.m41340j().folder, this.f36180d.m41340j().fid, f36176l);
    }

    /* renamed from: s5 */
    public final void m40923s5(UnitPerson info) {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B("确定删除");
        dialogC8106g.m31023H(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10729c());
        dialogC8106g.m31028M(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC10730d(info));
        dialogC8106g.show();
    }

    /* renamed from: v5 */
    public final void m40924v5() {
        this.f36179c.m39785q(this.f36180d.m41344n().getValue());
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m40908X4(UnitCloudAuthUsersActivity unitCloudAuthUsersActivity, String str) {
        unitCloudAuthUsersActivity.getClass();
        C6518a.m23606k(unitCloudAuthUsersActivity, str).m23623s();
    }

    private void init() {
        m40917l5();
        m40916j5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m40921h5() {
        Bundle extras = getIntent().getExtras();
        extras.putBoolean("showDeptList", true);
        extras.putBoolean("showSearchHeader", true);
        extras.remove("dept");
        extras.putInt(C10883e.f36847c, C10883e.f36889x);
        extras.putInt("newTeamDept", 2);
        extras.putString("from", "addGroupMember");
        extras.putBoolean("onlyChoicePerson", false);
        extras.putInt("fromNotice", 1);
        extras.putInt("functionalDept", 1);
        extras.putInt("fromType", 0);
        extras.putString("contrastFrom", "");
        C8107h.m31049d(this, AllContactNewFragment.class, extras, f36175k, false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 33801 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            ArrayList<ContactsDepartmentInfo> arrayList2 = new ArrayList<>();
            if (arrayList.isEmpty()) {
                ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
                arrayList.clear();
                arrayList2.clear();
                if (arrayListM156580b != null) {
                    arrayList.addAll(arrayListM156580b);
                }
            }
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra != null) {
                arrayList.addAll(parcelableArrayListExtra);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra2 != null) {
                arrayList2.addAll(parcelableArrayListExtra2);
            }
            this.f36180d.m41336f(arrayList, arrayList2);
            return;
        }
        if (requestCode == 33809 && resultCode == 34934 && data != null) {
            this.f36180d.m41346p((UnitPerson) data.getParcelableExtra("auth"));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_unit_cloud_edit_auth);
        Params params = (Params) getIntent().getParcelableExtra("params");
        if (params == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        UnitCloudAuthViewModel unitCloudAuthViewModel = (UnitCloudAuthViewModel) new ViewModelProvider(this).get(UnitCloudAuthViewModel.class);
        this.f36180d = unitCloudAuthViewModel;
        unitCloudAuthViewModel.m41345o(params);
        initView();
        init();
        initData();
        m40920u5();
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
