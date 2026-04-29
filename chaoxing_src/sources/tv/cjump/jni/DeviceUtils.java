package tv.cjump.jni;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DeviceUtils {
    public static final String ABI_MIPS = "mips";
    public static final String ABI_X86 = "x86";
    private static final int EM_386 = 3;
    private static final int EM_AARCH64 = 183;
    private static final int EM_ARM = 40;
    private static final int EM_MIPS = 8;
    private static ARCH sArch = ARCH.Unknown;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    public static String get_CPU_ABI2() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        try {
            Field declaredField = Build.class.getDeclaredField("CPU_ABI2");
            if (declaredField == null) {
                return null;
            }
            Object obj = declaredField.get(null);
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d A[Catch: all -> 0x007b, IOException -> 0x007d, PHI: r3
  0x008d: PHI (r3v8 java.io.RandomAccessFile) = (r3v28 java.io.RandomAccessFile), (r3v29 java.io.RandomAccessFile) binds: [B:41:0x008b, B:45:0x0094] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x007d, blocks: (B:27:0x0077, B:42:0x008d), top: B:65:0x001a, outer: #5 }] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x007e -> B:58:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ARCH getMyCpuArch() {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        byte[] bArr = new byte[20];
        File file = new File(Environment.getRootDirectory(), "lib/libc.so");
        if (file.canRead()) {
            RandomAccessFile randomAccessFile3 = null;
            RandomAccessFile randomAccessFile4 = null;
            RandomAccessFile randomAccessFile5 = null;
            randomAccessFile3 = null;
            try {
                try {
                    try {
                        randomAccessFile2 = new RandomAccessFile(file, "r");
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                randomAccessFile3 = randomAccessFile3;
            }
            try {
                randomAccessFile2.readFully(bArr);
                ?? r32 = 8;
                r32 = 8;
                r32 = 8;
                r32 = 8;
                int i11 = bArr[18] | (bArr[19] << 8);
                if (i11 == 3) {
                    sArch = ARCH.X86;
                } else if (i11 == 8) {
                    sArch = ARCH.MIPS;
                } else if (i11 == 40) {
                    sArch = ARCH.ARM;
                } else if (i11 != 183) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("libc.so is unknown arch: ");
                    sb2.append(Integer.toHexString(i11));
                    Log.e("NativeBitmapFactory", sb2.toString());
                    r32 = sb2;
                } else {
                    sArch = ARCH.ARM64;
                }
                randomAccessFile2.close();
                randomAccessFile3 = r32;
            } catch (FileNotFoundException e14) {
                e = e14;
                randomAccessFile4 = randomAccessFile2;
                e.printStackTrace();
                randomAccessFile3 = randomAccessFile4;
                randomAccessFile = randomAccessFile4;
                if (randomAccessFile4 != null) {
                    randomAccessFile.close();
                    randomAccessFile3 = randomAccessFile;
                }
                return sArch;
            } catch (IOException e15) {
                e = e15;
                randomAccessFile5 = randomAccessFile2;
                e.printStackTrace();
                randomAccessFile3 = randomAccessFile5;
                randomAccessFile = randomAccessFile5;
                if (randomAccessFile5 != null) {
                }
                return sArch;
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile3 = randomAccessFile2;
                if (randomAccessFile3 != null) {
                    try {
                        randomAccessFile3.close();
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return sArch;
    }

    public static String get_CPU_ABI() {
        return Build.CPU_ABI;
    }

    public static boolean isMagicBoxDevice() {
        return Build.MANUFACTURER.equalsIgnoreCase("MagicBox") && Build.PRODUCT.equalsIgnoreCase("MagicBox");
    }

    public static boolean isMiBox2Device() {
        return Build.MANUFACTURER.equalsIgnoreCase(MiPushRegistar.XIAOMI) && Build.PRODUCT.equalsIgnoreCase("dredd");
    }

    public static boolean supportMips() {
        return supportABI(ABI_MIPS);
    }

    public static boolean supportX86() {
        return supportABI(ABI_X86);
    }

    public static boolean isARMSimulatedByX86() {
        ARCH myCpuArch = getMyCpuArch();
        if (!supportX86() && ARCH.X86.equals(myCpuArch)) {
            return true;
        }
        return false;
    }

    public static boolean isProblemBoxDevice() {
        if (!isMiBox2Device() && !isMagicBoxDevice()) {
            return false;
        }
        return true;
    }

    public static boolean isRealARMArch() {
        ARCH myCpuArch = getMyCpuArch();
        if ((supportABI("armeabi-v7a") || supportABI("armeabi")) && ARCH.ARM.equals(myCpuArch)) {
            return true;
        }
        return false;
    }

    public static boolean isRealX86Arch() {
        ARCH myCpuArch = getMyCpuArch();
        if (!supportABI(ABI_X86) && !ARCH.X86.equals(myCpuArch)) {
            return false;
        }
        return true;
    }

    public static boolean supportABI(String str) {
        String _cpu_abi = get_CPU_ABI();
        if (!TextUtils.isEmpty(_cpu_abi) && _cpu_abi.equalsIgnoreCase(str)) {
            return true;
        }
        if (!TextUtils.isEmpty(get_CPU_ABI2()) && _cpu_abi.equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }
}
