package p295o3;

import java.io.File;
import p295o3.InterfaceC6315a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6318d implements InterfaceC6315a.a {

    /* renamed from: c */
    public final long f19487c;

    /* renamed from: d */
    public final c f19488d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$a */
    public class a implements c {

        /* renamed from: a */
        public final /* synthetic */ String f19489a;

        public a(String str) {
            this.f19489a = str;
        }

        @Override // p295o3.C6318d.c
        /* renamed from: a */
        public File mo21078a() {
            return new File(this.f19489a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$b */
    public class b implements c {

        /* renamed from: a */
        public final /* synthetic */ String f19490a;

        /* renamed from: b */
        public final /* synthetic */ String f19491b;

        public b(String str, String str2) {
            this.f19490a = str;
            this.f19491b = str2;
        }

        @Override // p295o3.C6318d.c
        /* renamed from: a */
        public File mo21078a() {
            return new File(this.f19490a, this.f19491b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.d$c */
    public interface c {
        /* renamed from: a */
        File mo21078a();
    }

    public C6318d(String str, long j9) {
        this(new a(str), j9);
    }

    public C6318d(String str, String str2, long j9) {
        this(new b(str, str2), j9);
    }

    @Override // p295o3.InterfaceC6315a.a
    public InterfaceC6315a build() {
        File fileMo21078a = this.f19488d.mo21078a();
        if (fileMo21078a == null) {
            return null;
        }
        if (fileMo21078a.isDirectory() || fileMo21078a.mkdirs()) {
            return C6319e.m21079d(fileMo21078a, this.f19487c);
        }
        return null;
    }

    public C6318d(c cVar, long j9) {
        this.f19487c = j9;
        this.f19488d = cVar;
    }
}
