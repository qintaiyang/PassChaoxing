package com.chaoxing.mobile.intelligentclassroom;

import ae.C0133a;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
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
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.GroupScreenAdapter;
import com.chaoxing.mobile.intelligentclassroom.GroupScreenHeaderView;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroom.bean.ScreenInfo;
import com.chaoxing.mobile.intelligentclassroom.service.ScreenService;
import com.chaoxing.mobile.intelligentclassroom.viewmodel.IcViewModel;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import li.C37464a;
import li.C37465b;
import li.C37466c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import p656ii.C33974a;
import p656ii.C33977d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupScreenActivity extends BaseActivity {

    /* renamed from: j */
    public static final String f57570j = "screen_ips";

    /* renamed from: k */
    public static final String f57571k = "screen_receiver";

    /* renamed from: l */
    public static final int f57572l = 7;

    /* renamed from: a */
    public CToolbar f57573a;

    /* renamed from: b */
    public GroupScreenHeaderView f57574b;

    /* renamed from: c */
    public GroupScreenAdapter f57575c;

    /* renamed from: e */
    public ArrayList<String> f57577e;

    /* renamed from: f */
    public IcViewModel f57578f;

    /* renamed from: g */
    public ScreenInfo f57579g;

    /* renamed from: h */
    public boolean f57580h;

    /* renamed from: d */
    public final List<ScreenInfo> f57576d = new ArrayList();

    /* renamed from: i */
    public final C16086b f57581i = new C16086b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.GroupScreenActivity$b */
    public class C16086b extends BroadcastReceiver {
        public C16086b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                GroupScreenActivity.this.f57574b.setNetWork(GroupScreenActivity.this.m62316z5());
                GroupScreenActivity.this.f57574b.setNetworkVisibility(GroupScreenActivity.this.m62318H5() ? 0 : 8);
            } else if ("screen_receiver".equals(intent.getAction())) {
                GroupScreenActivity.this.m62317A5(intent.getStringExtra("screen_info"));
            }
        }
    }

    /* renamed from: E5 */
    private void m62291E5() {
        GroupScreenHeaderView groupScreenHeaderView = new GroupScreenHeaderView(this);
        this.f57574b = groupScreenHeaderView;
        groupScreenHeaderView.setOrientation(1);
        this.f57574b.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.f57574b.setOnGroupScreenListener(new GroupScreenHeaderView.InterfaceC16089a() { // from class: com.chaoxing.mobile.intelligentclassroom.z
            @Override // com.chaoxing.mobile.intelligentclassroom.GroupScreenHeaderView.InterfaceC16089a
            /* renamed from: a */
            public final void mo62339a() {
                GroupScreenActivity.m62309j5(this.f57819a);
            }
        });
        this.f57574b.setNetWork(m62316z5());
        this.f57574b.setNetworkVisibility(m62293G5() ? 8 : 0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        swipeRecyclerView.m131410c(this.f57574b);
        if (C16096a2.m62402c(this).m62405f()) {
            this.f57579g = m62327y5();
        } else if (ContentScreenFloatManager.INSTANCE.isScreening()) {
            this.f57579g = m62326x5();
        }
        ScreenInfo screenInfo = this.f57579g;
        if (screenInfo != null && !this.f57576d.contains(screenInfo)) {
            this.f57576d.add(0, this.f57579g);
        }
        GroupScreenAdapter groupScreenAdapter = new GroupScreenAdapter(this.f57576d);
        this.f57575c = groupScreenAdapter;
        groupScreenAdapter.m62331q(new GroupScreenAdapter.InterfaceC16088b() { // from class: com.chaoxing.mobile.intelligentclassroom.m
            @Override // com.chaoxing.mobile.intelligentclassroom.GroupScreenAdapter.InterfaceC16088b
            /* renamed from: a */
            public final void mo62336a(ScreenInfo screenInfo2) {
                this.f57736a.f57579g = screenInfo2;
            }
        });
        swipeRecyclerView.setAdapter(this.f57575c);
    }

    /* renamed from: F5 */
    private void m62292F5() {
        IcViewModel icViewModel = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        this.f57578f = icViewModel;
        icViewModel.m62502e().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroom.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupScreenActivity.m62310l5((String) obj);
            }
        });
    }

    /* renamed from: G5 */
    private boolean m62293G5() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: J5 */
    private void m62294J5() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("screen_receiver");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.f57581i, intentFilter, C41380a.m167629a(this), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m62295L5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GroupScreenActivity.m62298U4(this.f57806a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62296T4(final GroupScreenActivity groupScreenActivity) {
        Iterator<String> it = groupScreenActivity.f57577e.iterator();
        while (it.hasNext()) {
            if (C37464a.m153938c(it.next())) {
                return;
            }
        }
        groupScreenActivity.getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f57792a.m62295L5();
            }
        });
    }

    /* renamed from: T5 */
    private void m62297T5() {
        unregisterReceiver(this.f57581i);
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m62301a5(GroupScreenActivity groupScreenActivity, CToolbar cToolbar, View view) {
        if (view == groupScreenActivity.f57573a.getLeftAction()) {
            groupScreenActivity.finish();
        } else if (view == groupScreenActivity.f57573a.getRightAction()) {
            groupScreenActivity.startActivity(new Intent(groupScreenActivity, (Class<?>) HelpActivity.class));
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f57573a = cToolbar;
        cToolbar.setTitle(C8207R.string.ic_screen);
        this.f57573a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.intelligentclassroom.t
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                GroupScreenActivity.m62301a5(this.f57774a, cToolbar2, view);
            }
        });
        this.f57573a.getRightAction().setActionIcon(C8207R.drawable.student_show_help_ic);
        this.f57573a.getRightAction().setVisibility(0);
        m62291E5();
        TextView textView = (TextView) findViewById(C8207R.id.screen_action);
        textView.setText(getResources().getString(C8207R.string.ic_link_device));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupScreenActivity.m62306g5(this.f57782a, view);
            }
        });
    }

    /* renamed from: A5 */
    public final void m62317A5(String data) {
        if (this.f57580h) {
            return;
        }
        ScreenInfo screenInfo = (ScreenInfo) C0133a.m637b(data, ScreenInfo.class);
        if (C26117w.m106867s(screenInfo.getIp()) || C26117w.m106867s(screenInfo.getPcname())) {
            return;
        }
        if (!this.f57576d.contains(screenInfo)) {
            this.f57576d.add(screenInfo);
            this.f57575c.notifyDataSetChanged();
            return;
        }
        for (ScreenInfo screenInfo2 : this.f57576d) {
            if (screenInfo2.equals(screenInfo)) {
                screenInfo2.setStatus(screenInfo.getStatus());
                screenInfo2.setRole(screenInfo.getRole());
                return;
            }
        }
    }

    /* renamed from: O5 */
    public final void m62321O5(final String screenIp, final String screenName, final boolean isInputIp) {
        final CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24883z(C8207R.string.ic_screen_interrupt);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                customerDialog.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.screen_interrupt, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GroupScreenActivity.m62302b5(this.f57759a, customerDialog, screenIp, screenName, isInputIp, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: P5 */
    public final void m62322P5(String screenIp, String screenName, boolean isInputIp) {
        Intent intent = new Intent(this, (Class<?>) SelectScreenModeActivity.class);
        intent.putExtra(SelectScreenModeActivity.f57596m, screenIp);
        intent.putExtra(SelectScreenModeActivity.f57597n, screenName);
        intent.putExtra("is_input_ip", isInputIp);
        startActivity(intent);
    }

    /* renamed from: w5 */
    public final void m62325w5() {
        ArrayList<String> arrayList = this.f57577e;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.v
            @Override // java.lang.Runnable
            public final void run() {
                GroupScreenActivity.m62296T4(this.f57786a);
            }
        });
    }

    /* renamed from: x5 */
    public final ScreenInfo m62326x5() {
        PushParams pushParams = ContentScreenFloatManager.INSTANCE.getPushParams();
        if (pushParams == null || C26117w.m106865q(pushParams.getIp()) || C26117w.m106865q(pushParams.getScreenName())) {
            return null;
        }
        ScreenInfo screenInfo = new ScreenInfo();
        screenInfo.setChecked(true);
        screenInfo.setIp(pushParams.getIp());
        screenInfo.setPcname(pushParams.getScreenName());
        return screenInfo;
    }

    /* renamed from: C5 */
    private void m62290C5() {
        this.f57577e = getIntent().getStringArrayListExtra("screen_ips");
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62298U4(GroupScreenActivity groupScreenActivity, DialogInterface dialogInterface, int i11) {
        groupScreenActivity.getClass();
        dialogInterface.dismiss();
        groupScreenActivity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m62302b5(GroupScreenActivity groupScreenActivity, CustomerDialog customerDialog, final String str, final String str2, final boolean z11, DialogInterface dialogInterface, int i11) {
        final GroupScreenActivity groupScreenActivity2;
        groupScreenActivity.getClass();
        customerDialog.dismiss();
        if (C16096a2.m62402c(groupScreenActivity).m62405f()) {
            C16096a2.m62402c(groupScreenActivity).m62408i();
        }
        ContentScreenFloatManager contentScreenFloatManager = ContentScreenFloatManager.INSTANCE;
        if (contentScreenFloatManager.isScreening()) {
            contentScreenFloatManager.releaseFloatView();
            PushParams pushParams = contentScreenFloatManager.getPushParams();
            if (pushParams != null) {
                groupScreenActivity2 = groupScreenActivity;
                C16177y0.m62517m().m62523q(groupScreenActivity2, pushParams.getCommand(), pushParams.getIp(), pushParams.getPort(), pushParams.getConnectCode());
            } else {
                groupScreenActivity2 = groupScreenActivity;
            }
            groupScreenActivity2.f57578f.m62501d("0");
        } else {
            groupScreenActivity2 = groupScreenActivity;
        }
        groupScreenActivity2.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f57730a.m62322P5(str, str2, z11);
            }
        }, 200L);
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m62305f5(GroupScreenActivity groupScreenActivity, DialogInterface dialogInterface, int i11) {
        groupScreenActivity.getClass();
        groupScreenActivity.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 7);
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m62306g5(GroupScreenActivity groupScreenActivity, View view) {
        String string;
        String pcname;
        boolean z11;
        groupScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        ScreenInfo screenInfo = groupScreenActivity.f57579g;
        if (screenInfo != null && screenInfo.isChecked()) {
            string = groupScreenActivity.f57579g.getIp();
            pcname = groupScreenActivity.f57579g.getPcname();
            z11 = false;
        } else {
            string = groupScreenActivity.f57574b.getIp().toString();
            pcname = "";
            z11 = true;
        }
        if (C26117w.m106865q(string)) {
            C6518a.m23605j(groupScreenActivity, C8207R.string.ic_sel_ip).m23623s();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (!C37464a.m153942g(string)) {
            C6518a.m23605j(groupScreenActivity, C8207R.string.ic_invalid_ip).m23623s();
            NBSActionInstrumentation.onClickEventExit();
        } else if (!C16096a2.m62402c(groupScreenActivity).m62405f() && !ContentScreenFloatManager.INSTANCE.isScreening()) {
            groupScreenActivity.m62322P5(string, pcname, z11);
            NBSActionInstrumentation.onClickEventExit();
        } else {
            groupScreenActivity.m62321O5(string, pcname, z11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m62308i5(GroupScreenActivity groupScreenActivity, C38875b c38875b) {
        groupScreenActivity.getClass();
        int i11 = 8;
        if (c38875b.f141759b) {
            groupScreenActivity.f57574b.setNetWork(groupScreenActivity.m62316z5());
            GroupScreenHeaderView groupScreenHeaderView = groupScreenActivity.f57574b;
            if (groupScreenActivity.m62318H5()) {
                i11 = 0;
            }
            groupScreenHeaderView.setNetworkVisibility(i11);
            return;
        }
        groupScreenActivity.f57574b.setNetWork(groupScreenActivity.m62316z5());
        GroupScreenHeaderView groupScreenHeaderView2 = groupScreenActivity.f57574b;
        if (groupScreenActivity.m62318H5()) {
            i11 = 0;
        }
        groupScreenHeaderView2.setNetworkVisibility(i11);
        C6518a.m23605j(groupScreenActivity, C8207R.string.ic_location_permission).m23623s();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m62309j5(GroupScreenActivity groupScreenActivity) {
        groupScreenActivity.getClass();
        groupScreenActivity.startActivity(JumpToScanActivity.m101082W4(groupScreenActivity, new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public String m62316z5() throws Resources.NotFoundException {
        if (C33960f.m137136l(this)) {
            String string = getResources().getString(C8207R.string.ic_current_network);
            if (C33960f.m137135k(this)) {
                return string + getResources().getString(C8207R.string.ic_net_type);
            }
            if (C33960f.m137142r(this)) {
                return string + C37466c.m153948a(this);
            }
        }
        return getResources().getString(C8207R.string.ic_check_network);
    }

    /* renamed from: H5 */
    public final boolean m62318H5() {
        if (!m62293G5() || !C33960f.m137142r(this)) {
            return true;
        }
        return !C26117w.m106867s(C37466c.m153948a(this));
    }

    /* renamed from: I5 */
    public final void m62319I5() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: K5 */
    public final void m62320K5() {
        if (m62293G5()) {
            new C38876c(this).m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.intelligentclassroom.q
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    GroupScreenActivity.m62308i5(this.f57766a, (C38875b) obj);
                }
            });
        }
    }

    /* renamed from: R5 */
    public final void m62323R5() {
        EventBus.getDefault().unregister(this);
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
            m62324v5();
        }
    }

    @Subscribe
    public void onContentPushStatus(C33974a event) {
        if (event.m137247a()) {
            ScreenInfo screenInfoM62326x5 = m62326x5();
            this.f57579g = screenInfoM62326x5;
            if (screenInfoM62326x5 != null && !this.f57576d.contains(screenInfoM62326x5)) {
                this.f57576d.add(0, this.f57579g);
                this.f57575c.notifyDataSetChanged();
                return;
            }
            ScreenInfo screenInfo = this.f57579g;
            if (screenInfo != null && this.f57576d.contains(screenInfo)) {
                for (ScreenInfo screenInfo2 : this.f57576d) {
                    if (!screenInfo2.equals(this.f57579g)) {
                        screenInfo2.setChecked(false);
                    }
                }
                this.f57575c.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.f57579g = null;
        Iterator<ScreenInfo> it = this.f57576d.iterator();
        while (it.hasNext()) {
            it.next().setChecked(false);
        }
        this.f57575c.notifyDataSetChanged();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_screen);
        m62290C5();
        initView();
        m62292F5();
        startService(new Intent(this, (Class<?>) ScreenService.class));
        m62294J5();
        m62319I5();
        m62325w5();
        m62324v5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopService(new Intent(this, (Class<?>) ScreenService.class));
        m62297T5();
        m62323R5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f57580h = true;
    }

    @Subscribe
    public void onPushStatus(C33977d event) {
        if (event.m137253a()) {
            ScreenInfo screenInfoM62327y5 = m62327y5();
            this.f57579g = screenInfoM62327y5;
            if (screenInfoM62327y5 != null && !this.f57576d.contains(screenInfoM62327y5)) {
                this.f57576d.add(0, this.f57579g);
                this.f57575c.notifyDataSetChanged();
                return;
            }
            ScreenInfo screenInfo = this.f57579g;
            if (screenInfo != null && this.f57576d.contains(screenInfo)) {
                for (ScreenInfo screenInfo2 : this.f57576d) {
                    screenInfo2.setChecked(screenInfo2.equals(this.f57579g));
                }
                this.f57575c.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.f57579g = null;
        Iterator<ScreenInfo> it = this.f57576d.iterator();
        while (it.hasNext()) {
            it.next().setChecked(false);
        }
        this.f57575c.notifyDataSetChanged();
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
        this.f57580h = false;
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

    /* renamed from: v5 */
    public final void m62324v5() {
        if (m62293G5()) {
            if (C37465b.m153947a(this)) {
                m62320K5();
                return;
            }
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.dialog_ask_permission, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tv_rationale)).setText(C8207R.string.permission_get_location);
            ((CheckBox) viewInflate.findViewById(C8207R.id.cb_dont_ask)).setVisibility(8);
            new AlertDialog.Builder(this).setTitle(C8207R.string.permission_settings).setView(viewInflate).setPositiveButton(C8207R.string.public_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    GroupScreenActivity.m62305f5(this.f57768a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.comment_cancle, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.s
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f57770a.m62320K5();
                }
            }).setCancelable(false).create().show();
        }
    }

    /* renamed from: y5 */
    public final ScreenInfo m62327y5() {
        PushParams pushParamsM62403d = C16096a2.m62402c(this).m62403d();
        if (pushParamsM62403d != null && !C26117w.m106865q(pushParamsM62403d.getIp()) && !C26117w.m106865q(pushParamsM62403d.getScreenName())) {
            ScreenInfo screenInfo = new ScreenInfo();
            screenInfo.setChecked(true);
            screenInfo.setIp(pushParamsM62403d.getIp());
            screenInfo.setPcname(pushParamsM62403d.getScreenName());
            return screenInfo;
        }
        return null;
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m62310l5(String str) {
    }
}
