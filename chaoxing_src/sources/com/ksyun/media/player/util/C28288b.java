package com.ksyun.media.player.util;

import android.util.Log;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28288b {

    /* renamed from: a */
    private static final String f106770a = "com.ksyun.media.player.util.b";

    /* renamed from: a */
    public static void m113718a(String str) {
        if (new File(str).delete()) {
            Log.i(f106770a, "Successfully deleted empty directory: " + str);
            return;
        }
        Log.e(f106770a, "Failed to delete empty directory: " + str);
    }

    /* renamed from: a */
    public static boolean m113719a(File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    if (!m113719a(new File(file, str))) {
                        return false;
                    }
                }
            } else {
                Log.e(f106770a, "children can not null");
            }
        }
        return file.delete();
    }
}
