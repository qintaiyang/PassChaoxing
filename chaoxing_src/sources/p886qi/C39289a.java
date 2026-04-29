package p886qi;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.C8207R;
import java.util.ArrayList;
import java.util.List;
import p859pi.C38993a;
import p859pi.C38994b;
import p859pi.C38995c;
import p859pi.C38996d;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C39289a {

    /* renamed from: a */
    public static AppApplication f142830a;

    /* renamed from: b */
    public static Activity f142831b;

    /* renamed from: c */
    public static boolean f142832c;

    /* renamed from: d */
    public static boolean f142833d;

    /* renamed from: e */
    public static byte f142834e;

    /* renamed from: f */
    public static NotificationManager f142835f;

    /* renamed from: g */
    public static List<C38995c> f142836g = new ArrayList();

    /* renamed from: h */
    public static List<C38996d> f142837h = new ArrayList();

    /* renamed from: i */
    public static List<C38993a> f142838i = new ArrayList();

    /* renamed from: j */
    public static List<C38994b> f142839j = new ArrayList();

    /* renamed from: a */
    public static void m159896a(Application application) {
        ((NotificationManager) application.getApplicationContext().getSystemService("notification")).cancel(100);
    }

    /* renamed from: b */
    public static void m159897b(int status, String who) {
        Log.e("ContentValues", "createNotification() status=" + status + "; who=" + who);
        RemoteViews remoteViews = new RemoteViews(f142830a.getPackageName(), C8207R.layout.feitu_notification_layout);
        remoteViews.setTextViewText(C8207R.id.notify_mirror_status, "未投屏");
        if (status == 1) {
            remoteViews.setTextViewText(C8207R.id.notify_mirror_status, "投屏中");
        } else {
            remoteViews.setTextViewText(C8207R.id.notify_mirror_status, "未投屏");
        }
        Intent intent = new Intent();
        intent.setAction(C39290b.f142858S);
        intent.putExtra("switch", 1);
        remoteViews.setOnClickPendingIntent(C8207R.id.iv_switch, PendingIntent.getBroadcast(f142830a, 1, intent, 134217728));
        NotificationCompat.Builder builder = new NotificationCompat.Builder(f142830a);
        builder.setContent(remoteViews);
        builder.setSmallIcon(C8207R.drawable.ic_launcher);
        builder.setOngoing(true);
        builder.setTicker("");
        builder.setPriority(2);
        builder.setWhen(System.currentTimeMillis());
        if (f142835f == null) {
            f142835f = (NotificationManager) f142830a.getSystemService("notification");
        }
        f142835f.notify(100, builder.build());
    }

    /* renamed from: c */
    public static void m159898c(String ip2, Application application) {
        C41515b.m167933g().m167966d(ip2);
        m159896a(application);
    }
}
