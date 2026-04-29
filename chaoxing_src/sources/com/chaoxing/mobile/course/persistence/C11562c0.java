package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.C21883s;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11562c0 {

    /* renamed from: b */
    public static volatile C11562c0 f39560b;

    /* renamed from: a */
    public C11560b0 f39561a = new C11560b0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.c0$a */
    public class a extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ int f39562a;

        public a(final int val$mode) {
            this.f39562a = val$mode;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11562c0.this.f39561a.m44317b(responseBody.string(), this.f39562a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.c0$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            Result result = new Result();
            result.setRawData(strString);
            C11562c0.this.f39561a.m44318c(result);
            return result;
        }
    }

    /* renamed from: d */
    public static C11562c0 m44337d() {
        if (f39560b == null) {
            synchronized (C11562c0.class) {
                try {
                    if (f39560b == null) {
                        f39560b = new C11562c0();
                    }
                } finally {
                }
            }
        }
        return f39560b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44338b(int type, String courseId, int handle, long catalogId) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new b()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154187u1(C21883s.m87110j4(type, courseId, handle, catalogId));
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m44339c(int mode, int currentShowMode) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new a(mode)).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154182t(C21883s.m87095i4(currentShowMode));
    }
}
