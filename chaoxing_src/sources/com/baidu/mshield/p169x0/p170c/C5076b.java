package com.baidu.mshield.p169x0.p170c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5043c;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5076b {
    /* renamed from: a */
    public static int m15565a(Context context, String str, List<String> list) {
        try {
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
        if (m15568c(context, str)) {
            return 0;
        }
        if (list != null && list.size() != 0) {
            boolean z11 = false;
            for (int i11 = 0; i11 < list.size(); i11++) {
                String str2 = list.get(i11);
                if (!TextUtils.isEmpty(str2)) {
                    File file = new File(str2);
                    if (file.exists()) {
                        PackageInfo packageInfoM15567b = m15567b(context, str);
                        if (packageInfoM15567b != null && packageInfoM15567b.firstInstallTime >= file.lastModified()) {
                            return 0;
                        }
                        z11 = true;
                    } else {
                        continue;
                    }
                }
            }
            return !z11 ? 2 : 1;
        }
        return 1;
    }

    /* renamed from: b */
    public static PackageInfo m15567b(Context context, String str) {
        try {
            return C5043c.m15323a(context, str, 0);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m15568c(Context context, String str) {
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            sb2.append(File.separator);
            sb2.append(str);
            return new File(sb2.toString()).exists();
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static String[] m15566a(Context context, String str) {
        String[] strArr = {"", "", ""};
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            File file = new File(sb2.toString());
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
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return strArr;
        }
    }
}
