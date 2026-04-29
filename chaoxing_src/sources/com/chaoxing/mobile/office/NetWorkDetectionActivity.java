package com.chaoxing.mobile.office;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.office.utils.C20077a2;
import p1082xd.C41380a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NetWorkDetectionActivity extends BaseActivity {

    /* renamed from: a */
    public NetWorkReceiver f72787a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NetWorkReceiver extends BroadcastReceiver {
        public NetWorkReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("wifi_state", 0);
                if (intExtra == 1) {
                    NetWorkDetectionActivity.this.mo77964b5();
                    return;
                } else {
                    if (intExtra != 2) {
                        return;
                    }
                    NetWorkDetectionActivity.this.mo78000c5();
                    return;
                }
            }
            if (!"android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    NetWorkDetectionActivity.this.mo77956U4();
                    return;
                } else {
                    if ("android.net.wifi.SCAN_RESULTS".equalsIgnoreCase(intent.getAction())) {
                        NetWorkDetectionActivity.this.mo77960X4(Build.VERSION.SDK_INT >= 23 ? intent.getBooleanExtra("resultsUpdated", false) : false);
                        return;
                    }
                    return;
                }
            }
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            NetworkInfo.State state = NetworkInfo.State.CONNECTED;
            if (state == networkInfo.getState() && networkInfo.getType() == 1) {
                NetWorkDetectionActivity.this.mo77963a5();
            } else if (state == networkInfo.getState() && networkInfo.getType() == 0) {
                NetWorkDetectionActivity.this.m77999T4();
            } else {
                NetWorkDetectionActivity.this.mo77958W4();
            }
        }
    }

    /* renamed from: e5 */
    public void m78001e5() {
        this.f72787a = new NetWorkReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction(C20077a2.f73715b);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(C20077a2.f73715b);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f72787a, intentFilter2);
        registerReceiver(this.f72787a, intentFilter, C41380a.m167629a(this), null);
    }

    /* renamed from: f5 */
    public void m78002f5() {
        NetWorkReceiver netWorkReceiver = this.f72787a;
        if (netWorkReceiver != null) {
            unregisterReceiver(netWorkReceiver);
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f72787a);
            this.f72787a = null;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(true);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m78002f5();
    }

    /* renamed from: X4 */
    public void mo77960X4(boolean updateScanResults) {
    }

    /* renamed from: T4 */
    public void m77999T4() {
    }

    /* renamed from: U4 */
    public void mo77956U4() {
    }

    /* renamed from: W4 */
    public void mo77958W4() {
    }

    /* renamed from: a5 */
    public void mo77963a5() {
    }

    /* renamed from: b5 */
    public void mo77964b5() {
    }

    /* renamed from: c5 */
    public void mo78000c5() {
    }
}
