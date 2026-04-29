package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;
import p746lm.InterfaceC37478d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11603x {

    /* renamed from: b */
    public static C11603x f39780b;

    /* renamed from: a */
    public final C11577g f39781a = new C11577g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44464e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44465f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$c */
    public class c extends AbstractC33340c<Result> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44462b(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$d */
    public class d extends AbstractC33340c<Result> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44463c(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$e */
    public class e extends AbstractC33340c<Result> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44461a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$f */
    public class f extends AbstractC33340c<Result> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44464e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$g */
    public class g extends AbstractC33340c<Result> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44464e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.x$h */
    public class h extends AbstractC33340c<Result> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11603x.this.f39781a.m44464e(responseBody.string());
        }
    }

    /* renamed from: f */
    public static C11603x m44687f() {
        if (f39780b == null) {
            synchronized (C11603x.class) {
                try {
                    if (f39780b == null) {
                        f39780b = new C11603x();
                    }
                } finally {
                }
            }
        }
        return f39780b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44688b(String activeId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new g()).m135169d(C32535s.a.f125886a, "https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154092M0(activeId);
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m44689c(String activeId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new e()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154085K(activeId);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44690d(String apiUrl) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154072F1(apiUrl);
    }

    /* renamed from: e */
    public LiveData<C32518b<Result>> m44691e(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m44692g(String aid) {
        return ((InterfaceC37478d) new C33346i().m135176k(new h()).m135169d(C32535s.a.f125887b, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154171p0(aid + "");
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m44693h(String activeId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154131c(activeId);
    }

    /* renamed from: i */
    public LiveData<C32518b<Result>> m44694i(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44695j(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }
}
