package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,414:1\n15#2:415\n15#2:416\n15#2:420\n15#2:423\n15#2:429\n15#2:430\n15#2:436\n15#2:439\n15#2:440\n15#2:441\n766#3:417\n857#3,2:418\n1855#3,2:421\n1747#3,3:424\n1855#3,2:427\n1855#3,2:431\n766#3:433\n857#3,2:434\n1855#3,2:437\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n*L\n166#1:415\n188#1:416\n213#1:420\n237#1:423\n279#1:429\n331#1:430\n343#1:436\n355#1:439\n382#1:440\n394#1:441\n189#1:417\n189#1:418,2\n226#1:421,2\n242#1:424,3\n251#1:427,2\n333#1:431,2\n338#1:433\n338#1:434,2\n346#1:437,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BroadcastChannelImpl<E> extends BufferedChannel<E> implements InterfaceC36810d<E> {

    /* renamed from: m */
    public final int f136717m;

    /* renamed from: n */
    @NotNull
    public final ReentrantLock f136718n;

    /* renamed from: o */
    @NotNull
    public List<? extends BufferedChannel<E>> f136719o;

    /* renamed from: p */
    @Nullable
    public Object f136720p;

    /* renamed from: q */
    @NotNull
    public final HashMap<InterfaceC37204j<?>, Object> f136721q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n*L\n1#1,414:1\n15#2:415\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n*L\n362#1:415\n*E\n"})
    /* renamed from: kotlinx.coroutines.channels.BroadcastChannelImpl$a */
    public final class C36800a extends BufferedChannel<E> {
        /* JADX WARN: Multi-variable type inference failed */
        public C36800a() {
            super(BroadcastChannelImpl.this.m151182J1(), null, 2, 0 == true ? 1 : 0);
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        /* renamed from: G1, reason: merged with bridge method [inline-methods] */
        public boolean mo151186P(@Nullable Throwable th2) {
            ReentrantLock reentrantLock = BroadcastChannelImpl.this.f136718n;
            BroadcastChannelImpl<E> broadcastChannelImpl = BroadcastChannelImpl.this;
            reentrantLock.lock();
            try {
                broadcastChannelImpl.m151185O1(this);
                return super.mo151186P(th2);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.BroadcastChannelImpl$b */
    public final class C36801b extends C36820n<E> {
        public C36801b() {
            super(1, BufferOverflow.DROP_OLDEST, null, 4, null);
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        /* renamed from: L1, reason: merged with bridge method [inline-methods] */
        public boolean mo151186P(@Nullable Throwable th2) {
            BroadcastChannelImpl.this.m151185O1(this);
            return super.mo151186P(th2);
        }
    }

    public BroadcastChannelImpl(int i11) {
        super(0, null);
        this.f136717m = i11;
        if (i11 >= 1 || i11 == -1) {
            this.f136718n = new ReentrantLock();
            this.f136719o = C35381h0.m142535J();
            this.f136720p = C36811e.f136780a;
            this.f136721q = new HashMap<>();
            return;
        }
        throw new IllegalArgumentException(("BroadcastChannel capacity must be positive or Channel.CONFLATED, but " + i11 + " was specified").toString());
    }

    /* renamed from: J1 */
    public final int m151182J1() {
        return this.f136717m;
    }

    /* renamed from: K1 */
    public final E m151183K1() {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            if (mo151190r()) {
                Throwable thM151287e0 = m151287e0();
                if (thM151287e0 == null) {
                    throw new IllegalStateException("This broadcast channel is closed");
                }
                throw thM151287e0;
            }
            if (this.f136720p == C36811e.f136780a) {
                throw new IllegalStateException("No value");
            }
            E e11 = (E) this.f136720p;
            reentrantLock.unlock();
            return e11;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Nullable
    /* renamed from: M1 */
    public final E m151184M1() {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            E e11 = null;
            if (!mo151311s() && this.f136720p != C36811e.f136780a) {
                e11 = (E) this.f136720p;
            }
            return e11;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O1 */
    public final void m151185O1(ReceiveChannel<? extends E> receiveChannel) {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            List<? extends BufferedChannel<E>> list = this.f136719o;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((BufferedChannel) obj) != receiveChannel) {
                    arrayList.add(obj);
                }
            }
            this.f136719o = arrayList;
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: P */
    public boolean mo151186P(@Nullable Throwable th2) {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.f136719o.iterator();
            while (it.hasNext()) {
                ((BufferedChannel) it.next()).mo151186P(th2);
            }
            this.f136720p = C36811e.f136780a;
            boolean zMo151186P = super.mo151186P(th2);
            reentrantLock.unlock();
            return zMo151186P;
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36810d
    @NotNull
    /* renamed from: d */
    public ReceiveChannel<E> mo151187d() {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            C36800a c36801b = this.f136717m == -1 ? new C36801b() : new C36800a();
            if (mo151190r() && this.f136720p == C36811e.f136780a) {
                ((BufferedChannel) c36801b).mo151191w(m151287e0());
                reentrantLock.unlock();
                return c36801b;
            }
            if (this.f136720p != C36811e.f136780a) {
                ((BufferedChannel) c36801b).mo151188e(m151183K1());
            }
            this.f136719o = C35411r0.m143202J4(this.f136719o, c36801b);
            reentrantLock.unlock();
            return c36801b;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    @NotNull
    /* renamed from: e */
    public Object mo151188e(E e11) {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            if (mo151190r()) {
                return super.mo151188e(e11);
            }
            List<? extends BufferedChannel<E>> list = this.f136719o;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((BufferedChannel) it.next()).mo151313s1()) {
                        return C36816j.f136798b.m151518b();
                    }
                }
            }
            if (this.f136717m == -1) {
                this.f136720p = e11;
            }
            Iterator<T> it2 = this.f136719o.iterator();
            while (it2.hasNext()) {
                ((BufferedChannel) it2.next()).mo151188e(e11);
            }
            return C36816j.f136798b.m151519c(C35487h2.f133515a);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: f1 */
    public void mo151189f1(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            Object objRemove = this.f136721q.remove(interfaceC37204j);
            if (objRemove != null) {
                interfaceC37204j.mo153043g(objRemove);
                reentrantLock.unlock();
            } else {
                C35487h2 c35487h2 = C35487h2.f133515a;
                reentrantLock.unlock();
                C37084j.m152652f(C37115p0.m152713a(interfaceC37204j.getContext()), null, CoroutineStart.UNDISPATCHED, new BroadcastChannelImpl$registerSelectForSend$2(this, obj, interfaceC37204j, null), 1, null);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: r */
    public boolean mo151190r() {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            return super.mo151190r();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f136720p != C36811e.f136780a) {
            str = "CONFLATED_ELEMENT=" + this.f136720p + "; ";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("BROADCAST=<");
        sb2.append(super.toString());
        sb2.append(">; SUBSCRIBERS=");
        sb2.append(C35411r0.m143370r3(this.f136719o, ";", "<", ">", 0, null, null, 56, null));
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    /* renamed from: w */
    public boolean mo151191w(@Nullable Throwable th2) {
        ReentrantLock reentrantLock = this.f136718n;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.f136719o.iterator();
            while (it.hasNext()) {
                ((BufferedChannel) it.next()).mo151191w(th2);
            }
            List<? extends BufferedChannel<E>> list = this.f136719o;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((BufferedChannel) obj).m151305o0()) {
                    arrayList.add(obj);
                }
            }
            this.f136719o = arrayList;
            boolean zMo151191w = super.mo151191w(th2);
            reentrantLock.unlock();
            return zMo151191w;
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007e -> B:30:0x0081). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.InterfaceC36825s
    @Nullable
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        BroadcastChannelImpl$send$1 broadcastChannelImpl$send$1;
        E e12;
        Iterator it;
        BroadcastChannelImpl<E> broadcastChannelImpl;
        if (interfaceC35446e instanceof BroadcastChannelImpl$send$1) {
            broadcastChannelImpl$send$1 = (BroadcastChannelImpl$send$1) interfaceC35446e;
            int i11 = broadcastChannelImpl$send$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                broadcastChannelImpl$send$1.label = i11 - Integer.MIN_VALUE;
            } else {
                broadcastChannelImpl$send$1 = new BroadcastChannelImpl$send$1(this, interfaceC35446e);
            }
        }
        Object obj = broadcastChannelImpl$send$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = broadcastChannelImpl$send$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            ReentrantLock reentrantLock = this.f136718n;
            reentrantLock.lock();
            try {
                if (mo151190r()) {
                    throw m151300m0();
                }
                if (this.f136717m == -1) {
                    this.f136720p = e11;
                }
                List<? extends BufferedChannel<E>> list = this.f136719o;
                reentrantLock.unlock();
                e12 = e11;
                it = list.iterator();
                broadcastChannelImpl = this;
                if (it.hasNext()) {
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) broadcastChannelImpl$send$1.L$2;
            Object obj2 = broadcastChannelImpl$send$1.L$1;
            broadcastChannelImpl = (BroadcastChannelImpl) broadcastChannelImpl$send$1.L$0;
            C35328a1.m140697n(obj);
            E e13 = obj2;
            if (((Boolean) obj).booleanValue() && broadcastChannelImpl.mo151190r()) {
                throw broadcastChannelImpl.m151300m0();
            }
            e12 = e13;
            if (it.hasNext()) {
                BufferedChannel bufferedChannel = (BufferedChannel) it.next();
                broadcastChannelImpl$send$1.L$0 = broadcastChannelImpl;
                broadcastChannelImpl$send$1.L$1 = e12;
                broadcastChannelImpl$send$1.L$2 = it;
                broadcastChannelImpl$send$1.label = 1;
                Object objMo151298l1 = bufferedChannel.mo151298l1(e12, broadcastChannelImpl$send$1);
                if (objMo151298l1 == objM143544l) {
                    return objM143544l;
                }
                e13 = e12;
                obj = objMo151298l1;
                if (((Boolean) obj).booleanValue()) {
                }
                e12 = e13;
                if (it.hasNext()) {
                    return C35487h2.f133515a;
                }
            }
        }
    }

    /* renamed from: L1 */
    public static /* synthetic */ void m151180L1() {
    }

    /* renamed from: N1 */
    public static /* synthetic */ void m151181N1() {
    }
}
