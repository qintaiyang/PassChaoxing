package com.chaoxing.reminder.receiver;

import android.app.ActivityManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.activity.ExitDialogActivity;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import nr.C38002g;
import nr.C38003h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AlarmReceive extends BroadcastReceiver {

    /* renamed from: a */
    public RemindBean f90308a;

    /* renamed from: b */
    public static boolean m97734b(Context context) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        return (runningTasks.isEmpty() || runningTasks.get(0).topActivity.getPackageName().equals(context.getPackageName())) ? false : true;
    }

    /* renamed from: a */
    public RemindBean m97735a(Context context, int i11) {
        return new C38003h(context).m156539h(i11);
    }

    /* renamed from: c */
    public void m97736c(Context context) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_TODO.getChannelId());
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C23932R.mipmap.ic_launcher);
        builder.setContentTitle("消息提醒");
        builder.setLargeIcon(bitmapDecodeResource);
        builder.setContentText(this.f90308a.getRemindContent());
        builder.setWhen(System.currentTimeMillis());
        builder.setSmallIcon(C23932R.mipmap.ic_launcher);
        builder.setContentInfo("");
        builder.setSound(Uri.parse("android.resource://" + context.getPackageName() + "/" + C23932R.raw.remindcall));
        Intent intent = new Intent(context, (Class<?>) ExitDialogActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("remind", this.f90308a);
        intent.putExtras(bundle);
        builder.setContentIntent(PendingIntent.getActivity(context, 1000, intent, 134217728));
        builder.setAutoCancel(true);
        notificationManager.notify(1000, builder.build());
    }

    /* renamed from: d */
    public void m97737d(Context context, RemindBean remindBean) {
        Intent intent = new Intent(context, (Class<?>) ExitDialogActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("remind", remindBean);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("remindId", 0);
        RemindBean remindBeanM97735a = m97735a(context, intExtra);
        this.f90308a = remindBeanM97735a;
        if (remindBeanM97735a == null) {
            C6518a.m23606k(context, "数据有误").m23623s();
            return;
        }
        if (m97734b(context)) {
            m97736c(context);
        } else {
            m97737d(context, this.f90308a);
        }
        new C38002g(context).m156528l(intExtra, 1);
    }
}
