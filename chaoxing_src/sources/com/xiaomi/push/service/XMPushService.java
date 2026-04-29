package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.channel.commonutils.logger.C31817a;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.AbstractC32004fa;
import com.xiaomi.push.AbstractC32018fo;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31875ag;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31890av;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C31896ba;
import com.xiaomi.push.C31907bl;
import com.xiaomi.push.C31929cg;
import com.xiaomi.push.C31936cn;
import com.xiaomi.push.C31942ct;
import com.xiaomi.push.C31946cx;
import com.xiaomi.push.C31951db;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.C31968ds;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C31975dz;
import com.xiaomi.push.C31991eo;
import com.xiaomi.push.C31992ep;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32001ey;
import com.xiaomi.push.C32005fb;
import com.xiaomi.push.C32010fg;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.C32016fm;
import com.xiaomi.push.C32017fn;
import com.xiaomi.push.C32020fq;
import com.xiaomi.push.C32029fz;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32031ga;
import com.xiaomi.push.C32034gd;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32063hf;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32078hu;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32100m;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32218x;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32101n;
import com.xiaomi.push.InterfaceC32007fd;
import com.xiaomi.push.InterfaceC32009ff;
import com.xiaomi.push.InterfaceC32014fk;
import com.xiaomi.push.RunnableC31903bh;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32166at;
import com.xiaomi.push.service.C32200n;
import com.xiaomi.push.service.C32203q;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class XMPushService extends Service implements InterfaceC32007fd {

    /* renamed from: b */
    private static boolean f123841b;

    /* renamed from: a */
    private ContentObserver f123844a;

    /* renamed from: a */
    private C32001ey f123846a;

    /* renamed from: a */
    private AbstractC32004fa f123847a;

    /* renamed from: a */
    private C32005fb f123848a;

    /* renamed from: a */
    private C32125a f123850a;

    /* renamed from: a */
    private C32130f f123851a;

    /* renamed from: a */
    private C32135k f123852a;

    /* renamed from: a */
    private C32142r f123853a;

    /* renamed from: a */
    private C32144t f123854a;

    /* renamed from: a */
    private C32165as f123856a;

    /* renamed from: a */
    private C32189h f123857a;

    /* renamed from: a */
    private Object f123860a;

    /* renamed from: a */
    private boolean f123863a = false;

    /* renamed from: a */
    private int f123842a = 0;

    /* renamed from: b */
    private int f123864b = 0;

    /* renamed from: a */
    private long f123843a = 0;

    /* renamed from: a */
    protected Class f123859a = XMJobService.class;

    /* renamed from: c */
    private int f123865c = -1;

    /* renamed from: a */
    private C32157ak f123855a = null;

    /* renamed from: a */
    private C32200n f123858a = null;

    /* renamed from: a */
    Messenger f123845a = null;

    /* renamed from: a */
    private Collection<InterfaceC32147aa> f123862a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a */
    private ArrayList<InterfaceC32138n> f123861a = new ArrayList<>();

    /* renamed from: a */
    private InterfaceC32009ff f123849a = new InterfaceC32009ff() { // from class: com.xiaomi.push.service.XMPushService.1
        @Override // com.xiaomi.push.InterfaceC32009ff
        /* renamed from: a */
        public void mo128998a(AbstractC32018fo abstractC32018fo) {
            XMPushService xMPushService = XMPushService.this;
            xMPushService.m130678a(xMPushService.new C32137m(abstractC32018fo));
        }

        @Override // com.xiaomi.push.InterfaceC32009ff
        /* renamed from: a */
        public void mo128997a(C31994er c31994er) {
            if (AbstractC32183e.m130962a(c31994er)) {
                C32166at.m130884a().m130888a(c31994er.m129590e(), SystemClock.elapsedRealtime(), XMPushService.this.m130671a());
            }
            XMPushService xMPushService = XMPushService.this;
            xMPushService.m130678a(xMPushService.new C32128d(c31994er));
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$a */
    public class C32125a extends BroadcastReceiver {

        /* renamed from: a */
        private final Object f123887a;

        private C32125a() {
            this.f123887a = new Object();
        }

        /* renamed from: a */
        private void m130698a(long j11) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                AbstractC31818b.m128241d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f123887a) {
                try {
                    this.f123887a.wait(j11);
                } catch (InterruptedException e11) {
                    AbstractC31818b.m128227a("[Alarm] interrupt from waiting state. " + e11);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC31818b.m128239c("[Alarm] heartbeat alarm has been triggered.");
            if (AbstractC32160an.f124038q.equals(intent.getAction())) {
                if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                    AbstractC31818b.m128239c("[Alarm] Ping XMChannelService on timer");
                    try {
                        Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                        intent2.putExtra("time_stamp", System.currentTimeMillis());
                        intent2.setAction("com.xiaomi.push.timer");
                        ServiceClient.getInstance(context).startServiceSafely(intent2);
                        m130698a(3000L);
                        AbstractC31818b.m128227a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            AbstractC31818b.m128227a("[Alarm] cancel the old ping timer");
            C31975dz.m129459a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m130697a() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                AbstractC31818b.m128241d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f123887a) {
                try {
                    this.f123887a.notifyAll();
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("[Alarm] notify lock. " + e11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$b */
    public class C32126b extends AbstractC32134j {

        /* renamed from: a */
        C32159am.b f123889a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            try {
                if (!XMPushService.this.m130693c()) {
                    AbstractC31818b.m128241d("trying bind while the connection is not created, quit!");
                    return;
                }
                C32159am c32159amM130833a = C32159am.m130833a();
                C32159am.b bVar = this.f123889a;
                C32159am.b bVarM130836a = c32159amM130833a.m130836a(bVar.f123986g, bVar.f123980b);
                if (bVarM130836a == null) {
                    AbstractC31818b.m128227a("ignore bind because the channel " + this.f123889a.f123986g + " is removed ");
                    return;
                }
                if (bVarM130836a.f123974a == C32159am.c.unbind) {
                    bVarM130836a.m130861a(C32159am.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f123847a.mo129623a(bVarM130836a);
                    C31992ep.m129553a(XMPushService.this, bVarM130836a);
                } else {
                    AbstractC31818b.m128227a("trying duplicate bind, ingore! " + bVarM130836a.f123974a);
                }
            } catch (Exception e11) {
                AbstractC31818b.m128241d("Meet error when trying to bind. " + e11);
                XMPushService.this.m130676a(10, e11);
            } catch (Throwable unused) {
            }
        }

        public C32126b(C32159am.b bVar) {
            super(9);
            this.f123889a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "bind the client. " + this.f123889a.f123986g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$c */
    public static class C32127c extends AbstractC32134j {

        /* renamed from: a */
        private final C32159am.b f123890a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            this.f123890a.m130861a(C32159am.c.unbind, 1, 21, (String) null, (String) null);
        }

        public C32127c(C32159am.b bVar) {
            super(12);
            this.f123890a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "bind time out. chid=" + this.f123890a.f123986g;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C32127c) {
                return TextUtils.equals(((C32127c) obj).f123890a.f123986g, this.f123890a.f123986g);
            }
            return false;
        }

        public int hashCode() {
            return this.f123890a.f123986g.hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$d */
    public class C32128d extends AbstractC32134j {

        /* renamed from: a */
        private C31994er f123891a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.f123855a.m130829a(this.f123891a);
            if (AbstractC32183e.m130962a(this.f123891a)) {
                XMPushService.this.m130679a(new C32166at.a(), 15000L);
            }
        }

        public C32128d(C31994er c31994er) {
            super(8);
            this.f123891a = c31994er;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "receive a message.";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$e */
    public class C32129e extends AbstractC32134j {
        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            if (XMPushService.this.m130687a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m130641a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m130661f();
                    return;
                }
            }
            AbstractC31818b.m128227a("should not connect. quit the job.");
        }

        public C32129e() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "do reconnect..";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$f */
    public class C32130f extends BroadcastReceiver {
        public C32130f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C31889au.m128678a();
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$g */
    public class C32131g extends AbstractC32134j {

        /* renamed from: a */
        public Exception f123896a;

        /* renamed from: b */
        public int f123897b;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.m130676a(this.f123897b, this.f123896a);
        }

        public C32131g(int i11, Exception exc) {
            super(2);
            this.f123897b = i11;
            this.f123896a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "disconnect the connection.";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$h */
    public class C32132h extends AbstractC32134j {
        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.m130652c();
        }

        public C32132h() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "Init Job";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$i */
    public class C32133i extends AbstractC32134j {

        /* renamed from: a */
        private Intent f123899a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() throws PackageManager.NameNotFoundException, NumberFormatException {
            XMPushService.this.m130658d(this.f123899a);
        }

        public C32133i(Intent intent) {
            super(15);
            this.f123899a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "Handle intent action = " + this.f123899a.getAction();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$j */
    public static abstract class AbstractC32134j extends C32200n.b {
        /* renamed from: a */
        public abstract String mo129524a();

        /* renamed from: a */
        public abstract void mo129525a();

        @Override // java.lang.Runnable
        public void run() {
            int i11 = this.f124154a;
            if (i11 != 4 && i11 != 8) {
                AbstractC31818b.m128228a(C31817a.f121720a, mo129524a());
            }
            mo129525a();
        }

        public AbstractC32134j(int i11) {
            super(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$k */
    public class C32135k extends BroadcastReceiver {
        public C32135k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AbstractC31818b.m128227a("[HB] hold short heartbeat, " + C32097j.m130557a(intent));
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$l */
    public class C32136l extends AbstractC32134j {
        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.f123858a.m131057a();
        }

        public C32136l() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "ask the job queue to quit";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$m */
    public class C32137m extends AbstractC32134j {

        /* renamed from: a */
        private AbstractC32018fo f123903a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.f123855a.m130830a(this.f123903a);
        }

        public C32137m(AbstractC32018fo abstractC32018fo) {
            super(8);
            this.f123903a = abstractC32018fo;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "receive a message.";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$n */
    public interface InterfaceC32138n {
        /* renamed from: a */
        void mo129831a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$o */
    public class C32139o extends AbstractC32134j {

        /* renamed from: a */
        boolean f123906a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            if (XMPushService.this.m130693c()) {
                try {
                    if (!this.f123906a) {
                        C31992ep.m129548a();
                    }
                    XMPushService.this.f123847a.mo129658b(this.f123906a);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    XMPushService.this.m130676a(10, e11);
                }
            }
        }

        public C32139o(boolean z11) {
            super(4);
            this.f123906a = z11;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "send ping..";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$p */
    public class C32140p extends AbstractC32134j {

        /* renamed from: a */
        C32159am.b f123908a;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            try {
                this.f123908a.m130861a(C32159am.c.unbind, 1, 16, (String) null, (String) null);
                AbstractC32004fa abstractC32004fa = XMPushService.this.f123847a;
                C32159am.b bVar = this.f123908a;
                abstractC32004fa.mo129624a(bVar.f123986g, bVar.f123980b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.m130679a(xMPushService.new C32126b(this.f123908a), 300L);
            } catch (C32012fi e11) {
                AbstractC31818b.m128231a(e11);
                XMPushService.this.m130676a(10, e11);
            }
        }

        public C32140p(C32159am.b bVar) {
            super(4);
            this.f123908a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "rebind the client. " + this.f123908a.f123986g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$q */
    public class C32141q extends AbstractC32134j {
        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            XMPushService.this.m130676a(11, (Exception) null);
            if (XMPushService.this.m130687a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m130641a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m130661f();
                }
            }
        }

        public C32141q() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "reset the connection.";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$r */
    public class C32142r extends BroadcastReceiver {
        public C32142r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$s */
    public class C32143s extends AbstractC32134j {

        /* renamed from: a */
        C32159am.b f123912a;

        /* renamed from: a */
        String f123913a;

        /* renamed from: b */
        int f123914b;

        /* renamed from: b */
        String f123915b;

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            if (this.f123912a.f123974a != C32159am.c.unbind && XMPushService.this.f123847a != null) {
                try {
                    AbstractC32004fa abstractC32004fa = XMPushService.this.f123847a;
                    C32159am.b bVar = this.f123912a;
                    abstractC32004fa.mo129624a(bVar.f123986g, bVar.f123980b);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    XMPushService.this.m130676a(10, e11);
                }
            }
            this.f123912a.m130861a(C32159am.c.unbind, this.f123914b, 0, this.f123915b, this.f123913a);
        }

        public C32143s(C32159am.b bVar, int i11, String str, String str2) {
            super(9);
            this.f123912a = bVar;
            this.f123914b = i11;
            this.f123913a = str;
            this.f123915b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "unbind the channel. " + this.f123912a.f123986g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.XMPushService$t */
    public class C32144t extends BroadcastReceiver {
        public C32144t() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!XMPushService.this.f123863a) {
                XMPushService.this.f123863a = true;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* renamed from: d */
    private void m130657d() {
        C31890av c31890avM128665a = C31889au.m128665a();
        C32199m.m131014a(getApplicationContext()).m131036a(c31890avM128665a);
        if (c31890avM128665a != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("network changed,");
            sb2.append("[type: " + c31890avM128665a.m128695a() + "[" + c31890avM128665a.m128698b() + "], state: " + c31890avM128665a.m128694a() + "/" + c31890avM128665a.m128693a());
            AbstractC31818b.m128228a("XMPushService", sb2.toString());
            NetworkInfo.State stateM128694a = c31890avM128665a.m128694a();
            if (stateM128694a == NetworkInfo.State.SUSPENDED || stateM128694a == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            AbstractC31818b.m128228a("XMPushService", "network changed, no active network");
        }
        if (C31991eo.m129537a() != null) {
            C31991eo.m129537a().m129534a();
        }
        C32029fz.m129796a((Context) this);
        this.f123846a.m129662d();
        if (C31889au.m128680a((Context) this)) {
            if (m130693c() && m130662f()) {
                m130650b(false);
            }
            if (!m130693c() && !m130694d()) {
                this.f123858a.m131058a(1);
                m130678a(new C32129e());
            }
            C31951db.m129142a(this).m129150a();
        } else {
            m130678a(new C32131g(2, null));
        }
        m130659e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m130659e() {
        if (!m130687a()) {
            C31975dz.m129459a();
        } else {
            if (C31975dz.m129463a()) {
                return;
            }
            C31975dz.m129462a(true);
        }
    }

    /* renamed from: f */
    private boolean m130662f() {
        if (SystemClock.elapsedRealtime() - this.f123843a < 30000) {
            return false;
        }
        return C31889au.m128683c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m130664g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* renamed from: h */
    private void m130665h() {
    }

    /* renamed from: i */
    private boolean m130668i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && m130669j() && !C32084i.m130525b((Context) this) && !C32084i.m130519a(getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:4)(1:5)|6|(2:12|(3:14|(1:16)(1:17)|18)(10:19|20|(1:22)|23|(1:25)|36|26|(1:28)|32|(2:34|35)(1:38)))(1:10)|11|20|(0)|23|(0)|36|26|(0)|32|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ed, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ee, code lost:
    
        com.xiaomi.channel.commonutils.logger.AbstractC31818b.m128231a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7 A[Catch: Exception -> 0x00ed, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ed, blocks: (B:26:0x00e1, B:28:0x00e7), top: B:36:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m130652c() {
        String str;
        C31929cg.m128947a().m128974d();
        C32199m.m131014a(getApplicationContext()).m131034a();
        C32173b c32173bM130927a = C32173b.m130927a(getApplicationContext());
        String strM130930a = c32173bM130927a.m130930a();
        AbstractC31818b.m128228a("XMPushService", "region of cache is " + strM130930a);
        String strName = "";
        if (TextUtils.isEmpty(strM130930a)) {
            String strM130647b = m130647b();
            str = strM130647b;
            strM130930a = C32097j.m130555a(strM130647b).name();
        } else {
            str = "";
        }
        boolean zIsEmpty = TextUtils.isEmpty(strM130930a);
        String str2 = C27341e.f103034e;
        if (!zIsEmpty && EnumC32101n.China.name().equals(strM130930a)) {
            c32173bM130927a.m130931a(strM130930a, true);
            c32173bM130927a.m130933b(C27341e.f103034e, true);
        } else {
            if (TextUtils.isEmpty(strM130930a)) {
                strM130930a = EnumC32101n.China.name();
                AbstractC31818b.m128230a("XMPushService", "after check, appRegion is ", strM130930a, ", countryCode=", str);
                if (EnumC32101n.China.name().equals(strM130930a)) {
                    C32005fb.m129666a("cn.app.chat.xiaomi.net");
                }
                m130639a(strM130930a);
                if (m130666h()) {
                    AbstractC31818b.m128228a("XMPushService", "-->postOnCreate(): try trigger connect now");
                    final AbstractC32134j abstractC32134j = new AbstractC32134j(11) { // from class: com.xiaomi.push.service.XMPushService.13
                        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                        /* renamed from: a */
                        public void mo129525a() {
                            C32210w.m131173a(XMPushService.this);
                            if (C31889au.m128680a((Context) XMPushService.this)) {
                                XMPushService.this.m130684a(true);
                            }
                        }

                        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                        /* renamed from: a */
                        public String mo129524a() {
                            return "prepare the mi push account.";
                        }
                    };
                    m130678a(abstractC32134j);
                    C32203q.m131105a(new C32203q.a() { // from class: com.xiaomi.push.service.XMPushService.14
                        @Override // com.xiaomi.push.service.C32203q.a
                        /* renamed from: a */
                        public void mo130696a() {
                            XMPushService.this.m130678a(abstractC32134j);
                        }
                    });
                }
                if (C32106r.m130600a()) {
                    this.f123857a.m130990a(this);
                }
                if ("com.xiaomi.xmsf".equals(getPackageName())) {
                    return;
                }
                C32030g.m129814a((Context) this, getApplicationInfo(), true);
                return;
            }
            if ("com.xiaomi.xmsf".equals(getPackageName())) {
                str2 = "";
            } else {
                strName = EnumC32101n.China.name();
            }
            c32173bM130927a.m130931a(strName, true);
            c32173bM130927a.m130933b(str2, true);
            strM130930a = strName;
        }
        str = str2;
        AbstractC31818b.m128230a("XMPushService", "after check, appRegion is ", strM130930a, ", countryCode=", str);
        if (EnumC32101n.China.name().equals(strM130930a)) {
        }
        m130639a(strM130930a);
        if (m130666h()) {
        }
        if (C32106r.m130600a()) {
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
        }
    }

    /* renamed from: h */
    private boolean m130666h() {
        boolean zEquals;
        String packageName = getPackageName();
        if ("com.xiaomi.xmsf".equals(packageName)) {
            AbstractC31818b.m128227a("current sdk expect region is cn");
            zEquals = EnumC32101n.China.name().equals(C32173b.m130927a(getApplicationContext()).m130930a());
        } else {
            zEquals = !C32204r.m131107a(this).m131111b(packageName);
        }
        if (!zEquals) {
            AbstractC31818b.m128230a("XMPushService", "-->isPushEnabled(): isEnabled=", Boolean.valueOf(zEquals), ", package=", packageName, ", region=", C32173b.m130927a(getApplicationContext()).m130930a());
        }
        return zEquals;
    }

    /* renamed from: j */
    private boolean m130669j() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i11 = this.f123842a;
        int i12 = this.f123864b;
        if (i11 > i12) {
            if (iIntValue >= i11 || iIntValue < i12) {
                return true;
            }
        } else if (i11 < i12 && iIntValue >= i11 && iIntValue < i12) {
            return true;
        }
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f123845a.getBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C32130f c32130f = this.f123851a;
        if (c32130f != null) {
            m130635a(c32130f);
            this.f123851a = null;
        }
        Object obj = this.f123860a;
        if (obj != null) {
            C31889au.m128679a(this, obj);
            this.f123860a = null;
        }
        C32144t c32144t = this.f123854a;
        if (c32144t != null) {
            m130635a(c32144t);
            this.f123854a = null;
        }
        C32135k c32135k = this.f123852a;
        if (c32135k != null) {
            m130635a(c32135k);
            this.f123852a = null;
        }
        C32142r c32142r = this.f123853a;
        if (c32142r != null) {
            m130635a(c32142r);
            this.f123853a = null;
        }
        C32125a c32125a = this.f123850a;
        if (c32125a != null) {
            m130635a(c32125a);
            this.f123850a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f123844a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f123844a);
            } catch (Throwable th2) {
                AbstractC31818b.m128241d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f123862a.clear();
        this.f123858a.m131064b();
        m130678a(new AbstractC32134j(2) { // from class: com.xiaomi.push.service.XMPushService.4
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                if (XMPushService.this.f123847a != null) {
                    XMPushService.this.f123847a.mo129654b(15, (Exception) null);
                    XMPushService.this.f123847a = null;
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "disconnect for service destroy.";
            }
        });
        m130678a(new C32136l());
        C32159am.m130833a().m130847b();
        C32159am.m130833a().m130842a(this, 15);
        C32159am.m130833a().m130840a();
        this.f123846a.m129655b(this);
        C32170ax.m130899a().m130909a();
        C31975dz.m129459a();
        m130667i();
        C31936cn.m129008b(this, this.f123846a);
        C31942ct.m129070b(this, this.f123846a);
        super.onDestroy();
        AbstractC31818b.m128227a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            AbstractC31818b.m128241d("onStart() with intent NULL");
        } else {
            try {
                String stringExtra = intent.getStringExtra(AbstractC32160an.f124043v);
                String stringExtra2 = intent.getStringExtra(AbstractC32160an.f124009F);
                String stringExtra3 = intent.getStringExtra("mipush_app_package");
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || "miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                    AbstractC31818b.m128228a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s, intent = %s", intent.getAction(), stringExtra, stringExtra2, stringExtra3, C32097j.m130557a(intent)));
                } else {
                    AbstractC31818b.m128228a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), stringExtra, stringExtra2, stringExtra3));
                }
            } catch (Throwable th2) {
                AbstractC31818b.m128241d("onStart() cause error: " + th2.getMessage());
                return;
            }
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f123858a.m131062a()) {
                    AbstractC31818b.m128241d("ERROR, the job controller is blocked.");
                    C32159am.m130833a().m130842a(this, 14);
                    stopSelf();
                } else {
                    m130678a(new C32133i(intent));
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                m130678a(new C32133i(intent));
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            AbstractC31818b.m128239c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    /* renamed from: b */
    private String m130647b() {
        String strM130634a;
        C31875ag.m128607a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        int i11 = 0;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            C32162ap c32162apM130867a = C32162ap.m130867a(this);
            String strM130634a2 = null;
            while (true) {
                if (!TextUtils.isEmpty(strM130634a2) && c32162apM130867a.m130868a() != 0) {
                    strM130634a = m130634a();
                    break;
                }
                if (TextUtils.isEmpty(strM130634a2)) {
                    strM130634a2 = m130634a();
                }
                try {
                    synchronized (obj) {
                        if (i11 < 30) {
                            try {
                                obj.wait(1000L);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } else {
                            obj.wait(30000L);
                        }
                    }
                } catch (InterruptedException unused) {
                }
                i11++;
            }
        } else {
            strM130634a = C27341e.f103034e;
        }
        AbstractC31818b.m128227a("wait coutrycode :" + strM130634a + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " , count = " + i11);
        return strM130634a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m130661f() {
        AbstractC32004fa abstractC32004fa = this.f123847a;
        if (abstractC32004fa != null && abstractC32004fa.m129659b()) {
            AbstractC31818b.m128241d("try to connect while connecting.");
            return;
        }
        AbstractC32004fa abstractC32004fa2 = this.f123847a;
        if (abstractC32004fa2 != null && abstractC32004fa2.m129661c()) {
            AbstractC31818b.m128241d("try to connect while is connected.");
            return;
        }
        this.f123848a.m129673b(C31889au.m128670a((Context) this));
        m130663g();
        if (this.f123847a == null) {
            C32159am.m130833a().m130841a(this);
            m130656c(false);
        }
    }

    /* renamed from: g */
    private void m130663g() {
        try {
            this.f123846a.m129648a(this.f123849a, new InterfaceC32014fk() { // from class: com.xiaomi.push.service.XMPushService.5
                @Override // com.xiaomi.push.InterfaceC32014fk
                /* renamed from: a */
                public boolean mo128999a(AbstractC32018fo abstractC32018fo) {
                    return true;
                }
            });
            this.f123846a.m129692e();
            this.f123847a = this.f123846a;
        } catch (C32012fi e11) {
            AbstractC31818b.m128229a("fail to create Slim connection", e11);
            this.f123846a.mo129654b(3, e11);
        }
    }

    /* renamed from: i */
    private void m130667i() {
        synchronized (this.f123861a) {
            this.f123861a.clear();
        }
    }

    /* renamed from: k */
    private boolean m130670k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return C32154ah.m130805a(this).m130817a(EnumC32041gk.ForegroundServiceSwitch.m129895a(), false);
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        super.onCreate();
        AbstractC31818b.m128224a(getApplicationContext());
        C32106r.m130599a((Context) this);
        C32202p c32202pM131097a = C32203q.m131097a((Context) this);
        if (c32202pM131097a != null) {
            C32218x.m131258a(c32202pM131097a.f124176a);
        }
        if (C32097j.m130562a(getApplicationContext())) {
            HandlerThread handlerThread = new HandlerThread("hb-alarm");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f123850a = new C32125a();
            C32100m.m130583a(this, this.f123850a, new IntentFilter(AbstractC32160an.f124038q), "com.xiaomi.xmsf.permission.MIPUSH_RECEIVE", handler, 4);
            f123841b = true;
            handler.post(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.7
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        PackageManager packageManager = XMPushService.this.getApplicationContext().getPackageManager();
                        ComponentName componentName = new ComponentName(XMPushService.this.getApplicationContext(), "com.xiaomi.push.service.receivers.PingReceiver");
                        if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                        }
                    } catch (Throwable th2) {
                        AbstractC31818b.m128227a("[Alarm] disable ping receiver may be failure. " + th2);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        this.f123845a = new Messenger(new Handler() { // from class: com.xiaomi.push.service.XMPushService.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                if (message != null) {
                    try {
                        int i11 = message.what;
                        if (i11 != 17) {
                            if (i11 == 18) {
                                Message messageObtain = Message.obtain((Handler) null, 0);
                                messageObtain.what = 18;
                                Bundle bundle = new Bundle();
                                bundle.putString("xmsf_region", C32173b.m130927a(XMPushService.this.getApplicationContext()).m130930a());
                                messageObtain.setData(bundle);
                                message.replyTo.send(messageObtain);
                            }
                        } else {
                            Object obj = message.obj;
                            if (obj != null) {
                                XMPushService.this.onStart((Intent) obj, 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        C32161ao.m130865a(this);
        C32005fb c32005fb = new C32005fb(null, 5222, "xiaomi.com", null) { // from class: com.xiaomi.push.service.XMPushService.9
            @Override // com.xiaomi.push.C32005fb
            /* renamed from: a */
            public byte[] mo129671a() {
                try {
                    C31965dp.b bVar = new C31965dp.b();
                    bVar.m129255a(C32170ax.m130899a().m130907a());
                    return bVar.m129471a();
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("getOBBString err: " + e11.toString());
                    return null;
                }
            }
        };
        this.f123848a = c32005fb;
        c32005fb.m129669a(true);
        this.f123846a = new C32001ey(this, this.f123848a);
        this.f123857a = m130673a();
        C31975dz.m129460a(this);
        this.f123846a.m129646a(this);
        this.f123855a = new C32157ak(this);
        this.f123856a = new C32165as(this);
        new C32191i().m130998a();
        C31991eo.m129538a().m129544a(this);
        this.f123858a = new C32200n("Connection Controller Thread");
        C32159am c32159amM130833a = C32159am.m130833a();
        c32159amM130833a.m130847b();
        c32159amM130833a.m130843a(new C32159am.a() { // from class: com.xiaomi.push.service.XMPushService.10
            @Override // com.xiaomi.push.service.C32159am.a
            /* renamed from: a */
            public void mo130695a() {
                XMPushService.this.m130659e();
                if (C32159am.m130833a().m130835a() <= 0) {
                    XMPushService xMPushService = XMPushService.this;
                    xMPushService.m130678a(xMPushService.new C32131g(12, null));
                }
            }
        });
        if (m130670k()) {
            m130665h();
        }
        C32034gd.m129842a(this).m129845a(new C32201o(this), "UPLOADER_PUSH_CHANNEL");
        m130680a(new C32031ga(this));
        m130680a(new C32178bd(this));
        if (C32097j.m130562a((Context) this)) {
            m130680a(new C32158al());
            if (C32084i.m130518a()) {
                m130680a(new InterfaceC32138n() { // from class: com.xiaomi.push.service.XMPushService.11
                    @Override // com.xiaomi.push.service.XMPushService.InterfaceC32138n
                    /* renamed from: a */
                    public void mo129831a() {
                        RunnableC31903bh.m128786a(XMPushService.this.getApplicationContext());
                    }
                });
            }
        }
        m130678a(new C32132h());
        this.f123862a.add(C32171ay.m130914a(this));
        if (m130666h()) {
            this.f123851a = new C32130f();
            C32100m.m130582a(this, this.f123851a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), (String) null, (Handler) null);
            this.f123860a = C31889au.m128669a((Context) this);
        }
        if (C32097j.m130562a(getApplicationContext())) {
            this.f123854a = new C32144t();
            C32100m.m130583a(this, this.f123854a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null, 2);
            C32135k c32135k = new C32135k();
            this.f123852a = c32135k;
            C32100m.m130583a(this, c32135k, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null, 2);
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor != null) {
                this.f123844a = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.push.service.XMPushService.12
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z11) {
                        super.onChange(z11);
                        boolean zM130664g = XMPushService.this.m130664g();
                        AbstractC31818b.m128227a("SuperPowerMode:" + zM130664g);
                        XMPushService.this.m130659e();
                        if (zM130664g) {
                            XMPushService xMPushService = XMPushService.this;
                            xMPushService.m130678a(xMPushService.new C32131g(24, null));
                        } else {
                            XMPushService.this.m130684a(true);
                        }
                    }
                };
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f123844a);
                } catch (Throwable th2) {
                    AbstractC31818b.m128241d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] iArrM130646a = m130646a();
            if (iArrM130646a != null) {
                this.f123853a = new C32142r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                C32100m.m130582a(this, this.f123853a, intentFilter, (String) null, (Handler) null);
                this.f123842a = iArrM130646a[0];
                this.f123864b = iArrM130646a[1];
                AbstractC31818b.m128227a("falldown initialized: " + this.f123842a + "," + this.f123864b);
            }
        }
        C31936cn.m129003a(this, this.f123846a);
        C31942ct.m129066a(this, this.f123846a);
        String str = "";
        if (c32202pM131097a != null) {
            try {
                if (!TextUtils.isEmpty(c32202pM131097a.f124177a) && (strArrSplit = c32202pM131097a.f124177a.split("@")) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        C31946cx.m129124a(this);
        AbstractC31818b.m128243e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + C32030g.m129806a(getApplicationContext(), getPackageName()) + ", uuid=" + str);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        onStart(intent, i12);
        if (C32097j.m130562a((Context) this)) {
            return 1;
        }
        return 2;
    }

    /* renamed from: e */
    public static boolean m130660e() {
        return f123841b;
    }

    /* renamed from: a */
    public int m130671a() {
        if (this.f123865c < 0) {
            this.f123865c = C32030g.m129806a((Context) this, "com.xiaomi.xmsf");
        }
        return this.f123865c;
    }

    /* renamed from: a */
    private int[] m130646a() {
        String[] strArrSplit;
        String strM130812a = C32154ah.m130805a(getApplicationContext()).m130812a(EnumC32041gk.FallDownTimeRange.m129895a(), "");
        if (!TextUtils.isEmpty(strM130812a) && (strArrSplit = strM130812a.split(",")) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                iArr[1] = iIntValue;
                int i11 = iArr[0];
                if (i11 >= 0 && i11 <= 23 && iIntValue >= 0 && iIntValue <= 23 && i11 != iIntValue) {
                    return iArr;
                }
            } catch (NumberFormatException e11) {
                AbstractC31818b.m128241d("parse falldown time range failure: " + e11);
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m130650b(boolean z11) {
        this.f123843a = SystemClock.elapsedRealtime();
        if (!m130693c()) {
            m130684a(true);
        } else if (C31889au.m128680a((Context) this)) {
            m130654c(new C32139o(z11));
        } else {
            m130654c(new C32131g(17, null));
            m130684a(true);
        }
    }

    /* renamed from: a */
    private String m130634a() {
        String strM130559a = C32097j.m130559a("ro.miui.region");
        return TextUtils.isEmpty(strM130559a) ? C32097j.m130559a("ro.product.locale.region") : strM130559a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c3  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m130648b(Intent intent) throws NumberFormatException {
        long j11;
        C31994er c31994erM129561a;
        String stringExtra = intent.getStringExtra(AbstractC32160an.f124009F);
        String stringExtra2 = intent.getStringExtra(AbstractC32160an.f124013J);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        C32159am c32159amM130833a = C32159am.m130833a();
        if (bundleExtra != null) {
            C32017fn c32017fn = (C32017fn) m130630a(new C32017fn(bundleExtra), stringExtra, stringExtra2);
            if (c32017fn == null) {
                return;
            } else {
                c31994erM129561a = C31994er.m129561a(c32017fn, c32159amM130833a.m130836a(c32017fn.m129746k(), c32017fn.m129750m()).f123987h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j11 = Long.parseLong(intent.getStringExtra(AbstractC32160an.f124040s));
                } catch (NumberFormatException unused) {
                    j11 = 0;
                }
                String stringExtra3 = intent.getStringExtra(AbstractC32160an.f124041t);
                String stringExtra4 = intent.getStringExtra(AbstractC32160an.f124042u);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                C32159am.b bVarM130836a = c32159amM130833a.m130836a(stringExtra5, String.valueOf(j11));
                if (bVarM130836a != null) {
                    C31994er c31994er = new C31994er();
                    try {
                        c31994er.m129569a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    c31994er.m129573a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    c31994er.m129571a(j11, stringExtra3, stringExtra4);
                    c31994er.m129572a(intent.getStringExtra("ext_pkt_id"));
                    c31994er.m129575a(byteArrayExtra, bVarM130836a.f123987h);
                    AbstractC31818b.m128227a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    c31994erM129561a = c31994er;
                } else {
                    c31994erM129561a = null;
                }
            }
        }
        if (c31994erM129561a != null) {
            m130654c(new C32169aw(this, c31994erM129561a));
        }
    }

    /* renamed from: a */
    private static void m130639a(String str) {
        if (EnumC32101n.China.name().equals(str)) {
            C31929cg.m128953a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            C31929cg.m128953a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            C31929cg.m128953a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            C31929cg.m128953a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            C31929cg.m128953a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            C31929cg.m128953a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            C31929cg.m128953a("resolver.msg.xiaomi.net", "111.202.1.252:443");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m130658d(Intent intent) throws PackageManager.NameNotFoundException, NumberFormatException {
        int i11;
        String strM128758b;
        int intExtra;
        SharedPreferences sharedPreferences;
        C32159am c32159amM130833a = C32159am.m130833a();
        boolean z11 = true;
        boolean z12 = false;
        if (!AbstractC32160an.f124025d.equalsIgnoreCase(intent.getAction()) && !AbstractC32160an.f124031j.equalsIgnoreCase(intent.getAction())) {
            if (AbstractC32160an.f124030i.equalsIgnoreCase(intent.getAction())) {
                String stringExtra = intent.getStringExtra(AbstractC32160an.f124009F);
                String stringExtra2 = intent.getStringExtra(AbstractC32160an.f124043v);
                String stringExtra3 = intent.getStringExtra(AbstractC32160an.f124040s);
                AbstractC31818b.m128227a("Service called close channel chid = " + stringExtra2 + " res = " + C32159am.b.m130850a(stringExtra3));
                if (TextUtils.isEmpty(stringExtra2)) {
                    Iterator<String> it = c32159amM130833a.m130839a(stringExtra).iterator();
                    while (it.hasNext()) {
                        m130640a(it.next(), 2);
                    }
                    return;
                } else if (TextUtils.isEmpty(stringExtra3)) {
                    m130640a(stringExtra2, 2);
                    return;
                } else {
                    m130682a(stringExtra2, stringExtra3, 2, null, null);
                    return;
                }
            }
            if (AbstractC32160an.f124026e.equalsIgnoreCase(intent.getAction())) {
                m130648b(intent);
                return;
            }
            if (AbstractC32160an.f124028g.equalsIgnoreCase(intent.getAction())) {
                m130653c(intent);
                return;
            }
            if (AbstractC32160an.f124027f.equalsIgnoreCase(intent.getAction())) {
                AbstractC32018fo abstractC32018foM130630a = m130630a(new C32016fm(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC32160an.f124009F), intent.getStringExtra(AbstractC32160an.f124013J));
                if (abstractC32018foM130630a != null) {
                    m130654c(new C32169aw(this, C31994er.m129561a(abstractC32018foM130630a, c32159amM130833a.m130836a(abstractC32018foM130630a.m129746k(), abstractC32018foM130630a.m129750m()).f123987h)));
                    return;
                }
                return;
            }
            if (AbstractC32160an.f124029h.equalsIgnoreCase(intent.getAction())) {
                AbstractC32018fo abstractC32018foM130630a2 = m130630a(new C32020fq(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC32160an.f124009F), intent.getStringExtra(AbstractC32160an.f124013J));
                if (abstractC32018foM130630a2 != null) {
                    m130654c(new C32169aw(this, C31994er.m129561a(abstractC32018foM130630a2, c32159amM130833a.m130836a(abstractC32018foM130630a2.m129746k(), abstractC32018foM130630a2.m129750m()).f123987h)));
                    return;
                }
                return;
            }
            if (AbstractC32160an.f124032k.equals(intent.getAction())) {
                String stringExtra4 = intent.getStringExtra(AbstractC32160an.f124043v);
                String stringExtra5 = intent.getStringExtra(AbstractC32160an.f124040s);
                if (stringExtra4 != null) {
                    AbstractC31818b.m128227a("request reset connection from chid = " + stringExtra4);
                    C32159am.b bVarM130836a = C32159am.m130833a().m130836a(stringExtra4, stringExtra5);
                    if (bVarM130836a != null && bVarM130836a.f123987h.equals(intent.getStringExtra(AbstractC32160an.f124005B)) && bVarM130836a.f123974a == C32159am.c.binded) {
                        AbstractC32004fa abstractC32004faM130672a = m130672a();
                        if (abstractC32004faM130672a == null || !abstractC32004faM130672a.m129650a(SystemClock.elapsedRealtime() - 15000)) {
                            m130654c(new C32141q());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            String string = null;
            string = null;
            bVarM130836a = null;
            C32159am.b bVarM130836a2 = null;
            if (AbstractC32160an.f124033l.equals(intent.getAction())) {
                String stringExtra6 = intent.getStringExtra(AbstractC32160an.f124009F);
                List<String> listM130839a = c32159amM130833a.m130839a(stringExtra6);
                if (listM130839a.isEmpty()) {
                    AbstractC31818b.m128227a("open channel should be called first before update info, pkg=" + stringExtra6);
                    return;
                }
                String stringExtra7 = intent.getStringExtra(AbstractC32160an.f124043v);
                String stringExtra8 = intent.getStringExtra(AbstractC32160an.f124040s);
                if (TextUtils.isEmpty(stringExtra7)) {
                    stringExtra7 = listM130839a.get(0);
                }
                if (TextUtils.isEmpty(stringExtra8)) {
                    Collection<C32159am.b> collectionM130838a = c32159amM130833a.m130838a(stringExtra7);
                    if (collectionM130838a != null && !collectionM130838a.isEmpty()) {
                        bVarM130836a2 = collectionM130838a.iterator().next();
                    }
                } else {
                    bVarM130836a2 = c32159amM130833a.m130836a(stringExtra7, stringExtra8);
                }
                if (bVarM130836a2 != null) {
                    if (intent.hasExtra(AbstractC32160an.f124007D)) {
                        bVarM130836a2.f123984e = intent.getStringExtra(AbstractC32160an.f124007D);
                    }
                    if (intent.hasExtra(AbstractC32160an.f124008E)) {
                        bVarM130836a2.f123985f = intent.getStringExtra(AbstractC32160an.f124008E);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!"android.intent.action.SCREEN_ON".equals(intent.getAction()) && !"android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                    if (C32162ap.m130867a(getApplicationContext()).m130870a() && C32162ap.m130867a(getApplicationContext()).m130868a() == 0) {
                        AbstractC31818b.m128227a("register without being provisioned. " + intent.getStringExtra("mipush_app_package"));
                        return;
                    }
                    final byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                    final String stringExtra9 = intent.getStringExtra("mipush_app_package");
                    boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                    final int intExtra2 = intent.getIntExtra("mipush_env_type", 1);
                    C32204r.m131107a(this).m131114d(stringExtra9);
                    if (booleanExtra && !"com.xiaomi.xmsf".equals(getPackageName())) {
                        m130654c(new AbstractC32134j(14) { // from class: com.xiaomi.push.service.XMPushService.2
                            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                            /* renamed from: a */
                            public void mo129525a() {
                                C32203q.m131102a((Context) XMPushService.this);
                                C32159am.m130833a().m130845a("5");
                                C32218x.m131258a(intExtra2);
                                XMPushService.this.f123848a.m129675c(C32005fb.m129665a());
                                AbstractC31818b.m128227a("clear account and start registration. " + stringExtra9);
                                XMPushService.this.m130685a(byteArrayExtra, stringExtra9);
                            }

                            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                            /* renamed from: a */
                            public String mo129524a() {
                                return "clear account cache.";
                            }
                        });
                        return;
                    } else {
                        m130685a(byteArrayExtra, stringExtra9);
                        return;
                    }
                }
                if (!"com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) && !"com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                    if (AbstractC32163aq.f124053a.equals(intent.getAction())) {
                        String stringExtra10 = intent.getStringExtra("uninstall_pkg_name");
                        if (stringExtra10 == null || TextUtils.isEmpty(stringExtra10.trim())) {
                            return;
                        }
                        try {
                            PackageInfo packageInfo = getPackageManager().getPackageInfo(stringExtra10, 0);
                            if (packageInfo == null || packageInfo.applicationInfo == null || !C32084i.m130520a((Context) this, packageInfo.packageName)) {
                                z11 = false;
                            } else {
                                AbstractC31818b.m128227a("dual space's app uninstalled " + stringExtra10);
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        if ("com.xiaomi.channel".equals(stringExtra10) && !C32159am.m130833a().m130838a("1").isEmpty() && z11) {
                            m130640a("1", 0);
                            AbstractC31818b.m128227a("close the miliao channel as the app is uninstalled.");
                            return;
                        }
                        SharedPreferences sharedPreferences2 = getSharedPreferences("pref_registered_pkg_names", 0);
                        String string2 = sharedPreferences2.getString(stringExtra10, null);
                        if (TextUtils.isEmpty(string2) || !z11) {
                            return;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                        editorEdit.remove(stringExtra10);
                        editorEdit.commit();
                        if (C32211x.m131226b((Context) this, stringExtra10)) {
                            C32211x.m131230c(this, stringExtra10);
                        }
                        C32211x.m131203a((Context) this, stringExtra10);
                        C32149ac.m130715a(getApplicationContext(), stringExtra10);
                        if (!m130693c() || string2 == null) {
                            return;
                        }
                        try {
                            C32210w.m131174a(this, C32210w.m131168a(stringExtra10, string2));
                            AbstractC31818b.m128227a("uninstall " + stringExtra10 + " msg sent");
                            return;
                        } catch (C32012fi e11) {
                            AbstractC31818b.m128241d("Fail to send Message: " + e11.getMessage());
                            m130676a(10, e11);
                            return;
                        }
                    }
                    if (AbstractC32163aq.f124054b.equals(intent.getAction())) {
                        String stringExtra11 = intent.getStringExtra("data_cleared_pkg_name");
                        if (TextUtils.isEmpty(stringExtra11)) {
                            return;
                        }
                        try {
                            sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                            if (sharedPreferences != null) {
                                try {
                                    string = sharedPreferences.getString(stringExtra11, null);
                                } catch (Throwable th2) {
                                    th = th2;
                                    AbstractC31818b.m128227a("Fail to get sp or appId : " + th);
                                    if (!TextUtils.isEmpty(string)) {
                                    }
                                    C32149ac.m130715a((Context) this, stringExtra11);
                                    if (C32097j.m130562a(getApplicationContext())) {
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sharedPreferences = null;
                        }
                        if (!TextUtils.isEmpty(string)) {
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.remove(stringExtra11);
                            editorEdit2.commit();
                            if (C32211x.m131226b((Context) this, stringExtra11)) {
                                C32211x.m131230c(this, stringExtra11);
                            }
                            C32211x.m131203a((Context) this, stringExtra11);
                            m130683a(stringExtra11, C32073hp.m130448a(C32210w.m131178b(stringExtra11, string)), true);
                        }
                        C32149ac.m130715a((Context) this, stringExtra11);
                        if (C32097j.m130562a(getApplicationContext())) {
                            return;
                        }
                        C32209v.m131156a(stringExtra11);
                        return;
                    }
                    if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                        String stringExtra12 = intent.getStringExtra(AbstractC32160an.f124009F);
                        int intExtra3 = intent.getIntExtra(AbstractC32160an.f124010G, -2);
                        if (TextUtils.isEmpty(stringExtra12)) {
                            return;
                        }
                        if (intExtra3 >= -1) {
                            C32211x.m131205a(this, stringExtra12, intExtra3, intent.getIntExtra(AbstractC32160an.f124011H, -1));
                            return;
                        } else {
                            C32211x.m131207a(this, stringExtra12, intent.getStringExtra(AbstractC32160an.f124015L), intent.getStringExtra(AbstractC32160an.f124016M));
                            return;
                        }
                    }
                    if ("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION".equals(intent.getAction())) {
                        String stringExtra13 = intent.getStringExtra(AbstractC32160an.f124009F);
                        if (TextUtils.isEmpty(stringExtra13)) {
                            return;
                        }
                        C32211x.m131223b((Context) this, stringExtra13);
                        return;
                    }
                    if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                        String stringExtra14 = intent.getStringExtra(AbstractC32160an.f124009F);
                        String stringExtra15 = intent.getStringExtra(AbstractC32160an.f124014K);
                        if (intent.hasExtra(AbstractC32160an.f124012I)) {
                            intExtra = intent.getIntExtra(AbstractC32160an.f124012I, 0);
                            strM128758b = C31896ba.m128758b(stringExtra14 + intExtra);
                        } else {
                            strM128758b = C31896ba.m128758b(stringExtra14);
                            intExtra = 0;
                            z12 = true;
                        }
                        if (TextUtils.isEmpty(stringExtra14) || !TextUtils.equals(stringExtra15, strM128758b)) {
                            AbstractC31818b.m128241d("invalid notification for " + stringExtra14);
                            return;
                        }
                        if (z12) {
                            C32211x.m131230c(this, stringExtra14);
                            return;
                        } else {
                            C32211x.m131224b(this, stringExtra14, intExtra);
                            return;
                        }
                    }
                    if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                        String stringExtra16 = intent.getStringExtra("mipush_app_package");
                        if (!TextUtils.isEmpty(stringExtra16)) {
                            C32204r.m131107a(this).m131110b(stringExtra16);
                        }
                        if ("com.xiaomi.xmsf".equals(getPackageName())) {
                            return;
                        }
                        m130676a(19, (Exception) null);
                        m130659e();
                        stopSelf();
                        return;
                    }
                    if (!"com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) && !"com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                        if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                            String stringExtra17 = intent.getStringExtra("mipush_app_package");
                            byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                            C32040gj c32040gj = new C32040gj();
                            try {
                                C32073hp.m130447a(c32040gj, byteArrayExtra2);
                                C32034gd.m129842a(this).m129846a(c32040gj, stringExtra17);
                                return;
                            } catch (C32078hu e12) {
                                AbstractC31818b.m128231a(e12);
                                return;
                            }
                        }
                        if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                            AbstractC31818b.m128227a("[Alarm] Service called on timer");
                            if (m130668i()) {
                                if (C31975dz.m129463a()) {
                                    AbstractC31818b.m128227a("enter falldown mode, stop alarm");
                                    C31975dz.m129459a();
                                }
                            } else {
                                C31975dz.m129462a(false);
                                if (m130662f()) {
                                    m130650b(false);
                                }
                            }
                            C32125a c32125a = this.f123850a;
                            if (c32125a != null) {
                                c32125a.m130697a();
                                return;
                            }
                            return;
                        }
                        if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                            AbstractC31818b.m128227a("Service called on check alive.");
                            if (m130662f()) {
                                m130650b(false);
                                return;
                            }
                            return;
                        }
                        if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                            AbstractC31818b.m128227a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                            C31975dz.m129461a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                            return;
                        }
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            m130657d();
                            return;
                        }
                        if ("miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                            m130636a(intent);
                            return;
                        }
                        if ("com.xiaomi.xmsf.USE_INTELLIGENT_HB".equals(intent.getAction())) {
                            if (intent.getExtras() == null || (i11 = intent.getExtras().getInt("effectivePeriod", 0)) <= 0 || i11 > 604800) {
                                return;
                            }
                            C32199m.m131014a(getApplicationContext()).m131035a(i11);
                            return;
                        }
                        if ("action_cr_config".equals(intent.getAction())) {
                            boolean booleanExtra2 = intent.getBooleanExtra("action_cr_event_switch", false);
                            long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                            boolean booleanExtra3 = intent.getBooleanExtra("action_cr_perf_switch", false);
                            long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                            boolean booleanExtra4 = intent.getBooleanExtra("action_cr_event_en", true);
                            long longExtra3 = intent.getLongExtra("action_cr_max_file_size", 1048576L);
                            Config configBuild = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra2).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra3).setPerfUploadFrequency(longExtra2).setAESKey(C31907bl.m128799a(getApplicationContext())).setEventEncrypted(booleanExtra4).setMaxFileLength(longExtra3).build(getApplicationContext());
                            if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                                return;
                            }
                            C31968ds.m129405a(getApplicationContext(), configBuild);
                            return;
                        }
                        if (AbstractC32160an.f124035n.equals(intent.getAction())) {
                            C32197l.m131008a(getApplicationContext(), intent);
                            return;
                        } else {
                            if (AbstractC32160an.f124036o.equals(intent.getAction())) {
                                String stringExtra18 = intent.getStringExtra("ext_downward_pkt_id");
                                if (TextUtils.isEmpty(stringExtra18)) {
                                    return;
                                }
                                C32166at.m130884a().m130889b(stringExtra18, intent.getLongExtra("ext_app_receive_time", 0L));
                                return;
                            }
                            return;
                        }
                    }
                    String stringExtra19 = intent.getStringExtra("mipush_app_package");
                    byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                    String stringExtra20 = intent.getStringExtra("mipush_app_id");
                    String stringExtra21 = intent.getStringExtra("mipush_app_token");
                    if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                        C32204r.m131107a(this).m131112c(stringExtra19);
                    }
                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                        C32204r.m131107a(this).m131115e(stringExtra19);
                        C32204r.m131107a(this).m131116f(stringExtra19);
                    }
                    if (byteArrayExtra3 == null) {
                        C32207t.m131121a(this, stringExtra19, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                        return;
                    }
                    C32207t.m131125b(stringExtra19, byteArrayExtra3);
                    m130678a(new C32206s(this, stringExtra19, stringExtra20, stringExtra21, byteArrayExtra3));
                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                        if (this.f123851a == null) {
                            this.f123851a = new C32130f();
                            C32100m.m130582a(this, this.f123851a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), (String) null, (Handler) null);
                        }
                        if (this.f123860a == null) {
                            this.f123860a = C31889au.m128669a((Context) this);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String stringExtra22 = intent.getStringExtra("mipush_app_package");
                byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                boolean booleanExtra5 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                if (C32195k.m131005a(byteArrayExtra4, stringExtra22)) {
                    AbstractC31818b.m128227a("duplicate msg from: " + String.valueOf(stringExtra22));
                    return;
                }
                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                    C32204r.m131107a(this).m131108a(stringExtra22);
                    if (C32097j.m130562a(getApplicationContext())) {
                        C32209v.m131156a(stringExtra22);
                    }
                }
                m130683a(stringExtra22, byteArrayExtra4, booleanExtra5);
                return;
            }
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                if (m130668i()) {
                    return;
                }
                AbstractC31818b.m128227a("exit falldown mode, activate alarm.");
                m130659e();
                if (m130693c() || m130694d()) {
                    return;
                }
                m130684a(true);
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && m130668i() && C31975dz.m129463a()) {
                AbstractC31818b.m128227a("enter falldown mode, stop alarm.");
                C31975dz.m129459a();
                return;
            }
            return;
        }
        String stringExtra23 = intent.getStringExtra(AbstractC32160an.f124043v);
        if (TextUtils.isEmpty(intent.getStringExtra(AbstractC32160an.f124005B))) {
            AbstractC31818b.m128227a("security is empty. ignore.");
            return;
        }
        if (!TextUtils.isEmpty(stringExtra23)) {
            boolean zM130645a = m130645a(stringExtra23, intent);
            C32159am.b bVarM130632a = m130632a(stringExtra23, intent);
            if (!C31889au.m128682b(this)) {
                this.f123857a.m130993a(this, bVarM130632a, false, 2, null);
                return;
            }
            if (m130693c()) {
                C32159am.c cVar = bVarM130632a.f123974a;
                if (cVar == C32159am.c.unbind) {
                    m130654c(new C32126b(bVarM130632a));
                    return;
                }
                if (zM130645a) {
                    m130654c(new C32140p(bVarM130632a));
                    return;
                } else if (cVar == C32159am.c.binding) {
                    AbstractC31818b.m128227a(String.format("the client is binding. %1$s %2$s.", bVarM130632a.f123986g, C32159am.b.m130850a(bVarM130632a.f123980b)));
                    return;
                } else {
                    if (cVar == C32159am.c.binded) {
                        this.f123857a.m130993a(this, bVarM130632a, true, 0, null);
                        return;
                    }
                    return;
                }
            }
            m130684a(true);
            return;
        }
        AbstractC31818b.m128241d("channel id is empty, do nothing!");
    }

    /* renamed from: c */
    private void m130653c(Intent intent) {
        String stringExtra = intent.getStringExtra(AbstractC32160an.f124009F);
        String stringExtra2 = intent.getStringExtra(AbstractC32160an.f124013J);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        C32017fn[] c32017fnArr = new C32017fn[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i11 = 0; i11 < parcelableArrayExtra.length; i11++) {
            C32017fn c32017fn = new C32017fn((Bundle) parcelableArrayExtra[i11]);
            c32017fnArr[i11] = c32017fn;
            C32017fn c32017fn2 = (C32017fn) m130630a(c32017fn, stringExtra, stringExtra2);
            c32017fnArr[i11] = c32017fn2;
            if (c32017fn2 == null) {
                return;
            }
        }
        C32159am c32159amM130833a = C32159am.m130833a();
        C31994er[] c31994erArr = new C31994er[length];
        for (int i12 = 0; i12 < length; i12++) {
            C32017fn c32017fn3 = c32017fnArr[i12];
            c31994erArr[i12] = C31994er.m129561a(c32017fn3, c32159amM130833a.m130836a(c32017fn3.m129746k(), c32017fn3.m129750m()).f123987h);
        }
        m130654c(new C32179c(this, c31994erArr));
    }

    /* renamed from: a */
    private void m130636a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("digest");
        C32199m.m131014a(getApplicationContext()).m131037a(string);
        C31936cn.m129004a(this, string);
    }

    /* renamed from: a */
    public void m130674a() {
        if (SystemClock.elapsedRealtime() - this.f123843a >= C32010fg.m129677a() && C31889au.m128683c(this)) {
            m130650b(true);
        }
    }

    /* renamed from: a */
    public void m130683a(final String str, final byte[] bArr, boolean z11) {
        Collection<C32159am.b> collectionM130838a = C32159am.m130833a().m130838a("5");
        if (collectionM130838a.isEmpty()) {
            if (z11) {
                C32207t.m131125b(str, bArr);
            }
        } else if (collectionM130838a.iterator().next().f123974a == C32159am.c.binded) {
            m130678a(new AbstractC32134j(4) { // from class: com.xiaomi.push.service.XMPushService.3
                @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                /* renamed from: a */
                public void mo129525a() {
                    try {
                        C32210w.m131177a(XMPushService.this, str, bArr);
                    } catch (C32012fi e11) {
                        AbstractC31818b.m128231a(e11);
                        XMPushService.this.m130676a(10, e11);
                    }
                }

                @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
                /* renamed from: a */
                public String mo129524a() {
                    return "send mi push message";
                }
            });
        } else if (z11) {
            C32207t.m131125b(str, bArr);
        }
    }

    /* renamed from: c */
    private void m130654c(AbstractC32134j abstractC32134j) {
        this.f123858a.m131060a(abstractC32134j);
    }

    /* renamed from: c */
    private void m130656c(boolean z11) {
        try {
            if (C32106r.m130600a()) {
                if (z11) {
                    if (C32097j.m130562a((Context) this)) {
                        Intent intent = new Intent("miui.intent.action.NETWORK_CONNECTED");
                        intent.addFlags(1073741824);
                        sendBroadcast(intent);
                    }
                    for (InterfaceC32147aa interfaceC32147aa : (InterfaceC32147aa[]) this.f123862a.toArray(new InterfaceC32147aa[0])) {
                        interfaceC32147aa.mo130704a();
                    }
                    return;
                }
                if (C32097j.m130562a((Context) this)) {
                    Intent intent2 = new Intent("miui.intent.action.NETWORK_BLOCKED");
                    intent2.addFlags(1073741824);
                    sendBroadcast(intent2);
                }
            }
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
        }
    }

    /* renamed from: a */
    public void m130685a(byte[] bArr, String str) {
        if (bArr == null) {
            C32207t.m131121a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            AbstractC31818b.m128227a("register request without payload");
            return;
        }
        C32059hb c32059hb = new C32059hb();
        try {
            C32073hp.m130447a(c32059hb, bArr);
            if (c32059hb.f123421a == EnumC32036gf.Registration) {
                C32063hf c32063hf = new C32063hf();
                try {
                    C32073hp.m130447a(c32063hf, c32059hb.m130157a());
                    m130678a(new C32206s(this, c32059hb.m130160b(), c32063hf.m130231b(), c32063hf.m130236c(), bArr));
                    C31969dt.m129410a(getApplicationContext()).m129416a(c32059hb.m130160b(), "E100003", c32063hf.m130224a(), 6002, null);
                } catch (C32078hu e11) {
                    AbstractC31818b.m128241d("app register error. " + e11);
                    C32207t.m131121a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                C32207t.m131121a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                AbstractC31818b.m128227a("register request with invalid payload");
            }
        } catch (C32078hu e12) {
            AbstractC31818b.m128241d("app register fail. " + e12);
            C32207t.m131121a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    /* renamed from: b */
    public boolean m130692b() {
        try {
            Class<?> clsM130597a = C32106r.m130597a(this, "miui.os.Build");
            Field field = clsM130597a.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = clsM130597a.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = clsM130597a.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public C32189h m130689b() {
        return this.f123857a;
    }

    /* renamed from: b */
    public void m130691b(AbstractC32134j abstractC32134j) {
        this.f123858a.m131059a(abstractC32134j.f124154a, abstractC32134j);
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: b */
    public void mo129057b(AbstractC32004fa abstractC32004fa) {
        C31991eo.m129537a().mo129057b(abstractC32004fa);
        m130656c(true);
        this.f123856a.m130882a();
        if (!C31975dz.m129463a() && !m130668i()) {
            AbstractC31818b.m128227a("reconnection successful, reactivate alarm.");
            C31975dz.m129462a(true);
        }
        Iterator<C32159am.b> it = C32159am.m130833a().m130837a().iterator();
        while (it.hasNext()) {
            m130678a(new C32126b(it.next()));
        }
        if (this.f123863a || !C32097j.m130562a(getApplicationContext())) {
            return;
        }
        C31873ae.m128579a(getApplicationContext()).m128584a(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                XMPushService.this.f123863a = true;
                try {
                    AbstractC31818b.m128227a("try to trigger the wifi digest broadcast.");
                    Object systemService = XMPushService.this.getApplicationContext().getSystemService("MiuiWifiService");
                    if (systemService != null) {
                        C31891aw.m128712b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
                    }
                } catch (Throwable unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: c */
    public boolean m130693c() {
        AbstractC32004fa abstractC32004fa = this.f123847a;
        return abstractC32004fa != null && abstractC32004fa.m129661c();
    }

    /* renamed from: b */
    public void m130690b() {
        C32199m.m131014a(getApplicationContext()).m131041d();
        Iterator it = new ArrayList(this.f123861a).iterator();
        while (it.hasNext()) {
            ((InterfaceC32138n) it.next()).mo129831a();
        }
    }

    /* renamed from: a */
    private AbstractC32018fo m130630a(AbstractC32018fo abstractC32018fo, String str, String str2) {
        C32159am c32159amM130833a = C32159am.m130833a();
        List<String> listM130839a = c32159amM130833a.m130839a(str);
        if (listM130839a.isEmpty()) {
            AbstractC31818b.m128227a("open channel should be called first before sending a packet, pkg=" + str);
            return null;
        }
        abstractC32018fo.m129755o(str);
        String strM129746k = abstractC32018fo.m129746k();
        if (TextUtils.isEmpty(strM129746k)) {
            strM129746k = listM130839a.get(0);
            abstractC32018fo.m129749l(strM129746k);
        }
        C32159am.b bVarM130836a = c32159amM130833a.m130836a(strM129746k, abstractC32018fo.m129750m());
        if (!m130693c()) {
            AbstractC31818b.m128227a("drop a packet as the channel is not connected, chid=" + strM129746k);
            return null;
        }
        if (bVarM130836a != null && bVarM130836a.f123974a == C32159am.c.binded) {
            if (TextUtils.equals(str2, bVarM130836a.f123988i)) {
                return abstractC32018fo;
            }
            AbstractC31818b.m128227a("invalid session. " + str2);
            return null;
        }
        AbstractC31818b.m128227a("drop a packet as the channel is not opened, chid=" + strM129746k);
        return null;
    }

    /* renamed from: a */
    private boolean m130645a(String str, Intent intent) {
        C32159am.b bVarM130836a = C32159am.m130833a().m130836a(str, intent.getStringExtra(AbstractC32160an.f124040s));
        boolean z11 = false;
        if (bVarM130836a != null && str != null) {
            String stringExtra = intent.getStringExtra(AbstractC32160an.f124013J);
            String stringExtra2 = intent.getStringExtra(AbstractC32160an.f124005B);
            if (!TextUtils.isEmpty(bVarM130836a.f123988i) && !TextUtils.equals(stringExtra, bVarM130836a.f123988i)) {
                AbstractC31818b.m128227a("session changed. old session=" + bVarM130836a.f123988i + ", new session=" + stringExtra + " chid = " + str);
                z11 = true;
            }
            if (!stringExtra2.equals(bVarM130836a.f123987h)) {
                AbstractC31818b.m128227a("security changed. chid = " + str + " sechash = " + C31896ba.m128756a(stringExtra2));
                return true;
            }
        }
        return z11;
    }

    /* renamed from: a */
    private C32159am.b m130632a(String str, Intent intent) {
        C32159am.b bVarM130836a = C32159am.m130833a().m130836a(str, intent.getStringExtra(AbstractC32160an.f124040s));
        if (bVarM130836a == null) {
            bVarM130836a = new C32159am.b(this);
        }
        bVarM130836a.f123986g = intent.getStringExtra(AbstractC32160an.f124043v);
        bVarM130836a.f123980b = intent.getStringExtra(AbstractC32160an.f124040s);
        bVarM130836a.f123982c = intent.getStringExtra(AbstractC32160an.f124047z);
        bVarM130836a.f123976a = intent.getStringExtra(AbstractC32160an.f124009F);
        bVarM130836a.f123984e = intent.getStringExtra(AbstractC32160an.f124007D);
        bVarM130836a.f123985f = intent.getStringExtra(AbstractC32160an.f124008E);
        bVarM130836a.f123978a = intent.getBooleanExtra(AbstractC32160an.f124006C, false);
        bVarM130836a.f123987h = intent.getStringExtra(AbstractC32160an.f124005B);
        bVarM130836a.f123988i = intent.getStringExtra(AbstractC32160an.f124013J);
        bVarM130836a.f123983d = intent.getStringExtra(AbstractC32160an.f124004A);
        bVarM130836a.f123975a = this.f123857a;
        bVarM130836a.m130859a((Messenger) intent.getParcelableExtra(AbstractC32160an.f124017N));
        bVarM130836a.f123968a = getApplicationContext();
        C32159am.m130833a().m130844a(bVarM130836a);
        return bVarM130836a;
    }

    /* renamed from: a */
    public void m130682a(String str, String str2, int i11, String str3, String str4) {
        C32159am.b bVarM130836a = C32159am.m130833a().m130836a(str, str2);
        if (bVarM130836a != null) {
            m130678a(new C32143s(bVarM130836a, i11, str4, str3));
        }
        C32159am.m130833a().m130846a(str, str2);
    }

    /* renamed from: a */
    private void m130640a(String str, int i11) {
        int i12;
        Collection<C32159am.b> collectionM130838a = C32159am.m130833a().m130838a(str);
        if (collectionM130838a != null) {
            for (C32159am.b bVar : collectionM130838a) {
                if (bVar != null) {
                    i12 = i11;
                    m130678a(new C32143s(bVar, i12, null, null));
                } else {
                    i12 = i11;
                }
                i11 = i12;
            }
        }
        C32159am.m130833a().m130845a(str);
    }

    /* renamed from: a */
    public void m130678a(AbstractC32134j abstractC32134j) {
        m130679a(abstractC32134j, 0L);
    }

    /* renamed from: a */
    public void m130679a(AbstractC32134j abstractC32134j, long j11) {
        try {
            this.f123858a.m131061a(abstractC32134j, j11);
        } catch (IllegalStateException e11) {
            AbstractC31818b.m128227a("can't execute job err = " + e11.getMessage());
        }
    }

    /* renamed from: a */
    private void m130635a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
    }

    /* renamed from: a */
    public void m130677a(C31994er c31994er) throws C32012fi {
        AbstractC32004fa abstractC32004fa = this.f123847a;
        if (abstractC32004fa != null) {
            abstractC32004fa.mo129629b(c31994er);
            return;
        }
        throw new C32012fi("try send msg while connection is null.");
    }

    /* renamed from: a */
    public void m130686a(C31994er[] c31994erArr) throws C32012fi {
        AbstractC32004fa abstractC32004fa = this.f123847a;
        if (abstractC32004fa != null) {
            abstractC32004fa.mo129626a(c31994erArr);
            return;
        }
        throw new C32012fi("try send msg while connection is null.");
    }

    /* renamed from: a */
    public void m130684a(boolean z11) {
        this.f123856a.m130883a(z11);
    }

    /* renamed from: a */
    public void m130681a(C32159am.b bVar) {
        if (bVar != null) {
            long jM130856a = bVar.m130856a();
            AbstractC31818b.m128227a("schedule rebind job in " + (jM130856a / 1000));
            m130679a(new C32126b(bVar), jM130856a);
        }
    }

    /* renamed from: a */
    public void m130676a(int i11, Exception exc) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("disconnect ");
        sb2.append(hashCode());
        sb2.append(", ");
        AbstractC32004fa abstractC32004fa = this.f123847a;
        sb2.append(abstractC32004fa == null ? null : Integer.valueOf(abstractC32004fa.hashCode()));
        AbstractC31818b.m128227a(sb2.toString());
        AbstractC32004fa abstractC32004fa2 = this.f123847a;
        if (abstractC32004fa2 != null) {
            abstractC32004fa2.mo129654b(i11, exc);
            this.f123847a = null;
        }
        m130675a(7);
        m130675a(4);
        C32159am.m130833a().m130842a(this, i11);
    }

    /* renamed from: a */
    public boolean m130687a() {
        boolean zM128680a = C31889au.m128680a((Context) this);
        boolean z11 = C32159am.m130833a().m130835a() > 0;
        boolean zM130692b = m130692b();
        boolean z12 = !zM130692b;
        boolean zM130666h = m130666h();
        boolean zM130664g = m130664g();
        boolean z13 = !zM130664g;
        boolean z14 = zM128680a && z11 && !zM130692b && zM130666h && !zM130664g;
        if (!z14) {
            AbstractC31818b.m128243e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;", Boolean.valueOf(zM128680a), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(zM130666h), Boolean.valueOf(z13)));
        }
        return z14;
    }

    /* renamed from: a */
    public C32189h m130673a() {
        return new C32189h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m130641a(Context context) throws InterruptedException {
        try {
            C31875ag.m128607a();
            for (int i11 = 100; i11 > 0; i11--) {
                if (C31889au.m128682b(context)) {
                    AbstractC31818b.m128227a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* renamed from: a */
    public AbstractC32004fa m130672a() {
        return this.f123847a;
    }

    /* renamed from: a */
    public void m130675a(int i11) {
        this.f123858a.m131058a(i11);
    }

    /* renamed from: a */
    public boolean m130688a(int i11) {
        return this.f123858a.m131063a(i11);
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129054a(AbstractC32004fa abstractC32004fa) {
        AbstractC31818b.m128239c("begin to connect...");
        C31991eo.m129537a().mo129054a(abstractC32004fa);
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129055a(AbstractC32004fa abstractC32004fa, int i11, Exception exc) {
        C31991eo.m129537a().mo129055a(abstractC32004fa, i11, exc);
        if (m130668i()) {
            return;
        }
        m130684a(false);
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129056a(AbstractC32004fa abstractC32004fa, Exception exc) {
        C31991eo.m129537a().mo129056a(abstractC32004fa, exc);
        m130656c(false);
        if (m130668i()) {
            return;
        }
        m130684a(false);
    }

    /* renamed from: a */
    public void m130680a(InterfaceC32138n interfaceC32138n) {
        synchronized (this.f123861a) {
            this.f123861a.add(interfaceC32138n);
        }
    }

    /* renamed from: d */
    public boolean m130694d() {
        AbstractC32004fa abstractC32004fa = this.f123847a;
        return abstractC32004fa != null && abstractC32004fa.m129659b();
    }
}
