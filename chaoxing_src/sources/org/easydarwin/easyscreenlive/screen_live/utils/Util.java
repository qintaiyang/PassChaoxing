package org.easydarwin.easyscreenlive.screen_live.utils;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Util {
    public static void save(byte[] buffer, int offset, int length, String path, boolean append) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(path, append);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (FileNotFoundException e12) {
                e = e12;
            } catch (IOException e13) {
                e = e13;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(buffer, offset, length);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e14) {
            e = e14;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.flush();
                fileOutputStream2.close();
            }
        } catch (IOException e15) {
            e = e15;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.flush();
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static void adapterResolution(int inW, int inH, int[] resolution) {
        int i11 = inW > inH ? inW : inH;
        if (inW > inH) {
            inW = inH;
        }
        if (i11 < 1920 || inW < 1080) {
            resolution[0] = 1280;
            resolution[1] = 720;
        } else {
            resolution[0] = 1920;
            resolution[1] = 1080;
        }
    }

    public static void getScreenresolution(Context context, int[] resolution) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        resolution[0] = displayMetrics.widthPixels;
        resolution[1] = displayMetrics.heightPixels;
    }

    public static List<String> getSupportResolution(Context context) {
        return new ArrayList();
    }

    private static String intToIp(int i11) {
        return (i11 & 255) + C3734b.f7400h + ((i11 >> 8) & 255) + C3734b.f7400h + ((i11 >> 16) & 255) + C3734b.f7400h + ((i11 >> 24) & 255);
    }

    public static byte[] rotateNV21Degree90(byte[] data, int imageWidth, int imageHeight) {
        int i11 = imageWidth * imageHeight;
        int i12 = (i11 * 3) / 2;
        byte[] bArr = new byte[i12];
        int i13 = 0;
        for (int i14 = 0; i14 < imageWidth; i14++) {
            for (int i15 = imageHeight - 1; i15 >= 0; i15--) {
                bArr[i13] = data[(i15 * imageWidth) + i14];
                i13++;
            }
        }
        int i16 = i12 - 1;
        for (int i17 = imageWidth - 1; i17 > 0; i17 -= 2) {
            for (int i18 = 0; i18 < imageHeight / 2; i18++) {
                int i19 = (i18 * imageWidth) + i11;
                bArr[i16] = data[i19 + i17];
                bArr[i16 - 1] = data[i19 + (i17 - 1)];
                i16 -= 2;
            }
        }
        return bArr;
    }

    public static byte[] rotateNV21Negative90(byte[] src, int srcWidth, int height) {
        int i11;
        int i12 = srcWidth * height;
        byte[] bArr = new byte[(i12 * 3) / 2];
        if (srcWidth == 0 && height == 0) {
            i12 = 0;
            i11 = 0;
        } else {
            i11 = height >> 1;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < srcWidth; i14++) {
            int i15 = srcWidth - 1;
            for (int i16 = 0; i16 < height; i16++) {
                bArr[i13] = src[i15 - i14];
                i13++;
                i15 += srcWidth;
            }
        }
        for (int i17 = 0; i17 < srcWidth; i17 += 2) {
            int i18 = (i12 + srcWidth) - 1;
            for (int i19 = 0; i19 < i11; i19++) {
                int i21 = i18 - i17;
                bArr[i13] = src[i21 - 1];
                bArr[i13 + 1] = src[i21];
                i13 += 2;
                i18 += srcWidth;
            }
        }
        return bArr;
    }

    public static byte[] rotateNV21Positive90(byte[] src, int srcWidth, int srcHeight) {
        int i11;
        int i12 = srcWidth * srcHeight;
        byte[] bArr = new byte[(i12 * 3) / 2];
        if (srcWidth == 0 && srcHeight == 0) {
            i12 = 0;
            i11 = 0;
        } else {
            i11 = srcHeight >> 1;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < srcWidth; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < srcHeight; i16++) {
                bArr[i13] = src[i15 + i14];
                i13++;
                i15 += srcWidth;
            }
        }
        for (int i17 = 0; i17 < srcWidth; i17 += 2) {
            int i18 = i12;
            for (int i19 = 0; i19 < i11; i19++) {
                int i21 = i18 + i17;
                bArr[i13] = src[i21];
                bArr[i13 + 1] = src[i21 + 1];
                i13 += 2;
                i18 += srcWidth;
            }
        }
        return bArr;
    }

    public static String getLocalIpAddress(Context context) throws SocketException {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null) {
            return null;
        }
        if (wifiManager.isWifiEnabled()) {
            return intToIp(wifiManager.getConnectionInfo().getIpAddress());
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
        } catch (SocketException e11) {
            C6335d.m22919d().mo22908e("getLocalIpAddress", (String) null, e11);
        }
        return null;
    }

    public static void saveSupportResolution(Context context, String value) {
    }

    public static void showDbgMsg(String level, String data) {
    }

    public static void yuvRotate(byte[] src, int format, int width, int height, int degree) {
    }
}
