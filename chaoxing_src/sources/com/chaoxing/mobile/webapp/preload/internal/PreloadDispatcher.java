package com.chaoxing.mobile.webapp.preload.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.preload.PreloadTask;
import com.chaoxing.mobile.webapp.preload.internal.RealPreloadTask;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p862pp.C39122b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PreloadDispatcher implements Handler.Callback {

    /* renamed from: f */
    public static final String f85876f = "PreloadDispatcher";

    /* renamed from: g */
    public static final int f85877g = 1;

    /* renamed from: h */
    public static final int f85878h = 2;

    /* renamed from: a */
    public Handler f85879a;

    /* renamed from: b */
    public AtomicInteger f85880b = new AtomicInteger(0);

    /* renamed from: c */
    public PreloadQueue f85881c;

    /* renamed from: d */
    public C23286b f85882d;

    /* renamed from: e */
    public C39122b f85883e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PreloadQueue extends ArrayDeque<RealPreloadTask> {
        private int maxLength;

        public boolean enqueue(RealPreloadTask task) {
            if (task == null) {
                return false;
            }
            if (size() >= this.maxLength && pollFirst() != null) {
                C6335d.m22919d().mo22905d(PreloadDispatcher.f85876f, "discard task:" + task.getUniqueId());
            }
            return offer(task);
        }

        public PreloadQueue(int maxLength) {
            this.maxLength = maxLength;
        }

        public RealPreloadTask dequeue() {
            return pollLast();
        }

        public RealPreloadTask getPreloadTask(String uniqueId) {
            Iterator<RealPreloadTask> it = iterator();
            while (it.hasNext()) {
                RealPreloadTask next = it.next();
                if (next.getUniqueId().equals(uniqueId)) {
                    return next;
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public void m93281b(RealPreloadTask task) {
        if (task != null) {
            this.f85879a.sendMessage(this.f85879a.obtainMessage(1, task));
        }
    }

    /* renamed from: c */
    public final void m93282c(final RealPreloadTask preloadTask) {
        preloadTask.setPreloadCallback(new RealPreloadTask.InterfaceC23284a() { // from class: com.chaoxing.mobile.webapp.preload.internal.a
            @Override // com.chaoxing.mobile.webapp.preload.internal.RealPreloadTask.InterfaceC23284a
            /* renamed from: a */
            public final void mo93284a(boolean z11) {
                PreloadDispatcher.m93280a(this.f85884a, preloadTask, z11);
            }
        });
        if (this.f85882d.m93285a(preloadTask)) {
            this.f85880b.incrementAndGet();
        }
    }

    /* renamed from: d */
    public RealPreloadTask m93283d(PreloadTask preloadTask) {
        RealPreloadTask realPreloadTask = new RealPreloadTask(preloadTask);
        m93281b(realPreloadTask);
        return realPreloadTask;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        RealPreloadTask realPreloadTaskDequeue;
        int i11 = msg.what;
        if (i11 != 1) {
            if (i11 != 2 || (realPreloadTaskDequeue = this.f85881c.dequeue()) == null) {
                return false;
            }
            m93282c(realPreloadTaskDequeue);
            return false;
        }
        RealPreloadTask realPreloadTask = (RealPreloadTask) msg.obj;
        if (realPreloadTask == null) {
            return false;
        }
        RealPreloadTask preloadTask = this.f85881c.getPreloadTask(realPreloadTask.getUniqueId());
        if (preloadTask != null) {
            preloadTask.setTask(realPreloadTask.getTask());
            return false;
        }
        if (this.f85880b.get() < this.f85883e.m159278b()) {
            m93282c(realPreloadTask);
            return false;
        }
        this.f85881c.enqueue(realPreloadTask);
        return false;
    }

    public PreloadDispatcher(C39122b config) {
        this.f85883e = config;
        this.f85881c = new PreloadQueue(config.m159277a());
        this.f85882d = new C23286b(config.m159278b());
        HandlerThread handlerThread = new HandlerThread("preload_handler_thread");
        handlerThread.start();
        this.f85879a = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: a */
    public static /* synthetic */ void m93280a(PreloadDispatcher preloadDispatcher, RealPreloadTask realPreloadTask, boolean z11) {
        preloadDispatcher.getClass();
        realPreloadTask.setPreloadCallback(null);
        preloadDispatcher.f85880b.decrementAndGet();
        preloadDispatcher.f85879a.sendEmptyMessage(2);
    }
}
