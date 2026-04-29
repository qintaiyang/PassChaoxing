package cn.fly.tools;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import cn.fly.tools.proguard.EverythingKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyHandlerThread extends Thread implements EverythingKeeper {
    private Looper looper;
    private int priority;
    private int tid;

    public FlyHandlerThread() {
        this.tid = -1;
        this.priority = 0;
    }

    public static Handler newHandler(Handler.Callback callback) {
        return newHandler(null, null, callback);
    }

    public void onLooperPrepared() {
    }

    public static Handler newHandler(String str, Handler.Callback callback) {
        return newHandler(str, null, callback);
    }

    public int getThreadId() {
        return this.tid;
    }

    public void onLooperPrepared(Looper looper) {
    }

    public static Handler newHandler(Runnable runnable, Handler.Callback callback) {
        return newHandler(null, runnable, callback);
    }

    public Looper getLooper() {
        if (!isAlive()) {
            return null;
        }
        synchronized (this) {
            while (isAlive() && this.looper == null) {
                try {
                    wait();
                } catch (Throwable unused) {
                }
            }
        }
        return this.looper;
    }

    public boolean quit() {
        Looper looper = getLooper();
        if (looper != null) {
            looper.quit();
            return true;
        }
        return false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            try {
                realRun();
                this.tid = Process.myTid();
                Looper.prepare();
                synchronized (this) {
                    this.looper = Looper.myLooper();
                    notifyAll();
                }
                Process.setThreadPriority(this.priority);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            onLooperPrepared(this.looper);
            onLooperPrepared();
            Looper.loop();
            this.tid = -1;
        } catch (Throwable th3) {
            FlyLog.getInstance().m7920d(th3);
        }
    }

    public FlyHandlerThread(int i11) {
        this.tid = -1;
        this.priority = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:12:0x0019, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:6:0x000c, B:9:0x0012, B:10:0x0015, B:12:0x0019), top: B:21:0x000c, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Handler newHandler(String str, final Runnable runnable, final Handler.Callback callback) {
        final Handler[] handlerArr = new Handler[1];
        FlyHandlerThread flyHandlerThread = new FlyHandlerThread() { // from class: cn.fly.tools.FlyHandlerThread.1
            @Override // cn.fly.tools.FlyHandlerThread
            public void onLooperPrepared(Looper looper) {
                synchronized (handlerArr) {
                    handlerArr[0] = new Handler(looper, callback);
                    handlerArr.notifyAll();
                }
            }

            @Override // cn.fly.tools.FlyHandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
                super.run();
            }
        };
        synchronized (handlerArr) {
            if (str != null) {
                try {
                    flyHandlerThread.setName(str);
                    flyHandlerThread.start();
                    while (handlerArr[0] == null) {
                        handlerArr.wait();
                    }
                } finally {
                    return handlerArr[0];
                }
            } else {
                flyHandlerThread.start();
                while (handlerArr[0] == null) {
                }
            }
        }
        return handlerArr[0];
    }

    @Deprecated
    public void realRun() {
    }
}
