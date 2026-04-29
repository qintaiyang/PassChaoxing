package com.taobao.accs.net;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import java.util.Calendar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30218e extends AbstractC30220g {

    /* renamed from: c */
    private PendingIntent f114965c;

    /* renamed from: d */
    private AlarmManager f114966d;

    public C30218e(Context context) {
        super(context);
    }

    @Override // com.taobao.accs.net.AbstractC30220g
    /* renamed from: a */
    public void mo122396a(int i11) {
        int i12;
        if (!GlobalConfig.isAlarmHeartbeatEnable()) {
            return;
        }
        if (this.f114966d == null) {
            this.f114966d = (AlarmManager) this.f114970a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        }
        if (this.f114966d == null) {
            ALog.m122467e("AlarmHeartBeatMgr", "setInner null", new Object[0]);
            return;
        }
        if (this.f114965c == null) {
            Intent intent = new Intent();
            intent.setPackage(this.f114970a.getPackageName());
            intent.addFlags(32);
            intent.setAction(Constants.ACTION_COMMAND);
            intent.putExtra("command", 201);
            if (Build.VERSION.SDK_INT >= 23) {
                i12 = 67108864;
            } else {
                i12 = 0;
            }
            this.f114965c = PendingIntent.getBroadcast(this.f114970a, 0, intent, i12);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(13, i11);
        this.f114966d.set(0, calendar.getTimeInMillis(), this.f114965c);
    }
}
