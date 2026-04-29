package k40;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;
import k40.C35258i;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC35261l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.l$b */
    public interface b {
        /* renamed from: a */
        boolean mo140335a(@NonNull Object obj);

        /* renamed from: b */
        void mo140336b(@NonNull Object obj);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.l$c */
    public static class c implements b {

        /* renamed from: a */
        public final Set<Integer> f133172a;

        public c() {
            this.f133172a = new HashSet(3);
        }

        @Override // k40.AbstractC35261l.b
        /* renamed from: a */
        public boolean mo140335a(@NonNull Object obj) {
            return this.f133172a.contains(m140337c(obj));
        }

        @Override // k40.AbstractC35261l.b
        /* renamed from: b */
        public void mo140336b(@NonNull Object obj) {
            this.f133172a.add(m140337c(obj));
        }

        @NonNull
        /* renamed from: c */
        public static Integer m140337c(@NonNull Object obj) {
            return Integer.valueOf(System.identityHashCode(obj));
        }
    }

    @NonNull
    /* renamed from: a */
    public static String m140329a(@NonNull C35258i.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        m140332d(sb2, new c(), aVar);
        return sb2.toString();
    }

    @NonNull
    /* renamed from: b */
    public static String m140330b(@NonNull C35258i.c cVar) {
        StringBuilder sb2 = new StringBuilder();
        m140333e(sb2, new c(), cVar);
        return sb2.toString();
    }

    @NonNull
    /* renamed from: c */
    public static String m140331c(@NonNull C35258i.f fVar) {
        StringBuilder sb2 = new StringBuilder();
        m140334f(sb2, new c(), fVar);
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m140332d(@NonNull StringBuilder sb2, @NonNull b bVar, @NonNull C35258i.a aVar) {
        sb2.append("Grammar{id=0x");
        sb2.append(Integer.toHexString(System.identityHashCode(aVar)));
        sb2.append(",name=\"");
        sb2.append(aVar.name());
        sb2.append(C36700v0.f136558b);
        if (bVar.mo140335a(aVar)) {
            sb2.append(",[...]");
        } else {
            bVar.mo140336b(aVar);
            sb2.append(",tokens=[");
            boolean z11 = true;
            for (C35258i.f fVar : aVar.mo140282a()) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(',');
                }
                m140334f(sb2, bVar, fVar);
            }
            sb2.append(']');
        }
        sb2.append('}');
    }

    /* renamed from: e */
    public static void m140333e(@NonNull StringBuilder sb2, @NonNull b bVar, @NonNull C35258i.c cVar) {
        sb2.append("Pattern{id=0x");
        sb2.append(Integer.toHexString(System.identityHashCode(cVar)));
        if (bVar.mo140335a(cVar)) {
            sb2.append(",[...]");
        } else {
            bVar.mo140336b(cVar);
            sb2.append(",regex=\"");
            sb2.append(cVar.mo140304e());
            sb2.append(C36700v0.f136558b);
            if (cVar.mo140305f()) {
                sb2.append(",lookbehind=true");
            }
            if (cVar.mo140302c()) {
                sb2.append(",greedy=true");
            }
            if (cVar.mo140301a() != null) {
                sb2.append(",alias=\"");
                sb2.append(cVar.mo140301a());
                sb2.append(C36700v0.f136558b);
            }
            C35258i.a aVarMo140303d = cVar.mo140303d();
            if (aVarMo140303d != null) {
                sb2.append(",inside=");
                m140332d(sb2, bVar, aVarMo140303d);
            }
        }
        sb2.append('}');
    }

    /* renamed from: f */
    public static void m140334f(@NonNull StringBuilder sb2, @NonNull b bVar, @NonNull C35258i.f fVar) {
        sb2.append("Token{id=0x");
        sb2.append(Integer.toHexString(System.identityHashCode(fVar)));
        sb2.append(",name=\"");
        sb2.append(fVar.name());
        sb2.append(C36700v0.f136558b);
        if (bVar.mo140335a(fVar)) {
            sb2.append(",[...]");
        } else {
            bVar.mo140336b(fVar);
            sb2.append(",patterns=[");
            boolean z11 = true;
            for (C35258i.c cVar : fVar.mo140328a()) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(',');
                }
                m140333e(sb2, bVar, cVar);
            }
            sb2.append(']');
        }
        sb2.append('}');
    }
}
