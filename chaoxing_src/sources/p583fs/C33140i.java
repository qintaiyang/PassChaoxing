package p583fs;

import android.content.Context;
import android.os.Looper;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import java.util.List;
import p634hs.C33685b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fs.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33140i {

    /* renamed from: c */
    public static final String f127395c = "PersonBlacklistManager";

    /* renamed from: d */
    public static volatile C33140i f127396d;

    /* renamed from: a */
    public C33685b f127397a;

    /* renamed from: b */
    public Context f127398b;

    /* renamed from: d */
    public static /* synthetic */ Object m134542d(C33140i c33140i) {
        c33140i.f127397a.m136309o();
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Void m134543e(C33140i c33140i, String str, int i11) {
        c33140i.f127397a.m136311q(str, i11);
        return null;
    }

    /* renamed from: m */
    public static C33140i m134546m(Context context) {
        if (f127396d == null) {
            synchronized (C33140i.class) {
                try {
                    if (f127396d == null) {
                        f127396d = new C33140i(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f127396d;
    }

    /* renamed from: i */
    public BlackPersonEntity m134548i(String puid) {
        return this.f127397a.m136302g(puid);
    }

    /* renamed from: o */
    public void m134553o(final Context context, boolean isHomePage) {
        if (!isHomePage) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.d
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C33140i.m134542d(this.f127386a);
                }
            }).execute();
        } else {
            if (C33132a.m134534f(context)) {
                return;
            }
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.c
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C33140i.m134541c(this.f127384a, context);
                }
            }).execute();
        }
    }

    public C33140i(Context context) {
        this.f127398b = context;
        this.f127397a = C33685b.m136295j(context);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m134541c(C33140i c33140i, Context context) {
        c33140i.getClass();
        C33132a.m134538j(context);
        c33140i.f127397a.m136309o();
        return null;
    }

    /* renamed from: h */
    public int m134547h(String puid) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return -1;
        }
        return this.f127397a.m136298c(puid);
    }

    /* renamed from: j */
    public BlackedPersonEntity m134549j(String puid) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return null;
        }
        return this.f127397a.m136303h(puid);
    }

    /* renamed from: k */
    public void m134550k(final String puid, InterfaceC40499d<BlackedPersonEntity> callback) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.f
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return this.f127389a.f127397a.m136303h(puid);
            }
        }).mo31205b(callback);
    }

    /* renamed from: l */
    public List<BlackedPersonEntity> m134551l(String puids) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return null;
        }
        return this.f127397a.m136304i(puids);
    }

    /* renamed from: n */
    public void m134552n(final boolean reqNet, InterfaceC40499d<List<BlackPersonEntity>> callback) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.e
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return this.f127387a.f127397a.m136305k(reqNet);
            }
        }).mo31205b(callback);
    }

    /* renamed from: p */
    public void m134554p(InterfaceC40499d<List<BlackedPersonEntity>> callback) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.g
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return this.f127391a.f127397a.m136301f();
            }
        }).mo31205b(callback);
    }

    /* renamed from: q */
    public void m134555q(final String keyword, InterfaceC40499d<List<BlackPersonEntity>> callback) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.b
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return this.f127382a.f127397a.m136310p(keyword);
            }
        }).mo31205b(callback);
    }

    /* renamed from: r */
    public void m134556r(final String puid, final int deleted) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: fs.h
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C33140i.m134543e(this.f127392a, puid, deleted);
            }
        }).execute();
    }
}
