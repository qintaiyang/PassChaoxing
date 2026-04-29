package com.umeng.socialize.p461c.p463b;

import android.content.Context;
import com.umeng.socialize.utils.SLog;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.c.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31355a {
    /* renamed from: a */
    public static void m127099a() {
    }

    /* renamed from: a */
    public static void m127100a(Context context) {
        try {
            m127101b(context);
        } catch (Exception e11) {
            SLog.error(e11);
        }
    }

    /* renamed from: b */
    private static void m127101b(Context context) {
        File[] fileArrListFiles = new File(context.getExternalFilesDir(null), C31357c.f120657a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            file.delete();
        }
    }
}
