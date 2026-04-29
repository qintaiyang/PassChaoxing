package com.chaoxing.study.screencast.websocket;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.chaoxing.study.screencast.websocket.core.C24805e;
import p1026vs.C40800f;
import p1026vs.C40803i;
import p968ts.C40347a;
import p968ts.C40348b;
import p968ts.C40349c;
import ws.InterfaceC41233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastService extends Service {

    /* renamed from: f */
    public static final String f94326f = "ScreenCastService";

    /* renamed from: g */
    public static final String f94327g = "chaoxing_screen_cast_id";

    /* renamed from: h */
    public static final String f94328h = "学习通";

    /* renamed from: i */
    public static final int f94329i = 4097;

    /* renamed from: a */
    public C40800f f94330a;

    /* renamed from: b */
    public String f94331b;

    /* renamed from: c */
    public C40348b f94332c;

    /* renamed from: d */
    public InterfaceC24745b f94333d = new C24799a();

    /* renamed from: e */
    public InterfaceC41233c f94334e = new C24800b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.websocket.ScreenCastService$a */
    public class C24799a implements InterfaceC24745b {
        public C24799a() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int i11) {
            if (i11 == 0) {
                ScreenCastService.this.m101428g();
                if (C40347a.m163806c().m163808d()) {
                    return;
                }
                ScreenCastService.this.stopSelf();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.websocket.ScreenCastService$b */
    public class C24800b implements InterfaceC41233c {
        public C24800b() {
        }

        @Override // ws.InterfaceC41233c
        /* renamed from: a */
        public void mo101305a(C24805e c24805e) {
            if (c24805e.m101453j()) {
                C6335d.m22919d().mo22905d(ScreenCastService.f94326f, "ws connect");
                return;
            }
            if (c24805e.m101455l()) {
                C6335d.m22919d().mo22905d(ScreenCastService.f94326f, "ws disconnect:" + c24805e.m101450g());
                return;
            }
            if (c24805e.m101452i()) {
                ScreenCastService.this.stopSelf();
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: c */
    public final void m101424c() {
        InterfaceC41233c interfaceC41233c = this.f94334e;
        if (interfaceC41233c != null) {
            this.f94330a.m165686C(interfaceC41233c);
        }
        m101428g();
        C40803i.m165725f().m165727d();
        this.f94330a = null;
    }

    /* renamed from: e */
    public final void m101426e() {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(f94327g, f94328h, 4);
            notificationChannelM23248a.setLockscreenVisibility(-1);
            notificationChannelM23248a.setName(f94328h);
            notificationChannelM23248a.setDescription("");
            notificationChannelM23248a.setSound(null, null);
            notificationChannelM23248a.enableVibration(false);
            notificationChannelM23248a.enableLights(false);
            notificationManager.createNotificationChannel(notificationChannelM23248a);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, f94327g);
        builder.setContentTitle("课程服务");
        builder.setContentText("课程服务正在后台运行");
        builder.setDefaults(-1);
        builder.setAutoCancel(true);
        builder.setShowWhen(true);
        builder.setSmallIcon(C8175R.drawable.study_screencast_ic_launcher);
        NotificationManagerCompat.from(this).notify(4097, builder.build());
        startForeground(4097, builder.build());
    }

    /* renamed from: f */
    public final void m101427f() {
        if (this.f94332c == null) {
            this.f94332c = new C40348b(this.f94331b);
        }
        this.f94332c.m163822i();
        ClassCastScreenManager.m101093h().m101124d(this.f94333d);
    }

    /* renamed from: g */
    public final void m101428g() {
        C40348b c40348b = this.f94332c;
        if (c40348b != null) {
            c40348b.m163832s();
            this.f94332c = null;
        }
        ClassCastScreenManager.m101093h().m101118W(this.f94333d);
    }

    /* renamed from: d */
    public final void m101425d() {
        this.f94331b = AccountManager.m97946E().m97969F().getPuid();
        C40800f c40800fM165728e = C40803i.m165725f().m165728e(this.f94331b);
        this.f94330a = c40800fM165728e;
        c40800fM165728e.m165693r(this.f94334e);
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            m101427f();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C40349c.m163836b().m163842h(false);
        stopForeground(true);
        m101424c();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        m101426e();
        C40349c.m163836b().m163842h(true);
        m101425d();
        return 2;
    }
}
