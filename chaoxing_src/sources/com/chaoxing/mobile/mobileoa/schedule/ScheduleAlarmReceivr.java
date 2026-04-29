package com.chaoxing.mobile.mobileoa.schedule;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleAlarmReceivr extends BroadcastReceiver {

    /* renamed from: a */
    public ScheduleInfo f61503a;

    /* renamed from: a */
    public static boolean m66724a(final Context context) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        return (runningTasks.isEmpty() || runningTasks.get(0).topActivity.getPackageName().equals(context.getPackageName())) ? false : true;
    }

    /* renamed from: b */
    public void m66725b(Context context, ScheduleInfo info) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_TODO.getChannelId());
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        builder.setSmallIcon(C8207R.drawable.ic_launcher);
        builder.setContentText("待办事项：" + info.getTitle());
        builder.setWhen(System.currentTimeMillis());
        builder.setContentInfo("");
        builder.setSound(RingtoneManager.getDefaultUri(2));
        Intent intent = new Intent(context, (Class<?>) ScheduleRemindAlertActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("scheduleInfo", info);
        intent.putExtras(bundle);
        builder.setContentIntent(PendingIntent.getActivity(context, 1000, intent, 134217728));
        builder.setAutoCancel(true);
        notificationManager.notify(1000, builder.build());
    }

    /* renamed from: c */
    public void m66726c(Context context, ScheduleInfo info) {
        Intent intent = new Intent(context, (Class<?>) ScheduleRemindAlertActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("scheduleInfo", info);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("scheduleRemindId", 0);
        this.f61503a = C17255g.m66790i(context).m66834p(intExtra);
        C6335d.m22919d().mo22909i("schedule", "收到闹钟" + intExtra);
        if (this.f61503a == null) {
            return;
        }
        if (m66724a(context)) {
            m66725b(context, this.f61503a);
        } else {
            m66726c(context, this.f61503a);
        }
    }
}
