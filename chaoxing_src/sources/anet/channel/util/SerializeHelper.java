package anet.channel.util;

import android.content.Context;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.StrategyStatObject;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SerializeHelper {
    private static final String TAG = "awcn.SerializeHelper";
    private static File cacheDir;

    public static synchronized void persist(Serializable serializable, File file) {
        persist(serializable, file, null);
    }

    public static synchronized <T> T restore(File file) {
        return (T) restore(file, null);
    }

    public static File getCacheFiles(String str) {
        Context context;
        if (cacheDir == null && (context = GlobalAppRuntimeInfo.getContext()) != null) {
            cacheDir = context.getCacheDir();
        }
        return new File(cacheDir, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:21)|22|51|23|(4:58|24|(1:26)|29)|55|41|42|43) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:10:0x0014, B:12:0x001c, B:14:0x0022, B:21:0x0041, B:22:0x0043), top: B:57:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized <T> T restore(File file, StrategyStatObject strategyStatObject) {
        FileInputStream fileInputStream;
        T t11;
        ObjectInputStream objectInputStream;
        if (strategyStatObject != null) {
            strategyStatObject.readStrategyFilePath = String.valueOf(file);
            try {
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
                t11 = null;
            }
            if (file.exists()) {
                if (ALog.isPrintLog(3)) {
                    ALog.m2657w(TAG, "file not exist.", null, "file", file.getName());
                }
                return null;
            }
            if (strategyStatObject != null) {
                strategyStatObject.isFileExists = 1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            fileInputStream = new FileInputStream(file);
            try {
                objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                t11 = (T) objectInputStream.readObject();
            } catch (Throwable th3) {
                th = th3;
                t11 = null;
            }
            try {
                objectInputStream.close();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (strategyStatObject != null) {
                    strategyStatObject.isReadObjectSucceed = 1;
                    strategyStatObject.readCostTime = jCurrentTimeMillis2;
                }
                ALog.m2655i(TAG, "restore end.", null, "file", file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis2));
            } catch (Throwable th4) {
                th = th4;
                try {
                    if (ALog.isPrintLog(3)) {
                        ALog.m2656w(TAG, "restore file fail.", null, th, new Object[0]);
                    }
                    if (strategyStatObject != null) {
                        strategyStatObject.appendErrorTrace("SerializeHelper.restore()", th);
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return t11;
                } catch (Throwable th5) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th5;
                }
            }
            fileInputStream.close();
            return t11;
        }
        if (file.exists()) {
        }
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0055: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:19:0x0055 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[Catch: all -> 0x004f, TryCatch #9 {, blocks: (B:8:0x0011, B:13:0x004b, B:34:0x0087, B:36:0x008e, B:38:0x00a0, B:40:0x00a6, B:43:0x00e8, B:48:0x00f9, B:50:0x00fd, B:41:0x00db, B:54:0x010c, B:55:0x010f, B:32:0x0083, B:56:0x0110), top: B:79:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[Catch: all -> 0x004f, TryCatch #9 {, blocks: (B:8:0x0011, B:13:0x004b, B:34:0x0087, B:36:0x008e, B:38:0x00a0, B:40:0x00a6, B:43:0x00e8, B:48:0x00f9, B:50:0x00fd, B:41:0x00db, B:54:0x010c, B:55:0x010f, B:32:0x0083, B:56:0x0110), top: B:79:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void persist(Serializable serializable, File file, StrategyStatObject strategyStatObject) {
        FileOutputStream fileOutputStream;
        File cacheFiles;
        FileOutputStream fileOutputStream2;
        int i11;
        boolean zRenameTo;
        FileOutputStream fileOutputStream3 = null;
        if (serializable != null && file != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream3 = fileOutputStream;
            }
            try {
                try {
                    cacheFiles = getCacheFiles(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
                    try {
                        cacheFiles.createNewFile();
                        cacheFiles.setReadable(true);
                        fileOutputStream2 = new FileOutputStream(cacheFiles);
                    } catch (Exception e11) {
                        e = e11;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    cacheFiles = null;
                    fileOutputStream2 = null;
                }
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream2));
                    objectOutputStream.writeObject(serializable);
                    objectOutputStream.flush();
                    objectOutputStream.close();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    i11 = 1;
                } catch (Exception e13) {
                    e = e13;
                    ALog.m2653e(TAG, "persist fail. ", null, e, "file", file.getName());
                    if (strategyStatObject != null) {
                        strategyStatObject.appendErrorTrace("SerializeHelper.persist()", e);
                    }
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    i11 = 0;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (strategyStatObject != null) {
                    }
                    if (i11 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    try {
                        cacheFiles.delete();
                    } catch (Exception unused3) {
                        ALog.m2654e(TAG, "delete failed.", null, new Object[0]);
                    }
                    return;
                }
                long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (strategyStatObject != null) {
                    strategyStatObject.writeTempFilePath = String.valueOf(cacheFiles);
                    strategyStatObject.writeStrategyFilePath = String.valueOf(file);
                    strategyStatObject.isTempWriteSucceed = i11;
                    strategyStatObject.writeCostTime = jCurrentTimeMillis22;
                }
                if (i11 == 0) {
                    zRenameTo = cacheFiles.renameTo(file);
                    if (zRenameTo) {
                        ALog.m2655i(TAG, "persist end.", null, "file", file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis22));
                    } else {
                        ALog.m2654e(TAG, "rename failed.", null, new Object[0]);
                    }
                    if (strategyStatObject != null) {
                        strategyStatObject.isRenameSucceed = zRenameTo ? 1 : 0;
                        strategyStatObject.isSucceed = zRenameTo ? 1 : 0;
                        AppMonitor.getInstance().commitStat(strategyStatObject);
                    }
                } else {
                    zRenameTo = false;
                }
                if (i11 != 0 || !zRenameTo) {
                    cacheFiles.delete();
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
        ALog.m2654e(TAG, "persist fail. Invalid parameter", null, new Object[0]);
    }
}
