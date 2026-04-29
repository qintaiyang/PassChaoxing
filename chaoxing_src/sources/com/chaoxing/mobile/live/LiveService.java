package com.chaoxing.mobile.live;

import android.R;
import android.app.IntentService;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveService extends IntentService {

    /* renamed from: k */
    public static final float f59069k = 115.0f;

    /* renamed from: a */
    public WindowManager f59070a;

    /* renamed from: b */
    public WindowManager.LayoutParams f59071b;

    /* renamed from: c */
    public LiveStreamerFloatView f59072c;

    /* renamed from: d */
    public LivePlayerFloatView f59073d;

    /* renamed from: e */
    public LiveReplayFloatView f59074e;

    /* renamed from: f */
    public final Handler f59075f;

    /* renamed from: g */
    public String f59076g;

    /* renamed from: h */
    public LiveParams f59077h;

    /* renamed from: i */
    public String f59078i;

    /* renamed from: j */
    public String f59079j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveService$a */
    public class RunnableC16550a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16550a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float targetWidth;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LiveService.this.f59072c == null) {
                LiveService.this.f59072c = new LiveStreamerFloatView(LiveService.this.getBaseContext());
                LiveService.this.f59071b.type = 2038;
                if (Build.VERSION.SDK_INT < 26) {
                    LiveService.this.f59071b.type = 2002;
                }
                if (C16637h.m64677b().m64682c().getTargetWidth() == 0 || C16637h.m64677b().m64682c().getTargetHeight() == 0) {
                    LiveService.this.f59071b.width = (int) C6514d.m23592a(LiveService.this.getApplicationContext(), 90.0f);
                    LiveService.this.f59071b.height = (int) C6514d.m23592a(LiveService.this.getApplicationContext(), 160.0f);
                } else {
                    if (C16637h.m64677b().m64682c().getTargetWidth() > 0 && C16637h.m64677b().m64682c().getTargetHeight() > 0) {
                        targetWidth = C16637h.m64677b().m64682c().getTargetWidth() / C16637h.m64677b().m64682c().getTargetHeight();
                    } else {
                        targetWidth = 0.6f;
                    }
                    float fM23592a = C6514d.m23592a(LiveService.this.getApplicationContext(), 115.0f);
                    if (targetWidth > 1.0f) {
                        LiveService.this.f59071b.width = (int) (targetWidth * fM23592a);
                        LiveService.this.f59071b.height = (int) fM23592a;
                    } else {
                        LiveService.this.f59071b.width = (int) fM23592a;
                        LiveService.this.f59071b.height = (int) (fM23592a / targetWidth);
                    }
                }
                LiveService.this.f59071b.flags = 40;
                LiveService.this.f59071b.gravity = 53;
                LiveService.this.f59071b.windowAnimations = R.style.Animation.Translucent;
                LiveService.this.f59072c.setParams(LiveService.this.f59071b);
                LiveService.this.f59070a.addView(LiveService.this.f59072c, LiveService.this.f59071b);
                try {
                    LiveService.this.f59072c.m64477D(LiveService.this.f59077h, LiveService.this.f59078i);
                } catch (LiveException e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveService$b */
    public class RunnableC16551b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16551b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM64618e;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LiveService.this.f59073d == null) {
                LiveService.this.f59073d = new LivePlayerFloatView(LiveService.this.getBaseContext());
                LiveService.this.f59071b.type = 2038;
                if (Build.VERSION.SDK_INT < 26) {
                    LiveService.this.f59071b.type = 2002;
                }
                if (C16622e.m64612a().m64618e() > 0 && C16622e.m64612a().m64617d() > 0) {
                    fM64618e = C16622e.m64612a().m64618e() / C16622e.m64612a().m64617d();
                } else {
                    fM64618e = 0.6f;
                }
                float fM23592a = C6514d.m23592a(LiveService.this.getApplicationContext(), 115.0f);
                if (fM64618e > 1.0f) {
                    LiveService.this.f59071b.width = (int) (fM64618e * fM23592a);
                    LiveService.this.f59071b.height = (int) fM23592a;
                } else {
                    LiveService.this.f59071b.width = (int) fM23592a;
                    LiveService.this.f59071b.height = (int) (fM23592a / fM64618e);
                }
                LiveService.this.f59071b.flags = 40;
                LiveService.this.f59071b.gravity = 53;
                LiveService.this.f59071b.windowAnimations = R.style.Animation.Translucent;
                LiveService.this.f59073d.setParams(LiveService.this.f59071b);
                LiveService.this.f59070a.addView(LiveService.this.f59073d, LiveService.this.f59071b);
                try {
                    LiveService.this.f59073d.m63987C(LiveService.this.f59077h, LiveService.this.f59078i);
                } catch (LiveException e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveService$c */
    public class RunnableC16552c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16552c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM64650e;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LiveService.this.f59074e == null) {
                LiveService.this.f59074e = new LiveReplayFloatView(LiveService.this.getBaseContext());
                LiveService.this.f59071b.type = 2038;
                if (Build.VERSION.SDK_INT < 26) {
                    LiveService.this.f59071b.type = 2002;
                }
                if (C16632g.m64641a().m64650e() > 0 && C16632g.m64641a().m64649d() > 0) {
                    fM64650e = C16632g.m64641a().m64650e() / C16632g.m64641a().m64649d();
                } else {
                    fM64650e = 0.6f;
                }
                float fM23592a = C6514d.m23592a(LiveService.this.getApplicationContext(), 115.0f);
                if (fM64650e > 1.0f) {
                    LiveService.this.f59071b.width = (int) (fM64650e * fM23592a);
                    LiveService.this.f59071b.height = (int) fM23592a;
                } else {
                    LiveService.this.f59071b.width = (int) fM23592a;
                    LiveService.this.f59071b.height = (int) (fM23592a / fM64650e);
                }
                LiveService.this.f59071b.flags = 40;
                LiveService.this.f59071b.gravity = 53;
                LiveService.this.f59071b.windowAnimations = R.style.Animation.Translucent;
                LiveService.this.f59074e.setParams(LiveService.this.f59071b);
                LiveService.this.f59070a.addView(LiveService.this.f59074e, LiveService.this.f59071b);
                try {
                    LiveService.this.f59074e.m64225z(LiveService.this.f59077h, LiveService.this.f59078i);
                } catch (LiveException e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public LiveService() {
        super(LiveService.class.getSimpleName());
        this.f59075f = new Handler();
    }

    /* renamed from: k */
    public final String m64300k(LiveParams params) {
        if (params == null) {
            return null;
        }
        return params.getPuid() + "";
    }

    /* renamed from: l */
    public final boolean m64301l(LiveParams params) {
        return params != null && C26117w.m106852d(m64300k(params), this.f59079j);
    }

    /* renamed from: m */
    public final void m64302m() {
        this.f59075f.postDelayed(new RunnableC16551b(), 600L);
    }

    /* renamed from: n */
    public final void m64303n() {
        this.f59075f.postDelayed(new RunnableC16552c(), 600L);
    }

    /* renamed from: o */
    public final void m64304o() {
        this.f59075f.postDelayed(new RunnableC16550a(), 500L);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        this.f59076g = intent.getStringExtra("flag");
        this.f59077h = (LiveParams) intent.getParcelableExtra("liveParams");
        this.f59078i = intent.getStringExtra("subTitle");
        if (!"live".equals(this.f59076g)) {
            if ("replay".equals(this.f59076g)) {
                m64303n();
            }
        } else if (m64301l(this.f59077h)) {
            m64304o();
        } else {
            m64302m();
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f59079j = AccountManager.m97946E().m97969F().getPuid();
        this.f59070a = (WindowManager) getApplicationContext().getSystemService("window");
        this.f59071b = new WindowManager.LayoutParams();
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.IntentService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
