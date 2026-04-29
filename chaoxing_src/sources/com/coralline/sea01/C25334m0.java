package com.coralline.sea01;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25334m0 {
    /* renamed from: a */
    public static void m103568a(int i11, String str, Object obj) {
        String strSubstring;
        String string;
        if (str == null) {
            strSubstring = "Controller ";
        } else {
            strSubstring = "Controller ." + str;
        }
        int i12 = 0;
        if (strSubstring.length() > 23) {
            strSubstring = strSubstring.substring(0, 23);
        }
        if (obj instanceof String) {
            string = (String) obj;
        } else if (obj instanceof Throwable) {
            StringWriter stringWriter = new StringWriter();
            ((Throwable) obj).printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.getBuffer().toString();
        } else {
            string = null;
        }
        if (string == null) {
            return;
        }
        if (string.length() < 4000) {
            Log.println(i11, strSubstring, string);
            return;
        }
        while (i12 < string.length()) {
            int length = i12 + 4000;
            if (length >= string.length()) {
                length = string.length();
            }
            Log.println(i11, strSubstring, string.substring(i12, length));
            i12 = length;
        }
    }

    /* renamed from: a */
    public static void m103569a(String str) {
        m103568a(4, null, str);
    }
}
