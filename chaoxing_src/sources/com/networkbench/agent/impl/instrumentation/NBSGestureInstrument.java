package com.networkbench.agent.impl.instrumentation;

import android.view.KeyEvent;
import android.view.MotionEvent;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p403h.p404a.InterfaceC29387c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSGestureInstrument {
    private static final String TAG = "NBSAgent.NBSGestureInstrument";
    private static List<InterfaceC29387c> listeners = new CopyOnWriteArrayList();

    public static void dispatchKeyEvent(KeyEvent keyEvent) {
        try {
            if (!isGestureCollect()) {
                Logger.warning(TAG, "gesture collect not collect");
                return;
            }
            Iterator<InterfaceC29387c> it = listeners.iterator();
            while (it.hasNext()) {
                it.next().mo118294a(keyEvent);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error in dispatchKeyEvent", th2);
        }
    }

    public static void registerMotionEventListener(InterfaceC29387c interfaceC29387c) {
        Logger.debug(TAG, "NBSGestureInstrument  registerMotionEventListener !");
        listeners.add(interfaceC29387c);
    }

    public static void removeMotionEventListener(InterfaceC29387c interfaceC29387c) {
        listeners.remove(interfaceC29387c);
    }

    public static void dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (!isGestureCollect()) {
                Logger.warning(TAG, "gesture collect not collect");
                return;
            }
            Iterator<InterfaceC29387c> it = listeners.iterator();
            while (it.hasNext()) {
                it.next().mo118295a(motionEvent);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("dispatchTouchEvent has an error : ", th2);
        }
    }

    private static boolean isGestureCollect() {
        return C29705p.m119822v().m119883ah();
    }
}
