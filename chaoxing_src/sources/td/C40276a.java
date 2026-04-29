package td;

import android.content.Context;
import ie.C33968n;
import ie.InterfaceC33958d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: td.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40276a {

    /* renamed from: a */
    public static InterfaceC40277b f146657a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: td.a$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Context f146658a;

        public a(final Context val$context) {
            this.f146658a = val$context;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            C40276a.f146657a.mo94030b(this.f146658a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: td.a$b */
    public class b implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Context f146659a;

        public b(final Context val$context) {
            this.f146659a = val$context;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            C40276a.f146657a.mo94029a(this.f146659a);
        }
    }

    /* renamed from: b */
    public static void m163544b(Context context) {
        if (f146657a != null) {
            C33968n.m137221b(new a(context));
        }
    }

    /* renamed from: c */
    public static void m163545c(Context context) {
        if (f146657a != null) {
            C33968n.m137221b(new b(context));
        }
    }

    /* renamed from: d */
    public static void m163546d(InterfaceC40277b umengApi) {
        f146657a = umengApi;
    }
}
