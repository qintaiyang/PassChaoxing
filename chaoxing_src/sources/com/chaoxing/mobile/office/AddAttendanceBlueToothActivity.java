package com.chaoxing.mobile.office;

import android.R;
import android.bluetooth.BluetoothManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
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
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.beacon.BluetoothDeviceEntity;
import com.chaoxing.beacon.BluetoothState;
import com.chaoxing.beacon.C6526a;
import com.chaoxing.beacon.InterfaceC6534i;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.BluetoothListAdapter;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20124q0;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.AddAttendanceBluetoothViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import io.reactivex.disposables.C34339a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import p584ft.C33154n;
import pk.C39002a2;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddAttendanceBlueToothActivity extends BaseActivity {

    /* renamed from: n */
    public static final String f72717n = "AddAttendanceBlueToothActivity";

    /* renamed from: o */
    public static final String f72718o = "bluetoothList";

    /* renamed from: p */
    public static final int f72719p = 24576;

    /* renamed from: q */
    public static final int f72720q = 24577;

    /* renamed from: r */
    public static final int f72721r = 24578;

    /* renamed from: a */
    public SwipeRecyclerView f72722a;

    /* renamed from: b */
    public BluetoothListAdapter f72723b;

    /* renamed from: f */
    public LinearLayout f72727f;

    /* renamed from: g */
    public View f72728g;

    /* renamed from: h */
    public TextView f72729h;

    /* renamed from: i */
    public Button f72730i;

    /* renamed from: j */
    public SwipeRefreshLayout f72731j;

    /* renamed from: l */
    public AddAttendanceBluetoothViewModel f72733l;

    /* renamed from: c */
    public final List<BluetoothInfoBean> f72724c = new ArrayList();

    /* renamed from: d */
    public final List<BluetoothInfoBean> f72725d = new ArrayList();

    /* renamed from: e */
    public List<BluetoothInfoBean> f72726e = new ArrayList();

    /* renamed from: k */
    public boolean f72732k = false;

    /* renamed from: m */
    public final C34339a f72734m = new C34339a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.AddAttendanceBlueToothActivity$a */
    public class C19771a implements InterfaceC6534i {
        public C19771a() {
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: a */
        public void mo23699a(List<BluetoothDeviceEntity> bluetoothDeviceList) {
            AddAttendanceBlueToothActivity addAttendanceBlueToothActivity = AddAttendanceBlueToothActivity.this;
            addAttendanceBlueToothActivity.m77926x5(addAttendanceBlueToothActivity.f72726e, bluetoothDeviceList);
            AddAttendanceBlueToothActivity.this.m77916I5();
        }

        @Override // com.chaoxing.beacon.InterfaceC6534i
        /* renamed from: b */
        public void mo23700b(boolean signInSuccess, String bluetoothName, String bluetoothMac) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m77888K5() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivityForResult(intent, 24576);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72717n, (String) null, e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.AddAttendanceBlueToothActivity$b */
    public static /* synthetic */ class C19772b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f72736a;

        static {
            int[] iArr = new int[BluetoothState.values().length];
            f72736a = iArr;
            try {
                iArr[BluetoothState.BluetoothStatePowerOn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72736a[BluetoothState.BluetoothStateNotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72736a[BluetoothState.BluetoothStatePowerOff.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: H5 */
    private boolean m77887H5() {
        return !C22766f.m91330a(this.f72725d) && this.f72725d.size() == this.f72723b.getItemCount();
    }

    /* renamed from: P5 */
    private void m77889P5() {
        startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 24577);
    }

    /* renamed from: T5 */
    private void m77891T5() {
        if (C22766f.m91330a(this.f72724c)) {
            return;
        }
        for (BluetoothInfoBean bluetoothInfoBean : this.f72724c) {
            bluetoothInfoBean.setSelect(true);
            m77920R5(bluetoothInfoBean);
        }
        this.f72723b.notifyDataSetChanged();
    }

    /* renamed from: W5 */
    private void m77894W5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_bluetooth);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f73620a.m77888K5();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AddAttendanceBlueToothActivity.m77892U4(this.f73624a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: X5 */
    private void m77896X5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f73591a.m77888K5();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AddAttendanceBlueToothActivity.m77900e5(this.f73595a, dialogInterface, i11);
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m77897a5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity) {
        if (addAttendanceBlueToothActivity.f72732k) {
            return;
        }
        addAttendanceBlueToothActivity.f72731j.setRefreshing(true);
        addAttendanceBlueToothActivity.f72732k = true;
        addAttendanceBlueToothActivity.m77914E5();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m77902g5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity) {
        addAttendanceBlueToothActivity.f72723b.notifyDataSetChanged();
        if (addAttendanceBlueToothActivity.f72723b.getItemCount() > 0) {
            addAttendanceBlueToothActivity.f72722a.setVisibility(0);
            addAttendanceBlueToothActivity.f72727f.setVisibility(8);
        } else {
            addAttendanceBlueToothActivity.f72722a.setVisibility(4);
            addAttendanceBlueToothActivity.f72727f.setVisibility(0);
        }
        addAttendanceBlueToothActivity.f72731j.setRefreshing(false);
        addAttendanceBlueToothActivity.f72732k = false;
        addAttendanceBlueToothActivity.f72728g.setVisibility(8);
    }

    private void initView() {
        this.f72733l = (AddAttendanceBluetoothViewModel) new ViewModelProvider(this).get(AddAttendanceBluetoothViewModel.class);
        this.f72731j = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefresh);
        this.f72729h = (TextView) findViewById(C8207R.id.saveTv);
        this.f72728g = findViewById(C8207R.id.loading_view);
        this.f72727f = (LinearLayout) findViewById(C8207R.id.noDataLayout);
        this.f72726e = getIntent().getParcelableArrayListExtra("bluetoothList");
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAttendanceBlueToothActivity.m77899c5(this.f73598a, view);
            }
        });
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.add_attendance_blue_tooth));
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f72730i = button;
        button.setVisibility(0);
        this.f72730i.setTextColor(Color.parseColor("#596EFF"));
        this.f72730i.setText(getResources().getString(C8207R.string.ocr_select_all));
        this.f72722a = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f72731j.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f72722a.setLayoutManager(new LinearLayoutManager(this));
        this.f72722a.setAutoLoadMore(false);
        BluetoothListAdapter bluetoothListAdapter = new BluetoothListAdapter(this.f72724c);
        this.f72723b = bluetoothListAdapter;
        this.f72722a.setAdapter(bluetoothListAdapter);
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m77906l5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, int i11) {
        BluetoothInfoBean bluetoothInfoBean = addAttendanceBlueToothActivity.f72724c.get(i11);
        if (bluetoothInfoBean.isSelect()) {
            addAttendanceBlueToothActivity.m77921U5(bluetoothInfoBean);
            addAttendanceBlueToothActivity.f72724c.get(i11).setSelect(false);
        } else {
            addAttendanceBlueToothActivity.m77920R5(bluetoothInfoBean);
            addAttendanceBlueToothActivity.f72724c.get(i11).setSelect(true);
        }
        if (addAttendanceBlueToothActivity.m77887H5()) {
            addAttendanceBlueToothActivity.f72730i.setText(addAttendanceBlueToothActivity.getResources().getString(C8207R.string.ocr_clear));
        } else {
            addAttendanceBlueToothActivity.f72730i.setText(addAttendanceBlueToothActivity.getResources().getString(C8207R.string.ocr_select_all));
        }
        addAttendanceBlueToothActivity.f72723b.notifyDataSetChanged();
    }

    /* renamed from: w5 */
    private void m77911w5() {
        final C38876c c38876c = new C38876c(this);
        this.f72734m.mo137940c(c38876c.m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AddAttendanceBlueToothActivity.m77895X4(this.f73488a, c38876c, (C38875b) obj);
            }
        }));
    }

    /* renamed from: A5 */
    public void m77912A5() {
        startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 24578);
    }

    /* renamed from: G5 */
    public final void m77915G5(String bluetoothJson) {
        try {
            this.f72728g.setVisibility(0);
            String strM79499p = C20143w1.m79499p(System.currentTimeMillis());
            this.f72733l.m79561i(bluetoothJson, strM79499p, C33154n.m134641f(("[bluetoothJson=" + bluetoothJson + "][datetime=" + strM79499p + "][deptId=" + C39002a2.m159036a() + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "]") + C20077a2.m79228a()));
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72717n, (String) null, e11);
        }
    }

    /* renamed from: I5 */
    public final void m77916I5() {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.office.k
            @Override // java.lang.Runnable
            public final void run() {
                AddAttendanceBlueToothActivity.m77902g5(this.f73607a);
            }
        });
    }

    /* renamed from: J5 */
    public final void m77917J5() {
        this.f72733l.m79560h().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddAttendanceBlueToothActivity.m77898b5(this.f73616a, (WiFiBaseResponse) obj);
            }
        });
    }

    /* renamed from: L5 */
    public final void m77918L5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(C20077a2.f73715b));
    }

    /* renamed from: O5 */
    public final void m77919O5() {
        if (!C22766f.m91330a(this.f72725d)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f72724c.size(); i11++) {
                for (int i12 = 0; i12 < this.f72725d.size(); i12++) {
                    if (this.f72724c.get(i11).getBluetoothMacAddressString().equalsIgnoreCase(this.f72725d.get(i12).getBluetoothMacAddressString())) {
                        arrayList.add(this.f72724c.get(i11));
                    }
                }
            }
            if (!C22766f.m91330a(arrayList)) {
                this.f72724c.removeAll(arrayList);
            }
            this.f72725d.clear();
        }
        C6518a.m23606k(getApplicationContext(), getString(C8207R.string.schedule_add_success)).m23623s();
        finish();
    }

    /* renamed from: R5 */
    public final void m77920R5(BluetoothInfoBean bluetoothInfoBean) {
        Iterator<BluetoothInfoBean> it = this.f72725d.iterator();
        while (it.hasNext()) {
            if (it.next().getBluetoothMacAddressString().equalsIgnoreCase(bluetoothInfoBean.getBluetoothMacAddressString())) {
                return;
            }
        }
        this.f72725d.add(bluetoothInfoBean);
    }

    /* renamed from: U5 */
    public final void m77921U5(BluetoothInfoBean bean) {
        if (C22766f.m91330a(this.f72725d)) {
            return;
        }
        for (int i11 = 0; i11 < this.f72725d.size(); i11++) {
            if (bean.getBluetoothMacAddressString().equalsIgnoreCase(this.f72725d.get(i11).getBluetoothMacAddressString())) {
                this.f72725d.remove(i11);
                return;
            }
        }
    }

    /* renamed from: V5 */
    public final void m77922V5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24858C("学习通请求开启高精度位置信息服务");
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f73094a.m77912A5();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f73582a.m77928z5();
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: Y5 */
    public final void m77923Y5() {
        if (C22766f.m91330a(this.f72724c)) {
            return;
        }
        for (BluetoothInfoBean bluetoothInfoBean : this.f72724c) {
            bluetoothInfoBean.setSelect(false);
            m77921U5(bluetoothInfoBean);
        }
        this.f72723b.notifyDataSetChanged();
    }

    /* renamed from: x5 */
    public final void m77926x5(List<BluetoothInfoBean> hasAddBluetoothList, List<BluetoothDeviceEntity> scanResults) {
        this.f72724c.clear();
        try {
            if (C22766f.m91330a(scanResults)) {
                return;
            }
            for (int i11 = 0; i11 < scanResults.size(); i11++) {
                BluetoothDeviceEntity bluetoothDeviceEntity = scanResults.get(i11);
                BluetoothInfoBean bluetoothInfoBean = new BluetoothInfoBean();
                bluetoothInfoBean.setBluetoothMac(bluetoothDeviceEntity.getMacAddress());
                bluetoothInfoBean.setBluetoothName(bluetoothDeviceEntity.getName());
                if (!m77913C5(hasAddBluetoothList, bluetoothDeviceEntity.getMacAddress())) {
                    this.f72724c.add(bluetoothInfoBean);
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72717n, (String) null, e11);
        }
    }

    /* renamed from: y5 */
    public final String m77927y5() {
        if (C22766f.m91330a(this.f72725d)) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (BluetoothInfoBean bluetoothInfoBean : this.f72725d) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("bluetoothName", bluetoothInfoBean.getBluetoothName());
                jSONObject.put("bluetoothMac", bluetoothInfoBean.getBluetoothMac());
                jSONArray.put(jSONObject);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72717n, (String) null, e11);
        }
        return jSONArray.toString();
    }

    /* renamed from: z5 */
    public final void m77928z5() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            C6526a.m23665a(getApplicationContext()).m23667c(jSONObject.toString(), new C19771a());
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f72717n, (String) null, e11);
        }
    }

    /* renamed from: F5 */
    private void m77886F5() {
        m77917J5();
        this.f72731j.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.chaoxing.mobile.office.c
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AddAttendanceBlueToothActivity.m77897a5(this.f73505a);
            }
        });
        this.f72730i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAttendanceBlueToothActivity.m77893W4(this.f73554a, view);
            }
        });
        this.f72729h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAttendanceBlueToothActivity.m77901f5(this.f73570a, view);
            }
        });
        this.f72723b.m77972o(new BluetoothListAdapter.InterfaceC19777c() { // from class: com.chaoxing.mobile.office.f
            @Override // com.chaoxing.mobile.office.BluetoothListAdapter.InterfaceC19777c
            /* renamed from: a */
            public final void mo77977a(int i11) {
                AddAttendanceBlueToothActivity.m77906l5(this.f73576a, i11);
            }
        });
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m77892U4(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, DialogInterface dialogInterface, int i11) {
        addAttendanceBlueToothActivity.getClass();
        C6518a.m23605j(addAttendanceBlueToothActivity, C8207R.string.request_permission_bluetooth_failed).m23623s();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m77893W4(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, View view) {
        addAttendanceBlueToothActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (addAttendanceBlueToothActivity.f72730i.getText().toString().equalsIgnoreCase(addAttendanceBlueToothActivity.getResources().getString(C8207R.string.ocr_select_all))) {
            addAttendanceBlueToothActivity.f72730i.setText(addAttendanceBlueToothActivity.getResources().getString(C8207R.string.ocr_clear));
            addAttendanceBlueToothActivity.m77891T5();
        } else {
            addAttendanceBlueToothActivity.f72730i.setText(addAttendanceBlueToothActivity.getResources().getString(C8207R.string.ocr_select_all));
            addAttendanceBlueToothActivity.m77923Y5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m77895X4(final AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, C38876c c38876c, C38875b c38875b) {
        addAttendanceBlueToothActivity.getClass();
        if (c38875b.f141759b) {
            if (Build.VERSION.SDK_INT >= 31) {
                addAttendanceBlueToothActivity.f72734m.mo137940c(c38876c.m158745s("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.l
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        AddAttendanceBlueToothActivity.m77903h5(this.f73612a, (C38875b) obj);
                    }
                }));
                return;
            } else {
                addAttendanceBlueToothActivity.m77925v5();
                return;
            }
        }
        if (c38875b.f141760c) {
            addAttendanceBlueToothActivity.m77896X5();
        } else {
            addAttendanceBlueToothActivity.m77896X5();
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m77898b5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, WiFiBaseResponse wiFiBaseResponse) {
        addAttendanceBlueToothActivity.getClass();
        if (wiFiBaseResponse.isSuccess()) {
            addAttendanceBlueToothActivity.m77919O5();
            return;
        }
        String string = addAttendanceBlueToothActivity.getString(C8207R.string.wifi_add_failed);
        if (!C26115u.m106829l(wiFiBaseResponse.getMsg())) {
            string = wiFiBaseResponse.getMsg();
        }
        C6518a.m23606k(addAttendanceBlueToothActivity.getApplicationContext(), string).m23623s();
        addAttendanceBlueToothActivity.f72728g.setVisibility(8);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m77899c5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, View view) {
        addAttendanceBlueToothActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        addAttendanceBlueToothActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m77900e5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, DialogInterface dialogInterface, int i11) {
        addAttendanceBlueToothActivity.getClass();
        C6518a.m23605j(addAttendanceBlueToothActivity, C8207R.string.request_permission_location_failed).m23623s();
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m77901f5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, View view) {
        addAttendanceBlueToothActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!C22766f.m91330a(addAttendanceBlueToothActivity.f72725d)) {
            String strM77927y5 = addAttendanceBlueToothActivity.m77927y5();
            if (!C26117w.m106867s(strM77927y5)) {
                addAttendanceBlueToothActivity.m77915G5(strM77927y5);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m77903h5(AddAttendanceBlueToothActivity addAttendanceBlueToothActivity, C38875b c38875b) {
        addAttendanceBlueToothActivity.getClass();
        if (c38875b.f141759b) {
            addAttendanceBlueToothActivity.m77925v5();
        } else if (c38875b.f141760c) {
            addAttendanceBlueToothActivity.m77894W5();
        } else {
            addAttendanceBlueToothActivity.m77894W5();
        }
    }

    /* renamed from: C5 */
    public final boolean m77913C5(List<BluetoothInfoBean> hasAddBluetoothList, String mac) {
        if (C22766f.m91330a(hasAddBluetoothList)) {
            return false;
        }
        Iterator<BluetoothInfoBean> it = hasAddBluetoothList.iterator();
        while (it.hasNext()) {
            if (it.next().getBluetoothMacAddressString().equalsIgnoreCase(C20077a2.m79249v(mac))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E5 */
    public final void m77914E5() {
        int i11 = C19772b.f72736a[m77924u5().ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
                return;
            }
            m77889P5();
            return;
        }
        m77911w5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 24577) {
            if (resultCode != -1) {
                C6518a.m23606k(getApplicationContext(), "请开启蓝牙").m23623s();
                m77916I5();
                return;
            } else {
                m77911w5();
                return;
            }
        }
        if (requestCode == 24576) {
            m77911w5();
        } else if (requestCode == 24578) {
            m77911w5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_add_bluetooth);
        initView();
        m77886F5();
        this.f72728g.setVisibility(0);
        m77914E5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C20124q0.m79404d().m79408g(getLocalClassName());
        this.f72734m.m137942e();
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

    /* renamed from: u5 */
    public BluetoothState m77924u5() {
        if (!getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            return BluetoothState.BluetoothStateNotSupported;
        }
        BluetoothManager bluetoothManager = (BluetoothManager) getApplicationContext().getSystemService(SpeechConstant.BLUETOOTH);
        if (bluetoothManager != null) {
            if (bluetoothManager.getAdapter().isEnabled()) {
                return BluetoothState.BluetoothStatePowerOn;
            }
            return BluetoothState.BluetoothStatePowerOff;
        }
        return BluetoothState.BluetoothStatePowerOff;
    }

    /* renamed from: v5 */
    public final void m77925v5() {
        if (C20077a2.m79213A() && !C20077a2.m79215C(getApplicationContext())) {
            m77922V5();
        } else {
            m77928z5();
        }
    }
}
