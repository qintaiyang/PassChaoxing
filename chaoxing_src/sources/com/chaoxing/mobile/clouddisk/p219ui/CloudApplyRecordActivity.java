package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudApplyRecord;
import com.chaoxing.mobile.clouddisk.bean.CloudApplyRecordResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudApplyRecordListAdapter;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nf.C37944a;
import p741lf.C37452a;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;
import p995up.C40551a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudApplyRecordActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f35288a;

    /* renamed from: b */
    public View f35289b;

    /* renamed from: c */
    public SwipeRecyclerView f35290c;

    /* renamed from: d */
    public CloudApplyRecordListAdapter f35291d;

    /* renamed from: e */
    public RadioGroup f35292e;

    /* renamed from: f */
    public RadioButton f35293f;

    /* renamed from: g */
    public RadioButton f35294g;

    /* renamed from: h */
    public Params f35295h;

    /* renamed from: j */
    public View f35297j;

    /* renamed from: k */
    public View f35298k;

    /* renamed from: i */
    public ArrayList<CloudApplyRecord> f35296i = new ArrayList<>();

    /* renamed from: l */
    public RadioGroup.OnCheckedChangeListener f35299l = new C10426b();

    /* renamed from: m */
    public CloudApplyRecordListAdapter.InterfaceC10438e f35300m = new C10427c();

    /* renamed from: n */
    public Handler f35301n = new Handler();

    /* renamed from: o */
    public Map<String, List<CloudApplyRecord>> f35302o = new HashMap();

    /* renamed from: p */
    public CToolbar.InterfaceC8173c f35303p = new C10433i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10424a();
        public String fid;
        public CloudDiskFile1 folder;
        public MirrorConfig mirrorConfig;
        public CloudDiskFile1 parentFolder;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$Params$a */
        public class C10424a implements Parcelable.Creator<Params> {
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
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$a */
    public class C10425a implements Observer<C32518b<CloudApplyRecordResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f35304a;

        public C10425a(final int val$auditType) {
            this.f35304a = val$auditType;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<CloudApplyRecordResponse> resp) {
            if (resp.m132375f()) {
                CloudApplyRecordActivity.this.f35289b.setVisibility(0);
                return;
            }
            if (resp.m132376g()) {
                CloudApplyRecordActivity.this.f35289b.setVisibility(8);
                CloudApplyRecordResponse cloudApplyRecordResponse = resp.f125855c;
                if (cloudApplyRecordResponse != null && cloudApplyRecordResponse.getResult() && resp.f125855c.getData() != null) {
                    CloudApplyRecordActivity.this.m39850t5(resp, this.f35304a);
                    return;
                }
                return;
            }
            if (resp.m132373d()) {
                CloudApplyRecordActivity.this.f35289b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$b */
    public class C10426b implements RadioGroup.OnCheckedChangeListener {
        public C10426b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == C8207R.id.rb_01) {
                CloudApplyRecordActivity.this.m39844v5(2);
                CloudApplyRecordActivity.this.f35293f.setBackground(CloudApplyRecordActivity.this.getResources().getDrawable(C8207R.drawable.oval_blue_selector_upload));
                CloudApplyRecordActivity.this.f35294g.setBackground(null);
            } else if (checkedId == C8207R.id.rb_02) {
                CloudApplyRecordActivity.this.m39844v5(1);
                CloudApplyRecordActivity.this.f35293f.setBackground(null);
                CloudApplyRecordActivity.this.f35294g.setBackground(CloudApplyRecordActivity.this.getResources().getDrawable(C8207R.drawable.oval_blue_selector_upload));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$c */
    public class C10427c implements CloudApplyRecordListAdapter.InterfaceC10438e {
        public C10427c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudApplyRecordListAdapter.InterfaceC10438e
        /* renamed from: a */
        public void mo39857a(int position, CloudApplyRecord record) {
            CloudApplyRecordActivity.this.m39849s5(position, record);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.CloudApplyRecordListAdapter.InterfaceC10438e
        /* renamed from: b */
        public void mo39858b(int position, CloudApplyRecord record) throws NumberFormatException {
            if (record.getFileInfo() != null) {
                CloudApplyRecordActivity.this.m39852w5(record.getFileInfo());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$d */
    public class DialogInterfaceOnClickListenerC10428d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35308a;

        public DialogInterfaceOnClickListenerC10428d(final CloudDiskFile1 val$mCloudFile) {
            this.f35308a = val$mCloudFile;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudApplyRecordActivity.this.m39846l5(this.f35308a);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$e */
    public class DialogInterfaceOnClickListenerC10429e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10429e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$f */
    public class C10430f implements Observer<Result<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35311a;

        public C10430f(final CloudDiskFile1 val$mCloudFile) {
            this.f35311a = val$mCloudFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<DownCloudData> response) {
            if (response == null || response.getResult() != 1) {
                return;
            }
            CloudApplyRecordActivity.this.m39853y5(response.getData(), this.f35311a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$g */
    public class C10431g implements InterfaceC37456e {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35313a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f35314b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$g$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C10431g c10431g = C10431g.this;
                CloudDownCenterActivity.m40207g5(CloudApplyRecordActivity.this, c10431g.f35314b.getResid(), CloudApplyRecordActivity.this.f35295h.mirrorConfig);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CloudApplyRecordActivity.this.f35297j.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10431g(final DownCloudData val$data, final CloudDiskFile1 val$mCloudFile) {
            this.f35313a = val$data;
            this.f35314b = val$mCloudFile;
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            C37453b.m153853k().m153860n(CloudApplyRecordActivity.this, this.f35313a);
            CloudApplyRecordActivity.this.f35297j.setVisibility(0);
            CloudApplyRecordActivity.this.f35298k.setOnClickListener(new a());
            if (!C40551a.m164958a(CloudApplyRecordActivity.this)) {
                CloudApplyRecordActivity.this.f35301n.postDelayed(new b(), C23470c.f86893b);
            }
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$h */
    public class RunnableC10432h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10432h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudApplyRecordActivity.this.f35297j.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudApplyRecordActivity$i */
    public class C10433i implements CToolbar.InterfaceC8173c {
        public C10433i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CloudApplyRecordActivity.this.f35288a.getLeftAction()) {
                CloudApplyRecordActivity.this.onBackPressed();
            }
        }
    }

    /* renamed from: n5 */
    public final void m39847n5(int position, CloudApplyRecord chapter) {
        chapter.setExpanded(true);
        List<CloudApplyRecord> list = this.f35302o.get(chapter.layerName);
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f35296i.addAll(position + 1, list);
        this.f35291d.notifyDataSetChanged();
    }

    private void initView() {
        this.f35289b = findViewById(C8207R.id.loading_view);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f35288a = cToolbar;
        cToolbar.setOnActionClickListener(this.f35303p);
        this.f35288a.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f35288a.getTitleView().setFocusable(false);
        this.f35288a.getTitleView().setImportantForAccessibility(2);
        this.f35288a.getTitleView().setText("申请记录");
        View viewFindViewById = findViewById(C8207R.id.down_tip_view);
        this.f35297j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_record);
        this.f35290c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        CloudApplyRecordListAdapter cloudApplyRecordListAdapter = new CloudApplyRecordListAdapter(this, this.f35296i);
        this.f35291d = cloudApplyRecordListAdapter;
        cloudApplyRecordListAdapter.m39868t(this.f35300m);
        this.f35290c.setAdapter(this.f35291d);
        m39851u5();
        this.f35298k = findViewById(C8207R.id.tv_tip2);
    }

    /* renamed from: x5 */
    public static void m39845x5(Context context, Params params) {
        Intent intent = new Intent(context, (Class<?>) CloudApplyRecordActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* renamed from: q5 */
    public final void m39848q5(int position, CloudApplyRecord chapter) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        chapter.setExpanded(false);
        Iterator<CloudApplyRecord> it = this.f35296i.iterator();
        while (it.hasNext()) {
            CloudApplyRecord next = it.next();
            if (position + 1 <= i11) {
                if (next.layer >= 1) {
                    break;
                }
                arrayList.add(next);
                it.remove();
            }
            i11++;
        }
        this.f35302o.remove(chapter.layerName);
        this.f35302o.put(chapter.layerName, arrayList);
        this.f35291d.notifyDataSetChanged();
    }

    /* renamed from: t5 */
    public final void m39850t5(C32518b<CloudApplyRecordResponse> resp, int auditType) {
        List<CloudApplyRecord> data = resp.f125855c.getData();
        ArrayList arrayList = new ArrayList();
        ArrayList<CloudApplyRecord> arrayList2 = new ArrayList<>();
        ArrayList<CloudApplyRecord> arrayList3 = new ArrayList<>();
        ArrayList<CloudApplyRecord> arrayList4 = new ArrayList<>();
        CloudApplyRecord cloudApplyRecord = new CloudApplyRecord(1, "已通过", true);
        CloudApplyRecord cloudApplyRecord2 = new CloudApplyRecord(1, "审核中", true);
        CloudApplyRecord cloudApplyRecord3 = new CloudApplyRecord(1, "未通过", true);
        for (CloudApplyRecord cloudApplyRecord4 : data) {
            cloudApplyRecord4.setAuditType(auditType);
            if (cloudApplyRecord4.getAuditStatus() == 2) {
                arrayList2.add(cloudApplyRecord4);
            } else if (cloudApplyRecord4.getAuditStatus() == 1) {
                arrayList3.add(cloudApplyRecord4);
            } else if (cloudApplyRecord4.getAuditStatus() == -1) {
                arrayList4.add(cloudApplyRecord4);
            }
        }
        cloudApplyRecord.childList = arrayList2;
        arrayList.add(cloudApplyRecord);
        arrayList.addAll(arrayList2);
        cloudApplyRecord2.childList = arrayList3;
        arrayList.add(cloudApplyRecord2);
        arrayList.addAll(arrayList3);
        cloudApplyRecord3.childList = arrayList4;
        arrayList.add(cloudApplyRecord3);
        arrayList.addAll(arrayList4);
        if (!this.f35296i.isEmpty()) {
            this.f35296i.clear();
        }
        this.f35296i.addAll(arrayList);
        this.f35291d.notifyDataSetChanged();
    }

    /* renamed from: u5 */
    public final void m39851u5() {
        this.f35292e = (RadioGroup) findViewById(C8207R.id.rgTabs);
        this.f35293f = (RadioButton) findViewById(C8207R.id.rb_01);
        this.f35294g = (RadioButton) findViewById(C8207R.id.rb_02);
        this.f35293f.setText(getResources().getString(C8207R.string.cloud_apply_download));
        this.f35294g.setText(getResources().getString(C8207R.string.cloud_apply_upload));
        this.f35292e.setOnCheckedChangeListener(this.f35299l);
        this.f35292e.check(C8207R.id.rb_01);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m39844v5(int auditType) {
        C37944a c37944aM156276a = C37944a.m156276a();
        Params params = this.f35295h;
        c37944aM156276a.m156277b(params.fid, params.mirrorConfig, auditType).observe(this, new C10425a(auditType));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m39846l5(CloudDiskFile1 mCloudFile) {
        C37452a.m153829d().m153831b(this, mCloudFile).observe(this, new C10430f(mCloudFile));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_application_record);
        Params params = (Params) getIntent().getParcelableExtra("params");
        this.f35295h = params;
        if (params.mirrorConfig == null) {
            params.mirrorConfig = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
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

    /* renamed from: s5 */
    public final void m39849s5(int position, CloudApplyRecord chapter) {
        if (chapter.isExpanded()) {
            m39848q5(position, chapter);
        } else {
            m39847n5(position, chapter);
        }
    }

    /* renamed from: w5 */
    public final void m39852w5(CloudDiskFile1 mCloudFile) throws NumberFormatException {
        double d11;
        if (!C33960f.m137142r(this)) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v(getString(C8207R.string.hint));
            try {
                d11 = Double.parseDouble(mCloudFile.getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            if (d11 > 5242880.0d) {
                customerDialog.m24858C(String.format(getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(d11)));
                customerDialog.m24869N(getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC10428d(mCloudFile));
                customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10429e());
                customerDialog.show();
                return;
            }
            m39846l5(mCloudFile);
            return;
        }
        m39846l5(mCloudFile);
    }

    /* renamed from: y5 */
    public final void m39853y5(DownCloudData data, CloudDiskFile1 mCloudFile) {
        C37453b.m153853k().m153859m(this.f35295h.mirrorConfig);
        if (!C37453b.m153853k().m153858l()) {
            C37453b.m153853k().m153854g(this, new C10431g(data, mCloudFile));
            return;
        }
        C37453b.m153853k().m153860n(this, data);
        this.f35297j.setVisibility(0);
        this.f35301n.postDelayed(new RunnableC10432h(), C23470c.f86893b);
    }
}
