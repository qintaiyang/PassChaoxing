package com.rongkecloud.chat.util;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ChatUtils {
    private static final String DATABASE_NAME_PREFIX = "rkcloud_chatsdk_db_";
    private static final String TAG = "ChatUtils";
    private static int last_random_int;
    private static long last_second_timestamp;

    public static String createMsgSerialNum() {
        return createMsgSerialNum(RKCloud.getUid());
    }

    public static String assembleContactNames(List<String> list, Map<String, String> map) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : list) {
            String str2 = map.get(str);
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
            stringBuffer.append(str);
            stringBuffer.append(",");
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean copyFile(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = fileInputStream2.read(bArr);
                        if (-1 != i11) {
                            fileOutputStream.write(bArr, 0, i11);
                        } else {
                            try {
                                break;
                            } catch (Exception e11) {
                                RKCloudLog.m121570w(TAG, "copyFile--close input stream error, info=" + e11.getMessage());
                                e11.getStackTrace();
                            }
                        }
                    }
                    fileInputStream2.close();
                    try {
                        fileOutputStream.close();
                    } catch (Exception e12) {
                        RKCloudLog.m121570w(TAG, "copyFile--close output stream error, info=" + e12.getMessage());
                        e12.getStackTrace();
                    }
                    return true;
                } catch (Exception e13) {
                    e = e13;
                    fileInputStream = fileInputStream2;
                    try {
                        RKCloudLog.m121570w(TAG, "copyFile--error, info=" + e.getMessage());
                        e.getStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e14) {
                                RKCloudLog.m121570w(TAG, "copyFile--close input stream error, info=" + e14.getMessage());
                                e14.getStackTrace();
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (Exception e15) {
                            RKCloudLog.m121570w(TAG, "copyFile--close output stream error, info=" + e15.getMessage());
                            e15.getStackTrace();
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e16) {
                                RKCloudLog.m121570w(TAG, "copyFile--close input stream error, info=" + e16.getMessage());
                                e16.getStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (Exception e17) {
                            RKCloudLog.m121570w(TAG, "copyFile--close output stream error, info=" + e17.getMessage());
                            e17.getStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e18) {
                e = e18;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (Exception e19) {
            e = e19;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    public static String createMsgSerialNum(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis != last_second_timestamp) {
            last_second_timestamp = jCurrentTimeMillis;
            last_random_int = 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        Long lValueOf = Long.valueOf(last_second_timestamp);
        int i11 = last_random_int;
        last_random_int = i11 + 1;
        return String.format("%s-%d-%03d", lowerCase, lValueOf, Integer.valueOf(i11));
    }

    public static String joinStrings(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strTrim = it.next().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                stringBuffer.append(strTrim);
                stringBuffer.append(",");
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static void exportChatSdkDB(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Context context = RKCloud.getContext();
        if (context != null && !TextUtils.isEmpty(str)) {
            String str3 = String.format("%s%s", DATABASE_NAME_PREFIX, str);
            String str4 = String.format("%s%s.db", str2, str3);
            File file = new File(str4);
            if (file.getParentFile().exists() || file.getParentFile().mkdirs()) {
                ?? Exists = file.exists();
                if (Exists != 0) {
                    file.delete();
                }
                try {
                    if (file.createNewFile()) {
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                Exists = new FileInputStream(context.getDatabasePath(str3));
                                try {
                                    fileOutputStream = new FileOutputStream(str4);
                                } catch (Exception e11) {
                                    e = e11;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            Exists = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            Exists = 0;
                        }
                        try {
                            byte[] bArr = new byte[4089];
                            while (true) {
                                int i11 = Exists.read(bArr);
                                if (i11 > 0) {
                                    fileOutputStream.write(bArr, 0, i11);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Exception e13) {
                            e = e13;
                            fileOutputStream2 = fileOutputStream;
                            e.getStackTrace();
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (Exists != 0) {
                                Exists.close();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (Exists != 0) {
                                try {
                                    Exists.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                            throw th;
                        }
                        Exists.close();
                    }
                } catch (IOException unused5) {
                }
            }
        }
    }

    public static String getContactName(String str, Map<String, String> map) {
        String str2;
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                if (next.equalsIgnoreCase(str)) {
                    str2 = map.get(next);
                    break;
                }
            } else {
                str2 = null;
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }

    public static String getFileName(String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) {
            return null;
        }
        String strSubstring = str.substring(iLastIndexOf + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        return strSubstring;
    }

    public static String getSdCardPath() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        return Environment.getRootDirectory().getAbsolutePath();
    }

    public static List<String> splitString(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
            ArrayList arrayList = new ArrayList(stringTokenizer.countTokens());
            while (stringTokenizer.hasMoreElements()) {
                arrayList.add(stringTokenizer.nextToken().trim());
            }
            return arrayList;
        }
        return new ArrayList();
    }
}
