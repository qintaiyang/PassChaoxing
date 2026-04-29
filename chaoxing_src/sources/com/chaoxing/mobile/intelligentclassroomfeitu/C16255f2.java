package com.chaoxing.mobile.intelligentclassroomfeitu;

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
import com.chaoxing.mobile.intelligentclassroom.StudentShowFinishActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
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
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16255f2 extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f58167a;

    /* renamed from: b */
    public WindowManager.LayoutParams f58168b;

    /* renamed from: c */
    public SurfaceView f58169c;

    /* renamed from: d */
    public PushParams f58170d;

    /* renamed from: e */
    public c f58171e;

    /* renamed from: f */
    public float f58172f;

    /* renamed from: g */
    public float f58173g;

    /* renamed from: h */
    public float f58174h;

    /* renamed from: i */
    public float f58175i;

    /* renamed from: j */
    public float f58176j;

    /* renamed from: k */
    public float f58177k;

    /* renamed from: l */
    public final Point f58178l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.f2$a */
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
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.f2$b */
    public class b implements C16312o1.c {
        public b() {
        }

        @Override // com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1.c
        /* renamed from: a */
        public void mo62895a() {
            C16233c2.m62796c(C16255f2.this.getContext()).m62802i();
        }

        @Override // com.chaoxing.mobile.intelligentclassroomfeitu.C16312o1.c
        public void onSuccess() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.f2$c */
    public class c extends BroadcastReceiver {
        public c() {
        }

        public /* synthetic */ c(C16255f2 c16255f2, a aVar) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || C33960f.m137136l(context)) {
                return;
            }
            C16255f2.this.m62888l();
        }
    }

    /* renamed from: e */
    public final void m62881e() {
        getContext().startService(new Intent(getContext(), (Class<?>) CapScreenService.class));
    }

    /* renamed from: g */
    public final void m62883g(String failMsg) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_push_fail);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.e2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C16255f2.m62877a(this.f58163a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: k */
    public void m62887k(WindowManager.LayoutParams layoutParams) {
        this.f58168b = layoutParams;
    }

    /* renamed from: m */
    public void m62889m(final Intent capScreenIntent, final int capScreenCode, PushParams params) {
        this.f58170d = params;
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.d2
            @Override // java.lang.Runnable
            public final void run() {
                C16255f2.m62878b(this.f58158a, capScreenIntent, capScreenCode);
            }
        }, 300L);
    }

    /* renamed from: n */
    public void m62890n() {
        m62891o(C8207R.string.ic_show_finish2);
    }

    /* renamed from: r */
    public final void m62894r() {
        if (this.f58168b != null) {
            this.f58167a.getDefaultDisplay().getRealSize(this.f58178l);
            float width = this.f58178l.x - getWidth();
            float height = this.f58178l.y - getHeight();
            float f11 = this.f58174h - this.f58172f;
            float f12 = this.f58175i - this.f58173g;
            WindowManager.LayoutParams layoutParams = this.f58168b;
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
            this.f58167a.updateViewLayout(this, layoutParams);
        }
    }

    public C16255f2(Context context) {
        super(context);
        this.f58178l = new Point();
        m62880d();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62877a(C16255f2 c16255f2, DialogInterface dialogInterface, int i11) {
        c16255f2.getClass();
        dialogInterface.dismiss();
        C16233c2.m62796c(c16255f2.getContext()).m62802i();
    }

    /* renamed from: b */
    public static /* synthetic */ void m62878b(C16255f2 c16255f2, Intent intent, int i11) {
        c16255f2.getClass();
        LiveRtspConfig liveRtspConfig = new LiveRtspConfig();
        liveRtspConfig.pushdev = 1;
        liveRtspConfig.capScreenIntent = intent;
        liveRtspConfig.capScreenCode = i11;
        Config.saveEnableAudio(c16255f2.getContext(), c16255f2.f58170d.getAudioType() + "");
        liveRtspConfig.initLiveRtspConfig(c16255f2.getContext());
        EasyScreenLiveAPI.startPush(liveRtspConfig, c16255f2.f58169c);
    }

    /* renamed from: d */
    public final void m62880d() {
        m62882f();
        m62881e();
    }

    /* renamed from: f */
    public final void m62882f() {
        this.f58167a = (WindowManager) getContext().getSystemService("window");
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_student_show, this);
        SurfaceView surfaceView = (SurfaceView) findViewById(C8207R.id.f26742sv);
        this.f58169c = surfaceView;
        surfaceView.getHolder().addCallback(new a());
        this.f58169c.setZOrderOnTop(true);
        this.f58169c.getHolder().setFormat(-3);
    }

    /* renamed from: h */
    public final void m62884h(String rtspUrl) {
        C6518a.m23605j(getContext(), C8207R.string.ic_push_success).m23623s();
        C16312o1.m63064m().m63073t(new b());
        C16312o1.m63064m().m63072s(getContext(), this.f58170d.getCommand(), this.f58170d.getIp(), this.f58170d.getPort(), rtspUrl);
    }

    @Subscribe
    public void handlePush(C33976c event) {
        int iM137252c = event.m137252c();
        if (iM137252c == 0) {
            m62884h(event.m137251b());
        } else if (iM137252c == 2) {
            m62883g(event.m137250a());
        } else if (iM137252c == 1) {
            m62885i();
        }
    }

    /* renamed from: i */
    public final void m62885i() {
        C6335d.m22919d().mo22954v("推流已结束");
        if (Build.VERSION.SDK_INT >= 26) {
            getContext().stopService(new Intent(getContext(), (Class<?>) CapScreenService.class));
        }
    }

    /* renamed from: j */
    public final void m62886j() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: l */
    public final void m62888l() {
        getContext().startActivity(new Intent(getContext(), (Class<?>) com.chaoxing.mobile.intelligentclassroom.StudentShowNetActivity.class));
    }

    /* renamed from: o */
    public void m62891o(int resId) {
        m62892p(getContext().getResources().getString(resId));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m62886j();
        if (this.f58171e == null) {
            this.f58171e = new c(this, null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        getContext().registerReceiver(this.f58171e, intentFilter);
        setKeepScreenOn(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m62893q();
        try {
            if (this.f58171e != null) {
                getContext().unregisterReceiver(this.f58171e);
                this.f58171e = null;
            }
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
        }
        setKeepScreenOn(false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        this.f58174h = event.getRawX();
        this.f58175i = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m62894r();
                }
            } else {
                this.f58172f = 0.0f;
                this.f58173g = 0.0f;
                if (Math.abs(this.f58174h - this.f58176j) < 4.0f && Math.abs(this.f58175i - this.f58177k) < 4.0f) {
                    C16233c2.m62796c(getContext()).m62798e();
                    Intent intent = new Intent(getContext(), (Class<?>) StudentShowFinishActivity.class);
                    intent.setFlags(268435456);
                    getContext().startActivity(intent);
                }
            }
        } else {
            this.f58176j = event.getRawX();
            this.f58177k = event.getRawY();
            this.f58172f = event.getX();
            this.f58173g = event.getY();
        }
        return true;
    }

    /* renamed from: p */
    public void m62892p(String res) {
        C6518a.m23606k(getContext(), res).m23623s();
        C16312o1.m63064m().m63066l();
        EasyScreenLiveAPI.stopPush();
        if (this.f58170d.getCommand() == 10) {
            C16312o1.m63064m().m63071r(getContext(), 11, this.f58170d.getIp(), this.f58170d.getPort());
            return;
        }
        if (this.f58170d.getCommand() == 21) {
            C16312o1.m63064m().m63071r(getContext(), 22, this.f58170d.getIp(), this.f58170d.getPort());
        } else if (this.f58170d.getCommand() == 4) {
            C16312o1.m63064m().m63071r(getContext(), 5, this.f58170d.getIp(), this.f58170d.getPort());
            EventBus.getDefault().post(new C33977d(false));
        }
    }

    /* renamed from: q */
    public final void m62893q() {
        EventBus.getDefault().unregister(this);
    }
}
