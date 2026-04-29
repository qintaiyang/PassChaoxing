package com.chaoxing.mobile.clouddisk;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10413u {

    /* renamed from: a */
    public static C10413u f35222a;

    /* renamed from: b */
    public static Context f35223b;

    /* renamed from: c */
    public static ContentResolver f35224c;

    /* renamed from: d */
    public static Object f35225d = new Object();

    /* renamed from: e */
    public static List<ImportFileInfo> f35226e = new ArrayList();

    /* renamed from: b */
    public static C10413u m39780b(Context context) {
        if (f35222a == null) {
            synchronized (f35225d) {
                try {
                    if (f35222a == null) {
                        f35222a = new C10413u();
                        f35223b = context;
                        f35224c = context.getApplicationContext().getContentResolver();
                    }
                } finally {
                }
            }
        }
        return f35222a;
    }

    /* renamed from: a */
    public List<ImportFileInfo> m39781a() {
        if (f35226e.isEmpty()) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = f35224c.query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "_data", "_size"}, null, null, null);
                    int columnIndex = cursorQuery.getColumnIndex("_data");
                    while (cursorQuery.moveToNext()) {
                        File file = new File(cursorQuery.getString(columnIndex));
                        if (file.exists() && C10355f0.m39452K(file)) {
                            ImportFileInfo importFileInfo = new ImportFileInfo(file.getAbsolutePath());
                            importFileInfo.setType(0);
                            f35226e.add(importFileInfo);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (cursorQuery != null) {
                    }
                }
                cursorQuery.close();
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
        return f35226e;
    }
}
