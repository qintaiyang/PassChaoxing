package com.umeng.message.proguard;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import com.umeng.message.common.UPLog;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.ao */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractServiceC31016ao extends Service {
    private static final String TAG = "BaseSvc";
    private RunnableC31014am mProcessor;
    private final List<C31015an> mWorkList = new ArrayList();
    private String mSimpleName = "";
    private final Messenger mMessenger = new Messenger(new HandlerC31011aj(this, Looper.getMainLooper()));
    private boolean hasBind = false;

    public abstract void onHandleWork(Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        if (intent != null) {
            UPLog.m126627i(TAG, this.mSimpleName, "onStartCommand action", intent.getAction());
            try {
                synchronized (this.mWorkList) {
                    this.mWorkList.add(new C31015an(this, intent, i12));
                    try {
                    } catch (Throwable th2) {
                        UPLog.m126625e(TAG, th2);
                    }
                    if (this.mProcessor == null) {
                        RunnableC31014am runnableC31014am = new RunnableC31014am(this);
                        this.mProcessor = runnableC31014am;
                        try {
                            AbstractC31173m8.m126783b().execute(new RunnableC31171m6(runnableC31014am));
                        } catch (Throwable th3) {
                            UPLog.m126625e("Executors", th3);
                        }
                    }
                }
                return 3;
            } catch (Throwable th4) {
                UPLog.m126625e(TAG, th4);
            }
        }
        return 2;
    }

    public static C31015an access$200(AbstractServiceC31016ao abstractServiceC31016ao) {
        C31015an c31015anRemove;
        synchronized (abstractServiceC31016ao.mWorkList) {
            try {
                c31015anRemove = !abstractServiceC31016ao.mWorkList.isEmpty() ? abstractServiceC31016ao.mWorkList.remove(0) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c31015anRemove;
    }

    public static void enqueueWork(Context context, Class<?> cls, Intent intent) {
        if (context == null || intent == null) {
            UPLog.m126626e(TAG, "enqueue context == null or intent == null");
            return;
        }
        intent.setPackage(context.getPackageName());
        intent.setClass(context, cls);
        try {
            AbstractC31173m8.m126783b().execute(new RunnableC31171m6(new RunnableC31013al(intent)));
        } catch (Throwable th2) {
            UPLog.m126625e("Executors", th2);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 26 && !this.hasBind) {
                UPLog.m126627i(TAG, this.mSimpleName, "onBind");
                this.hasBind = true;
                bindService(new Intent(this, getClass()), new ServiceConnectionC31012ak(this), 1);
            }
        } catch (Throwable th2) {
            UPLog.m126625e(TAG, th2);
        }
        return this.mMessenger.getBinder();
    }

    public static void access$300(AbstractServiceC31016ao abstractServiceC31016ao) {
        abstractServiceC31016ao.getClass();
        try {
            synchronized (abstractServiceC31016ao.mWorkList) {
                try {
                    abstractServiceC31016ao.mProcessor = null;
                    if (!abstractServiceC31016ao.mWorkList.isEmpty()) {
                        if (abstractServiceC31016ao.mProcessor == null) {
                            RunnableC31014am runnableC31014am = new RunnableC31014am(abstractServiceC31016ao);
                            abstractServiceC31016ao.mProcessor = runnableC31014am;
                            try {
                                AbstractC31173m8.m126783b().execute(new RunnableC31171m6(runnableC31014am));
                            } catch (Throwable th2) {
                                UPLog.m126625e("Executors", th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    UPLog.m126625e(TAG, th3);
                } finally {
                }
            }
        } catch (Throwable th4) {
            UPLog.m126625e(TAG, th4);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        String simpleName = getClass().getSimpleName();
        this.mSimpleName = simpleName;
        UPLog.m126627i(TAG, simpleName, "onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        UPLog.m126627i(TAG, this.mSimpleName, "onDestroy");
    }
}
