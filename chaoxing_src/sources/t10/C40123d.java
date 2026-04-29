package t10;

import a10.C0054c;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import c10.C3084w;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.collections.C35393l0;
import kotlin.jvm.internal.C35645f0;
import l00.AbstractC37289a;
import l00.InterfaceC37290b;
import m00.C37590a;
import q50.InterfaceC39214p;
import s10.C39964a;
import v10.InterfaceC40612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t10.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40123d {

    /* renamed from: a */
    public final C3084w f146230a;

    /* renamed from: b */
    public final InterfaceC37290b f146231b;

    /* renamed from: c */
    public InterfaceC40612a f146232c;

    /* renamed from: d */
    public C39964a f146233d;

    /* renamed from: e */
    public volatile long f146234e;

    /* renamed from: f */
    public final Handler f146235f;

    /* renamed from: g */
    public volatile boolean f146236g;

    /* renamed from: h */
    public volatile boolean f146237h;

    public C40123d(C3084w rtc, InterfaceC37290b sdkLog) {
        C35645f0.m144276p(rtc, "rtc");
        C35645f0.m144276p(sdkLog, "sdkLog");
        this.f146230a = rtc;
        this.f146231b = sdkLog;
        this.f146234e = 1000L;
        sdkLog.mo153259d("RKStatusTask", "init ");
        HandlerThread handlerThread = new HandlerThread("rk-status");
        handlerThread.start();
        C37590a.m154509b().m154510a(handlerThread);
        this.f146235f = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: t10.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C40123d.m163104h(this.f146229a, message);
            }
        });
    }

    /* renamed from: h */
    public static final boolean m163104h(C40123d c40123d, Message it) {
        C35645f0.m144276p(it, "it");
        int i11 = it.what;
        if (i11 == 16) {
            c40123d.m163111j();
            return false;
        }
        if (i11 != 17) {
            return false;
        }
        c40123d.m163110i();
        return false;
    }

    /* renamed from: c */
    public final void m163105c() {
        this.f146231b.mo153259d("RKStatusTask", "destroy");
        m163112k();
        m163113l();
        this.f146235f.getLooper().quitSafely();
    }

    /* renamed from: d */
    public final void m163106d(long j11, InterfaceC40612a interfaceC40612a) {
        this.f146231b.mo153259d("RKStatusTask", "startVolume: cycleTime=" + j11 + " ");
        this.f146232c = interfaceC40612a;
        this.f146234e = j11;
        if (this.f146236g) {
            return;
        }
        this.f146235f.sendEmptyMessageDelayed(16, j11);
        this.f146236g = true;
    }

    /* renamed from: e */
    public final void m163107e(Runnable runnable) {
        C35645f0.m144276p(runnable, "runnable");
        AbstractC37289a.m153253b(this.f146235f, runnable);
    }

    /* renamed from: f */
    public final void m163108f(C39964a quality) {
        C35645f0.m144276p(quality, "quality");
        this.f146231b.mo153259d("RKStatusTask", "startQuality");
        if (this.f146237h) {
            return;
        }
        this.f146233d = quality;
        this.f146235f.sendEmptyMessageDelayed(17, C23470c.f86893b);
        this.f146237h = true;
    }

    /* renamed from: g */
    public final boolean m163109g(Callable callable) {
        C35645f0.m144276p(callable, "callable");
        return ((Boolean) AbstractC37289a.m153252a(this.f146235f, Boolean.FALSE, callable)).booleanValue();
    }

    /* renamed from: i */
    public final void m163110i() {
        C39964a c39964a = this.f146233d;
        if (c39964a != null) {
            c39964a.m162484a();
        }
        this.f146235f.sendEmptyMessageDelayed(17, C23470c.f86893b);
    }

    /* renamed from: j */
    public final void m163111j() {
        LinkedList linkedListM4875A0 = this.f146230a.m4875A0();
        C35645f0.m144273m(linkedListM4875A0);
        if (!linkedListM4875A0.isEmpty()) {
            final InterfaceC39214p interfaceC39214p = new InterfaceC39214p() { // from class: t10.a
                @Override // q50.InterfaceC39214p
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(C40123d.m163102a((C0054c) obj, (C0054c) obj2));
                }
            };
            C35393l0.m142678r0(linkedListM4875A0, new Comparator() { // from class: t10.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C40123d.m163103b(interfaceC39214p, obj, obj2);
                }
            });
            InterfaceC40612a interfaceC40612a = this.f146232c;
            if (interfaceC40612a != null) {
                interfaceC40612a.mo4914c(linkedListM4875A0);
            }
        }
        this.f146235f.sendEmptyMessageDelayed(16, this.f146234e);
    }

    /* renamed from: k */
    public final void m163112k() {
        C39964a c39964a = this.f146233d;
        if (c39964a != null) {
            c39964a.m162499p();
        }
        this.f146231b.mo153259d("RKStatusTask", "stopQuality");
        this.f146235f.removeMessages(17);
        this.f146237h = false;
    }

    /* renamed from: l */
    public final void m163113l() {
        this.f146231b.mo153259d("RKStatusTask", "stopVolume");
        this.f146235f.removeMessages(16);
        this.f146236g = false;
    }

    /* renamed from: a */
    public static final int m163102a(C0054c c0054c, C0054c c0054c2) {
        return c0054c2.m156f() - c0054c.m156f();
    }

    /* renamed from: b */
    public static final int m163103b(InterfaceC39214p interfaceC39214p, Object obj, Object obj2) {
        return ((Number) interfaceC39214p.invoke(obj, obj2)).intValue();
    }
}
