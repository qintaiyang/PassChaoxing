package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11605z {

    /* renamed from: b */
    public static volatile C11605z f39791b;

    /* renamed from: a */
    public C11604y f39792a = new C11604y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.z$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11605z.this.f39792a.m44704a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.z$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            Result result = new Result();
            result.setRawData(strString);
            C11605z.this.f39792a.m44705b(result);
            return result;
        }
    }

    /* renamed from: c */
    public static C11605z m44707c() {
        if (f39791b == null) {
            synchronized (C11605z.class) {
                try {
                    if (f39791b == null) {
                        f39791b = new C11605z();
                    }
                } finally {
                }
            }
        }
        return f39791b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44708b() {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new a()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154082J(C37477c.m154043i());
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44709d(String dropClazzRecordId) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new b()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154175q1(C37477c.m154044j(dropClazzRecordId));
    }
}
