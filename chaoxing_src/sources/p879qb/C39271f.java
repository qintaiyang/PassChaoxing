package p879qb;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32535s;
import ge.C33346i;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import o40.C38092b;
import org.json.JSONException;
import org.json.JSONObject;
import p963tb.C40267b;
import p983ub.C40492a;
import p983ub.C40493b;
import r40.InterfaceC39440o;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qb.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39271f {

    /* renamed from: e */
    public static final String f142749e = "f";

    /* renamed from: f */
    public static C39271f f142750f = null;

    /* renamed from: g */
    public static int f142751g = 30;

    /* renamed from: a */
    public InterfaceC34340b f142752a;

    /* renamed from: b */
    public volatile boolean f142753b;

    /* renamed from: c */
    public String f142754c;

    /* renamed from: d */
    public f f142755d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$a */
    public class a implements InterfaceC34352g0<C40493b> {
        public a() {
        }

        @Override // io.reactivex.InterfaceC34352g0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(C40493b result) {
            if (result == null || result.f147835a) {
                return;
            }
            C39271f.this.f142754c = null;
            if (C39271f.this.f142755d != null) {
                C39271f.this.f142755d.mo25901a(result.f147837c);
            }
            C39271f.this.m159830u();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b d11) {
            C39271f.this.f142752a = d11;
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable e11) {
            C6335d.m22919d().mo22953q(C39271f.f142749e, e11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$b */
    public class b implements InterfaceC39440o<AbstractC34882z<Throwable>, InterfaceC34344e0<?>> {
        public b() {
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<?> apply(AbstractC34882z<Throwable> throwableObservable) throws Exception {
            return AbstractC34882z.interval(C39271f.f142751g, TimeUnit.SECONDS);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$c */
    public class c implements InterfaceC39440o<Long, C40493b> {
        public c() {
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C40493b apply(Long aLong) throws Exception {
            if (C26117w.m106865q(C39271f.this.f142754c)) {
                C39271f c39271f = C39271f.this;
                c39271f.f142754c = c39271f.m159825p();
            }
            if (!C26117w.m106865q(C39271f.this.f142754c)) {
                C39271f c39271f2 = C39271f.this;
                return c39271f2.m159824o(c39271f2.f142754c);
            }
            C40493b c40493b = new C40493b();
            c40493b.f147835a = true;
            return c40493b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$d */
    public class d extends AbstractC22114a<String> {
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return C39271f.this.m159827r(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$e */
    public class e extends AbstractC22114a<C40493b> {
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40493b mo25639c(String json) throws IOException {
            return C39271f.this.m159826q(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qb.f$f */
    public interface f {
        /* renamed from: a */
        void mo25901a(String msg);
    }

    /* renamed from: r */
    public final String m159827r(String ss2) {
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optBoolean("status", false)) {
                return jSONObject.optString("version");
            }
            return null;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: s */
    public void m159828s(f offLineListener) {
        m159829t(false, offLineListener);
    }

    /* renamed from: u */
    public void m159830u() {
        this.f142755d = null;
        InterfaceC34340b interfaceC34340b = this.f142752a;
        if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
            this.f142752a.dispose();
        }
        this.f142753b = false;
        this.f142752a = null;
    }

    /* renamed from: n */
    public static C39271f m159822n() {
        if (f142750f == null) {
            synchronized (C39271f.class) {
                try {
                    if (f142750f == null) {
                        f142750f = new C39271f();
                    }
                } finally {
                }
            }
        }
        return f142750f;
    }

    /* renamed from: m */
    public final void m159823m() {
        if (this.f142753b) {
            return;
        }
        synchronized (C39271f.class) {
            try {
                if (this.f142753b) {
                    return;
                }
                this.f142753b = true;
                AbstractC34882z.interval(0L, f142751g, TimeUnit.SECONDS).map(new c()).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).retryWhen(new b()).subscribe(new a());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public final C40493b m159826q(String ss2) {
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            C40493b c40493b = new C40493b();
            c40493b.f147835a = jSONObject.optBoolean("status", true);
            c40493b.f147837c = jSONObject.optString("mes");
            return c40493b;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: t */
    public void m159829t(boolean getNewVersion, f offLineListener) {
        this.f142755d = offLineListener;
        if (getNewVersion) {
            this.f142754c = null;
        }
        m159823m();
    }

    /* renamed from: o */
    public final C40493b m159824o(String version) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return null;
        }
        try {
            C39533e0<C40493b> c39533e0Execute = ((InterfaceC39266a) new C33346i().m135176k(new e(C8104e.m30969l().m30979m(), null, new InterfaceC22118e() { // from class: qb.d
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    C39271f.m159811b();
                }
            })).m135169d(C32535s.a.f125887b, C40267b.f146618h).m160426g(InterfaceC39266a.class)).m159757d(C40492a.m164636B1(puid, version)).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                return c39533e0Execute.m160413a();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: p */
    public final String m159825p() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return null;
        }
        try {
            C39533e0<String> c39533e0Execute = ((InterfaceC39266a) new C33346i().m135176k(new d(C8104e.m30969l().m30979m(), null, new InterfaceC22118e() { // from class: qb.e
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    C39271f.m159810a();
                }
            })).m135169d(C32535s.a.f125887b, C40267b.f146618h).m160426g(InterfaceC39266a.class)).m159755b(C40492a.m164641C1(puid)).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                return c39533e0Execute.m160413a();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m159810a() {
    }

    /* renamed from: b */
    public static /* synthetic */ void m159811b() {
    }
}
