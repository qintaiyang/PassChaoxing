package com.chaoxing.mobile.intelligentclassroom;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.C16177y0;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import ie.C33960f;
import org.easydarwin.easyscreenlive.config.Config;
import org.easydarwin.easyscreenlive.screen_live.CapScreenService;
import org.easydarwin.easyscreenlive.screen_live.EasyScreenLiveAPI;
import org.easydarwin.easyscreenlive.screen_live.LiveRtspConfig;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p656ii.C33976c;
import p656ii.C33977d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16114d2 extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f57665a;

    /* renamed from: b */
    public WindowManager.LayoutParams f57666b;

    /* renamed from: c */
    public SurfaceView f57667c;

    /* renamed from: d */
    public PushParams f57668d;

    /* renamed from: e */
    public c f57669e;

    /* renamed from: f */
    public float f57670f;

    /* renamed from: g */
    public float f57671g;

    /* renamed from: h */
    public float f57672h;

    /* renamed from: i */
    public float f57673i;

    /* renamed from: j */
    public float f57674j;

    /* renamed from: k */
    public float f57675k;

    /* renamed from: l */
    public final Point f57676l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.d2$a */
    public class a implements SurfaceHolder.Callback {
        public a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.d2$b */
    public class b implements C16177y0.c {
        public b() {
        }

        @Override // com.chaoxing.mobile.intelligentclassroom.C16177y0.c
        /* renamed from: a */
        public void mo62446a() {
            C16096a2.m62402c(C16114d2.this.getContext()).m62408i();
        }

        @Override // com.chaoxing.mobile.intelligentclassroom.C16177y0.c
        public void onSuccess() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.d2$c */
    public class c extends BroadcastReceiver {
        public c() {
        }

        public /* synthetic */ c(C16114d2 c16114d2, a aVar) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || C33960f.m137136l(context)) {
                return;
            }
            C16114d2.this.m62439l();
        }
    }

    /* renamed from: e */
    public final void m62432e() {
        getContext().startService(new Intent(getContext(), (Class<?>) CapScreenService.class));
    }

    /* renamed from: g */
    public final void m62434g(String failMsg) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_push_fail);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.c2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C16114d2.m62428a(this.f57658a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: k */
    public void m62438k(WindowManager.LayoutParams layoutParams) {
        this.f57666b = layoutParams;
    }

    /* renamed from: m */
    public void m62440m(final Intent capScreenIntent, final int capScreenCode, PushParams params) {
        this.f57668d = params;
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.b2
            @Override // java.lang.Runnable
            public final void run() {
                C16114d2.m62429b(this.f57649a, capScreenIntent, capScreenCode);
            }
        }, 300L);
    }

    /* renamed from: n */
    public void m62441n() {
        m62442o(C8207R.string.ic_show_finish2);
    }

    /* renamed from: r */
    public final void m62445r() {
        if (this.f57666b != null) {
            this.f57665a.getDefaultDisplay().getRealSize(this.f57676l);
            float width = this.f57676l.x - getWidth();
            float height = this.f57676l.y - getHeight();
            float f11 = this.f57672h - this.f57670f;
            float f12 = this.f57673i - this.f57671g;
            WindowManager.LayoutParams layoutParams = this.f57666b;
            layoutParams.gravity = 8388659;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            if (f11 <= width) {
                width = f11;
            }
            if (f12 <= height) {
                height = f12;
            }
            layoutParams.x = (int) width;
            layoutParams.y = (int) height;
            this.f57665a.updateViewLayout(this, layoutParams);
        }
    }

    public C16114d2(Context context) {
        super(context);
        this.f57676l = new Point();
        m62431d();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62428a(C16114d2 c16114d2, DialogInterface dialogInterface, int i11) {
        c16114d2.getClass();
        dialogInterface.dismiss();
        C16096a2.m62402c(c16114d2.getContext()).m62408i();
    }

    /* renamed from: b */
    public static /* synthetic */ void m62429b(C16114d2 c16114d2, Intent intent, int i11) {
        c16114d2.getClass();
        LiveRtspConfig liveRtspConfig = new LiveRtspConfig();
        liveRtspConfig.pushdev = 1;
        liveRtspConfig.capScreenIntent = intent;
        liveRtspConfig.capScreenCode = i11;
        Config.saveEnableAudio(c16114d2.getContext(), c16114d2.f57668d.getAudioType() + "");
        liveRtspConfig.initLiveRtspConfig(c16114d2.getContext());
        EasyScreenLiveAPI.startPush(liveRtspConfig, c16114d2.f57667c);
    }

    /* renamed from: d */
    public final void m62431d() {
        m62433f();
        m62432e();
    }

    /* renamed from: f */
    public final void m62433f() {
        this.f57665a = (WindowManager) getContext().getSystemService("window");
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_student_show, this);
        SurfaceView surfaceView = (SurfaceView) findViewById(C8207R.id.f26742sv);
        this.f57667c = surfaceView;
        surfaceView.getHolder().addCallback(new a());
        this.f57667c.setZOrderOnTop(true);
        this.f57667c.getHolder().setFormat(-3);
    }

    /* renamed from: h */
    public final void m62435h(String rtspUrl) {
        C6518a.m23605j(getContext(), C8207R.string.ic_push_success).m23623s();
        C16177y0.m62517m().m62526t(new b());
        C16177y0.m62517m().m62525s(getContext(), this.f57668d.getCommand(), this.f57668d.getIp(), this.f57668d.getPort(), rtspUrl);
    }

    @Subscribe
    public void handlePush(C33976c event) {
        int iM137252c = event.m137252c();
        if (iM137252c == 0) {
            m62435h(event.m137251b());
        } else if (iM137252c == 2) {
            m62434g(event.m137250a());
        } else if (iM137252c == 1) {
            m62436i();
        }
    }

    /* renamed from: i */
    public final void m62436i() {
        C6335d.m22919d().mo22954v("推流已结束");
        if (Build.VERSION.SDK_INT >= 26) {
            getContext().stopService(new Intent(getContext(), (Class<?>) CapScreenService.class));
        }
    }

    /* renamed from: j */
    public final void m62437j() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: l */
    public final void m62439l() {
        getContext().startActivity(new Intent(getContext(), (Class<?>) StudentShowNetActivity.class));
    }

    /* renamed from: o */
    public void m62442o(int resId) {
        m62443p(getContext().getResources().getString(resId));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m62437j();
        if (this.f57669e == null) {
            this.f57669e = new c(this, null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        getContext().registerReceiver(this.f57669e, intentFilter);
        setKeepScreenOn(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m62444q();
        try {
            if (this.f57669e != null) {
                getContext().unregisterReceiver(this.f57669e);
                this.f57669e = null;
            }
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
        }
        setKeepScreenOn(false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        this.f57672h = event.getRawX();
        this.f57673i = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m62445r();
                }
            } else {
                this.f57670f = 0.0f;
                this.f57671g = 0.0f;
                if (Math.abs(this.f57672h - this.f57674j) < 4.0f && Math.abs(this.f57673i - this.f57675k) < 4.0f) {
                    C16096a2.m62402c(getContext()).m62404e();
                    Intent intent = new Intent(getContext(), (Class<?>) StudentShowFinishActivity.class);
                    intent.setFlags(268435456);
                    getContext().startActivity(intent);
                }
            }
        } else {
            this.f57674j = event.getRawX();
            this.f57675k = event.getRawY();
            this.f57670f = event.getX();
            this.f57671g = event.getY();
        }
        return true;
    }

    /* renamed from: p */
    public void m62443p(String res) {
        C6518a.m23606k(getContext(), res).m23623s();
        C16177y0.m62517m().m62519l();
        EasyScreenLiveAPI.stopPush();
        if (this.f57668d.getCommand() == 10) {
            C16177y0.m62517m().m62524r(getContext(), 11, this.f57668d.getIp(), this.f57668d.getPort());
            return;
        }
        if (this.f57668d.getCommand() == 21) {
            C16177y0.m62517m().m62524r(getContext(), 22, this.f57668d.getIp(), this.f57668d.getPort());
        } else if (this.f57668d.getCommand() == 4) {
            C16177y0.m62517m().m62524r(getContext(), 5, this.f57668d.getIp(), this.f57668d.getPort());
            EventBus.getDefault().post(new C33977d(false));
        }
    }

    /* renamed from: q */
    public final void m62444q() {
        EventBus.getDefault().unregister(this);
    }
}
