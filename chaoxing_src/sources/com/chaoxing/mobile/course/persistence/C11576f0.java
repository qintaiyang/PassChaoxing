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
/* renamed from: com.chaoxing.mobile.course.persistence.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11576f0 {

    /* renamed from: b */
    public static C11576f0 f39617b;

    /* renamed from: a */
    public final C11574e0 f39618a = new C11574e0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.f0$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11576f0.this.f39618a.m44450a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.f0$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11576f0.this.f39618a.m44450a(responseBody.string());
        }
    }

    /* renamed from: c */
    public static C11576f0 m44454c() {
        if (f39617b == null) {
            synchronized (C11576f0.class) {
                try {
                    if (f39617b == null) {
                        f39617b = new C11576f0();
                    }
                } finally {
                }
            }
        }
        return f39617b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44455b(HashMap<String, Object> map, String apiUrl) {
        return ((InterfaceC37478d) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44456d(String apiUrl) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154072F1(apiUrl);
    }
}
