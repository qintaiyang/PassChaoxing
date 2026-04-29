package androidx.fragment.app;

import androidx.annotation.MainThread;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FragmentManagerKt {
    public static /* synthetic */ void commit$default(FragmentManager fragmentManager, boolean z11, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static /* synthetic */ void commitNow$default(FragmentManager fragmentManager, boolean z11, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    public static /* synthetic */ void transaction$default(FragmentManager fragmentManager, boolean z11, boolean z12, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            if (z12) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z12) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static final void commit(@NotNull FragmentManager fragmentManager, boolean z11, @NotNull InterfaceC39210l<? super FragmentTransaction, C35487h2> interfaceC39210l) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @MainThread
    public static final void commitNow(@NotNull FragmentManager fragmentManager, boolean z11, @NotNull InterfaceC39210l<? super FragmentTransaction, C35487h2> interfaceC39210l) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    @InterfaceC35700o(message = "Use commit { .. } or commitNow { .. } extensions")
    public static final void transaction(@NotNull FragmentManager fragmentManager, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super FragmentTransaction, C35487h2> interfaceC39210l) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        interfaceC39210l.invoke(fragmentTransactionBeginTransaction);
        if (z11) {
            if (z12) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z12) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
