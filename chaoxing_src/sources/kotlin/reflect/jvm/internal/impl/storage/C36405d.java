package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.storage.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36405d implements InterfaceC36411j {

    /* renamed from: b */
    @NotNull
    public final Lock f135980b;

    /* JADX WARN: Multi-variable type inference failed */
    public C36405d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C36405d(@NotNull Lock lock) {
        C35645f0.m144276p(lock, "lock");
        this.f135980b = lock;
    }

    @NotNull
    /* renamed from: a */
    public final Lock m148592a() {
        return this.f135980b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36411j
    public void lock() {
        this.f135980b.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.InterfaceC36411j
    public void unlock() {
        this.f135980b.unlock();
    }

    public /* synthetic */ C36405d(Lock lock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
