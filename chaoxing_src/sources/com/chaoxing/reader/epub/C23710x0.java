package com.chaoxing.reader.epub;

import android.content.Context;
import android.graphics.Rect;
import com.chaoxing.reader.C23522d;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.reader.util.FontUtil;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23710x0 {
    /* renamed from: a */
    public static EpubInfo m95803a(Context context, File epubFile, String bookId) {
        EpubInfo epubInfoNativeOpenDocument = null;
        if (context != null && epubFile != null && epubFile.exists() && bookId != null && bookId.length() != 0) {
            try {
                File fileM94842c = C23522d.m94842c(context, bookId);
                if (!fileM94842c.exists()) {
                    fileM94842c.mkdirs();
                }
                EpubDocument.get().nativeSetCacheDir(fileM94842c.getAbsolutePath());
                String strM96839d = FontUtil.m96839d(context, FontUtil.Language.ZH);
                String strM96839d2 = FontUtil.m96839d(context, FontUtil.Language.EN);
                if (strM96839d2 == null) {
                    strM96839d2 = strM96839d;
                }
                if (strM96839d == null || EpubDocument.get().nativeSetFontResource(new String[]{strM96839d, strM96839d2}) != 0) {
                    return null;
                }
                Rect rect = new Rect(0, 0, 1080, 1920);
                if (EpubDocument.get().nativeLayout(1080, 1920, rect.left, rect.top, rect.right, rect.bottom, context.getResources().getDisplayMetrics().density) != 0 || EpubDocument.get().nativeSetBackgroundColor(-1) != 0 || EpubDocument.get().nativeSetTextLevel(FontUtil.m96836a()) != 0) {
                    return null;
                }
                epubInfoNativeOpenDocument = EpubDocument.get().nativeOpenDocument(epubFile.getAbsolutePath());
                EpubDocument.get().closeDocument();
                return epubInfoNativeOpenDocument;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return epubInfoNativeOpenDocument;
    }
}
