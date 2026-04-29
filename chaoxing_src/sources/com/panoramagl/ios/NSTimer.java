package com.panoramagl.ios;

import android.os.SystemClock;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.utils.PLLog;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NSTimer {
    private long mInterval;
    private boolean mIsRunning = true;
    private long mLastTime;
    private boolean mRepeats;
    private Runnable mTarget;
    private Thread mThread;
    private long mTime;
    private Object[] mUserInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Runnable {
        void run(NSTimer nSTimer, Object[] objArr);
    }

    public void invalidate() {
        this.mIsRunning = false;
        this.mThread = null;
        this.mTarget = null;
        this.mUserInfo = null;
    }

    public static NSTimer scheduledTimerWithTimeInterval(float f11, Runnable runnable, Object[] objArr, boolean z11) {
        return new NSTimer(new Date(SystemClock.uptimeMillis()), f11, runnable, objArr, z11);
    }

    public boolean isValid() {
        return this.mIsRunning;
    }

    public NSTimer(Date date, float f11, Runnable runnable, Object[] objArr, boolean z11) {
        this.mInterval = (long) (f11 * 1000.0f);
        this.mTarget = runnable;
        this.mUserInfo = objArr;
        this.mRepeats = z11;
        this.mLastTime = date.getTime();
        Thread thread = new Thread(new java.lang.Runnable() { // from class: com.panoramagl.ios.NSTimer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                while (NSTimer.this.mIsRunning) {
                    NSTimer.this.mTime = SystemClock.uptimeMillis();
                    if (NSTimer.this.mTime - NSTimer.this.mLastTime >= NSTimer.this.mInterval) {
                        try {
                            Runnable runnable2 = NSTimer.this.mTarget;
                            NSTimer nSTimer = NSTimer.this;
                            runnable2.run(nSTimer, nSTimer.mUserInfo);
                        } catch (Throwable th2) {
                            PLLog.debug("NSTimer::run", th2);
                        }
                        if (!NSTimer.this.mRepeats) {
                            NSTimer.this.invalidate();
                        }
                    }
                    NSTimer nSTimer2 = NSTimer.this;
                    nSTimer2.mLastTime = nSTimer2.mTime;
                    try {
                        Thread.sleep(NSTimer.this.mInterval);
                    } catch (Throwable unused) {
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.mThread = thread;
        thread.start();
    }

    public void finalize() throws Throwable {
        try {
            invalidate();
        } catch (Throwable unused) {
        }
        super.finalize();
    }
}
