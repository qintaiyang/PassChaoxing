package cl;

import com.fanzhou.loader.Result;
import de.C32535s;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3198b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cl.b$a */
    public class a implements InterfaceC39534f<Result> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
        }
    }

    /* renamed from: a */
    public void m5553a(String url) {
        ((InterfaceC3197a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC3197a.class)).m5552a(url).mo160392i(new a());
    }
}
