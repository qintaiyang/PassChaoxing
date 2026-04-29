package p545eh;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.downloadspecial.InterfaceC12072a;
import com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32816b {

    /* renamed from: b */
    public static C32816b f126482b;

    /* renamed from: a */
    public final C32815a f126483a = new C32815a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eh.b$a */
    public class a extends AbstractC33340c<Object> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: a */
        public Object mo879a(ResponseBody responseBody) throws IOException {
            return C32816b.this.f126483a.m133488b(responseBody.string());
        }
    }

    /* renamed from: c */
    public static C32816b m133490c() {
        if (f126482b == null) {
            synchronized (C32816b.class) {
                try {
                    if (f126482b == null) {
                        f126482b = new C32816b();
                    }
                } finally {
                }
            }
        }
        return f126482b;
    }

    /* renamed from: b */
    public LiveData<C32518b<List<SubjectChapterItem>>> m133491b(String subjectId) {
        return ((InterfaceC12072a) C32535s.m132430b().m135176k(new a()).m135168c("https://special.chaoxing.com/").m160426g(InterfaceC12072a.class)).m46559a(subjectId);
    }
}
