package com.chaoxing.mobile.office;

import android.R;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.beacon.BluetoothState;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.fanzhou.util.C26119y;
import com.iflytek.cloud.SpeechConstant;
import ie.C33968n;
import ie.InterfaceC33958d;
import p1082xd.C41380a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchBaseFragment extends BaseFragment {

    /* renamed from: f */
    public static final int f72789f = 24577;

    /* renamed from: g */
    public static final int f72790g = 24576;

    /* renamed from: e */
    public NetWorkReceiver f72791e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NetWorkReceiver extends BroadcastReceiver {
        public NetWorkReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || C20077a2.f73715b.equals(intent.getAction())) {
                PunchBaseFragment.this.mo78011n9();
            } else if ("android.net.wifi.SCAN_RESULTS".equalsIgnoreCase(intent.getAction())) {
                PunchBaseFragment.this.m78012o9();
            }
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m78008k9(PunchBaseFragment punchBaseFragment) {
        if (punchBaseFragment.f72791e == null || punchBaseFragment.getActivity() == null) {
            return;
        }
        LocalBroadcastManager.getInstance(punchBaseFragment.getActivity()).unregisterReceiver(punchBaseFragment.f72791e);
        punchBaseFragment.getActivity().unregisterReceiver(punchBaseFragment.f72791e);
        punchBaseFragment.f72791e = null;
    }

    /* renamed from: p9 */
    public void m78013p9() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
            startActivityForResult(intent, 24576);
        } catch (Exception unused) {
        }
    }

    /* renamed from: q9 */
    public void m78014q9() {
        this.f72791e = new NetWorkReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(C20077a2.f73715b);
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f72791e, intentFilter2);
        getActivity().registerReceiver(this.f72791e, intentFilter, C41380a.m167629a(getContext()), null);
    }

    /* renamed from: r9 */
    public void m78015r9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_bluetooth);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.l0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f73613a.m78013p9();
            }
        });
        customerDialog.m24862G(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.m0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C6518a.m23605j(this.f73617a.getContext().getApplicationContext(), C8207R.string.request_permission_bluetooth_failed).m23623s();
            }
        });
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: s9 */
    public void m78016s9() {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.k0
            @Override // ie.InterfaceC33958d
            public final void run() {
                PunchBaseFragment.m78008k9(this.f73608a);
            }
        });
    }

    /* renamed from: m9 */
    public BluetoothState m78010m9() {
        if (isAdded() && getContext() != null) {
            if (!getContext().getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                return BluetoothState.BluetoothStateNotSupported;
            }
            BluetoothManager bluetoothManager = (BluetoothManager) getContext().getApplicationContext().getSystemService(SpeechConstant.BLUETOOTH);
            if (bluetoothManager != null) {
                if (bluetoothManager.getAdapter().isEnabled()) {
                    return BluetoothState.BluetoothStatePowerOn;
                }
                return BluetoothState.BluetoothStatePowerOff;
            }
            return BluetoothState.BluetoothStatePowerOff;
        }
        return BluetoothState.BluetoothStatePowerOff;
    }

    /* renamed from: n9 */
    public void mo78011n9() {
    }

    /* renamed from: o9 */
    public void m78012o9() {
    }
}
