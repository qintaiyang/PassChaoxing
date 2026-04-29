package org.android.spdy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SoInstallMgrSdk {
    private static final String ARMEABI = "armeabi";
    private static final int EventID_SO_INIT = 21033;
    static final String LOGTAG = "INIT_SO";
    private static final String MIPS = "mips";
    private static final String X86 = "x86";
    static Context mContext;

    public static boolean _loadUnzipSo(String str, int i11, ClassLoader classLoader) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (isExist(str, i11)) {
                if (classLoader == null) {
                    System.load(_targetSoFile(str, i11));
                } else {
                    Runtime runtime = Runtime.getRuntime();
                    Method declaredMethod = Runtime.class.getDeclaredMethod(TrackLoadSettingsAtom.TYPE, String.class, ClassLoader.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(runtime, _targetSoFile(str, i11), classLoader);
                }
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        } catch (UnsatisfiedLinkError e12) {
            e12.printStackTrace();
            return false;
        } catch (Error e13) {
            e13.printStackTrace();
            return false;
        }
    }

    public static boolean initSo(String str, int i11) {
        return initSo(str, i11, null);
    }

    private static String _cpuType() {
        String str_getFieldReflectively = _getFieldReflectively(new Build(), "CPU_ABI");
        if (str_getFieldReflectively == null || str_getFieldReflectively.length() == 0 || str_getFieldReflectively.equals("Unknown")) {
            str_getFieldReflectively = ARMEABI;
        }
        return str_getFieldReflectively.toLowerCase();
    }

    private static String _getFieldReflectively(Build build, String str) {
        try {
            return Build.class.getField(str).get(build).toString();
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static String _targetSoFile(String str, int i11) {
        Context context = mContext;
        if (context == null) {
            return "";
        }
        String path = "/data/data/" + context.getPackageName() + "/files";
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            path = filesDir.getPath();
        }
        return path + "/lib" + str + "bk" + i11 + ".so";
    }

    public static void init(Context context) {
        mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean initSo(String str, int i11, ClassLoader classLoader) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z11 = true;
        try {
            if (classLoader == null) {
                System.loadLibrary(str);
            } else {
                Runtime runtime = Runtime.getRuntime();
                Method declaredMethod = Runtime.class.getDeclaredMethod("loadLibrary", String.class, ClassLoader.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(runtime, str, classLoader);
            }
        } catch (Error e11) {
            e11.printStackTrace();
            z11 = false;
            if (!z11) {
            }
            return z11;
        } catch (Exception e12) {
            e12.printStackTrace();
            z11 = false;
            if (!z11) {
            }
            return z11;
        } catch (UnsatisfiedLinkError e13) {
            e13.printStackTrace();
            z11 = false;
            if (!z11) {
            }
            return z11;
        }
        if (!z11) {
            try {
                if (isExist(str, i11)) {
                    boolean z_loadUnzipSo = _loadUnzipSo(str, i11, classLoader);
                    if (z_loadUnzipSo) {
                        return z_loadUnzipSo;
                    }
                    removeSoIfExit(str, i11);
                }
                String str_cpuType = _cpuType();
                if (!str_cpuType.equalsIgnoreCase("mips") && !str_cpuType.equalsIgnoreCase("x86")) {
                    try {
                        return unZipSelectedFiles(str, i11, classLoader);
                    } catch (ZipException e14) {
                        e14.printStackTrace();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
            } catch (Exception e16) {
                e16.printStackTrace();
                return false;
            } catch (UnsatisfiedLinkError e17) {
                e17.printStackTrace();
                return false;
            } catch (Error e18) {
                e18.printStackTrace();
                return false;
            }
        }
        return z11;
    }

    public static boolean unZipSelectedFiles(String str, int i11, ClassLoader classLoader) throws Throwable {
        Context context;
        FileChannel fileChannel;
        FileOutputStream fileOutputStreamOpenFileOutput;
        InputStream inputStream;
        String str2 = "lib/armeabi/lib" + str + ".so";
        try {
            context = mContext;
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        if (context == null) {
            return false;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        ZipFile zipFile = new ZipFile(applicationInfo != null ? applicationInfo.sourceDir : "");
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (!name.contains("..") && !name.contains("\\") && !name.contains(C34306j.f129810a)) {
                if (zipEntryNextElement.getName().startsWith(str2)) {
                    InputStream inputStream2 = null;
                    FileChannel channel = null;
                    try {
                        removeSoIfExit(str, i11);
                        inputStream = zipFile.getInputStream(zipEntryNextElement);
                        try {
                            fileOutputStreamOpenFileOutput = context.openFileOutput("lib" + str + "bk" + i11 + ".so", 0);
                        } catch (Throwable th2) {
                            th = th2;
                            fileChannel = null;
                            fileOutputStreamOpenFileOutput = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileChannel = null;
                        fileOutputStreamOpenFileOutput = null;
                    }
                    try {
                        channel = fileOutputStreamOpenFileOutput.getChannel();
                        byte[] bArr = new byte[1024];
                        int i12 = 0;
                        while (true) {
                            int i13 = inputStream.read(bArr);
                            if (i13 > 0) {
                                channel.write(ByteBuffer.wrap(bArr, 0, i13));
                                i12 += i13;
                            } else {
                                try {
                                    break;
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                            }
                        }
                        inputStream.close();
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                        }
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                        zipFile.close();
                        if (i12 > 0) {
                            return _loadUnzipSo(str, i11, classLoader);
                        }
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        fileChannel = channel;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (fileChannel != null) {
                            try {
                                fileChannel.close();
                            } catch (Exception e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (Exception e17) {
                                e17.printStackTrace();
                            }
                        }
                        zipFile.close();
                        throw th;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public static boolean isExist(String str, int i11) {
        return new File(_targetSoFile(str, i11)).exists();
    }

    public static void removeSoIfExit(String str, int i11) {
        File file = new File(_targetSoFile(str, i11));
        if (file.exists()) {
            file.delete();
        }
    }
}
