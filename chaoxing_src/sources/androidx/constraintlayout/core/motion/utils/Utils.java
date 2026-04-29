package androidx.constraintlayout.core.motion.utils;

import com.danikula.videocache.C25467i;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Utils {
    static DebugHandle ourHandle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DebugHandle {
        void message(String str);
    }

    public static void log(String str, String str2) {
        System.out.println(str + " : " + str2);
    }

    public int getInterpolatedColor(float[] fArr) {
        return (clamp((int) (fArr[3] * 255.0f)) << 24) | (clamp((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (clamp((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | clamp((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    private static int clamp(int i11) {
        int i12 = (i11 & (~(i11 >> 31))) - 255;
        return (i12 & (i12 >> 31)) + 255;
    }

    public static void log(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String strSubstring = (stackTraceElement.getMethodName() + "                  ").substring(0, 17);
        String str2 = ".(" + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + ")" + "    ".substring(Integer.toString(stackTraceElement.getLineNumber()).length()) + strSubstring;
        System.out.println(str2 + " " + str);
        DebugHandle debugHandle = ourHandle;
        if (debugHandle != null) {
            debugHandle.message(str2 + " " + str);
        }
    }

    public static void logStack(String str, int i11) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i11, stackTrace.length - 1);
        String str2 = " ";
        for (int i12 = 1; i12 <= iMin; i12++) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            String str3 = ".(" + stackTrace[i12].getFileName() + Constants.COLON_SEPARATOR + stackTrace[i12].getLineNumber() + ") " + stackTrace[i12].getMethodName();
            str2 = str2 + " ";
            System.out.println(str + str2 + str3 + str2);
        }
    }

    public static void loge(String str, String str2) {
        System.err.println(str + " : " + str2);
    }

    public static int rgbaTocColor(float f11, float f12, float f13, float f14) {
        int iClamp = clamp((int) (f11 * 255.0f));
        int iClamp2 = clamp((int) (f12 * 255.0f));
        return (iClamp << 16) | (clamp((int) (f14 * 255.0f)) << 24) | (iClamp2 << 8) | clamp((int) (f13 * 255.0f));
    }

    public static void setDebugHandle(DebugHandle debugHandle) {
        ourHandle = debugHandle;
    }

    public static void socketSend(String str) throws IOException {
        try {
            OutputStream outputStream = new Socket(C25467i.f97028i, 5327).getOutputStream();
            outputStream.write(str.getBytes());
            outputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
