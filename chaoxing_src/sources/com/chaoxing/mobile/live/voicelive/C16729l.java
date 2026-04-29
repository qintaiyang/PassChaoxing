package com.chaoxing.mobile.live.voicelive;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import p603gj.InterfaceC33361a;
import p684jg.C35147f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.voicelive.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16729l {

    /* renamed from: j */
    public static volatile C16729l f59575j;

    /* renamed from: a */
    public final WindowManager f59576a;

    /* renamed from: b */
    public final WindowManager.LayoutParams f59577b;

    /* renamed from: c */
    public C16723f f59578c;

    /* renamed from: d */
    public final Context f59579d;

    /* renamed from: f */
    public String f59581f;

    /* renamed from: g */
    public VoiceParams f59582g;

    /* renamed from: h */
    public InterfaceC16718a f59583h;

    /* renamed from: e */
    public final Handler f59580e = new Handler();

    /* renamed from: i */
    public final InterfaceC8103d f59584i = new c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.voicelive.l$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ VoiceParams val$params;

        /* renamed from: a */
        public static /* synthetic */ void m64906a(a aVar, int i11) {
            if (i11 == 1) {
                C16729l.this.m64902q();
            }
            if (C16729l.this.f59583h != null) {
                C16729l.this.f59583h.mo64847a(i11);
            }
        }

        public a(final VoiceParams val$params) {
            this.val$params = val$params;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8104e.m30969l().m30971d(C16729l.this.f59584i);
            if (C16729l.this.f59578c == null) {
                C16729l.this.f59578c = new C16723f(C16729l.this.f59579d);
                C16729l.this.f59578c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredWidth = C16729l.this.f59578c.getMeasuredWidth();
                C16729l.this.f59577b.x = (int) ((C6515e.m23597b(C16729l.this.f59576a).getWidth() - measuredWidth) - C6514d.m23592a(C16729l.this.f59579d, 8.0f));
                C16729l.this.f59577b.y = (int) (C6514d.m23592a(C16729l.this.f59579d, 92.0f) - C6515e.m23599d(C16729l.this.f59579d));
                C35147f.m139465e().m139478l(getClass().getName());
                C35147f.m139465e().m139474b(C16729l.this.f59579d);
                C16729l.this.f59577b.x = C35147f.m139471n(C16729l.this.f59579d, 76);
                C16729l.this.f59577b.y = C35147f.m139472o(C16729l.this.f59579d, 140, true);
                C35147f.m139465e().m139476i(C16729l.class.getName(), new C35147f.c().m139485d((int) C6514d.m23592a(C16729l.this.f59579d, 72.0f)).m139486e(C16729l.this.f59577b.x).m139487f(C16729l.this.f59577b.y));
                C16729l.this.f59578c.m64863p(C16729l.this.f59577b);
                C16729l.this.f59576a.addView(C16729l.this.f59578c, C16729l.this.f59577b);
                C16729l.this.f59578c.m64859l(this.val$params);
                C16729l.this.f59578c.m64862o(new InterfaceC16718a() { // from class: com.chaoxing.mobile.live.voicelive.k
                    @Override // com.chaoxing.mobile.live.voicelive.InterfaceC16718a
                    /* renamed from: a */
                    public final void mo64847a(int i11) {
                        C16729l.a.m64906a(this.f59574a, i11);
                    }
                });
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.l$b */
    public class b implements InterfaceC39534f<String> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.l$c */
    public class c extends C8115p {
        public c() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C16729l.this.m64902q();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C16729l.this.m64897l();
        }
    }

    /* renamed from: n */
    public void m64899n() {
        this.f59583h = null;
        C16723f c16723f = this.f59578c;
        if (c16723f != null) {
            c16723f.m64861n();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m64886a(C16729l c16729l) {
        WindowManager windowManager = c16729l.f59576a;
        if (windowManager != null) {
            windowManager.removeView(c16729l.f59578c);
        }
        c16729l.f59578c = null;
        C8104e.m30969l().m30988v(c16729l.f59584i);
    }

    /* renamed from: i */
    public static C16729l m64894i(Context context) {
        if (f59575j == null) {
            synchronized (C16729l.class) {
                try {
                    if (f59575j == null) {
                        f59575j = new C16729l(context);
                    }
                } finally {
                }
            }
        }
        return f59575j;
    }

    /* renamed from: j */
    public String m64895j() {
        return this.f59581f;
    }

    /* renamed from: k */
    public VoiceParams m64896k() {
        return this.f59582g;
    }

    /* renamed from: l */
    public void m64897l() {
        C16723f c16723f = this.f59578c;
        if (c16723f != null) {
            c16723f.m64853f();
        }
    }

    /* renamed from: m */
    public boolean m64898m(String liveId) {
        String str = this.f59581f;
        if (str == null && liveId == null) {
            return true;
        }
        if (str != null) {
            return str.equals(liveId);
        }
        return false;
    }

    /* renamed from: o */
    public void m64900o(String liveId) {
        this.f59581f = liveId;
    }

    /* renamed from: p */
    public void m64901p(InterfaceC16718a onStreamStatusChangeListener) {
        this.f59583h = onStreamStatusChangeListener;
    }

    /* renamed from: q */
    public void m64902q() {
        C16723f c16723f = this.f59578c;
        if (c16723f != null) {
            c16723f.m64864q();
        }
    }

    /* renamed from: r */
    public void m64903r(VoiceParams params) {
        this.f59582g = params;
        this.f59581f = params.getLiveId();
        this.f59580e.postDelayed(new a(params), 200L);
    }

    /* renamed from: s */
    public void m64904s(VoiceParams params) {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135223t(params.getStreamName(), params.getVdoid(), 4, 0).mo160392i(new b());
    }

    /* renamed from: t */
    public void m64905t() throws InterruptedException {
        C16723f c16723f = this.f59578c;
        if (c16723f != null) {
            c16723f.m64860m();
            this.f59580e.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.live.voicelive.j
                @Override // java.lang.Runnable
                public final void run() {
                    C16729l.m64886a(this.f59573a);
                }
            }, 300L);
            C35147f.m139465e().m139478l(getClass().getName());
        }
    }

    public C16729l(Context context) {
        int i11;
        this.f59579d = context.getApplicationContext();
        this.f59576a = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        this.f59577b = layoutParams;
        layoutParams.gravity = 8388659;
    }
}
