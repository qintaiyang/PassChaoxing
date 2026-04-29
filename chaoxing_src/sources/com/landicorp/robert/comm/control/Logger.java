package com.landicorp.robert.comm.control;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import com.landicorp.robert.comm.util.LogUtil;
import java.io.File;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Logger implements ICommDebug {
    private static Logger mInstanceLogger;
    private int mCDL = 0;
    private File mOutputDir;

    @Override // com.landicorp.robert.comm.control.ICommDebug
    public synchronized int getCurrentDebugLevel() {
        return this.mCDL;
    }

    @Override // com.landicorp.robert.comm.control.ICommDebug
    public synchronized boolean setDebugLevel(int i11) {
        this.mCDL = i11;
        return true;
    }

    @Override // com.landicorp.robert.comm.control.ICommDebug
    public synchronized boolean setDebugOutputDir(String str) {
        File file = new File(str);
        if (!LogUtil.mkdirs(file)) {
            return false;
        }
        this.mOutputDir = file;
        return true;
    }

    public void writeLog(String str) {
        writeLog("StrDebugLog.txt", str);
    }

    public static Logger shareInstance() {
        if (mInstanceLogger == null) {
            mInstanceLogger = new Logger();
        }
        return mInstanceLogger;
    }

    @Override // com.landicorp.robert.comm.control.ICommDebug
    public String getCurrentDebugOutputDir() {
        return this.mOutputDir.getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0010, B:8:0x001c, B:11:0x0024, B:14:0x0029, B:26:0x0048, B:27:0x004c, B:28:0x0050, B:29:0x0054), top: B:34:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0010, B:8:0x001c, B:11:0x0024, B:14:0x0029, B:26:0x0048, B:27:0x004c, B:28:0x0050, B:29:0x0054), top: B:34:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0010, B:8:0x001c, B:11:0x0024, B:14:0x0029, B:26:0x0048, B:27:0x004c, B:28:0x0050, B:29:0x0054), top: B:34:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void writeLog(String str, String str2) {
        try {
            String localeString = new Date().toLocaleString();
            if ((this.mCDL & 1) != 0) {
                LogUtil.writeLog(this.mOutputDir.getAbsolutePath(), str, localeString, str2);
            }
            if ((this.mCDL & 2) != 0) {
                if (str == null) {
                    Log.d(localeString, str2);
                    return;
                }
                byte b11 = str.getBytes()[0];
                if (b11 == 69) {
                    Log.e(str, str2);
                } else if (b11 == 73) {
                    Log.i(str, str2);
                } else if (b11 == 87) {
                    Log.w(str, str2);
                } else if (b11 != 101) {
                    if (b11 != 105) {
                        if (b11 != 119) {
                            Log.d(str, str2);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private Logger() {
        this.mOutputDir = null;
        File file = new File(String.valueOf(Environment.getExternalStorageDirectory().getPath()) + File.separator + ("CommDebug_" + Build.MANUFACTURER + "_" + Build.MODEL));
        this.mOutputDir = file;
        LogUtil.mkdirs(file);
    }

    public void writeLog(byte[] bArr) {
        writeLog("AudioLog.pcm", bArr);
    }

    public void writeLog(String str, short[] sArr) {
        writeLog(str, sArr, true);
    }

    public void writeLog(String str, byte[] bArr) {
        writeLog(str, bArr, true);
    }

    public synchronized void writeLog(String str, short[] sArr, boolean z11) {
        if ((this.mCDL & 4) != 0) {
            LogUtil.writeLog(this.mOutputDir.getAbsolutePath(), str, sArr, z11);
        }
    }

    public synchronized void writeLog(String str, byte[] bArr, boolean z11) {
        if ((this.mCDL & 4) != 0) {
            LogUtil.writeLog(this.mOutputDir.getAbsolutePath(), str, bArr, z11);
        }
    }
}
