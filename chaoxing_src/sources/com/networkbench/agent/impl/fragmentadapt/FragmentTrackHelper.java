package com.networkbench.agent.impl.fragmentadapt;

import android.os.Bundle;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FragmentTrackHelper {

    /* renamed from: a */
    private static final String f110976a = "NBSAgent.FragmentTrackHelper";

    /* renamed from: b */
    private static final Set<InterfaceC29372c> f110977b = new HashSet();

    public static void addFragmentCallbacks(InterfaceC29372c interfaceC29372c) {
        Set<InterfaceC29372c> set = f110977b;
        if (set.contains(interfaceC29372c)) {
            return;
        }
        set.add(interfaceC29372c);
    }

    public static void onFragmentViewCreated(Object obj, View view, Bundle bundle) {
        try {
            if (!m118239a()) {
                Logger.debug(f110976a, "ui is close, skip");
                return;
            }
            if (C29374e.m118264d(obj)) {
                Iterator<InterfaceC29372c> it = f110977b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo118251a(obj, view, bundle);
                    } catch (Exception e11) {
                        Logger.warning(f110976a, "isFragmentVisible error" + e11);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.error(f110976a, "onFragmentViewCreated happened", th2);
        }
    }

    public static void removeFragmentCallbacks(InterfaceC29372c interfaceC29372c) {
        f110977b.remove(interfaceC29372c);
    }

    public static void trackFragmentPause(Object obj) {
        try {
            if (!m118239a()) {
                Logger.debug(f110976a, "ui is close, skip");
                return;
            }
            if (C29374e.m118264d(obj)) {
                Iterator<InterfaceC29372c> it = f110977b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo118256d(obj);
                    } catch (Exception e11) {
                        Logger.warning(f110976a, "isFragmentVisible error:" + e11);
                    }
                }
                NBSFragmentSession.fragmentPause(obj);
            }
        } catch (Throwable th2) {
            Logger.error(f110976a, "trackFragmentPause", th2);
        }
    }

    public static void trackFragmentResume(Object obj) {
        try {
            if (!m118239a()) {
                Logger.debug(f110976a, "ui is close, skip");
                return;
            }
            if (C29374e.m118264d(obj)) {
                Iterator<InterfaceC29372c> it = f110977b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo118255c(obj);
                    } catch (Exception e11) {
                        Logger.warning(f110976a, "isFragmentVisible error: " + e11);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.error(f110976a, "trackFragmentResume error", th2);
        }
    }

    public static void trackFragmentSetUserVisibleHint(Object obj, boolean z11) {
        try {
            if (!m118239a()) {
                Logger.debug(f110976a, "ui is close, skip");
                return;
            }
            if (C29374e.m118264d(obj)) {
                Iterator<InterfaceC29372c> it = f110977b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo118254b(obj, z11);
                    } catch (Exception e11) {
                        Logger.warning(f110976a, "isFragmentVisible error:" + e11);
                    }
                }
                NBSFragmentSession.setUserVisibleHint(C29374e.m118261a(obj), obj.getClass().getName());
            }
        } catch (Throwable th2) {
            Logger.error(f110976a, "trackFragmentSetUserVisibleHint", th2);
        }
    }

    public static void trackOnHiddenChanged(Object obj, boolean z11) {
        try {
            if (!m118239a()) {
                Logger.debug(f110976a, "ui is close, skip");
                return;
            }
            if (C29374e.m118264d(obj)) {
                Iterator<InterfaceC29372c> it = f110977b.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo118252a(obj, z11);
                    } catch (Exception e11) {
                        Logger.warning(f110976a, "isFragmentVisible error:" + e11);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.error(f110976a, "trackOnHiddenChanged", th2);
        }
    }

    /* renamed from: a */
    private static boolean m118239a() {
        return C29705p.m119822v().m119883ah();
    }
}
