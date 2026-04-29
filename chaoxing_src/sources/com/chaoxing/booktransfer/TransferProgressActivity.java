package com.chaoxing.booktransfer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.core.DefaultActivity;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TransferProgressActivity extends DefaultActivity implements InterfaceC6701e {

    /* renamed from: c */
    public static final String f20859c = "TransferProgressActivity";

    /* renamed from: a */
    public BroadcastReceiver f20860a;

    /* renamed from: b */
    public LinearLayout f20861b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.booktransfer.TransferProgressActivity$a */
    public class C6686a extends BroadcastReceiver {
        public C6686a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (InterfaceC6698b.f20881a.equals(intent.getAction())) {
                Bundle extras = intent.getExtras();
                int i11 = extras.getInt("op", -1);
                ProgressInfo progressInfo = (ProgressInfo) extras.getSerializable("pInfo");
                ProgressItemView progressItemViewM24473U4 = TransferProgressActivity.this.m24473U4(progressInfo);
                switch (i11) {
                    case 12:
                        TransferProgressActivity.this.m24474W4(progressItemViewM24473U4);
                        break;
                    case 13:
                        progressItemViewM24473U4.m24469e(progressInfo);
                        break;
                    case 14:
                        TransferProgressActivity.this.m24474W4(progressItemViewM24473U4);
                        break;
                }
            }
        }
    }

    /* renamed from: U4 */
    public final ProgressItemView m24473U4(ProgressInfo pInfo) {
        for (int i11 = 0; i11 < this.f20861b.getChildCount(); i11++) {
            ProgressItemView progressItemView = (ProgressItemView) this.f20861b.getChildAt(i11);
            if (progressItemView.getpInfo().equals(pInfo)) {
                return progressItemView;
            }
        }
        ProgressItemView progressItemView2 = (ProgressItemView) getLayoutInflater().inflate(C25727R.layout.transfer_progress_item, (ViewGroup) null);
        progressItemView2.setpInfo(pInfo);
        progressItemView2.setpControl(this);
        this.f20861b.addView(progressItemView2);
        return progressItemView2;
    }

    @Override // com.chaoxing.booktransfer.InterfaceC6701e
    /* renamed from: J0 */
    public void mo24472J0(String ssid) {
        Intent intent = new Intent();
        intent.setAction(InterfaceC6698b.f20882b);
        Bundle bundle = new Bundle();
        bundle.putInt("op", 11);
        bundle.putString("ssid", ssid);
        intent.putExtras(bundle);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: W4 */
    public final void m24474W4(ProgressItemView itemView) {
        this.f20861b.removeView(itemView);
        if (this.f20861b.getChildCount() == 0) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f20860a != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f20860a);
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.booktransfer.InterfaceC6701e
    /* renamed from: u1 */
    public void mo24475u1(String ssid) {
        Intent intent = new Intent();
        intent.setAction(InterfaceC6698b.f20883c);
        Bundle bundle = new Bundle();
        bundle.putInt("op", 11);
        bundle.putString("ssid", ssid);
        intent.putExtras(bundle);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_transfer_progress);
        this.f20861b = (LinearLayout) findViewById(C25727R.id.ll_progess);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(InterfaceC6698b.f20881a);
        this.f20860a = new C6686a();
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f20860a, intentFilter);
    }
}
