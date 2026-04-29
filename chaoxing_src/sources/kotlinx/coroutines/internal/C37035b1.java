package kotlinx.coroutines.internal;

import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nExceptionsConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/WeakMapCtorCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37035b1 extends AbstractC37052k {

    /* renamed from: a */
    @NotNull
    public static final C37035b1 f137185a = new C37035b1();

    /* renamed from: b */
    @NotNull
    public static final ReentrantReadWriteLock f137186b = new ReentrantReadWriteLock();

    /* renamed from: c */
    @NotNull
    public static final WeakHashMap<Class<? extends Throwable>, InterfaceC39210l<Throwable, Throwable>> f137187c = new WeakHashMap<>();

    @Override // kotlinx.coroutines.internal.AbstractC37052k
    @NotNull
    /* renamed from: a */
    public InterfaceC39210l<Throwable, Throwable> mo152441a(@NotNull Class<? extends Throwable> cls) {
        ReentrantReadWriteLock reentrantReadWriteLock = f137186b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            InterfaceC39210l<Throwable, Throwable> interfaceC39210l = f137187c.get(cls);
            if (interfaceC39210l != null) {
                return interfaceC39210l;
            }
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i11 = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i12 = 0; i12 < readHoldCount; i12++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                WeakHashMap<Class<? extends Throwable>, InterfaceC39210l<Throwable, Throwable>> weakHashMap = f137187c;
                InterfaceC39210l<Throwable, Throwable> interfaceC39210l2 = weakHashMap.get(cls);
                if (interfaceC39210l2 != null) {
                    return interfaceC39210l2;
                }
                InterfaceC39210l<Throwable, Throwable> interfaceC39210lM152397b = ExceptionsConstructorKt.m152397b(cls);
                weakHashMap.put(cls, interfaceC39210lM152397b);
                while (i11 < readHoldCount) {
                    lock2.lock();
                    i11++;
                }
                writeLock.unlock();
                return interfaceC39210lM152397b;
            } finally {
                while (i11 < readHoldCount) {
                    lock2.lock();
                    i11++;
                }
                writeLock.unlock();
            }
        } finally {
            lock.unlock();
        }
    }
}
