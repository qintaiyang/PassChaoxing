package com.rongkecloud.android.lps;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class ScheduleAlarmsManager {
    private static int ACTION_SUFFIX_ID;
    private final Context context;

    /* renamed from: id */
    private int f113870id;
    private final Map<String, PendingIntent> pendingCache = new HashMap();
    private final Map<String, TimerTaskBroadcastReceiver> reciverCache = new HashMap();
    private final Map<TimerTaskBroadcastReceiver, TaskTime> taskCache = new HashMap();
    private final String actionSuffix = "_" + nextActionSuffixId();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface TaskTime {
        long time(Intent intent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TimerTaskBroadcastReceiver extends BroadcastReceiver {
        private TimerTaskBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (ScheduleAlarmsManager.this) {
                try {
                    TaskTime taskTime = (TaskTime) ScheduleAlarmsManager.this.taskCache.get(this);
                    if (taskTime == null) {
                        return;
                    }
                    long jTime = taskTime.time(intent);
                    if (jTime > 0) {
                        String action = intent.getAction();
                        ScheduleAlarmsManager.this.scheduleAlarms(action.substring(0, action.lastIndexOf(ScheduleAlarmsManager.this.actionSuffix)), intent.getType(), taskTime, jTime);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void cancelAlarms(String str, String str2) {
        synchronized (this) {
            try {
                AlarmManager alarmManager = (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                String str3 = (str + this.actionSuffix) + "_" + str2;
                PendingIntent pendingIntent = this.pendingCache.get(str3);
                if (pendingIntent != null) {
                    alarmManager.cancel(pendingIntent);
                }
                TimerTaskBroadcastReceiver timerTaskBroadcastReceiverRemove = this.reciverCache.remove(str3);
                if (timerTaskBroadcastReceiverRemove != null) {
                    this.context.unregisterReceiver(timerTaskBroadcastReceiverRemove);
                    this.taskCache.remove(timerTaskBroadcastReceiverRemove);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void clearAll() {
        synchronized (this) {
            try {
                AlarmManager alarmManager = (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                Iterator<PendingIntent> it = this.pendingCache.values().iterator();
                while (it.hasNext()) {
                    alarmManager.cancel(it.next());
                }
                Iterator<TimerTaskBroadcastReceiver> it2 = this.reciverCache.values().iterator();
                while (it2.hasNext()) {
                    this.context.unregisterReceiver(it2.next());
                }
                this.reciverCache.clear();
                this.taskCache.clear();
                this.pendingCache.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f A[Catch: all -> 0x0040, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0031, B:6:0x003c, B:12:0x0046, B:11:0x0043, B:13:0x0050, B:15:0x005f, B:16:0x008b, B:17:0x00a2), top: B:21:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void scheduleAlarms(String str, String str2, TaskTime taskTime, long j11) {
        PendingIntent broadcast;
        synchronized (this) {
            String str3 = str + this.actionSuffix;
            String str4 = str3 + "_" + str2;
            TimerTaskBroadcastReceiver timerTaskBroadcastReceiver = this.reciverCache.get(str4);
            if (timerTaskBroadcastReceiver == null) {
                timerTaskBroadcastReceiver = new TimerTaskBroadcastReceiver();
                IntentFilter intentFilter = new IntentFilter(str3);
                try {
                    intentFilter.addDataType(str2);
                } catch (IntentFilter.MalformedMimeTypeException e11) {
                    e11.printStackTrace();
                }
                this.context.registerReceiver(timerTaskBroadcastReceiver, intentFilter);
                this.reciverCache.put(str4, timerTaskBroadcastReceiver);
                this.taskCache.put(timerTaskBroadcastReceiver, taskTime);
                broadcast = this.pendingCache.get(str4);
                if (broadcast == null) {
                    Intent intent = new Intent(str3);
                    intent.setPackage(this.context.getPackageName());
                    intent.putExtra("id", nextId());
                    intent.addFlags(268435456);
                    intent.setType(str2);
                    broadcast = PendingIntent.getBroadcast(this.context, 0, intent, 0);
                    this.pendingCache.put(str4, broadcast);
                }
                AlarmManager alarmManager = (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                alarmManager.cancel(broadcast);
                alarmManager.setExact(2, SystemClock.elapsedRealtime() + j11, broadcast);
            } else {
                this.taskCache.put(timerTaskBroadcastReceiver, taskTime);
                broadcast = this.pendingCache.get(str4);
                if (broadcast == null) {
                }
                AlarmManager alarmManager2 = (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                alarmManager2.cancel(broadcast);
                alarmManager2.setExact(2, SystemClock.elapsedRealtime() + j11, broadcast);
            }
        }
    }

    private static synchronized int nextActionSuffixId() {
        int i11;
        i11 = ACTION_SUFFIX_ID;
        ACTION_SUFFIX_ID = i11 + 1;
        return i11;
    }

    private int nextId() {
        int i11 = this.f113870id;
        this.f113870id = i11 + 1;
        return i11;
    }

    public ScheduleAlarmsManager(Context context) {
        this.context = context;
    }
}
