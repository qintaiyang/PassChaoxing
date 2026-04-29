package com.networkbench.agent.impl.instrumentation;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.asyncaction.C29118h;
import com.networkbench.agent.impl.asyncaction.C29123m;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOSHandlerInstrument {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static C29123m handlerController = new C29123m();
    private static final C29118h runnableController = new C29118h();

    public static final boolean postAtTime(Handler handler, Runnable runnable, long j11) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.postAtTime(runnable, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.postAtTime(runnable, j11);
            } catch (Throwable unused) {
                return handler.postAtTime(runnable, j11);
            }
        }
    }

    public static final boolean postDelayed(Handler handler, Runnable runnable, long j11) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.postDelayed(runnable, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.postDelayed(runnable, j11);
            } catch (Throwable unused) {
                return handler.postDelayed(runnable, j11);
            }
        }
    }

    public static final boolean post(Handler handler, Runnable runnable) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.post(runnable);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.post(runnable);
            } catch (Throwable unused) {
                return handler.post(runnable);
            }
        }
    }

    public static final boolean postAtFrontOfQueue(Handler handler, Runnable runnable) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.postAtFrontOfQueue(runnable);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.postAtFrontOfQueue(runnable);
            } catch (Throwable unused) {
                return handler.postAtFrontOfQueue(runnable);
            }
        }
    }

    public static final boolean sendEmptyMessage(Handler handler, int i11) {
        try {
            handlerController.m116860a(handler);
            return handler.sendEmptyMessage(i11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error sendEmptyMessage ", th2);
                return handler.sendEmptyMessage(i11);
            } catch (Throwable unused) {
                return handler.sendEmptyMessage(i11);
            }
        }
    }

    public static final boolean sendEmptyMessageAtTime(Handler handler, int i11, long j11) {
        try {
            handlerController.m116860a(handler);
            return handler.sendEmptyMessageAtTime(i11, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler", th2);
                return handler.sendEmptyMessageAtTime(i11, j11);
            } catch (Throwable unused) {
                return handler.sendEmptyMessageAtTime(i11, j11);
            }
        }
    }

    public static final boolean sendEmptyMessageDelayed(Handler handler, int i11, long j11) {
        try {
            handlerController.m116860a(handler);
            return handler.sendEmptyMessageDelayed(i11, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler", th2);
                return handler.sendEmptyMessageDelayed(i11, j11);
            } catch (Throwable unused) {
                return handler.sendEmptyMessageDelayed(i11, j11);
            }
        }
    }

    public static final boolean sendMessage(Handler handler, Message message) {
        try {
            handlerController.m116860a(handler);
            return handler.sendMessage(message);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error sendMessage ", th2);
                return handler.sendMessage(message);
            } catch (Throwable unused) {
                return handler.sendMessage(message);
            }
        }
    }

    public static final boolean sendMessageAtFrontOfQueue(Handler handler, Message message) {
        try {
            handlerController.m116860a(handler);
            return handler.sendMessageAtFrontOfQueue(message);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.sendMessageAtFrontOfQueue(message);
            } catch (Throwable unused) {
                return handler.sendMessageAtFrontOfQueue(message);
            }
        }
    }

    public static boolean sendMessageAtTime(Handler handler, Message message, long j11) {
        try {
            handlerController.m116860a(handler);
            return handler.sendMessageAtTime(message, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.sendMessageAtTime(message, j11);
            } catch (Throwable unused) {
                return handler.sendMessageAtTime(message, j11);
            }
        }
    }

    public static final boolean sendMessageDelayed(Handler handler, Message message, long j11) {
        try {
            handlerController.m116860a(handler);
            return handler.sendMessageDelayed(message, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.sendMessageDelayed(message, j11);
            } catch (Throwable unused) {
                return handler.sendMessageDelayed(message, j11);
            }
        }
    }

    public static final boolean postAtTime(Handler handler, Runnable runnable, Object obj, long j11) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.postAtTime(runnable, obj, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.postAtTime(runnable, obj, j11);
            } catch (Throwable unused) {
                return handler.postAtTime(runnable, obj, j11);
            }
        }
    }

    @RequiresApi(api = 28)
    public static final boolean postDelayed(Handler handler, Runnable runnable, Object obj, long j11) {
        try {
            C29118h c29118h = runnableController;
            if (c29118h.m116843a()) {
                runnable = c29118h.m116841a(runnable);
            }
            return handler.postDelayed(runnable, obj, j11);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error configInstrumentHandler ", th2);
                return handler.postDelayed(runnable, obj, j11);
            } catch (Throwable unused) {
                return handler.postDelayed(runnable, obj, j11);
            }
        }
    }
}
