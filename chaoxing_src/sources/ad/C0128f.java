package ad;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.input.CInput;
import com.osfans.trime.core.Rime;
import java.io.IOException;
import p1152zc.C41924e;
import p682jd.C35136b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ad.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0128f {

    /* renamed from: f */
    public static final String f380f = "rime/dict";

    /* renamed from: g */
    public static final String f381g = "rime/opencc";

    /* renamed from: h */
    public static final String f382h = "rime/config";

    /* renamed from: i */
    public static final String f383i = "trime";

    /* renamed from: j */
    public static final int f384j = 2;

    /* renamed from: k */
    public static final int f385k = 1;

    /* renamed from: l */
    public static final int f386l = 1;

    /* renamed from: m */
    public static final int f387m = 2;

    /* renamed from: n */
    public static final C0128f f388n = new C0128f();

    /* renamed from: o */
    public static volatile boolean f389o = false;

    /* renamed from: p */
    public static volatile boolean f390p = false;

    /* renamed from: e */
    public final Object f395e = new Object();

    /* renamed from: a */
    public C0129g f391a = new C0129g();

    /* renamed from: b */
    public C0130h f392b = new C0130h();

    /* renamed from: c */
    public C0131i f393c = new C0131i();

    /* renamed from: d */
    public C0132j f394d = new C0132j();

    /* renamed from: a */
    public static /* synthetic */ void m623a(Boolean bool) {
        f389o = bool == Boolean.TRUE;
        if (f389o) {
            CInput.m28639l();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m624b(C0128f c0128f, Context context, boolean z11, MutableLiveData mutableLiveData) {
        boolean zM634g;
        synchronized (c0128f.f395e) {
            zM634g = c0128f.m634g(context, z11);
        }
        mutableLiveData.postValue(Boolean.valueOf(zM634g));
    }

    /* renamed from: c */
    public static /* synthetic */ void m625c(C0128f c0128f, MutableLiveData mutableLiveData) {
        if (f390p) {
            c0128f.getClass();
        } else {
            synchronized (c0128f.f395e) {
                try {
                    if (!f390p) {
                        Rime.init();
                        Rime.init2(false);
                        C41924e.m169615b().m169631p(f383i);
                        f390p = true;
                    }
                } finally {
                }
            }
        }
        mutableLiveData.postValue(Boolean.TRUE);
    }

    /* renamed from: h */
    public static C0128f m627h() {
        return f388n;
    }

    /* renamed from: i */
    public static boolean m628i() {
        return f389o;
    }

    /* renamed from: j */
    public static boolean m629j() {
        return f390p;
    }

    /* renamed from: l */
    public static void m631l() {
        if (f389o) {
            f388n.m633f().observeForever(new Observer() { // from class: ad.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C0128f.m626d((Boolean) obj);
                }
            });
        }
    }

    /* renamed from: e */
    public final LiveData<Boolean> m632e(final Context context, final boolean z11) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: ad.e
            @Override // java.lang.Runnable
            public final void run() {
                C0128f.m624b(this.f376a, context, z11, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: f */
    public final LiveData<Boolean> m633f() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: ad.d
            @Override // java.lang.Runnable
            public final void run() {
                C0128f.m625c(this.f374a, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: g */
    public final boolean m634g(Context context, boolean z11) throws IOException {
        boolean zMo621b = this.f391a.mo621b(context, z11);
        boolean zMo621b2 = this.f392b.mo621b(context, z11);
        boolean zMo621b3 = this.f393c.mo621b(context, z11);
        boolean zMo621b4 = this.f394d.mo621b(context, z11);
        if (zMo621b && zMo621b2 && zMo621b3 && zMo621b4) {
            return true;
        }
        return this.f391a.mo622c() && this.f392b.mo622c() && this.f393c.mo622c() && this.f394d.mo622c();
    }

    /* renamed from: d */
    public static /* synthetic */ void m626d(Boolean bool) {
        if (bool.booleanValue()) {
            CInput.m28640m();
        }
    }

    @MainThread
    /* renamed from: k */
    public static void m630k(Context context, boolean z11) {
        Context applicationContext = context.getApplicationContext();
        C35136b.m139325l(applicationContext);
        C41924e.m169616q(applicationContext);
        f388n.m632e(applicationContext, z11).observeForever(new Observer() { // from class: ad.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C0128f.m623a((Boolean) obj);
            }
        });
    }
}
