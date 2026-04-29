package p051bu;

import android.content.Context;
import com.chaoxing.libhtmleditor.manager.C7690g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bu.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3025h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.h$a */
    public static class a implements InterfaceC3024g {

        /* renamed from: a */
        public Context f3302a;

        @Override // p051bu.InterfaceC3024g
        public String getUrl() {
            return C7690g.m29186T(this.f3302a).m29233Z();
        }

        public a(Context context) {
            this.f3302a = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.h$b */
    public static class b implements InterfaceC3024g {

        /* renamed from: a */
        public Context f3303a;

        @Override // p051bu.InterfaceC3024g
        public String getUrl() {
            return C7690g.m29186T(this.f3303a).m29227S();
        }

        public b(Context context) {
            this.f3303a = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.h$c */
    public static class c implements InterfaceC3024g {

        /* renamed from: a */
        public Context f3304a;

        @Override // p051bu.InterfaceC3024g
        public String getUrl() {
            return C7690g.m29186T(this.f3304a).m29237d0();
        }

        public c(Context context) {
            this.f3304a = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bu.h$d */
    public static class d implements InterfaceC3024g {

        /* renamed from: a */
        public Context f3305a;

        @Override // p051bu.InterfaceC3024g
        public String getUrl() {
            return C7690g.m29186T(this.f3305a).m29226R();
        }

        public d(Context context) {
            this.f3305a = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    public static InterfaceC3024g m4677a(Context context) {
        return new a(context);
    }

    /* renamed from: b */
    public static InterfaceC3024g m4678b(Context context) {
        return new b(context);
    }

    /* renamed from: c */
    public static InterfaceC3024g m4679c(Context context) {
        return new c(context);
    }

    /* renamed from: d */
    public static InterfaceC3024g m4680d(Context context) {
        return new d(context);
    }
}
