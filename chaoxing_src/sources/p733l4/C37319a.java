package p733l4;

import android.content.Context;
import com.chaoxing.android.file.FileDirectory;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37319a {

    /* renamed from: a */
    public static final String f137894a = "academic_resources";

    /* renamed from: b */
    public static final String f137895b = "video";

    /* renamed from: a */
    public static FileDirectory m153570a(Context context) {
        return C39258a.m159707i(context, f137894a, new String[0]);
    }

    /* renamed from: b */
    public static FileDirectory m153571b(Context context, String... types) {
        FileDirectory fileDirectoryM153570a = m153570a(context);
        if (types != null && types.length != 0) {
            for (String str : types) {
                fileDirectoryM153570a = fileDirectoryM153570a.createDirectory(str);
            }
        }
        return fileDirectoryM153570a;
    }
}
