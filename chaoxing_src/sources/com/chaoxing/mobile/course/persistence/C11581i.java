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
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11581i {

    /* renamed from: b */
    public static C11581i f39631b;

    /* renamed from: a */
    public final C11579h f39632a = new C11579h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44469a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44474f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$c */
    public class c extends AbstractC33340c<Result> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44476h(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$d */
    public class d extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ int f39636a;

        public d(final int val$groupActiveType) {
            this.f39636a = val$groupActiveType;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44470b(this.f39636a, responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$e */
    public class e extends AbstractC33340c<Result> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44472d(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$f */
    public class f extends AbstractC33340c<Result> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44471c(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$g */
    public class g extends AbstractC33340c<Result> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44475g(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i$h */
    public class h extends AbstractC33340c<Result> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11581i.this.f39632a.m44473e(responseBody.string());
        }
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44494d(int groupActiveType, String stuId) {
        return ((InterfaceC37478d) new C33346i().m135176k(new d(groupActiveType)).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154072F1(groupActiveType == 1 ? C40492a.m164819q(stuId) : C40492a.m164809o(stuId));
    }

    /* renamed from: c */
    public static C11581i m44492c() {
        if (f39631b == null) {
            synchronized (C11581i.class) {
                try {
                    if (f39631b == null) {
                        f39631b = new C11581i();
                    }
                } finally {
                }
            }
        }
        return f39631b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44493b(String apiUrl) {
        return ((InterfaceC37478d) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154072F1(apiUrl);
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m44496f(String apiUrl) {
        return ((InterfaceC37478d) new C33346i().m135176k(new e()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154072F1(apiUrl);
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m44497g(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new h()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m44498h(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: i */
    public LiveData<C32518b<Result>> m44499i(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new g()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44500j(String apiUrl, HashMap<String, Object> map) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: e */
    public LiveData<C32518b<Result>> m44495e(String knowledgeid, String courseid) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C37477c.m154047m(knowledgeid, courseid));
    }
}
