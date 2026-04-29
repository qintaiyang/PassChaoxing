package f60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC32982c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f60.c$a */
    public static final class a implements InterfaceC32982c {

        /* renamed from: a */
        @NotNull
        public static final a f127085a = new a();

        @Override // f60.InterfaceC32982c
        /* renamed from: a */
        public boolean mo134053a() {
            return false;
        }

        @Override // f60.InterfaceC32982c
        /* renamed from: b */
        public void mo134054b(@NotNull String filePath, @NotNull Position position, @NotNull String scopeFqName, @NotNull ScopeKind scopeKind, @NotNull String name) {
            C35645f0.m144276p(filePath, "filePath");
            C35645f0.m144276p(position, "position");
            C35645f0.m144276p(scopeFqName, "scopeFqName");
            C35645f0.m144276p(scopeKind, "scopeKind");
            C35645f0.m144276p(name, "name");
        }
    }

    /* renamed from: a */
    boolean mo134053a();

    /* renamed from: b */
    void mo134054b(@NotNull String str, @NotNull Position position, @NotNull String str2, @NotNull ScopeKind scopeKind, @NotNull String str3);
}
