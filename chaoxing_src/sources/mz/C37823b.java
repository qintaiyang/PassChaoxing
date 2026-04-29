package mz;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37823b {
    /* renamed from: a */
    public static void m155584a(String str) {
        String strSubstring;
        int i11 = 0;
        int length = 3800;
        while (i11 < str.length()) {
            if (str.length() < length) {
                length = str.length();
                strSubstring = str.substring(i11, length);
            } else {
                strSubstring = str.substring(i11, length);
            }
            Log.e("NECER", strSubstring);
            int i12 = length;
            length += 3800;
            i11 = i12;
        }
    }
}
