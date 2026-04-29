package p336rx;

import p336rx.exceptions.MissingBackpressureException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6838a {

    /* renamed from: a */
    public static final d f20607a;

    /* renamed from: b */
    public static final d f20608b;

    /* renamed from: c */
    public static final d f20609c;

    /* renamed from: d */
    public static final d f20610d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$a */
    public static final class a implements d {

        /* renamed from: a */
        public static final a f20611a = new a();

        @Override // p336rx.C6838a.d
        /* renamed from: a */
        public boolean mo22423a() {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$b */
    public static final class b implements d {

        /* renamed from: a */
        public static final b f20612a = new b();

        @Override // p336rx.C6838a.d
        /* renamed from: a */
        public boolean mo22423a() {
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$c */
    public static final class c implements d {

        /* renamed from: a */
        public static final c f20613a = new c();

        @Override // p336rx.C6838a.d
        /* renamed from: a */
        public boolean mo22423a() throws MissingBackpressureException {
            throw new MissingBackpressureException("Overflowed buffer");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.a$d */
    public interface d {
        /* renamed from: a */
        boolean mo22423a() throws MissingBackpressureException;
    }

    static {
        c cVar = c.f20613a;
        f20607a = cVar;
        f20608b = cVar;
        f20609c = b.f20612a;
        f20610d = a.f20611a;
    }

    public C6838a() {
        throw new IllegalStateException("No instances!");
    }
}
