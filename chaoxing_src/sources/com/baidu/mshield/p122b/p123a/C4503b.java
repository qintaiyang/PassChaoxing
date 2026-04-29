package com.baidu.mshield.p122b.p123a;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4503b {
    /* renamed from: a */
    public static String[] m11983a(String str) {
        String[] strArr = {"", "", "", ""};
        try {
            File file = new File(str);
            if (file.exists()) {
                if (Build.VERSION.SDK_INT <= 22) {
                    strArr[2] = m11982a(file.lastModified(), "yyyy-MM-dd HH:mm:ss");
                    return strArr;
                }
                for (String str2 : C4507f.m11994a("stat " + file.getAbsolutePath(), false).f12543b.split("\\|")) {
                    if (str2.contains("Device")) {
                        String[] strArrSplit = str2.split("Inode:");
                        if (strArrSplit.length > 1) {
                            String[] strArrSplit2 = strArrSplit[1].split("Links");
                            if (strArrSplit2.length > 0) {
                                strArr[0] = strArrSplit2[0].trim();
                            }
                        }
                    }
                    if (str2.contains("Access") && !str2.contains("Uid")) {
                        C4510a.m12010b("access " + str2);
                        String[] strArrSplit3 = str2.split("Access:");
                        if (strArrSplit3.length > 1) {
                            strArr[1] = strArrSplit3[1].trim();
                        }
                    }
                    if (str2.contains("Modify")) {
                        C4510a.m12010b("Modify " + str2);
                        String[] strArrSplit4 = str2.split("Modify:");
                        if (strArrSplit4.length > 1) {
                            strArr[2] = strArrSplit4[1].trim();
                        }
                    }
                    if (str2.contains("Change")) {
                        C4510a.m12010b("Change " + str2);
                        String[] strArrSplit5 = str2.split("Change:");
                        if (strArrSplit5.length > 1) {
                            strArr[3] = strArrSplit5[1].trim();
                        }
                    }
                }
            }
            return strArr;
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return strArr;
        }
    }

    /* renamed from: a */
    public static String m11982a(long j9, String str) {
        if (j9 >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j9));
                }
            } catch (Throwable th) {
                C4510a.m12009a(th);
            }
        }
        return "";
    }
}
