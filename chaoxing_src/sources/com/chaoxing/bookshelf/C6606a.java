package com.chaoxing.bookshelf;

import android.content.Context;
import com.chaoxing.android.file.FileDirectory;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6606a {

    /* renamed from: a */
    public static final String f20459a = "book";

    /* renamed from: b */
    public static final String f20460b = "Users";

    /* renamed from: a */
    public static FileDirectory m24016a(Context context) {
        return C39258a.m159707i(context, f20459a, new String[0]);
    }

    /* renamed from: b */
    public static FileDirectory m24017b(Context context, String... types) {
        FileDirectory fileDirectoryM24016a = m24016a(context);
        if (types != null && types.length != 0) {
            for (String str : types) {
                fileDirectoryM24016a = fileDirectoryM24016a.createDirectory(str);
            }
        }
        return fileDirectoryM24016a;
    }
}
