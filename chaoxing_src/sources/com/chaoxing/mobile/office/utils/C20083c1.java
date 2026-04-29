package com.chaoxing.mobile.office.utils;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.office.ReminderDialogActivity;
import com.chaoxing.mobile.office.bean.RemindInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20083c1 {

    /* renamed from: a */
    public static final String f73735a = "打卡提醒";

    /* renamed from: a */
    public static void m79257a(Context context, RemindInfo info) {
        NotificationCompat.Builder builder = Build.VERSION.SDK_INT >= 26 ? new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()) : new NotificationCompat.Builder(context);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            builder.setSmallIcon(C8207R.drawable.ic_launcher);
            builder.setContentText(info.getContent());
            builder.setWhen(System.currentTimeMillis());
            builder.setContentInfo("");
            builder.setVibrate(new long[]{1000, 1000, 1000, 1000});
            builder.setSound(RingtoneManager.getDefaultUri(7));
            builder.setPriority(2);
            builder.setDefaults(-1);
            Intent intent = new Intent(context, (Class<?>) ReminderDialogActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remindInfo", info);
            intent.putExtras(bundle);
            builder.setContentIntent(PendingIntent.getActivity(context, (int) info.getRemindId(), intent, 134217728));
            builder.setAutoCancel(true);
            notificationManager.notify((int) info.getRemindId(), builder.build());
        }
    }
}
