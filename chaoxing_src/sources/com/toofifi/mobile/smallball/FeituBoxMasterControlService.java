package com.toofifi.mobile.smallball;

import a30.ApplicationC0064a;
import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.component.view.ShSwitchView;
import com.toofifi.mobile.smallball.overlays.C30612a;
import com.toofifi.mobile.smallball.overlays.FloatView;
import com.toofifi.mobile.smallball.overlays.FloatingActionButton;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30694j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import u20.C40427g;
import u20.C40428h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FeituBoxMasterControlService extends Service implements View.OnClickListener {

    /* renamed from: T */
    public static final String f116783T = "FeituBoxMasterControlService";

    /* renamed from: A */
    public LinearLayout f116784A;

    /* renamed from: B */
    public int f116785B;

    /* renamed from: C */
    public int f116786C;

    /* renamed from: D */
    public int f116787D;

    /* renamed from: E */
    public int f116788E;

    /* renamed from: F */
    public int f116789F;

    /* renamed from: G */
    public int f116790G;

    /* renamed from: H */
    public int f116791H;

    /* renamed from: I */
    public int f116792I;

    /* renamed from: J */
    public int f116793J;

    /* renamed from: K */
    public int f116794K;

    /* renamed from: L */
    public boolean f116795L;

    /* renamed from: M */
    public String f116796M;

    /* renamed from: N */
    public String f116797N;

    /* renamed from: b */
    public FloatingActionButton f116804b;

    /* renamed from: c */
    public WindowManager.LayoutParams f116805c;

    /* renamed from: d */
    public PapaDeviceAdapter2 f116806d;

    /* renamed from: f */
    public RelativeLayout f116808f;

    /* renamed from: g */
    public TextView f116809g;

    /* renamed from: h */
    public RecyclerView f116810h;

    /* renamed from: i */
    public LinearLayout f116811i;

    /* renamed from: j */
    public LinearLayout f116812j;

    /* renamed from: k */
    public ShSwitchView f116813k;

    /* renamed from: l */
    public ShSwitchView f116814l;

    /* renamed from: m */
    public TextView f116815m;

    /* renamed from: n */
    public TextView f116816n;

    /* renamed from: o */
    public TextView f116817o;

    /* renamed from: p */
    public TextView f116818p;

    /* renamed from: q */
    public TextView f116819q;

    /* renamed from: r */
    public TextView f116820r;

    /* renamed from: s */
    public LinearLayout f116821s;

    /* renamed from: t */
    public TextView f116822t;

    /* renamed from: u */
    public ImageView f116823u;

    /* renamed from: v */
    public LinearLayout f116824v;

    /* renamed from: w */
    public LinearLayout f116825w;

    /* renamed from: x */
    public LinearLayout f116826x;

    /* renamed from: y */
    public LinearLayout f116827y;

    /* renamed from: a */
    public final IBinder f116803a = new BinderC30605j(this);

    /* renamed from: e */
    public List<C30610c> f116807e = new ArrayList();

    /* renamed from: z */
    public Lock f116828z = new ReentrantLock();

    /* renamed from: O */
    public Lock f116798O = new ReentrantLock();

    /* renamed from: P */
    public boolean f116799P = true;

    /* renamed from: Q */
    public int f116800Q = 1920;

    /* renamed from: R */
    public Handler f116801R = new HandlerC30603h();

    /* renamed from: S */
    public View.OnTouchListener f116802S = new ViewOnTouchListenerC30604i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$a */
    public class RunnableC30596a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30596a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM164304a = C40427g.m164304a();
            FeituBoxMasterControlService.this.f116807e.clear();
            if (iM164304a > 0) {
                FeituBoxMasterControlService.this.f116807e.addAll(C40427g.m164307d());
                if (FeituBoxMasterControlService.this.f116799P && !FeituBoxMasterControlService.this.f116806d.m124199t()) {
                    if (FeituBoxMasterControlService.this.f116815m.getVisibility() == 0) {
                        FeituBoxMasterControlService.this.f116815m.setText(iM164304a + "");
                        FeituBoxMasterControlService.this.f116806d.notifyDataSetChanged();
                    } else {
                        FeituBoxMasterControlService.m124169m(FeituBoxMasterControlService.this);
                    }
                    FeituBoxMasterControlService.this.m124180D();
                }
            } else {
                FeituBoxMasterControlService.this.m124181k();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$b */
    public class RunnableC30597b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f116830a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30597b(int i11) {
            this.f116830a = i11;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f116830a != 0 && !TextUtils.isEmpty(C40428h.f147602n)) {
                if (2 == this.f116830a) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                FeituBoxMasterControlService.this.m124183o(false);
                FeituBoxMasterControlService.this.m124181k();
            }
            FeituBoxMasterControlService.this.m124186w();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$c */
    public class RunnableC30598c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30598c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FeituBoxMasterControlService feituBoxMasterControlService = FeituBoxMasterControlService.this;
            FeituBoxMasterControlService.m124170n(feituBoxMasterControlService, feituBoxMasterControlService.f116805c.x, FeituBoxMasterControlService.this.f116805c.y, FeituBoxMasterControlService.this.f116805c.width, FeituBoxMasterControlService.this.f116805c.height);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$d */
    public class C30599d implements ShSwitchView.InterfaceC30588e {
        @Override // com.toofifi.mobile.component.view.ShSwitchView.InterfaceC30588e
        /* renamed from: a */
        public void mo124139a(boolean z11) {
            Log.e("small_debug", "rlayout_swv_snapshot.setOnSwitchStateChangeListener() isOn=" + z11 + ", call sendSmallBallUiEventCmd(CLICK_SMALLBALL_SNAPSHOT)");
            ApplicationC0064a.m247b().f216a.m123815u((byte) 5, 0, 0, 0, 0);
        }

        public C30599d(FeituBoxMasterControlService feituBoxMasterControlService) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$e */
    public class C30600e implements ShSwitchView.InterfaceC30588e {
        @Override // com.toofifi.mobile.component.view.ShSwitchView.InterfaceC30588e
        /* renamed from: a */
        public void mo124139a(boolean z11) {
            Log.e("small_debug", "rlayout_swv_speak.setOnSwitchStateChangeListener() isOn=" + z11 + ", call sendSmallBallUiEventCmd(CLICK_SMALLBALL_SPEAK)");
            ApplicationC0064a.m247b().f216a.m123815u((byte) 6, 0, 0, 0, 0);
        }

        public C30600e(FeituBoxMasterControlService feituBoxMasterControlService) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$f */
    public class ViewOnClickListenerC30601f implements View.OnClickListener {
        public ViewOnClickListenerC30601f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            FeituBoxMasterControlService.this.m124186w();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$g */
    public class ViewOnClickListenerC30602g implements View.OnClickListener {
        public ViewOnClickListenerC30602g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            FeituBoxMasterControlService.this.m124184s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$h */
    public class HandlerC30603h extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC30603h() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != 4247) {
                if (i11 != 4251) {
                    if (i11 == 4254 && FeituBoxMasterControlService.this == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw null;
                    }
                } else {
                    FeituBoxMasterControlService.this.m124183o(true);
                    FeituBoxMasterControlService.this.m124180D();
                    C40427g.f147544h.lock();
                    int i12 = C40427g.f147540d;
                    C40427g.f147544h.unlock();
                    C40427g.f147544h.lock();
                    int i13 = C40427g.f147541e;
                    C40427g.f147544h.unlock();
                    C40427g.f147544h.lock();
                    int i14 = C40427g.f147542f;
                    C40427g.f147544h.unlock();
                    if (1 == i12) {
                        FeituBoxMasterControlService.this.f116825w.setVisibility(8);
                    } else {
                        FeituBoxMasterControlService.this.f116825w.setVisibility(0);
                    }
                    LinearLayout linearLayout = FeituBoxMasterControlService.this.f116824v;
                    if (1 == i13) {
                        linearLayout.setVisibility(8);
                    } else {
                        linearLayout.setVisibility(0);
                    }
                    LinearLayout linearLayout2 = FeituBoxMasterControlService.this.f116784A;
                    if (i14 == 0) {
                        linearLayout2.setVisibility(8);
                    } else {
                        linearLayout2.setVisibility(0);
                    }
                }
            } else {
                FeituBoxMasterControlService.this.m124186w();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$i */
    public class ViewOnTouchListenerC30604i implements View.OnTouchListener {

        /* renamed from: a */
        public float f116836a;

        /* renamed from: b */
        public float f116837b;

        /* renamed from: c */
        public int f116838c;

        /* renamed from: d */
        public int f116839d;

        /* renamed from: e */
        public int f116840e = 0;

        public ViewOnTouchListenerC30604i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            int action = motionEvent.getAction();
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (this.f116840e == 0) {
                this.f116838c = FeituBoxMasterControlService.this.f116805c.x;
                this.f116839d = FeituBoxMasterControlService.this.f116805c.y;
            }
            if (action == 0) {
                this.f116836a = x11;
                this.f116837b = y11;
            } else if (action == 2) {
                if (motionEvent.getRawY() < FeituBoxMasterControlService.this.f116800Q) {
                    FeituBoxMasterControlService.this.f116805c.width = FeituBoxMasterControlService.this.f116804b.getParamW();
                    FeituBoxMasterControlService.this.f116805c.height = FeituBoxMasterControlService.this.f116804b.getParamH();
                    FeituBoxMasterControlService.this.f116805c.x += ((int) (x11 - this.f116836a)) / 3;
                    FeituBoxMasterControlService.this.f116805c.y += ((int) (y11 - this.f116837b)) / 3;
                    this.f116840e = 1;
                    FeituBoxMasterControlService.this.f116804b.getWindowManager().updateViewLayout(FeituBoxMasterControlService.this.f116804b, FeituBoxMasterControlService.this.f116805c);
                }
            } else if (action == 1) {
                int i11 = FeituBoxMasterControlService.this.f116805c.x;
                int i12 = FeituBoxMasterControlService.this.f116805c.y;
                if (Math.abs(this.f116838c - i11) <= 5 && Math.abs(this.f116839d - i12) <= 5) {
                    if (FeituBoxMasterControlService.this.f116815m.getVisibility() == 0) {
                        FeituBoxMasterControlService.this.m124184s();
                    }
                } else {
                    this.f116840e = 0;
                    Log.e(FeituBoxMasterControlService.f116783T, "onTouch()->ACTION_UP:floatParam.x=" + FeituBoxMasterControlService.this.f116805c.x + ",floatParam.y=" + FeituBoxMasterControlService.this.f116805c.y);
                    FeituBoxMasterControlService feituBoxMasterControlService = FeituBoxMasterControlService.this;
                    FeituBoxMasterControlService.m124170n(feituBoxMasterControlService, feituBoxMasterControlService.f116805c.x, FeituBoxMasterControlService.this.f116805c.y, FeituBoxMasterControlService.this.f116805c.width, FeituBoxMasterControlService.this.f116805c.height);
                }
            }
            return true;
        }
    }

    /* renamed from: l */
    public void m124182l(int i11) {
        C30685a.m124451u(2);
        if (i11 == 1) {
            this.f116801R.sendEmptyMessage(InterfaceC40426f.f147466Q0);
        }
        this.f116804b.post(new RunnableC30597b(i11));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.FeituBoxMasterControlService$j */
    public class BinderC30605j extends Binder {
        public BinderC30605j(FeituBoxMasterControlService feituBoxMasterControlService) {
        }
    }

    /* renamed from: m */
    public static void m124169m(FeituBoxMasterControlService feituBoxMasterControlService) {
        String str;
        feituBoxMasterControlService.m124185t((feituBoxMasterControlService.f116787D * feituBoxMasterControlService.f116807e.size()) + feituBoxMasterControlService.f116789F + feituBoxMasterControlService.f116790G);
        if (feituBoxMasterControlService.f116807e.size() > 6) {
            str = "(" + feituBoxMasterControlService.f116807e.size() + ")";
        } else {
            str = "";
        }
        feituBoxMasterControlService.f116797N = str;
        feituBoxMasterControlService.f116796M = ((Object) feituBoxMasterControlService.getResources().getText(C30454R.string.connected_channel)) + "";
        feituBoxMasterControlService.f116809g.setText(feituBoxMasterControlService.f116796M + feituBoxMasterControlService.f116797N);
        WindowManager.LayoutParams layoutParams = feituBoxMasterControlService.f116805c;
        int i11 = feituBoxMasterControlService.f116793J;
        layoutParams.width = i11;
        layoutParams.height = feituBoxMasterControlService.f116794K;
        feituBoxMasterControlService.f116804b.setParamW(i11);
        feituBoxMasterControlService.f116804b.setParamH(feituBoxMasterControlService.f116794K);
        feituBoxMasterControlService.f116804b.getWindowManager().updateViewLayout(feituBoxMasterControlService.f116804b, feituBoxMasterControlService.f116805c);
        try {
            feituBoxMasterControlService.f116806d.notifyDataSetChanged();
        } catch (IllegalStateException e11) {
            Log.e(f116783T, "IllegalStateException e=" + e11.toString());
        }
    }

    /* renamed from: C */
    public void m124179C() {
        this.f116804b.post(new RunnableC30598c());
    }

    /* renamed from: D */
    public void m124180D() throws Resources.NotFoundException {
        int i11;
        FloatingActionButton floatingActionButton = this.f116804b;
        if (floatingActionButton != null) {
            if (this.f116799P) {
                m124178B();
                floatingActionButton = this.f116804b;
                i11 = 0;
            } else {
                i11 = 8;
            }
            floatingActionButton.setVisibility(i11);
        }
    }

    /* renamed from: k */
    public void m124181k() {
        FloatingActionButton floatingActionButton = this.f116804b;
        if (floatingActionButton != null) {
            floatingActionButton.setVisibility(8);
        }
    }

    /* renamed from: o */
    public void m124183o(boolean z11) throws Resources.NotFoundException {
        this.f116799P = z11;
        m124180D();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f116803a;
    }

    @Override // android.app.Service
    public void onDestroy() throws IOException {
        FloatingActionButton floatingActionButton = this.f116804b;
        if (floatingActionButton != null) {
            floatingActionButton.m124202a();
        }
        stopSelf();
        super.onDestroy();
        C30685a.m124438h(f116783T, "onDestroy()");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) throws IOException {
        C30685a.m124438h(f116783T, "onStartCommand()");
        ApplicationC0064a.m247b().f217b = this;
        return super.onStartCommand(intent, i11, i12);
    }

    /* renamed from: s */
    public void m124184s() throws Resources.NotFoundException {
        this.f116815m.setVisibility(8);
        m124185t((this.f116787D * this.f116807e.size()) + this.f116789F + this.f116790G);
        C30612a c30612a = new C30612a(this.f116804b);
        c30612a.m124229n(this.f116788E);
        c30612a.m124231q(this.f116793J);
        c30612a.m124232r(this.f116788E);
        c30612a.m124233s(this.f116794K);
        c30612a.m124228l(getResources().getColor(C30454R.color.floatview_stroke));
        c30612a.m124230p(getResources().getColor(C30454R.color.floatview_bg));
        c30612a.m124224f(this.f116788E);
        c30612a.m124227k(0.0f);
        c30612a.m124225g(0);
        c30612a.m124226h(new C30609b(this));
        c30612a.m124223e();
        ApplicationC0064a.m247b().f216a.m123815u((byte) 7, 0, 0, 0, 0);
    }

    /* renamed from: t */
    public final void m124185t(int i11) {
        this.f116798O.lock();
        int i12 = this.f116792I;
        if (i11 >= i12 && i11 < (i12 = this.f116785B)) {
            this.f116794K = i11;
        } else {
            this.f116794K = i12;
        }
        this.f116798O.unlock();
    }

    /* renamed from: w */
    public void m124186w() throws Resources.NotFoundException {
        WindowManager.LayoutParams layoutParams = this.f116805c;
        FloatingActionButton.f116871g = 552;
        layoutParams.flags = 552;
        C30612a c30612a = new C30612a(this.f116804b);
        c30612a.m124229n(this.f116793J);
        c30612a.m124231q(this.f116788E);
        c30612a.m124232r(this.f116794K);
        c30612a.m124233s(this.f116788E);
        c30612a.m124228l(getResources().getColor(C30454R.color.floatview_bg));
        c30612a.m124230p(getResources().getColor(C30454R.color.floatview_stroke));
        c30612a.m124224f(0.0f);
        c30612a.m124227k(this.f116788E);
        c30612a.m124225g(0);
        c30612a.m124226h(new C30608a(this));
        c30612a.m124223e();
    }

    /* renamed from: z */
    public void m124187z() {
        if (this.f116795L) {
            Log.e(f116783T, "refreshData()->" + Arrays.toString(this.f116807e.toArray()));
            this.f116795L = false;
        }
        this.f116804b.post(new RunnableC30596a());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124170n(FeituBoxMasterControlService feituBoxMasterControlService, int i11, int i12, int i13, int i14) {
        feituBoxMasterControlService.getClass();
        if (i11 < 0) {
            float f11 = i13 * 0.0f;
            if (Math.abs(i11) > f11) {
                i11 = -((int) f11);
            } else if (i11 > 0) {
                int i15 = C40428h.f147596i;
                float f12 = i13 * 1.0f;
                if (i15 - i11 < f12) {
                    i11 = (int) (i15 - f12);
                }
            }
        }
        if (i12 < 0) {
            float f13 = i14 * 0.0f;
            if (Math.abs(i12) > f13) {
                i12 = -((int) f13);
            } else if (i12 > 0) {
                int i16 = C40428h.f147598j;
                float f14 = i14 * 1.0f;
                if (i16 - i12 < f14) {
                    i12 = (int) (i16 - f14);
                }
            }
        }
        WindowManager.LayoutParams layoutParams = feituBoxMasterControlService.f116805c;
        layoutParams.x = i11;
        layoutParams.y = i12;
        layoutParams.width = i13;
        layoutParams.height = i14;
        feituBoxMasterControlService.f116804b.m124207f(i11, i12);
        feituBoxMasterControlService.f116804b.m124203b(i13, i14);
        feituBoxMasterControlService.f116804b.getWindowManager().updateViewLayout(feituBoxMasterControlService.f116804b, feituBoxMasterControlService.f116805c);
    }

    /* renamed from: B */
    public void m124178B() throws Resources.NotFoundException {
        Resources resources;
        int i11;
        this.f116789F = getResources().getDimensionPixelOffset(C30454R.dimen.floatview_header);
        if (C40427g.f147550n == 0) {
            resources = getResources();
            i11 = C30454R.dimen.floatview_footer;
        } else {
            resources = getResources();
            i11 = C30454R.dimen.floatview_footer2;
        }
        this.f116790G = resources.getDimensionPixelOffset(i11);
        this.f116788E = getResources().getDimensionPixelOffset(C30454R.dimen.floatview_min);
        this.f116791H = getResources().getDimensionPixelOffset(C30454R.dimen.zk_floatball_width);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C30454R.dimen.float_item_height);
        this.f116787D = dimensionPixelOffset;
        int i12 = this.f116789F;
        int i13 = this.f116790G;
        this.f116785B = (dimensionPixelOffset * 6) + i12 + i13;
        int i14 = i12 + (dimensionPixelOffset * 2) + i13;
        this.f116786C = i14;
        this.f116792I = i14;
        this.f116793J = this.f116791H;
        this.f116794K = i14;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11;
        int i12;
        UdpService udpService;
        int i13;
        int i14;
        byte b11;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        int i15 = 0;
        if (id2 == C30694j.m124496a("ll_zk_wireless_snapshot")) {
            Log.e(f116783T, "ll_zk_wireless_snapshot.onclick() before call sendSmallBallUiEventCmd(CLICK_SMALLBALL_SNAPSHOT)");
            this.f116813k.m124137g(!r7.m124138h(), true, false);
            udpService = ApplicationC0064a.m247b().f216a;
            i13 = 0;
            i14 = 0;
            b11 = 5;
        } else if (id2 == C30694j.m124496a("ll_zk_wireless_speak")) {
            Log.e(f116783T, "ll_zk_wireless_speak.onclick() before call sendSmallBallUiEventCmd(CLICK_SMALLBALL_SPEAK)");
            this.f116814l.m124137g(!r7.m124138h(), true, false);
            udpService = ApplicationC0064a.m247b().f216a;
            i13 = 0;
            i14 = 0;
            b11 = 6;
        } else {
            if (id2 == C30694j.m124496a("ll_zk_wireless_preview")) {
                Log.e(f116783T, "ll_zk_wireless_preview.onclick() before call sendSmallBallUiEventCmd(CLICK_SMALLBALL_MIRROR_PREVIEW)");
                if (C40427g.f147548l == 0) {
                    i15 = 1;
                }
                C40427g.f147548l = i15;
                TextView textView = this.f116822t;
                if (i15 == 0) {
                    i11 = C30454R.string.zk_wireless_quarters;
                } else {
                    i11 = C30454R.string.zk_wireless_preview;
                }
                textView.setText(i11);
                ImageView imageView = this.f116823u;
                if (C40427g.f147548l == 0) {
                    i12 = C30454R.mipmap.zk_four_quarters;
                } else {
                    i12 = C30454R.mipmap.zk_preview;
                }
                imageView.setImageResource(i12);
                udpService = ApplicationC0064a.m247b().f216a;
                i13 = 0;
                i14 = 0;
                b11 = 9;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
        udpService.m123815u(b11, 0, 0, i13, i14);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i11;
        super.onConfigurationChanged(configuration);
        Log.e(f116783T, "onConfigurationChanged() newConfig=" + configuration.toString());
        this.f116816n.setText(C30454R.string.wireless_central_control);
        this.f116817o.setText(C30454R.string.zk_lock);
        this.f116818p.setText(C30454R.string.zk_host);
        this.f116819q.setText(C30454R.string.zk_wireless_snapshot);
        this.f116820r.setText(C30454R.string.zk_wireless_speak);
        TextView textView = this.f116822t;
        if (C40427g.f147548l == 0) {
            i11 = C30454R.string.zk_wireless_quarters;
        } else {
            i11 = C30454R.string.zk_wireless_preview;
        }
        textView.setText(i11);
    }

    @Override // android.app.Service
    public void onCreate() throws Resources.NotFoundException {
        int i11;
        int i12;
        int i13;
        super.onCreate();
        this.f116800Q = getResources().getDisplayMetrics().heightPixels + 40;
        FloatView floatView = (FloatView) View.inflate(this, C30454R.layout.floatview, null);
        this.f116809g = (TextView) floatView.findViewById(C30454R.id.dialog_title);
        this.f116810h = (RecyclerView) floatView.findViewById(C30454R.id.rv_floatview);
        this.f116808f = (RelativeLayout) floatView.findViewById(C30694j.m124496a("rl_floatview_up"));
        this.f116811i = (LinearLayout) floatView.findViewById(C30694j.m124496a("rl_floatview_bottom"));
        this.f116812j = (LinearLayout) floatView.findViewById(C30694j.m124496a("rl_floatview_bottom2"));
        this.f116813k = (ShSwitchView) floatView.findViewById(C30694j.m124496a("rlayout_swv_snapshot"));
        this.f116814l = (ShSwitchView) floatView.findViewById(C30694j.m124496a("rlayout_swv_speak"));
        this.f116816n = (TextView) floatView.findViewById(C30694j.m124496a("tv_wireless_central_control"));
        this.f116817o = (TextView) floatView.findViewById(C30694j.m124496a("tv_zk_lock"));
        this.f116818p = (TextView) floatView.findViewById(C30694j.m124496a("tv_zk_host"));
        this.f116819q = (TextView) floatView.findViewById(C30694j.m124496a("tv_zk_wireless_snapshot"));
        this.f116820r = (TextView) floatView.findViewById(C30694j.m124496a("tv_zk_wireless_speak"));
        this.f116821s = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_preview"));
        this.f116822t = (TextView) floatView.findViewById(C30694j.m124496a("tv_zk_wireless_preview"));
        this.f116823u = (ImageView) floatView.findViewById(C30694j.m124496a("iv_zk_preview"));
        this.f116824v = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_zk_wireless_snapshot"));
        this.f116825w = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_zk_wireless_speak"));
        this.f116826x = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_zk_wireless_preview"));
        this.f116827y = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_img_min"));
        TextView textView = this.f116822t;
        if (C40427g.f147548l == 0) {
            i11 = C30454R.string.zk_wireless_quarters;
        } else {
            i11 = C30454R.string.zk_wireless_preview;
        }
        textView.setText(i11);
        ImageView imageView = this.f116823u;
        if (C40427g.f147548l == 0) {
            i12 = C30454R.mipmap.zk_four_quarters;
        } else {
            i12 = C30454R.mipmap.zk_preview;
        }
        imageView.setImageResource(i12);
        LinearLayout linearLayout = this.f116821s;
        if (C40427g.f147549m == 0) {
            i13 = 8;
        } else {
            i13 = 0;
        }
        linearLayout.setVisibility(i13);
        this.f116824v.setOnClickListener(this);
        this.f116825w.setOnClickListener(this);
        this.f116826x.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) floatView.findViewById(C30694j.m124496a("ll_zk_mirror_settings"));
        this.f116784A = linearLayout2;
        linearLayout2.setOnClickListener(this);
        this.f116823u.setClickable(false);
        ShSwitchView shSwitchView = this.f116813k;
        if (shSwitchView != null && this.f116814l != null) {
            shSwitchView.setOnSwitchStateChangeListener(new C30599d(this));
            this.f116814l.setOnSwitchStateChangeListener(new C30600e(this));
        }
        this.f116815m = (TextView) floatView.findViewById(C30454R.id.sub_text);
        this.f116796M = ((Object) getResources().getText(C30454R.string.connected_channel)) + "";
        this.f116810h.setHasFixedSize(true);
        this.f116810h.setLayoutManager(new LinearLayoutManager(this));
        PapaDeviceAdapter2 papaDeviceAdapter2 = new PapaDeviceAdapter2(this.f116807e);
        this.f116806d = papaDeviceAdapter2;
        this.f116810h.setAdapter(papaDeviceAdapter2);
        if (C40427g.f147550n == 0) {
            this.f116811i.setVisibility(0);
            this.f116812j.setVisibility(8);
        } else {
            this.f116811i.setVisibility(8);
            this.f116812j.setVisibility(0);
        }
        m124178B();
        WindowManager.LayoutParams layoutParamsM124208a = FloatingActionButton.C30611a.m124208a(this);
        this.f116805c = layoutParamsM124208a;
        layoutParamsM124208a.width = this.f116793J;
        layoutParamsM124208a.height = this.f116794K;
        layoutParamsM124208a.y = 140;
        FloatingActionButton floatingActionButtonM124213f = new FloatingActionButton.C30611a(this).m124212e(true).m124210c(floatView, null).m124209b(8).m124211d(this.f116805c).m124213f();
        this.f116804b = floatingActionButtonM124213f;
        floatingActionButtonM124213f.setParamY(140);
        this.f116804b.setClickable(false);
        this.f116827y.setOnClickListener(new ViewOnClickListenerC30601f());
        this.f116815m.setOnClickListener(new ViewOnClickListenerC30602g());
        this.f116804b.setOnTouchListener(this.f116802S);
        this.f116815m.setOnTouchListener(this.f116802S);
        this.f116799P = true;
        m124180D();
        m124186w();
        m124181k();
    }
}
