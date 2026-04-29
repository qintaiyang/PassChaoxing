package cn.fly.tools.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.commons.C3391r;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FileLocker implements PublicMemberKeeper {

    /* renamed from: a */
    private RandomAccessFile f5976a;

    /* renamed from: b */
    private FileLock f5977b;

    /* renamed from: c */
    private FileChannel f5978c;

    /* renamed from: d */
    private volatile boolean f5979d = false;

    /* renamed from: a */
    private boolean m7978a(boolean z11) throws Throwable {
        if (z11) {
            this.f5977b = this.f5978c.lock();
        } else {
            this.f5977b = this.f5978c.tryLock();
        }
        return this.f5977b != null;
    }

    public synchronized boolean lock(boolean z11) {
        return lock(z11, z11 ? 1000L : 500L, 16L);
    }

    public synchronized void release() {
        if (this.f5979d && this.f5976a == null && this.f5978c == null && this.f5977b == null) {
            return;
        }
        try {
            unlock();
        } finally {
            m7977a();
            this.f5979d = true;
        }
    }

    public synchronized void setLockFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        release();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, C3313l.m6341a("002Eekgh"));
            this.f5976a = randomAccessFile;
            this.f5978c = randomAccessFile.getChannel();
            this.f5979d = false;
        } catch (Throwable th2) {
            m7977a();
            FlyLog.getInstance().m7936w(th2);
        }
    }

    public synchronized void unlock() {
        FileLock fileLock = this.f5977b;
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } finally {
            try {
            } finally {
            }
        }
    }

    public synchronized boolean lock(boolean z11, long j11, long j12) {
        boolean zM7978a;
        try {
            if (this.f5979d) {
                return false;
            }
            if (this.f5976a == null) {
                return false;
            }
            try {
                return m7978a(z11);
            } catch (Throwable th2) {
                if (j11 <= 0 || !((th2 instanceof OverlappingFileLockException) || (th2 instanceof IOException))) {
                    FlyLog.getInstance().m7936w(th2);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() + j11;
                    while (j11 > 0 && !this.f5979d) {
                        try {
                            Thread.sleep(j12);
                        } catch (Throwable unused) {
                        }
                        try {
                            j11 = jElapsedRealtime - SystemClock.elapsedRealtime();
                            zM7978a = m7978a(z11);
                            break;
                        } catch (Throwable th3) {
                            if (!(th3 instanceof OverlappingFileLockException) && !(th3 instanceof IOException)) {
                                FlyLog.getInstance().m7936w(th2);
                                j11 = -1;
                            } else if (j11 <= 0) {
                                FlyLog.getInstance().m7935w("OverlappingFileLockException or IOExcept timeout");
                            }
                        }
                    }
                    zM7978a = false;
                    if (j11 > 0) {
                        return zM7978a;
                    }
                }
                FileLock fileLock = this.f5977b;
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (Throwable unused2) {
                    }
                    this.f5977b = null;
                }
                m7977a();
                return false;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m7977a() {
        try {
            FileChannel fileChannel = this.f5978c;
            if (fileChannel != null && fileChannel.isOpen()) {
                C3391r.m6924a(this.f5978c);
            }
            C3391r.m6924a(this.f5976a);
        } finally {
            try {
            } finally {
            }
        }
    }

    public synchronized void lock(Runnable runnable, boolean z11) {
        if (runnable != null) {
            if (lock(z11)) {
                runnable.run();
            }
        }
    }
}
