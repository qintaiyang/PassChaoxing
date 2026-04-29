package com.baidu.mshield.p136x0.p137c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4517c;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4550b {
    /* renamed from: a */
    public static int m12284a(Context context, String str, List<String> list) {
        try {
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
        if (m12287c(context, str)) {
            return 0;
        }
        if (list != null && list.size() != 0) {
            boolean z9 = false;
            for (int i9 = 0; i9 < list.size(); i9++) {
                String str2 = list.get(i9);
                if (!TextUtils.isEmpty(str2)) {
                    File file = new File(str2);
                    if (file.exists()) {
                        PackageInfo packageInfoM12286b = m12286b(context, str);
                        if (packageInfoM12286b != null && packageInfoM12286b.firstInstallTime >= file.lastModified()) {
                            return 0;
                        }
                        z9 = true;
                    } else {
                        continue;
                    }
                }
            }
            return !z9 ? 2 : 1;
        }
        return 1;
    }

    /* renamed from: b */
    public static PackageInfo m12286b(Context context, String str) {
        try {
            return C4517c.m12042a(context, str, 0);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m12287c(Context context, String str) {
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb = new StringBuilder();
            sb.append(parent);
            sb.append(File.separator);
            sb.append(str);
            return new File(sb.toString()).exists();
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String[] m12285a(Context context, String str) {
        String[] strArr = {"", "", ""};
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb = new StringBuilder();
            sb.append(parent);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            File file = new File(sb.toString());
            if (file.exists()) {
                strArr[0] = file.getAbsolutePath();
            }
            File file2 = new File(parent + str2 + str + str2 + "files");
            if (file2.exists()) {
                strArr[1] = file2.getAbsolutePath();
            }
            File file3 = new File(parent + str2 + str + str2 + "cache");
            if (file3.exists()) {
                strArr[2] = file3.getAbsolutePath();
            }
            return strArr;
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return strArr;
        }
    }
}
