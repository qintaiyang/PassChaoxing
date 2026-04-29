package com.chaoxing.reader.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.chaoxing.reader.C23522d;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.BookFont;
import java.io.File;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FontUtil {

    /* renamed from: a */
    public static final int[] f89523a = {-1, 0, 1, 2, 4, 7, 10};

    /* renamed from: b */
    public static final int[] f89524b = {0, 1, 2, 3, 4, 5, 6};

    /* renamed from: c */
    public static final String f89525c = "creader_font_list_";

    /* renamed from: d */
    public static final String f89526d = "creader_font_list_key_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Language {
        ZH,
        EN
    }

    /* renamed from: a */
    public static int m96836a() {
        int[] iArr = f89523a;
        return iArr[iArr.length / 2];
    }

    /* renamed from: c */
    public static String m96838c(Context context) {
        return context.getSharedPreferences(f89525c + CReader.get().getUserPuid(), 0).getString(f89526d + CReader.get().getUserPuid(), "");
    }

    /* renamed from: f */
    public static int m96841f(int index) {
        if (index >= 0) {
            int[] iArr = f89523a;
            if (index < iArr.length) {
                return iArr[index];
            }
        }
        return m96836a();
    }

    /* renamed from: g */
    public static void m96842g(Context context, String fontListJson) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f89525c + CReader.get().getUserPuid(), 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f89526d + CReader.get().getUserPuid(), fontListJson).apply();
        }
    }

    /* renamed from: h */
    public static int m96843h(int level) {
        int length = f89523a.length / 2;
        int i11 = 0;
        while (true) {
            int[] iArr = f89523a;
            if (i11 >= iArr.length) {
                return length;
            }
            if (iArr[i11] == level) {
                return i11;
            }
            i11++;
        }
    }

    /* renamed from: b */
    public static File m96837b(Context context, String fontName) {
        if (TextUtils.isEmpty(fontName)) {
            return null;
        }
        try {
            return new File(C23522d.m94841b(context), fontName);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m96839d(Context context, Language languange) throws Throwable {
        String str;
        File fileM94841b = C23522d.m94841b(context);
        if (!fileM94841b.exists()) {
            fileM94841b.mkdirs();
        }
        if (Language.ZH.equals(languange)) {
            str = "zh_syst_medium.otf";
        } else if (Language.EN.equals(languange)) {
            str = "en_times_new_roman.ttf";
        } else {
            str = null;
        }
        File file = new File(fileM94841b, str);
        String str2 = "font" + File.separator + str;
        if (file.exists()) {
            if (!C23893r.m97223a(C23886k.m97103c(file), C23886k.m97105e(context.getAssets().open(str2)))) {
                if (!file.delete()) {
                    return null;
                }
                C23886k.m97101a(context, str2, file.getAbsolutePath());
                return file.getAbsolutePath();
            }
            return file.getAbsolutePath();
        }
        C23886k.m97101a(context, str2, file.getAbsolutePath());
        return file.getAbsolutePath();
    }

    /* renamed from: e */
    public static String m96840e(Context context, String fontId) throws Throwable {
        BookFont bookFontM156482e = C37993e.m156477g(context).m156482e(fontId);
        if (bookFontM156482e != null) {
            return bookFontM156482e.getFontPath();
        }
        return null;
    }
}
