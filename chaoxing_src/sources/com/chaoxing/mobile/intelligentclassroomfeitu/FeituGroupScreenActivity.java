package com.chaoxing.mobile.intelligentclassroomfeitu;

import ae.C0133a;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.GroupScreenFeituAdapter;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.FeituScreenInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16332b;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16333c;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16334d;
import com.chaoxing.mobile.intelligentclassroomfeitu.viewmodel.IcViewModel;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.bean.DeviceInfo;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.Subscribe;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;
import si.C40055a;
import si.C40059e;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeituGroupScreenActivity extends FeiTuBaseActivity implements GroupScreenFeituAdapter.InterfaceC16193b {

    /* renamed from: m */
    public static final String f57839m = "screen_ips";

    /* renamed from: n */
    public static final int f57840n = 7;

    /* renamed from: o */
    public static final String f57841o = "screen_receiver";

    /* renamed from: c */
    public CToolbar f57842c;

    /* renamed from: d */
    public GroupScreenHeaderView f57843d;

    /* renamed from: e */
    public GroupScreenFeituAdapter f57844e;

    /* renamed from: g */
    public ArrayList<String> f57846g;

    /* renamed from: h */
    public IcViewModel f57847h;

    /* renamed from: i */
    public List<DeviceInfo> f57848i;

    /* renamed from: j */
    public DeviceInfo f57849j;

    /* renamed from: k */
    public boolean f57850k;

    /* renamed from: f */
    public final List<FeituScreenInfo> f57845f = new ArrayList();

    /* renamed from: l */
    public final C16186b f57851l = new C16186b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituGroupScreenActivity$b */
    public class C16186b extends BroadcastReceiver {
        public C16186b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                FeituGroupScreenActivity.this.f57843d.setNetWork(FeituGroupScreenActivity.this.m62547W4());
                FeituGroupScreenActivity.this.f57843d.setNetworkVisibility(FeituGroupScreenActivity.this.m62558C5() ? 0 : 8);
                C41515b.m167933g().m167987y();
            } else if ("screen_receiver".equals(intent.getAction())) {
                FeituGroupScreenActivity.this.m62576y5(intent.getStringExtra("screen_info"));
            }
        }
    }

    /* renamed from: A5 */
    private void m62557A5() {
        IcViewModel icViewModel = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        this.f57847h = icViewModel;
        icViewModel.m63111e().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeituGroupScreenActivity.m62562e5((String) obj);
            }
        });
    }

    /* renamed from: E5 */
    private void m62559E5() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("screen_receiver");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.f57851l, intentFilter, C41380a.m167629a(this), null);
    }

    /* renamed from: H5 */
    private void m62561H5() {
        unregisterReceiver(this.f57851l);
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m62565h5(FeituGroupScreenActivity feituGroupScreenActivity, CToolbar cToolbar, View view) {
        if (view == feituGroupScreenActivity.f57842c.getLeftAction()) {
            feituGroupScreenActivity.finish();
        } else if (view == feituGroupScreenActivity.f57842c.getRightAction()) {
            feituGroupScreenActivity.startActivity(new Intent(feituGroupScreenActivity, (Class<?>) HelpActivity.class));
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m62566i5(final FeituGroupScreenActivity feituGroupScreenActivity) {
        Iterator<String> it = feituGroupScreenActivity.f57846g.iterator();
        while (it.hasNext()) {
            if (C16332b.m63095c(it.next())) {
                return;
            }
        }
        feituGroupScreenActivity.getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f58334a.mo62551c5();
            }
        });
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f57842c = cToolbar;
        cToolbar.setTitle(C8207R.string.ic_screen);
        this.f57842c.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.r
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                FeituGroupScreenActivity.m62565h5(this.f58338a, cToolbar2, view);
            }
        });
        this.f57842c.getRightAction().setActionIcon(C8207R.drawable.student_show_help_ic);
        this.f57842c.getRightAction().setVisibility(0);
        findViewById(C8207R.id.screen_action).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituGroupScreenActivity.m62567j5(this.f58341a, view);
            }
        });
        m62577z5();
    }

    /* renamed from: w5 */
    private void m62575w5() {
        ArrayList<String> arrayList = this.f57846g;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.p
            @Override // java.lang.Runnable
            public final void run() {
                FeituGroupScreenActivity.m62566i5(this.f58332a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m62576y5(String data) {
        if (this.f57850k) {
            return;
        }
        FeituScreenInfo feituScreenInfo = (FeituScreenInfo) C0133a.m637b(data, FeituScreenInfo.class);
        if (C26117w.m106867s(feituScreenInfo.getIp()) || C26117w.m106867s(feituScreenInfo.getPcname())) {
            return;
        }
        if (!this.f57845f.contains(feituScreenInfo)) {
            this.f57845f.add(feituScreenInfo);
            this.f57844e.notifyDataSetChanged();
            return;
        }
        for (FeituScreenInfo feituScreenInfo2 : this.f57845f) {
            if (feituScreenInfo2.equals(feituScreenInfo)) {
                feituScreenInfo2.setStatus(feituScreenInfo.getStatus());
                feituScreenInfo2.setRole(feituScreenInfo.getRole());
                return;
            }
        }
    }

    /* renamed from: z5 */
    private void m62577z5() {
        GroupScreenHeaderView groupScreenHeaderView = new GroupScreenHeaderView(this);
        this.f57843d = groupScreenHeaderView;
        groupScreenHeaderView.setOrientation(1);
        this.f57843d.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.f57843d.setNetWork(m62547W4());
        this.f57843d.setNetworkVisibility(m62549a5() ? 8 : 0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        swipeRecyclerView.m131410c(this.f57843d);
        GroupScreenFeituAdapter groupScreenFeituAdapter = new GroupScreenFeituAdapter(this.f57848i);
        this.f57844e = groupScreenFeituAdapter;
        groupScreenFeituAdapter.m62626q(this);
        swipeRecyclerView.setAdapter(this.f57844e);
    }

    /* renamed from: G5 */
    public final void m62578G5(final int closeType) {
        final CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24883z(C8207R.string.ic_screen_interrupt);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                customerDialog.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.screen_interrupt, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FeituGroupScreenActivity.m62570q5(this.f58357a, customerDialog, closeType, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.GroupScreenFeituAdapter.InterfaceC16193b
    /* renamed from: Y0 */
    public void mo62579Y0(DeviceInfo screenInfo) {
        if (screenInfo != null) {
            this.f57843d.f57903a.setText("");
            this.f57849j = screenInfo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public boolean m62558C5() {
        if (!m62549a5() || !C33960f.m137142r(this)) {
            return true;
        }
        return !C26117w.m106867s(C16334d.m63105a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m62560F5() {
        if (m62549a5()) {
            new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.t
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    FeituGroupScreenActivity.m62564g5(this.f58346a, (C38875b) obj);
                }
            });
        }
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m62564g5(FeituGroupScreenActivity feituGroupScreenActivity, C38875b c38875b) {
        feituGroupScreenActivity.getClass();
        int i11 = 8;
        if (c38875b.f141759b) {
            feituGroupScreenActivity.f57843d.setNetWork(feituGroupScreenActivity.m62547W4());
            GroupScreenHeaderView groupScreenHeaderView = feituGroupScreenActivity.f57843d;
            if (feituGroupScreenActivity.m62558C5()) {
                i11 = 0;
            }
            groupScreenHeaderView.setNetworkVisibility(i11);
            return;
        }
        feituGroupScreenActivity.f57843d.setNetWork(feituGroupScreenActivity.m62547W4());
        GroupScreenHeaderView groupScreenHeaderView2 = feituGroupScreenActivity.f57843d;
        if (feituGroupScreenActivity.m62558C5()) {
            i11 = 0;
        }
        groupScreenHeaderView2.setNetworkVisibility(i11);
        C6518a.m23605j(feituGroupScreenActivity, C8207R.string.ic_location_permission).m23623s();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m62567j5(FeituGroupScreenActivity feituGroupScreenActivity, View view) {
        feituGroupScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituGroupScreenActivity.m62580x5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m62568l5(FeituGroupScreenActivity feituGroupScreenActivity, DialogInterface dialogInterface, int i11) {
        feituGroupScreenActivity.getClass();
        feituGroupScreenActivity.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 7);
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m62570q5(FeituGroupScreenActivity feituGroupScreenActivity, CustomerDialog customerDialog, int i11, DialogInterface dialogInterface, int i12) {
        FeituGroupScreenActivity feituGroupScreenActivity2;
        feituGroupScreenActivity.getClass();
        customerDialog.dismiss();
        if (i11 == 0) {
            C41515b.m167933g().m167958Y();
            C16221b0.m62769b(feituGroupScreenActivity).m62771d();
        }
        if (i11 == 1) {
            ContentScreenFloatManager contentScreenFloatManager = ContentScreenFloatManager.INSTANCE;
            contentScreenFloatManager.releaseFloatView();
            PushParams pushParams = contentScreenFloatManager.getPushParams();
            if (pushParams != null) {
                feituGroupScreenActivity2 = feituGroupScreenActivity;
                C16312o1.m63064m().m63070q(feituGroupScreenActivity2, pushParams.getCommand(), pushParams.getIp(), pushParams.getPort(), pushParams.getConnectCode());
            } else {
                feituGroupScreenActivity2 = feituGroupScreenActivity;
            }
            feituGroupScreenActivity2.f57847h.m63110d("0");
        }
    }

    /* renamed from: v5 */
    private void m62574v5() {
        if (m62549a5()) {
            if (C16333c.m63104a(this)) {
                m62560F5();
                return;
            }
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.dialog_ask_permission, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tv_rationale)).setText(C8207R.string.permission_get_location);
            ((CheckBox) viewInflate.findViewById(C8207R.id.cb_dont_ask)).setVisibility(8);
            new AlertDialog.Builder(this).setTitle(C8207R.string.permission_settings).setView(viewInflate).setPositiveButton(C8207R.string.public_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    FeituGroupScreenActivity.m62568l5(this.f58365a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.comment_cancle, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.x
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f58377a.m62560F5();
                }
            }).setCancelable(false).create().show();
        }
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity
    /* renamed from: X4 */
    public void mo62548X4(Message msg, int what) {
        super.mo62548X4(msg, what);
        if (what != 4098) {
            if (what != 4208) {
                if (what != 4209) {
                    if (what != 4239) {
                        if (what == 4240) {
                            int i11 = msg.arg1;
                            if (i11 == 1) {
                                C6518a.m23606k(this, "设备连接失败").m23623s();
                                return;
                            } else {
                                if (i11 == 2) {
                                    C6518a.m23606k(this, "投屏码错误").m23623s();
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    C6518a.m23606k(this, "设备连接成功").m23623s();
                    Intent intent = new Intent(this, (Class<?>) FeituSelectScreenModeActivity.class);
                    intent.putExtra(FeituSelectScreenModeActivity.f57874z, this.f57849j);
                    startActivity(intent);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                this.f57848i = arrayList;
                arrayList.clear();
                this.f57844e.m62627r(this.f57848i);
                return;
            }
            ArrayList arrayList2 = new ArrayList(C41515b.m167933g().m167969f());
            this.f57848i = arrayList2;
            this.f57844e.m62627r(arrayList2);
            return;
        }
        C6518a.m23606k(this, "请求超时").m23623s();
        synchronized (C40425e.m164302a()) {
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7) {
            m62574v5();
        }
    }

    @Subscribe
    public void onContentPushStatus(C40055a event) {
        event.m162797a();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_screen_feitu);
        this.f57846g = getIntent().getStringArrayListExtra("screen_ips");
        initView();
        m62557A5();
        m62559E5();
        m62575w5();
        m62574v5();
        C41515b.m167933g().m167987y();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m62561H5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f57850k = true;
    }

    @Subscribe
    public void onPushStatus(C40059e event) {
        event.m162804a();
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
        this.f57850k = false;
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

    /* renamed from: x5 */
    public final void m62580x5() {
        int iM167970h = C41515b.m167933g().m167970h();
        if (ContentScreenFloatManager.INSTANCE.isScreening()) {
            m62578G5(1);
            return;
        }
        if (iM167970h != 0) {
            m62578G5(0);
            return;
        }
        String strTrim = this.f57843d.getIp().toString().trim();
        if (this.f57849j == null && C26117w.m106865q(strTrim)) {
            C6518a.m23605j(this, C8207R.string.ic_sel_ip).m23623s();
            return;
        }
        if (!C26117w.m106865q(strTrim)) {
            if (!C16332b.m63099g(strTrim)) {
                C6518a.m23605j(this, C8207R.string.ic_invalid_ip).m23623s();
                return;
            }
            if (C41515b.m167933g().m167979q(strTrim)) {
                Iterator<DeviceInfo> it = this.f57848i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DeviceInfo next = it.next();
                    if (C26117w.m106852d(next.f116086ip, strTrim)) {
                        this.f57849j = next;
                        break;
                    }
                }
            } else {
                C6518a.m23606k(this, "设备不存在").m23623s();
                return;
            }
        }
        if (this.f57849j != null) {
            C41515b.m167933g().m167964c(this.f57849j);
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m62562e5(String str) {
    }
}
