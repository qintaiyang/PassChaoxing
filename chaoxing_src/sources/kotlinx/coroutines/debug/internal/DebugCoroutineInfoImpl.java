package kotlinx.coroutines.debug.internal;

import h50.InterfaceC33545c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import kotlin.sequences.C36633q;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
@InterfaceC36762y0
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DebugCoroutineInfoImpl {

    @InterfaceC38922g
    @Nullable
    public volatile WeakReference<InterfaceC33545c> _lastObservedFrame;

    @InterfaceC38922g
    @NotNull
    public volatile String _state = C36845d.f136872a;

    /* renamed from: a */
    @Nullable
    public final C36850i f136837a;

    /* renamed from: b */
    @InterfaceC38922g
    public final long f136838b;

    /* renamed from: c */
    @NotNull
    public final WeakReference<InterfaceC35450i> f136839c;

    /* renamed from: d */
    public int f136840d;

    @InterfaceC38922g
    @Nullable
    public volatile Thread lastObservedThread;

    /* renamed from: j */
    public final synchronized void m151664j(@NotNull String str, @NotNull InterfaceC35446e<?> interfaceC35446e, boolean z11) {
        try {
            if (C35645f0.m144267g(this._state, C36845d.f136873b) && C35645f0.m144267g(str, C36845d.f136873b) && z11) {
                this.f136840d++;
            } else if (this.f136840d > 0 && C35645f0.m144267g(str, C36845d.f136874c)) {
                this.f136840d--;
                return;
            }
            if (C35645f0.m144267g(this._state, str) && C35645f0.m144267g(str, C36845d.f136874c) && m151660f() != null) {
                return;
            }
            this._state = str;
            m151663i(interfaceC35446e instanceof InterfaceC33545c ? (InterfaceC33545c) interfaceC35446e : null);
            this.lastObservedThread = C35645f0.m144267g(str, C36845d.f136873b) ? Thread.currentThread() : null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final List<StackTraceElement> m151656b() {
        C36850i c36850i = this.f136837a;
        return c36850i == null ? C35381h0.m142535J() : SequencesKt___SequencesKt.m149335I3(C36633q.m149599b(new DebugCoroutineInfoImpl$creationStackTrace$1(this, c36850i, null)));
    }

    @Nullable
    /* renamed from: c */
    public final InterfaceC35450i m151657c() {
        return this.f136839c.get();
    }

    @Nullable
    /* renamed from: d */
    public final C36850i m151658d() {
        return this.f136837a;
    }

    @Nullable
    /* renamed from: f */
    public final InterfaceC33545c m151660f() {
        WeakReference<InterfaceC33545c> weakReference = this._lastObservedFrame;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public final String m151661g() {
        return this._state;
    }

    /* renamed from: i */
    public final void m151663i(@Nullable InterfaceC33545c interfaceC33545c) {
        this._lastObservedFrame = interfaceC33545c != null ? new WeakReference<>(interfaceC33545c) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004b -> B:25:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:24:0x005f). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m151665k(AbstractC36629o<? super StackTraceElement> abstractC36629o, InterfaceC33545c interfaceC33545c, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        DebugCoroutineInfoImpl$yieldFrames$1 debugCoroutineInfoImpl$yieldFrames$1;
        DebugCoroutineInfoImpl debugCoroutineInfoImpl;
        if (interfaceC35446e instanceof DebugCoroutineInfoImpl$yieldFrames$1) {
            debugCoroutineInfoImpl$yieldFrames$1 = (DebugCoroutineInfoImpl$yieldFrames$1) interfaceC35446e;
            int i11 = debugCoroutineInfoImpl$yieldFrames$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                debugCoroutineInfoImpl$yieldFrames$1.label = i11 - Integer.MIN_VALUE;
            } else {
                debugCoroutineInfoImpl$yieldFrames$1 = new DebugCoroutineInfoImpl$yieldFrames$1(this, interfaceC35446e);
            }
        }
        Object obj = debugCoroutineInfoImpl$yieldFrames$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = debugCoroutineInfoImpl$yieldFrames$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            debugCoroutineInfoImpl = this;
            if (interfaceC33545c == null) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC33545c interfaceC33545c2 = (InterfaceC33545c) debugCoroutineInfoImpl$yieldFrames$1.L$2;
            AbstractC36629o<? super StackTraceElement> abstractC36629o2 = (AbstractC36629o) debugCoroutineInfoImpl$yieldFrames$1.L$1;
            debugCoroutineInfoImpl = (DebugCoroutineInfoImpl) debugCoroutineInfoImpl$yieldFrames$1.L$0;
            C35328a1.m140697n(obj);
            AbstractC36629o<? super StackTraceElement> abstractC36629o3 = abstractC36629o2;
            interfaceC33545c = interfaceC33545c2;
            abstractC36629o = abstractC36629o3;
            interfaceC33545c = interfaceC33545c.getCallerFrame();
            if (interfaceC33545c == null) {
                return C35487h2.f133515a;
            }
            if (interfaceC33545c == null) {
                StackTraceElement stackTraceElement = interfaceC33545c.getStackTraceElement();
                if (stackTraceElement != null) {
                    debugCoroutineInfoImpl$yieldFrames$1.L$0 = debugCoroutineInfoImpl;
                    debugCoroutineInfoImpl$yieldFrames$1.L$1 = abstractC36629o;
                    debugCoroutineInfoImpl$yieldFrames$1.L$2 = interfaceC33545c;
                    debugCoroutineInfoImpl$yieldFrames$1.label = 1;
                    if (abstractC36629o.mo149569a(stackTraceElement, debugCoroutineInfoImpl$yieldFrames$1) == objM143544l) {
                        return objM143544l;
                    }
                    InterfaceC33545c interfaceC33545c3 = interfaceC33545c;
                    abstractC36629o2 = abstractC36629o;
                    interfaceC33545c2 = interfaceC33545c3;
                    AbstractC36629o<? super StackTraceElement> abstractC36629o32 = abstractC36629o2;
                    interfaceC33545c = interfaceC33545c2;
                    abstractC36629o = abstractC36629o32;
                }
                interfaceC33545c = interfaceC33545c.getCallerFrame();
                if (interfaceC33545c == null) {
                }
                if (interfaceC33545c == null) {
                    return C35487h2.f133515a;
                }
            }
        }
    }

    @NotNull
    public String toString() {
        return "DebugCoroutineInfo(state=" + m151661g() + ",context=" + m151657c() + ')';
    }

    public DebugCoroutineInfoImpl(@Nullable InterfaceC35450i interfaceC35450i, @Nullable C36850i c36850i, long j11) {
        this.f136837a = c36850i;
        this.f136838b = j11;
        this.f136839c = new WeakReference<>(interfaceC35450i);
    }

    @NotNull
    /* renamed from: e */
    public final List<StackTraceElement> m151659e() {
        return m151656b();
    }

    @NotNull
    /* renamed from: h */
    public final List<StackTraceElement> m151662h() {
        InterfaceC33545c interfaceC33545cM151660f = m151660f();
        if (interfaceC33545cM151660f == null) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList();
        while (interfaceC33545cM151660f != null) {
            StackTraceElement stackTraceElement = interfaceC33545cM151660f.getStackTraceElement();
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
            interfaceC33545cM151660f = interfaceC33545cM151660f.getCallerFrame();
        }
        return arrayList;
    }
}
