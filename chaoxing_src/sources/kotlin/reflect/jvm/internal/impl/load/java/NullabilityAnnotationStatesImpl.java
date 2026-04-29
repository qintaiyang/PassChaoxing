package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36205e;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36408g;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class NullabilityAnnotationStatesImpl<T> implements InterfaceC36088v<T> {

    /* renamed from: b */
    @NotNull
    public final Map<C36203c, T> f134567b;

    /* renamed from: c */
    @NotNull
    public final LockBasedStorageManager f134568c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36408g<C36203c, T> f134569d;

    /* JADX WARN: Multi-variable type inference failed */
    public NullabilityAnnotationStatesImpl(@NotNull Map<C36203c, ? extends T> states) {
        C35645f0.m144276p(states, "states");
        this.f134567b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f134568c = lockBasedStorageManager;
        InterfaceC36408g<C36203c, T> interfaceC36408gMo148553b = lockBasedStorageManager.mo148553b(new InterfaceC39210l<C36203c, T>(this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStatesImpl$cache$1
            final /* synthetic */ NullabilityAnnotationStatesImpl<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final T invoke(C36203c it) {
                C35645f0.m144275o(it, "it");
                return (T) C36205e.m147326a(it, this.this$0.m145906b());
            }
        });
        C35645f0.m144275o(interfaceC36408gMo148553b, "storageManager.createMem…cificFqname(states)\n    }");
        this.f134569d = interfaceC36408gMo148553b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36088v
    @Nullable
    /* renamed from: a */
    public T mo145905a(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return this.f134569d.invoke(fqName);
    }

    @NotNull
    /* renamed from: b */
    public final Map<C36203c, T> m145906b() {
        return this.f134567b;
    }
}
