package p800o3;

import java.io.File;
import p800o3.InterfaceC38072a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38075d implements InterfaceC38072a.a {

    /* renamed from: c */
    public final long f140608c;

    /* renamed from: d */
    public final c f140609d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$a */
    public class a implements c {

        /* renamed from: a */
        public final /* synthetic */ String f140610a;

        public a(String str) {
            this.f140610a = str;
        }

        @Override // p800o3.C38075d.c
        /* renamed from: a */
        public File mo156781a() {
            return new File(this.f140610a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$b */
    public class b implements c {

        /* renamed from: a */
        public final /* synthetic */ String f140611a;

        /* renamed from: b */
        public final /* synthetic */ String f140612b;

        public b(String str, String str2) {
            this.f140611a = str;
            this.f140612b = str2;
        }

        @Override // p800o3.C38075d.c
        /* renamed from: a */
        public File mo156781a() {
            return new File(this.f140611a, this.f140612b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$c */
    public interface c {
        /* renamed from: a */
        File mo156781a();
    }

    public C38075d(String str, long j11) {
        this(new a(str), j11);
    }

    public C38075d(String str, String str2, long j11) {
        this(new b(str, str2), j11);
    }

    @Override // p800o3.InterfaceC38072a.a
    public InterfaceC38072a build() {
        File fileMo156781a = this.f140609d.mo156781a();
        if (fileMo156781a == null) {
            return null;
        }
        if (fileMo156781a.isDirectory() || fileMo156781a.mkdirs()) {
            return C38076e.m156782d(fileMo156781a, this.f140608c);
        }
        return null;
    }

    public C38075d(c cVar, long j11) {
        this.f140608c = j11;
        this.f140609d = cVar;
    }
}
