package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import com.chaoxing.android.file.FileDirectory;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10362m {

    /* renamed from: a */
    public static final String f35027a = "cloud";

    /* renamed from: b */
    public static final String f35028b = "video_transcoding";

    /* renamed from: a */
    public static FileDirectory m39538a(Context context) {
        return C39258a.m159707i(context, "cloud", new String[0]);
    }

    /* renamed from: b */
    public static FileDirectory m39539b(Context context, String... types) {
        FileDirectory fileDirectoryM39538a = m39538a(context);
        if (types != null && types.length != 0) {
            for (String str : types) {
                fileDirectoryM39538a = fileDirectoryM39538a.createDirectory(str);
            }
        }
        return fileDirectoryM39538a;
    }
}
