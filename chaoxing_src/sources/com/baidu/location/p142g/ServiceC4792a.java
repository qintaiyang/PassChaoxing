package com.baidu.location.p142g;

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
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.C4814h;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p135b.C4672aa;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p135b.C4675c;
import com.baidu.location.p135b.C4679e;
import com.baidu.location.p135b.C4681f;
import com.baidu.location.p135b.C4686k;
import com.baidu.location.p135b.C4690o;
import com.baidu.location.p135b.C4697v;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p135b.C4700y;
import com.baidu.location.p135b.C4701z;
import com.baidu.location.p136c.C4702a;
import com.baidu.location.p136c.C4703b;
import com.baidu.location.p136c.C4704c;
import com.baidu.location.p136c.C4705d;
import com.baidu.location.p136c.C4706e;
import com.baidu.location.p138e.C4709a;
import com.baidu.location.p138e.C4712d;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.baidu.location.p143h.p144a.C4795b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* renamed from: com.baidu.location.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceC4792a extends Service implements LLSInterface {

    /* renamed from: a */
    static a f11646a;

    /* renamed from: c */
    public static long f11647c;

    /* renamed from: g */
    private static long f11648g;

    /* renamed from: b */
    Messenger f11649b = null;

    /* renamed from: d */
    private Looper f11650d = null;

    /* renamed from: e */
    private HandlerThread f11651e = null;

    /* renamed from: f */
    private boolean f11652f = true;

    /* renamed from: h */
    private int f11653h = 0;

    /* renamed from: i */
    private boolean f11654i = true;

    @NBSInstrumented
    /* renamed from: com.baidu.location.g.a$a */
    public static class a extends Handler {

        /* renamed from: a */
        private final WeakReference<ServiceC4792a> f11657a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper, ServiceC4792a serviceC4792a) {
            super(looper);
            this.f11657a = new WeakReference<>(serviceC4792a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ServiceC4792a serviceC4792a = this.f11657a.get();
            if (serviceC4792a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ServiceC4716f.isServing) {
                int i11 = message.what;
                if (i11 == 11) {
                    serviceC4792a.m13805a(message);
                } else if (i11 == 12) {
                    serviceC4792a.m13809b(message);
                } else if (i11 == 15) {
                    serviceC4792a.m13813c(message);
                } else if (i11 != 22) {
                    if (i11 != 28) {
                        if (i11 != 41) {
                            if (i11 != 114) {
                                if (i11 != 401) {
                                    if (i11 != 406) {
                                        if (i11 != 705) {
                                            switch (i11) {
                                                case 110:
                                                    C4814h.m14010a().m14068c();
                                                    break;
                                                case 111:
                                                    C4814h.m14010a().m14069d();
                                                    break;
                                                case 112:
                                                    C4814h.m14010a().m14067b();
                                                    break;
                                            }
                                        } else {
                                            C4673b.m12860a().m12870a(message.getData().getBoolean("foreground"));
                                        }
                                    } else {
                                        C4686k.m13011a().m13023e();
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
                                    C4814h.m14010a().m14066a((Bundle) obj);
                                }
                            }
                        } else {
                            C4690o.m13074c().m13102j();
                        }
                    } else {
                        C4690o.m13074c().m13092a(true, true);
                    }
                } else {
                    C4690o.m13074c().m13093b(message);
                }
            }
            if (message.what == 1) {
                serviceC4792a.m13816d();
            }
            if (message.what == 0) {
                serviceC4792a.m13812c();
            }
            super.handleMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static long m13808b() {
        return f11648g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13812c() {
        C4795b.m13817a().m13819b();
        C4705d.m13245a().m13261b();
        C4797b.m13822a();
        C4679e.m12918a().m12926a(ServiceC4716f.getServiceContext());
        C4675c.m12898a().m12909b(false);
        C4675c.m12898a().m12910c();
        try {
            C4701z.m13202a().m13208e();
        } catch (Exception unused) {
        }
        C4686k.m13011a().m13020b();
        C4764d.m13612a().m13675b();
        C4768f.m13694a().m13725b();
        C4768f.m13694a().m13718a(ServiceC4716f.getServiceContext());
        C4690o.m13074c().m13096d();
        C4709a.m13290a().m13307c();
        C4704c.m13235a().m13239b();
        C4706e.m13265a().m13269b();
        C4702a.m13211a().m13218b();
        this.f11653h = 2;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public int onStartCommand(Intent intent, int i11, int i12) {
        return 2;
    }

    @Override // com.baidu.location.LLSInterface
    public boolean onUnBind(Intent intent) {
        return false;
    }

    /* renamed from: a */
    public static Handler m13804a() {
        return f11646a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13809b(Message message) {
        C4673b.m12860a().m12872b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13813c(Message message) {
        C4673b.m12860a().m12876c(message);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onDestroy() {
        try {
            f11646a.sendEmptyMessage(1);
        } catch (Exception unused) {
            Log.d("baidu_location_service", "baidu location service stop exception...");
            this.f11654i = false;
            m13816d();
            Process.killProcess(Process.myPid());
        }
        this.f11653h = 3;
        Handler handler = new Handler(Looper.getMainLooper());
        final WeakReference weakReference = new WeakReference(this);
        handler.postDelayed(new Runnable() { // from class: com.baidu.location.g.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ServiceC4792a serviceC4792a = (ServiceC4792a) weakReference.get();
                if (serviceC4792a != null && serviceC4792a.f11653h == 3) {
                    Log.d("baidu_location_service", "baidu location service force stopped ...");
                    serviceC4792a.f11654i = false;
                    serviceC4792a.m13816d();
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
    public void m13805a(Message message) {
        C4673b.m12860a().m12868a(message);
        C4712d.m13416a();
        C4705d.m13245a().m13263d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m13816d() {
        C4764d.m13612a().m13678e();
        if (this.f11654i) {
            C4712d.m13416a().m13438n();
        }
        C4701z.m13202a().m13209f();
        C4705d.m13245a().m13262c();
        C4704c.m13235a().m13240c();
        C4703b.m13222a().m13230c();
        C4702a.m13211a().m13219c();
        C4681f.m12932a().m12934b();
        C4768f.m13694a().m13732d();
        C4690o.m13074c().m13097e();
        C4814h.m14010a().m14069d();
        C4686k.m13011a().m13021c();
        if (this.f11654i) {
            C4700y.m13194d();
        }
        C4673b.m12860a().m12871b();
        try {
            C4698w.m13169a().m13172d();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f11653h = 4;
        if (!this.f11652f) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public IBinder onBind(Intent intent) {
        boolean z11;
        String string;
        String string2;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            C4797b.f11693h = extras.getString("key");
            C4797b.f11692g = extras.getString("sign");
            this.f11652f = extras.getBoolean("kill_process");
            z11 = extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
            string2 = extras.getString("cuid");
            C4806i.f11851aZ = extras.getString("proxyHost");
            C4806i.f11879ba = extras.getInt("proxyPort");
            C4806i.f11880bb = extras.getString("username");
            C4806i.f11881bc = extras.getString("password");
        } else {
            z11 = false;
            string = null;
            string2 = null;
        }
        if (string != null) {
            C4669a.m12835a().m12839a(ServiceC4716f.getServiceContext(), string);
        }
        if (!TextUtils.isEmpty(C4806i.f11851aZ) && C4806i.f11879ba != -1) {
            LBSAuthManager.getInstance(ServiceC4716f.getServiceContext()).setProxy(C4806i.f11851aZ, C4806i.f11879ba);
        }
        if (!TextUtils.isEmpty(C4806i.f11880bb) && !TextUtils.isEmpty(C4806i.f11881bc)) {
            LBSAuthManager.getInstance(ServiceC4716f.getServiceContext()).setHttpProxyUsernameAndPassword(C4806i.f11880bb, C4806i.f11881bc);
        }
        C4669a.m12835a().m12838a(ServiceC4716f.getServiceContext());
        C4797b.m13822a().m13827a(string2);
        if (!z11) {
            Thread.setDefaultUncaughtExceptionHandler(C4706e.m13265a());
        }
        return this.f11649b.getBinder();
    }

    @Override // com.baidu.location.LLSInterface
    public void onCreate(Context context) {
        a aVar;
        C4672aa.m12855a().m12858a(context);
        LBSAuthManager.getInstance(ServiceC4716f.getServiceContext()).setPrivacyMode(true);
        try {
            C4806i.f11874aw = context.getPackageName();
        } catch (Exception unused) {
        }
        f11648g = System.currentTimeMillis();
        HandlerThread handlerThreadM13168a = C4697v.m13168a();
        this.f11651e = handlerThreadM13168a;
        if (handlerThreadM13168a != null) {
            this.f11650d = handlerThreadM13168a.getLooper();
        }
        if (this.f11650d == null) {
            aVar = new a(Looper.getMainLooper(), this);
        } else {
            aVar = new a(this.f11650d, this);
        }
        f11646a = aVar;
        f11647c = System.currentTimeMillis();
        this.f11649b = new Messenger(f11646a);
        f11646a.sendEmptyMessage(0);
        this.f11653h = 1;
    }

    @Override // com.baidu.location.LLSInterface
    public double getVersion() {
        return 9.571000099182129d;
    }
}
