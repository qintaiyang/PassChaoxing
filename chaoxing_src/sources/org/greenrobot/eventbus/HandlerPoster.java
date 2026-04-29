package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HandlerPoster extends Handler implements Poster {
    private final EventBus eventBus;
    private boolean handlerActive;
    private final int maxMillisInsideHandleMessage;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final PendingPostQueue queue;

    public HandlerPoster(EventBus eventBus, Looper looper, int i11) {
        super(looper);
        this.eventBus = eventBus;
        this.maxMillisInsideHandleMessage = i11;
        this.queue = new PendingPostQueue();
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, obj);
        synchronized (this) {
            try {
                this.queue.enqueue(pendingPostObtainPendingPost);
                if (!this.handlerActive) {
                    this.handlerActive = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost pendingPostPoll = this.queue.poll();
                if (pendingPostPoll == null) {
                    synchronized (this) {
                        try {
                            pendingPostPoll = this.queue.poll();
                            if (pendingPostPoll == null) {
                                this.handlerActive = false;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                }
                this.eventBus.invokeSubscriber(pendingPostPoll);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.maxMillisInsideHandleMessage);
            if (sendMessage(obtainMessage())) {
                this.handlerActive = true;
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EventBusException eventBusException = new EventBusException("Could not send handler message");
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw eventBusException;
            }
        } catch (Throwable th3) {
            this.handlerActive = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th3;
        }
    }
}
