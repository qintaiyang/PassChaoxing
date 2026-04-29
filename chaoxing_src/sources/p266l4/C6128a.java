package p266l4;

import android.content.Context;
import com.chaoxing.android.file.FileDirectory;
import q9.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6128a {

    /* renamed from: a */
    public static final String f19018a = "academic_resources";

    /* renamed from: b */
    public static final String f19019b = "video";

    /* renamed from: a */
    public static FileDirectory m20595a(Context context) {
        return a.i(context, f19018a, new String[0]);
    }

    /* renamed from: b */
    public static FileDirectory m20596b(Context context, String... types) {
        FileDirectory fileDirectoryM20595a = m20595a(context);
        if (types != null && types.length != 0) {
            for (String str : types) {
                fileDirectoryM20595a = fileDirectoryM20595a.createDirectory(str);
            }
        }
        return fileDirectoryM20595a;
    }
}
