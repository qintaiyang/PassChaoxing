package io.socket.thread;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EventThread extends Thread {
    private static ExecutorService service;
    private static EventThread thread;
    private static final Logger logger = Logger.getLogger(EventThread.class.getName());
    private static final ThreadFactory THREAD_FACTORY = new ThreadFactory() { // from class: io.socket.thread.EventThread.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            EventThread unused = EventThread.thread = new EventThread(runnable);
            EventThread.thread.setName("EventThread");
            EventThread.thread.setDaemon(Thread.currentThread().isDaemon());
            return EventThread.thread;
        }
    };
    private static int counter = 0;

    private EventThread(Runnable runnable) {
        super(runnable);
    }

    public static /* synthetic */ int access$310() {
        int i11 = counter;
        counter = i11 - 1;
        return i11;
    }

    public static void nextTick(final Runnable runnable) {
        ExecutorService executorService;
        synchronized (EventThread.class) {
            try {
                counter++;
                if (service == null) {
                    service = Executors.newSingleThreadExecutor(THREAD_FACTORY);
                }
                executorService = service;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executorService.execute(new Runnable() { // from class: io.socket.thread.EventThread.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Finally extract failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    runnable.run();
                    synchronized (EventThread.class) {
                        try {
                            EventThread.access$310();
                            if (EventThread.counter == 0) {
                                EventThread.service.shutdown();
                                ExecutorService unused = EventThread.service = null;
                                EventThread unused2 = EventThread.thread = null;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th4) {
                    try {
                        EventThread.logger.log(Level.SEVERE, "Task threw exception", th4);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th4;
                    } catch (Throwable th5) {
                        synchronized (EventThread.class) {
                            try {
                                EventThread.access$310();
                                if (EventThread.counter == 0) {
                                    EventThread.service.shutdown();
                                    ExecutorService unused3 = EventThread.service = null;
                                    EventThread unused4 = EventThread.thread = null;
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th5;
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    }
                }
            }
        });
    }

    public static void exec(Runnable runnable) {
        if (isCurrent()) {
            runnable.run();
        } else {
            nextTick(runnable);
        }
    }

    public static boolean isCurrent() {
        if (Thread.currentThread() == thread) {
            return true;
        }
        return false;
    }
}
