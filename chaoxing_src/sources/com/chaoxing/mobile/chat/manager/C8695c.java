package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.study.account.AccountManager;
import com.ndk.cxim.CXIMChatManager;
import com.ndk.cxim.CXIMClient;
import com.ndk.cxim.CXIMConfig;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.room.CXIMChatRoomManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p753lz.InterfaceC37576b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8695c implements InterfaceC37576b {

    /* renamed from: c */
    public static final String f28496c = "c";

    /* renamed from: d */
    public static volatile C8695c f28497d;

    /* renamed from: a */
    public Context f28498a;

    /* renamed from: b */
    public final ExecutorService f28499b = new ThreadPoolExecutor(5, 10, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(100), new ThreadPoolExecutor.DiscardPolicy());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TimeUnit.SECONDS.sleep(1L);
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                C6335d.m22919d().mo22908e(C8695c.f28496c, (String) null, e11);
            }
            CXIMClient.getInstance().login(AccountManager.m97946E().m97969F().getUid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: h */
    public static C8695c m32979h(Context context) {
        if (f28497d == null) {
            synchronized (C8695c.class) {
                try {
                    if (f28497d == null) {
                        f28497d = new C8695c(context);
                    }
                } finally {
                }
            }
        }
        return f28497d;
    }

    /* renamed from: g */
    public String m32985g() {
        return this.f28498a.getFilesDir().getParent();
    }

    /* renamed from: i */
    public final void m32986i() {
        CXIMConfig cXIMConfig = new CXIMConfig();
        cXIMConfig.Device = CXIMDefines.CXDevice.CXDevice_android;
        String strM32985g = m32985g();
        cXIMConfig.fileDir = strM32985g;
        C6335d.m22919d().mo22907e(f28496c, "=======the chat db path is : " + strM32985g);
        CXIMClient.getInstance().delegate = this;
        CXIMClient.getInstance().init(cXIMConfig);
    }

    /* renamed from: m */
    public void m32990m() {
        this.f28499b.shutdown();
    }

    public C8695c(Context context) {
        this.f28498a = context.getApplicationContext();
        m32986i();
    }

    @Override // p753lz.InterfaceC37576b
    /* renamed from: a */
    public void mo32980a(int state) {
        C6335d.m22919d().mo22909i(f28496c, "=======disconnect state | state : " + state);
    }

    @Override // p753lz.InterfaceC37576b
    /* renamed from: b */
    public void mo32981b() {
        C6335d.m22919d().mo22909i(f28496c, "=======lost connect");
        Intent intent = new Intent();
        intent.setAction(C10256w.f34831j);
        LocalBroadcastManager.getInstance(this.f28498a).sendBroadcast(intent);
    }

    @Override // p753lz.InterfaceC37576b
    /* renamed from: c */
    public void mo32982c(int state) {
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f28496c;
        abstractC6346oM22919d.mo22909i(str, "=========connect state | state: " + state);
        if (state == 4) {
            C6335d.m22919d().mo22909i(str, "=======subscribe success");
            Intent intent = new Intent();
            intent.setAction("success");
            LocalBroadcastManager.getInstance(this.f28498a).sendBroadcast(intent);
            return;
        }
        if (state == 3 || state == -1) {
            C6335d.m22919d().mo22909i(str, "=======subscribe failure");
            if (!this.f28499b.isShutdown()) {
                this.f28499b.execute(new a());
            }
        }
    }

    /* renamed from: e */
    public CXIMChatManager m32983e() {
        return CXIMClient.getInstance().chatManager;
    }

    /* renamed from: f */
    public CXIMChatRoomManager m32984f() {
        return CXIMClient.getInstance().chatRoomManager;
    }

    /* renamed from: j */
    public boolean m32987j() {
        return CXIMClient.getInstance().isConnect();
    }

    /* renamed from: k */
    public void m32988k(String userId) {
        C6335d.m22919d().mo22907e(f28496c, "===========login");
        CXIMClient.getInstance().login(userId);
        CXIMClient.getInstance().setIsAutoLoginObj(true);
    }

    /* renamed from: l */
    public void m32989l() {
        C6335d.m22919d().mo22907e(f28496c, "===========log out");
        CXIMClient.getInstance().logout();
    }
}
