package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25541c {

    /* renamed from: a */
    private static volatile String f97278a = "";

    /* renamed from: b */
    private static String m104396b(Context context) {
        try {
            File file = new File(C25535a.m104370a(context), "efsid");
            if (file.exists()) {
                return FileUtil.read(file);
            }
            return null;
        } catch (Exception e11) {
            Log.m104356e("efs.base", "get uuid error", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m104395a(Context context) {
        if (TextUtils.isEmpty(f97278a)) {
            synchronized (C25541c.class) {
                try {
                    if (TextUtils.isEmpty(f97278a)) {
                        String strM104396b = m104396b(context);
                        f97278a = strM104396b;
                        if (TextUtils.isEmpty(strM104396b)) {
                            f97278a = m104397c(context);
                        }
                    }
                } finally {
                }
            }
        }
        return f97278a;
    }

    /* renamed from: c */
    private static String m104397c(Context context) throws IOException {
        String string = "";
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                string = UUID.randomUUID().toString();
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(string)) {
            }
        }
        try {
            File fileM104370a = C25535a.m104370a(context);
            File file = new File(fileM104370a, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileUtil.write(file, string);
            if (file.renameTo(new File(fileM104370a, "efsid"))) {
                file.delete();
            }
        } catch (Exception e11) {
            Log.m104356e("efs.base", "save uuid '" + string + "' error", e11);
        }
        return string;
    }
}
