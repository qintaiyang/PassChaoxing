package p652ib;

import android.os.Handler;
import android.util.Log;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.sensetime.senseid.Frame;
import com.sensetime.senseid.LabelId;
import com.sensetime.senseid.Message;
import com.sensetime.senseid.api.SenseidApi;
import com.sensetime.senseid.api.SenseidApiInterface;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p713kb.C35297b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ib.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33948h {

    /* renamed from: g */
    public static final C33948h f129397g = new C33948h();

    /* renamed from: d */
    public SenseidApi f129401d;

    /* renamed from: f */
    public boolean f129403f;

    /* renamed from: a */
    public final ExecutorService f129398a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final Handler f129399b = new Handler();

    /* renamed from: c */
    public final List<InterfaceC33943c> f129400c = new CopyOnWriteArrayList();

    /* renamed from: e */
    public volatile int f129402e = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ib.h$a */
    public class a implements SenseidApiInterface.LogCallback {
        public a() {
        }

        @Override // com.sensetime.senseid.api.SenseidApiInterface.LogCallback
        public void onLog(String str) {
            Log.d("*****sensetime*****", " " + str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ib.h$b */
    public class b implements SenseidApiInterface.Callback {
        public b() {
        }

        @Override // com.sensetime.senseid.api.SenseidApiInterface.Callback
        public void onComplete(final int i11, final String str) {
            Log.d("zzzzzz2::", i11 + " " + str);
            C33948h.this.f129399b.post(new Runnable() { // from class: ib.j
                @Override // java.lang.Runnable
                public final void run() {
                    C33948h.this.m137092n(i11, str);
                }
            });
        }

        @Override // com.sensetime.senseid.api.SenseidApiInterface.Callback
        public void onUpdate(final int i11, final Message message) {
            Log.d("zzzzzz::", i11 + " " + message.toString());
            C33948h.this.f129399b.post(new Runnable() { // from class: ib.i
                @Override // java.lang.Runnable
                public final void run() {
                    C33948h.this.m137093o(i11, message);
                }
            });
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m137080b(C33948h c33948h, Frame frame) {
        if (c33948h.f129401d == null || c33948h.f129402e != 0) {
            return;
        }
        c33948h.f129401d.input(frame);
    }

    /* renamed from: c */
    public static /* synthetic */ void m137081c(C33948h c33948h) {
        if (c33948h.f129401d == null || c33948h.f129403f || c33948h.f129402e != 0) {
            return;
        }
        c33948h.f129401d.cancel();
        c33948h.f129401d.release();
    }

    /* renamed from: m */
    public static C33948h m137086m() {
        return f129397g;
    }

    /* renamed from: h */
    public void m137087h(InterfaceC33943c interfaceC33943c) {
        if (this.f129400c.contains(interfaceC33943c)) {
            return;
        }
        this.f129400c.add(interfaceC33943c);
    }

    /* renamed from: i */
    public void m137088i(final SenseSession senseSession) {
        this.f129398a.execute(new Runnable() { // from class: ib.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f129394a.m137091l(senseSession);
            }
        });
    }

    /* renamed from: j */
    public void m137089j(final Frame frame) {
        if (this.f129401d == null || this.f129402e != 0) {
            return;
        }
        this.f129398a.execute(new Runnable() { // from class: ib.e
            @Override // java.lang.Runnable
            public final void run() {
                C33948h.m137080b(this.f129392a, frame);
            }
        });
    }

    /* renamed from: k */
    public void m137090k() {
        this.f129399b.removeCallbacksAndMessages(null);
        this.f129398a.execute(new Runnable() { // from class: ib.g
            @Override // java.lang.Runnable
            public final void run() {
                C33948h.m137081c(this.f129396a);
            }
        });
    }

    /* renamed from: l */
    public final void m137091l(SenseSession senseSession) {
        if (this.f129403f) {
            return;
        }
        this.f129403f = true;
        SenseidApi senseidApi = new SenseidApi();
        this.f129401d = senseidApi;
        senseidApi.onLogConfig(true, new a());
        final int iInitialize = this.f129401d.initialize(LabelId.FACE, senseSession.biz_token, senseSession.request_id, senseSession.session_id, true);
        this.f129401d.setCallback(new b());
        if (iInitialize == 0) {
            this.f129401d.start();
        }
        this.f129402e = iInitialize;
        this.f129403f = false;
        this.f129399b.post(new Runnable() { // from class: ib.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f129390a.m137094p(iInitialize);
            }
        });
    }

    /* renamed from: n */
    public final void m137092n(int i11, String str) {
        for (InterfaceC33943c interfaceC33943c : this.f129400c) {
            C35297b c35297b = new C35297b();
            c35297b.f133299a = i11;
            c35297b.f133300b = str;
            interfaceC33943c.mo137076a(c35297b);
        }
    }

    /* renamed from: o */
    public final void m137093o(int i11, Message message) {
        for (InterfaceC33943c interfaceC33943c : this.f129400c) {
            C35297b c35297b = new C35297b();
            c35297b.f133299a = i11;
            c35297b.f133301c = message;
            interfaceC33943c.mo137078c(c35297b);
        }
    }

    /* renamed from: p */
    public final void m137094p(int i11) {
        Iterator<InterfaceC33943c> it = this.f129400c.iterator();
        while (it.hasNext()) {
            it.next().mo137077b(i11);
        }
    }

    /* renamed from: q */
    public void m137095q(InterfaceC33943c interfaceC33943c) {
        this.f129400c.remove(interfaceC33943c);
    }
}
