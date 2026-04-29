package io.agora.rtc2.internal;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import io.agora.base.internal.video.VideoEncoderUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DeviceUtils {
    private static final List<String> CPU_TEMP_FILE_PATHS = Arrays.asList("/sys/devices/system/cpu/cpu0/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu0/cpufreq/FakeShmoo_cpu_temp", "/sys/class/thermal/thermal_zone0/temp", "/sys/class/i2c-adapter/i2c-4/4-004c/temperature", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/temperature", "/sys/devices/platform/omap/omap_temp_sensor.0/temperature", "/sys/devices/platform/tegra_tmon/temp1_input", "/sys/kernel/debug/tegra_thermal/temp_tj", "/sys/devices/platform/s5p-tmu/temperature", "/sys/class/thermal/thermal_zone1/temp", "/sys/class/hwmon/hwmon0/device/temp1_input", "/sys/devices/virtual/thermal/thermal_zone1/temp", "/sys/devices/virtual/thermal/thermal_zone0/temp", "/sys/class/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone4/temp", "/sys/class/hwmon/hwmonX/temp1_input", "/sys/devices/platform/s5p-tmu/curr_temp");
    private static double INVALIED_TMPERATURE = -100000.0d;
    private static final String TAG = "DeviceUtils";
    private static double TMPERATURE_HIGH_THR = 250.0d;
    private static double TMPERATURE_LOW_THR = -30.0d;

    public static int getCpuTemperature() {
        return getCpuTemperature(CPU_TEMP_FILE_PATHS);
    }

    public static int getCpuTemperature(@NonNull List<String> fileList) {
        double validateTemperature = 0.0d;
        for (String str : fileList) {
            try {
                validateTemperature = getValidateTemperature(readDoubleValueFromFileFirstLine(str, INVALIED_TMPERATURE));
                Logging.m137360i(TAG, "getCpuTemperature from file: " + str);
                break;
            } catch (IllegalArgumentException unused) {
                Logging.m137354d(TAG, "can't getCpuTemperature from file: " + str);
            }
        }
        return (int) (validateTemperature * 1000.0d);
    }

    public static String getDeviceId() {
        String strReplace = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(strReplace)) {
            strReplace = strReplace.replace('/', '_');
        }
        String strReplace2 = Build.MODEL;
        if (!TextUtils.isEmpty(strReplace2)) {
            strReplace2 = strReplace2.replace('/', '_');
        }
        String strReplace3 = Build.PRODUCT;
        if (!TextUtils.isEmpty(strReplace3)) {
            strReplace3 = strReplace3.replace('/', '_');
        }
        String str = Build.DEVICE;
        String lowerCase = (strReplace + "/" + strReplace2 + "/" + strReplace3 + "/" + (!TextUtils.isEmpty(str) ? str.replace('/', '_') : str) + "/" + Build.VERSION.SDK_INT + "/" + System.getProperty("os.version")).toLowerCase();
        Matcher matcher = Pattern.compile(".*[A-Z][A-M][0-9]$").matcher(Build.ID);
        if (Build.BRAND.toLowerCase().equals(AndroidReferenceMatchers.SAMSUNG) && str.toLowerCase().startsWith("cs02")) {
            matcher.find();
        }
        return lowerCase;
    }

    public static String getDeviceInfo() {
        String strReplace = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(strReplace)) {
            strReplace = strReplace.replace('/', '_');
        }
        String strReplace2 = Build.MODEL;
        if (!TextUtils.isEmpty(strReplace2)) {
            strReplace2 = strReplace2.replace('/', '_');
        }
        return (strReplace + "/" + strReplace2).toLowerCase();
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER.toLowerCase();
    }

    public static int getRecommendedEncoderType() {
        return getRecommendedEncoderTypeImpl(Build.MODEL, Build.VERSION.SDK_INT);
    }

    public static int getRecommendedEncoderTypeImpl(String model, int version) {
        if (!VideoEncoderUtils.H264_HW_EXCEPTION_MODELS.contains(model)) {
            return version <= 18 ? 1 : 0;
        }
        Logging.m137362w(TAG, "Model: " + Build.MODEL + " has black listed H.264 encoder.");
        return 1;
    }

    public static String getSystemInfo() {
        return "Android/" + Build.VERSION.RELEASE;
    }

    public static boolean isTemperatureValid(double temp) {
        return temp >= TMPERATURE_LOW_THR && temp <= TMPERATURE_HIGH_THR;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double readDoubleValueFromFileFirstLine(String path, double defaultValue) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        IOException e11;
        File file = new File(path);
        if (file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    try {
                        double d11 = parseDouble(bufferedReader.readLine(), defaultValue);
                        try {
                            bufferedReader.close();
                            return d11;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return d11;
                        }
                    } catch (IOException e13) {
                        e11 = e13;
                        Logging.m137355d(TAG, "failed to read from file", e11);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        return defaultValue;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } catch (IOException e16) {
                bufferedReader = null;
                e11 = e16;
            } catch (Throwable th4) {
                bufferedReader = null;
                th2 = th4;
                if (bufferedReader != null) {
                }
                throw th2;
            }
        }
        return defaultValue;
    }

    public static double getValidateTemperature(double temp) throws IllegalArgumentException {
        if (Math.abs(temp) <= 1000.0d) {
            if (isTemperatureValid(temp)) {
                return temp;
            }
        } else {
            double d11 = temp / 1000.0d;
            if (isTemperatureValid(d11)) {
                return d11;
            }
        }
        throw new IllegalArgumentException("not a validate temperature value");
    }

    public static double parseDouble(String s11, double defaultValue) {
        try {
            return Double.parseDouble(s11);
        } catch (Exception e11) {
            Logging.m137355d(TAG, "failed to conver string to double ", e11);
            return defaultValue;
        }
    }
}
