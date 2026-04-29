package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16334d;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import ie.C33960f;
import org.greenrobot.eventbus.EventBus;
import p1082xd.C41380a;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeiTuBaseActivity extends BaseActivity {

    /* renamed from: a */
    public C16183b f57832a;

    /* renamed from: b */
    public HandlerC30494b f57833b = new HandlerC16182a(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity$a */
    public class HandlerC16182a extends HandlerC30494b {
        public HandlerC16182a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what == 4206) {
                C6518a.m23606k(FeiTuBaseActivity.this, "断开连接").m23623s();
                C41515b.m167933g().m167957X();
                C16221b0.m62769b(FeiTuBaseActivity.this).m62771d();
            }
            FeiTuBaseActivity.this.mo62548X4(msg, what);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity$b */
    public class C16183b extends BroadcastReceiver {
        public C16183b() {
        }

        public /* synthetic */ C16183b(FeiTuBaseActivity feiTuBaseActivity, HandlerC16182a handlerC16182a) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                FeiTuBaseActivity.this.mo62550b5(C33960f.m137136l(context), C33960f.m137135k(context));
            }
        }
    }

    /* renamed from: a5 */
    public boolean m62549a5() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: c5 */
    public void mo62551c5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FeiTuBaseActivity.m62546U4(this.f58311a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62546U4(FeiTuBaseActivity feiTuBaseActivity, DialogInterface dialogInterface, int i11) {
        feiTuBaseActivity.getClass();
        dialogInterface.dismiss();
        feiTuBaseActivity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* renamed from: W4 */
    public String m62547W4() throws Resources.NotFoundException {
        if (C33960f.m137136l(this)) {
            String string = getResources().getString(C8207R.string.ic_current_network);
            if (C33960f.m137135k(this)) {
                return string + getResources().getString(C8207R.string.ic_net_type);
            }
            if (C33960f.m137142r(this)) {
                return string + C16334d.m63105a(this);
            }
        }
        return getResources().getString(C8207R.string.ic_check_network);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HandlerC16182a handlerC16182a = null;
        if (this.f57832a == null) {
            this.f57832a = new C16183b(this, handlerC16182a);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.f57832a, intentFilter, C41380a.m167629a(this), null);
        EventBus.getDefault().register(this);
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f57833b);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C16183b c16183b = this.f57832a;
        if (c16183b != null) {
            unregisterReceiver(c16183b);
        }
        EventBus.getDefault().unregister(this);
        C30496d.m123640d().m123644e(this.f57833b);
    }

    /* renamed from: X4 */
    public void mo62548X4(Message msg, int what) {
    }

    /* renamed from: b5 */
    public void mo62550b5(boolean isConnected, boolean isMobileNetwork) {
    }
}
