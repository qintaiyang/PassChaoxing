package com.baidu.location.p109g;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.C4288h;
import com.baidu.location.p101a.C4143a;
import com.baidu.location.p102b.C4146aa;
import com.baidu.location.p102b.C4147b;
import com.baidu.location.p102b.C4149c;
import com.baidu.location.p102b.C4153e;
import com.baidu.location.p102b.C4155f;
import com.baidu.location.p102b.C4160k;
import com.baidu.location.p102b.C4164o;
import com.baidu.location.p102b.C4171v;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p102b.C4174y;
import com.baidu.location.p102b.C4175z;
import com.baidu.location.p103c.C4176a;
import com.baidu.location.p103c.C4177b;
import com.baidu.location.p103c.C4178c;
import com.baidu.location.p103c.C4179d;
import com.baidu.location.p103c.C4180e;
import com.baidu.location.p105e.C4183a;
import com.baidu.location.p105e.C4186d;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.baidu.location.p110h.p111a.C4269b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.lang.ref.WeakReference;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.baidu.location.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceC4266a extends Service implements LLSInterface {

    /* renamed from: a */
    static a f9919a;

    /* renamed from: c */
    public static long f9920c;

    /* renamed from: g */
    private static long f9921g;

    /* renamed from: b */
    Messenger f9922b = null;

    /* renamed from: d */
    private Looper f9923d = null;

    /* renamed from: e */
    private HandlerThread f9924e = null;

    /* renamed from: f */
    private boolean f9925f = true;

    /* renamed from: h */
    private int f9926h = 0;

    /* renamed from: i */
    private boolean f9927i = true;

    @NBSInstrumented
    /* renamed from: com.baidu.location.g.a$a */
    public static class a extends Handler {

        /* renamed from: a */
        private final WeakReference<ServiceC4266a> f9930a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper, ServiceC4266a serviceC4266a) {
            super(looper);
            this.f9930a = new WeakReference<>(serviceC4266a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ServiceC4266a serviceC4266a = this.f9930a.get();
            if (serviceC4266a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ServiceC4190f.isServing) {
                int i9 = message.what;
                if (i9 == 11) {
                    serviceC4266a.m10524a(message);
                } else if (i9 == 12) {
                    serviceC4266a.m10528b(message);
                } else if (i9 == 15) {
                    serviceC4266a.m10532c(message);
                } else if (i9 != 22) {
                    if (i9 != 28) {
                        if (i9 != 41) {
                            if (i9 != 114) {
                                if (i9 != 401) {
                                    if (i9 != 406) {
                                        if (i9 != 705) {
                                            switch (i9) {
                                                case IjkMediaMeta.FF_PROFILE_H264_HIGH_10 /* 110 */:
                                                    C4288h.m10729a().m10787c();
                                                    break;
                                                case 111:
                                                    C4288h.m10729a().m10788d();
                                                    break;
                                                case 112:
                                                    C4288h.m10729a().m10786b();
                                                    break;
                                            }
                                        } else {
                                            C4147b.m9579a().m9589a(message.getData().getBoolean("foreground"));
                                        }
                                    } else {
                                        C4160k.m9730a().m9742e();
                                    }
                                } else {
                                    try {
                                        message.getData();
                                    } catch (Exception unused) {
                                    }
                                }
                            } else {
                                Object obj = message.obj;
                                if (obj != null) {
                                    C4288h.m10729a().m10785a((Bundle) obj);
                                }
                            }
                        } else {
                            C4164o.m9793c().m9821j();
                        }
                    } else {
                        C4164o.m9793c().m9811a(true, true);
                    }
                } else {
                    C4164o.m9793c().m9812b(message);
                }
            }
            if (message.what == 1) {
                serviceC4266a.m10535d();
            }
            if (message.what == 0) {
                serviceC4266a.m10531c();
            }
            super.handleMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static long m10527b() {
        return f9921g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10531c() {
        C4269b.m10536a().m10538b();
        C4179d.m9964a().m9980b();
        C4271b.m10541a();
        C4153e.m9637a().m9645a(ServiceC4190f.getServiceContext());
        C4149c.m9617a().m9628b(false);
        C4149c.m9617a().m9629c();
        try {
            C4175z.m9921a().m9927e();
        } catch (Exception unused) {
        }
        C4160k.m9730a().m9739b();
        C4238d.m10331a().m10394b();
        C4242f.m10413a().m10444b();
        C4242f.m10413a().m10437a(ServiceC4190f.getServiceContext());
        C4164o.m9793c().m9815d();
        C4183a.m10009a().m10026c();
        C4178c.m9954a().m9958b();
        C4180e.m9984a().m9988b();
        C4176a.m9930a().m9937b();
        this.f9926h = 2;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public int onStartCommand(Intent intent, int i9, int i10) {
        return 2;
    }

    @Override // com.baidu.location.LLSInterface
    public boolean onUnBind(Intent intent) {
        return false;
    }

    /* renamed from: a */
    public static Handler m10523a() {
        return f9919a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10528b(Message message) {
        C4147b.m9579a().m9591b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10532c(Message message) {
        C4147b.m9579a().m9595c(message);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onDestroy() {
        try {
            f9919a.sendEmptyMessage(1);
        } catch (Exception unused) {
            Log.d("baidu_location_service", "baidu location service stop exception...");
            this.f9927i = false;
            m10535d();
            Process.killProcess(Process.myPid());
        }
        this.f9926h = 3;
        Handler handler = new Handler(Looper.getMainLooper());
        final WeakReference weakReference = new WeakReference(this);
        handler.postDelayed(new Runnable() { // from class: com.baidu.location.g.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ServiceC4266a serviceC4266a = (ServiceC4266a) weakReference.get();
                if (serviceC4266a != null && serviceC4266a.f9926h == 3) {
                    Log.d("baidu_location_service", "baidu location service force stopped ...");
                    serviceC4266a.f9927i = false;
                    serviceC4266a.m10535d();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 1000L);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onTaskRemoved(Intent intent) {
        Log.d("baidu_location_service", "baidu location service remove task...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10524a(Message message) {
        C4147b.m9579a().m9587a(message);
        C4186d.m10135a();
        C4179d.m9964a().m9982d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m10535d() {
        C4238d.m10331a().m10397e();
        if (this.f9927i) {
            C4186d.m10135a().m10157n();
        }
        C4175z.m9921a().m9928f();
        C4179d.m9964a().m9981c();
        C4178c.m9954a().m9959c();
        C4177b.m9941a().m9949c();
        C4176a.m9930a().m9938c();
        C4155f.m9651a().m9653b();
        C4242f.m10413a().m10451d();
        C4164o.m9793c().m9816e();
        C4288h.m10729a().m10788d();
        C4160k.m9730a().m9740c();
        if (this.f9927i) {
            C4174y.m9913d();
        }
        C4147b.m9579a().m9590b();
        try {
            C4172w.m9888a().m9891d();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f9926h = 4;
        if (!this.f9925f) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public IBinder onBind(Intent intent) {
        boolean z9;
        String string;
        String string2;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            C4271b.f9966h = extras.getString("key");
            C4271b.f9965g = extras.getString(DispatchConstants.SIGN);
            this.f9925f = extras.getBoolean("kill_process");
            z9 = extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
            string2 = extras.getString("cuid");
            C4280i.f10124aZ = extras.getString("proxyHost");
            C4280i.f10152ba = extras.getInt("proxyPort");
            C4280i.f10153bb = extras.getString("username");
            C4280i.f10154bc = extras.getString("password");
        } else {
            z9 = false;
            string = null;
            string2 = null;
        }
        if (string != null) {
            C4143a.m9554a().m9558a(ServiceC4190f.getServiceContext(), string);
        }
        if (!TextUtils.isEmpty(C4280i.f10124aZ) && C4280i.f10152ba != -1) {
            LBSAuthManager.getInstance(ServiceC4190f.getServiceContext()).setProxy(C4280i.f10124aZ, C4280i.f10152ba);
        }
        if (!TextUtils.isEmpty(C4280i.f10153bb) && !TextUtils.isEmpty(C4280i.f10154bc)) {
            LBSAuthManager.getInstance(ServiceC4190f.getServiceContext()).setHttpProxyUsernameAndPassword(C4280i.f10153bb, C4280i.f10154bc);
        }
        C4143a.m9554a().m9557a(ServiceC4190f.getServiceContext());
        C4271b.m10541a().m10546a(string2);
        if (!z9) {
            Thread.setDefaultUncaughtExceptionHandler(C4180e.m9984a());
        }
        return this.f9922b.getBinder();
    }

    @Override // com.baidu.location.LLSInterface
    public void onCreate(Context context) throws IOException {
        a aVar;
        C4146aa.m9574a().m9577a(context);
        LBSAuthManager.getInstance(ServiceC4190f.getServiceContext()).setPrivacyMode(true);
        try {
            C4280i.f10147aw = context.getPackageName();
        } catch (Exception unused) {
        }
        f9921g = System.currentTimeMillis();
        HandlerThread handlerThreadM9887a = C4171v.m9887a();
        this.f9924e = handlerThreadM9887a;
        if (handlerThreadM9887a != null) {
            this.f9923d = handlerThreadM9887a.getLooper();
        }
        if (this.f9923d == null) {
            aVar = new a(Looper.getMainLooper(), this);
        } else {
            aVar = new a(this.f9923d, this);
        }
        f9919a = aVar;
        f9920c = System.currentTimeMillis();
        this.f9922b = new Messenger(f9919a);
        f9919a.sendEmptyMessage(0);
        this.f9926h = 1;
    }

    @Override // com.baidu.location.LLSInterface
    public double getVersion() {
        return 9.571000099182129d;
    }
}
