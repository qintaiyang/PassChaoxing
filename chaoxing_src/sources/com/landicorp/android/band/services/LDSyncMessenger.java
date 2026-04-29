package com.landicorp.android.band.services;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.landicorp.android.band.services.bean.LDAbstractOperator;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"HandlerLeak"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSyncMessenger {
    private Messenger mDstMessenger;
    private Class<?> mServiceClass;
    private ASyncServiceConnection mServiceConnection;
    private Context mSourceContext;
    private boolean serviceIsBind;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ASyncServiceConnection implements ServiceConnection {
        private BindServiceListener mBindServiceListener;

        public ASyncServiceConnection() {
        }

        public BindServiceListener getBindServiceListener() {
            return this.mBindServiceListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LDSyncMessenger.this.serviceIsBind = true;
            LDSyncMessenger.this.mDstMessenger = new Messenger(iBinder);
            this.mBindServiceListener.onBindServiceSuccess();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LDSyncMessenger.this.serviceIsBind = false;
            this.mBindServiceListener.onBindServiceFailed();
            LDSyncMessenger.this.mServiceConnection = null;
        }

        public void setBindServiceListener(BindServiceListener bindServiceListener) {
            this.mBindServiceListener = bindServiceListener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BindServiceListener {
        void onBindServiceFailed();

        void onBindServiceSuccess();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SyncMessenger {
        private SyncHandler mHandler;
        private HandlerThread mHandlerThread;
        private Messenger mMessenger;
        private static Stack<SyncMessenger> sStack = new Stack<>();
        private static int sCount = 0;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        public class SyncHandler extends Handler {
            private Object mLockObject;
            private Message mResultMsg;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            private SyncHandler(Looper looper) {
                super(looper);
                this.mLockObject = new Object();
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Message messageObtain = Message.obtain();
                this.mResultMsg = messageObtain;
                messageObtain.copyFrom(message);
                synchronized (this.mLockObject) {
                    try {
                        this.mLockObject.notify();
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            public /* synthetic */ SyncHandler(SyncMessenger syncMessenger, Looper looper, SyncHandler syncHandler) {
                this(looper);
            }
        }

        private static SyncMessenger obtain() {
            SyncMessenger syncMessengerPop;
            synchronized (sStack) {
                try {
                    if (sStack.isEmpty()) {
                        syncMessengerPop = new SyncMessenger();
                        StringBuilder sb2 = new StringBuilder("SyncHandler-");
                        int i11 = sCount;
                        sCount = i11 + 1;
                        sb2.append(i11);
                        HandlerThread handlerThread = new HandlerThread(sb2.toString());
                        syncMessengerPop.mHandlerThread = handlerThread;
                        handlerThread.start();
                        syncMessengerPop.mHandler = new SyncHandler(syncMessengerPop, syncMessengerPop.mHandlerThread.getLooper(), null);
                        syncMessengerPop.mMessenger = new Messenger(syncMessengerPop.mHandler);
                    } else {
                        syncMessengerPop = sStack.pop();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return syncMessengerPop;
        }

        private void recycle() {
            synchronized (sStack) {
                sStack.push(this);
            }
        }

        private SyncMessenger() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Message sendMessageSynchronously(Messenger messenger, Message message) {
            SyncMessenger syncMessengerObtain = obtain();
            try {
                if (messenger == null || message == null) {
                    syncMessengerObtain.mHandler.mResultMsg = null;
                } else {
                    message.replyTo = syncMessengerObtain.mMessenger;
                    synchronized (syncMessengerObtain.mHandler.mLockObject) {
                        messenger.send(message);
                        syncMessengerObtain.mHandler.mLockObject.wait();
                    }
                }
            } catch (RemoteException unused) {
                syncMessengerObtain.mHandler.mResultMsg = null;
            } catch (InterruptedException unused2) {
                syncMessengerObtain.mHandler.mResultMsg = null;
            }
            Message message2 = syncMessengerObtain.mHandler.mResultMsg;
            syncMessengerObtain.recycle();
            return message2;
        }
    }

    public void bindService(BindServiceListener bindServiceListener) {
        ASyncServiceConnection aSyncServiceConnection = this.mServiceConnection;
        if (aSyncServiceConnection != null && this.serviceIsBind) {
            try {
                this.mSourceContext.unbindService(aSyncServiceConnection);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        ASyncServiceConnection aSyncServiceConnection2 = new ASyncServiceConnection();
        this.mServiceConnection = aSyncServiceConnection2;
        aSyncServiceConnection2.setBindServiceListener(bindServiceListener);
        if (this.mSourceContext.bindService(new Intent(this.mSourceContext, this.mServiceClass), this.mServiceConnection, 1)) {
            return;
        }
        bindServiceListener.onBindServiceFailed();
    }

    public Message sendMessageSynchronously(Message message) {
        return SyncMessenger.sendMessageSynchronously(this.mDstMessenger, message);
    }

    public void unbindService() {
        ASyncServiceConnection aSyncServiceConnection = this.mServiceConnection;
        if (aSyncServiceConnection == null || !this.serviceIsBind) {
            return;
        }
        try {
            this.mSourceContext.unbindService(aSyncServiceConnection);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public LDSyncMessenger(Context context, Class<?> cls) {
        this.mSourceContext = context;
        this.mServiceClass = cls;
    }

    public boolean syncExecuteOperator(LDAbstractOperator lDAbstractOperator) {
        if (!lDAbstractOperator.isLegal()) {
            return false;
        }
        lDAbstractOperator.processMessage(sendMessageSynchronously(lDAbstractOperator.createMessage()));
        return true;
    }
}
