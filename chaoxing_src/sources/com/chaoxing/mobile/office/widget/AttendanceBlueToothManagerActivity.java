package com.chaoxing.mobile.office.widget;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.AddAttendanceBlueToothActivity;
import com.chaoxing.mobile.office.BluetoothManagerListAdapter;
import com.chaoxing.mobile.office.apiresponse.BluetoothListResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.AddAttendanceBluetoothViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p584ft.C33154n;
import p961t9.C40262a;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceBlueToothManagerActivity extends BaseActivity {

    /* renamed from: a */
    public SwipeRecyclerView f74021a;

    /* renamed from: b */
    public BluetoothManagerListAdapter f74022b;

    /* renamed from: e */
    public LinearLayout f74025e;

    /* renamed from: f */
    public View f74026f;

    /* renamed from: g */
    public TextView f74027g;

    /* renamed from: h */
    public Button f74028h;

    /* renamed from: i */
    public SwipeRefreshLayout f74029i;

    /* renamed from: j */
    public boolean f74030j;

    /* renamed from: l */
    public AddAttendanceBluetoothViewModel f74032l;

    /* renamed from: c */
    public final List<BluetoothInfoBean> f74023c = new ArrayList();

    /* renamed from: d */
    public final List<BluetoothInfoBean> f74024d = new ArrayList();

    /* renamed from: k */
    public boolean f74031k = false;

    /* renamed from: m */
    public final C34339a f74033m = new C34339a();

    /* renamed from: T4 */
    public static /* synthetic */ void m79619T4(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity) {
        if (attendanceBlueToothManagerActivity.f74031k) {
            return;
        }
        attendanceBlueToothManagerActivity.f74029i.setRefreshing(true);
        attendanceBlueToothManagerActivity.f74031k = true;
        attendanceBlueToothManagerActivity.m79635i5();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m79621W4(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, int i11) {
        if (attendanceBlueToothManagerActivity.f74030j) {
            BluetoothInfoBean bluetoothInfoBean = attendanceBlueToothManagerActivity.f74023c.get(i11);
            if (bluetoothInfoBean.isSelect()) {
                attendanceBlueToothManagerActivity.m79632t5(bluetoothInfoBean);
                attendanceBlueToothManagerActivity.f74023c.get(i11).setSelect(false);
            } else {
                attendanceBlueToothManagerActivity.m79631s5(bluetoothInfoBean);
                attendanceBlueToothManagerActivity.f74023c.get(i11).setSelect(true);
            }
            attendanceBlueToothManagerActivity.f74022b.notifyDataSetChanged();
        }
    }

    private void initView() {
        this.f74032l = (AddAttendanceBluetoothViewModel) new ViewModelProvider(this).get(AddAttendanceBluetoothViewModel.class);
        this.f74029i = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefresh);
        this.f74027g = (TextView) findViewById(C8207R.id.saveTv);
        this.f74026f = findViewById(C8207R.id.loading_view);
        this.f74025e = (LinearLayout) findViewById(C8207R.id.noDataLayout);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f74028h = button;
        button.setVisibility(0);
        this.f74028h.setTextColor(Color.parseColor("#596EFF"));
        this.f74028h.setText(getResources().getString(C8207R.string.as_batch_delete));
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttendanceBlueToothManagerActivity.m79623a5(this.f74430a, view);
            }
        });
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.attendance_blue_tooth_manager));
        this.f74021a = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f74029i.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f74021a.setLayoutManager(new LinearLayoutManager(this));
        this.f74021a.setAutoLoadMore(false);
        BluetoothManagerListAdapter bluetoothManagerListAdapter = new BluetoothManagerListAdapter(this.f74023c);
        this.f74022b = bluetoothManagerListAdapter;
        this.f74021a.setAdapter(bluetoothManagerListAdapter);
    }

    /* renamed from: j5 */
    private void m79628j5() {
        this.f74022b.notifyDataSetChanged();
        if (this.f74022b.getItemCount() > 0) {
            this.f74021a.setVisibility(0);
            this.f74025e.setVisibility(8);
        } else {
            if (this.f74030j) {
                this.f74030j = false;
                this.f74027g.setText(getResources().getString(C8207R.string.add_attendance_blue_tooth));
            }
            this.f74021a.setVisibility(4);
            this.f74025e.setVisibility(0);
        }
        this.f74029i.setRefreshing(false);
        this.f74029i.setEnabled(true);
        this.f74031k = false;
        this.f74026f.setVisibility(8);
    }

    /* renamed from: l5 */
    private void m79629l5() {
        this.f74032l.m79559g().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.widget.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AttendanceBlueToothManagerActivity.m79622X4(this.f74424a, (BluetoothListResponse) obj);
            }
        });
        this.f74032l.m79558f().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.widget.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                AttendanceBlueToothManagerActivity.m79620U4(this.f74427a, (WiFiBaseResponse) obj);
            }
        });
    }

    /* renamed from: q5 */
    private void m79630q5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(C20077a2.f73715b));
    }

    /* renamed from: s5 */
    private void m79631s5(BluetoothInfoBean bluetoothInfoBean) {
        Iterator<BluetoothInfoBean> it = this.f74024d.iterator();
        while (it.hasNext()) {
            if (it.next().getBluetoothMacAddressString().equalsIgnoreCase(bluetoothInfoBean.getBluetoothMacAddressString())) {
                return;
            }
        }
        this.f74024d.add(bluetoothInfoBean);
    }

    /* renamed from: t5 */
    private void m79632t5(BluetoothInfoBean bean) {
        if (C22766f.m91330a(this.f74024d)) {
            return;
        }
        for (int i11 = 0; i11 < this.f74024d.size(); i11++) {
            if (bean.getBluetoothMacAddressString().equalsIgnoreCase(this.f74024d.get(i11).getBluetoothMacAddressString())) {
                this.f74024d.remove(i11);
                return;
            }
        }
    }

    /* renamed from: f5 */
    public final String m79633f5() {
        if (C22766f.m91330a(this.f74024d)) {
            return "";
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<BluetoothInfoBean> it = this.f74024d.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getId()));
            }
            return C40262a.m163454g(arrayList);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g5 */
    public final void m79634g5(String idListStr) {
        this.f74026f.setVisibility(0);
        String strM79499p = C20143w1.m79499p(System.currentTimeMillis());
        this.f74032l.m79556d(strM79499p, idListStr, C33154n.m134641f(("[datetime=" + strM79499p + "][deptId=" + C39002a2.m159036a() + "][idList=" + idListStr + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "]") + C20077a2.m79228a()));
    }

    /* renamed from: n5 */
    public final void m79636n5(BluetoothListResponse response) {
        this.f74024d.clear();
        this.f74023c.clear();
        if (response.getData() != null) {
            this.f74023c.addAll(response.getData().getList());
        }
        m79628j5();
    }

    /* renamed from: u5 */
    public final void m79637u5() {
        if (this.f74030j) {
            this.f74027g.setText(getResources().getString(C25727R.string.delete));
            this.f74028h.setText(getResources().getString(C8207R.string.cancel));
            this.f74029i.setEnabled(false);
            this.f74027g.setTextColor(Color.parseColor("#FF6161"));
        } else {
            this.f74029i.setEnabled(true);
            this.f74027g.setText(getResources().getString(C8207R.string.add_attendance_blue_tooth));
            this.f74028h.setText(getResources().getString(C8207R.string.as_batch_delete));
            this.f74027g.setTextColor(Color.parseColor("#596EFF"));
        }
        this.f74022b.m77979o(this.f74030j);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m79620U4(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, WiFiBaseResponse wiFiBaseResponse) throws Resources.NotFoundException {
        attendanceBlueToothManagerActivity.getClass();
        if (wiFiBaseResponse.isSuccess()) {
            C6518a.m23606k(attendanceBlueToothManagerActivity.getApplicationContext(), attendanceBlueToothManagerActivity.getResources().getString(C8207R.string.resource_delete_success)).m23623s();
            attendanceBlueToothManagerActivity.f74026f.setVisibility(0);
            attendanceBlueToothManagerActivity.f74030j = false;
            attendanceBlueToothManagerActivity.f74024d.clear();
            attendanceBlueToothManagerActivity.m79637u5();
            attendanceBlueToothManagerActivity.m79635i5();
            return;
        }
        String string = attendanceBlueToothManagerActivity.getResources().getString(C8207R.string.bluetooth_delete_failed);
        if (!C26115u.m106829l(wiFiBaseResponse.getMsg())) {
            string = wiFiBaseResponse.getMsg();
        }
        C6518a.m23606k(attendanceBlueToothManagerActivity.getApplicationContext(), string).m23623s();
        attendanceBlueToothManagerActivity.f74026f.setVisibility(8);
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m79622X4(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, BluetoothListResponse bluetoothListResponse) {
        attendanceBlueToothManagerActivity.getClass();
        if (bluetoothListResponse.isSuccess()) {
            attendanceBlueToothManagerActivity.m79636n5(bluetoothListResponse);
        } else {
            attendanceBlueToothManagerActivity.m79628j5();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m79623a5(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, View view) {
        attendanceBlueToothManagerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        attendanceBlueToothManagerActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m79625c5(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, View view) {
        attendanceBlueToothManagerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C22766f.m91330a(attendanceBlueToothManagerActivity.f74023c)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        attendanceBlueToothManagerActivity.f74030j = !attendanceBlueToothManagerActivity.f74030j;
        attendanceBlueToothManagerActivity.m79637u5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m79626e5(AttendanceBlueToothManagerActivity attendanceBlueToothManagerActivity, View view) {
        attendanceBlueToothManagerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (attendanceBlueToothManagerActivity.f74030j) {
            String strM79633f5 = attendanceBlueToothManagerActivity.m79633f5();
            if (C26115u.m106829l(strM79633f5)) {
                C6518a.m23606k(attendanceBlueToothManagerActivity.getApplicationContext(), "请选择要删除的蓝牙基站").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            attendanceBlueToothManagerActivity.m79634g5(strM79633f5);
        } else {
            Intent intent = new Intent(attendanceBlueToothManagerActivity, (Class<?>) AddAttendanceBlueToothActivity.class);
            intent.putParcelableArrayListExtra("bluetoothList", (ArrayList) attendanceBlueToothManagerActivity.f74023c);
            attendanceBlueToothManagerActivity.startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    private void m79627h5() {
        m79629l5();
        this.f74029i.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.chaoxing.mobile.office.widget.e
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AttendanceBlueToothManagerActivity.m79619T4(this.f74436a);
            }
        });
        this.f74028h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttendanceBlueToothManagerActivity.m79625c5(this.f74438a, view);
            }
        });
        this.f74027g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttendanceBlueToothManagerActivity.m79626e5(this.f74441a, view);
            }
        });
        this.f74022b.m77980p(new BluetoothManagerListAdapter.InterfaceC19780c() { // from class: com.chaoxing.mobile.office.widget.h
            @Override // com.chaoxing.mobile.office.BluetoothManagerListAdapter.InterfaceC19780c
            /* renamed from: a */
            public final void mo77987a(int i11) {
                AttendanceBlueToothManagerActivity.m79621W4(this.f74447a, i11);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m79635i5() {
        String strM79499p = C20143w1.m79499p(System.currentTimeMillis());
        this.f74032l.m79557e(strM79499p, C33154n.m134641f(("[datetime=" + strM79499p + "][deptId=" + C39002a2.m159036a() + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "]") + C20077a2.m79228a()));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(-1);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_bluetooth_setting);
        initView();
        m79627h5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f74033m.m137942e();
        getWeakHandler().removeCallbacksAndMessages(null);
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
        this.f74026f.setVisibility(0);
        getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.widget.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f74434a.m79635i5();
            }
        }, 100L);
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
