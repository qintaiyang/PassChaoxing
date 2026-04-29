package kotlinx.coroutines;

import f70.C32987a;
import f70.C32988b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.C35448g;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    @InterfaceC37239y1
    public final <T> void invoke(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        int i11 = C36769a.f136669a[ordinal()];
        if (i11 == 1) {
            C32987a.m134058d(interfaceC39210l, interfaceC35446e);
            return;
        }
        if (i11 == 2) {
            C35448g.m143523h(interfaceC39210l, interfaceC35446e);
        } else if (i11 == 3) {
            C32988b.m134061a(interfaceC39210l, interfaceC35446e);
        } else if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.CoroutineStart$a */
    public /* synthetic */ class C36769a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136669a;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            try {
                iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CoroutineStart.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f136669a = iArr;
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    @InterfaceC37239y1
    public final <R, T> void invoke(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        int i11 = C36769a.f136669a[ordinal()];
        if (i11 == 1) {
            C32987a.m134060f(interfaceC39214p, r11, interfaceC35446e, null, 4, null);
            return;
        }
        if (i11 == 2) {
            C35448g.m143524i(interfaceC39214p, r11, interfaceC35446e);
        } else if (i11 == 3) {
            C32988b.m134062b(interfaceC39214p, r11, interfaceC35446e);
        } else if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @InterfaceC37239y1
    public static /* synthetic */ void isLazy$annotations() {
    }
}
