package p933rx;

import p933rx.exceptions.MissingBackpressureException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39621a {

    /* renamed from: a */
    public static final d f143831a;

    /* renamed from: b */
    public static final d f143832b;

    /* renamed from: c */
    public static final d f143833c;

    /* renamed from: d */
    public static final d f143834d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$a */
    public static final class a implements d {

        /* renamed from: a */
        public static final a f143835a = new a();

        @Override // p933rx.C39621a.d
        /* renamed from: a */
        public boolean mo160869a() {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$b */
    public static final class b implements d {

        /* renamed from: a */
        public static final b f143836a = new b();

        @Override // p933rx.C39621a.d
        /* renamed from: a */
        public boolean mo160869a() {
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$c */
    public static final class c implements d {

        /* renamed from: a */
        public static final c f143837a = new c();

        @Override // p933rx.C39621a.d
        /* renamed from: a */
        public boolean mo160869a() throws MissingBackpressureException {
            throw new MissingBackpressureException("Overflowed buffer");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$d */
    public interface d {
        /* renamed from: a */
        boolean mo160869a() throws MissingBackpressureException;
    }

    static {
        c cVar = c.f143837a;
        f143831a = cVar;
        f143832b = cVar;
        f143833c = b.f143836a;
        f143834d = a.f143835a;
    }

    public C39621a() {
        throw new IllegalStateException("No instances!");
    }
}
