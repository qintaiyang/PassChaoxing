package p823op;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.file.FileDirectory;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: op.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38269a {

    /* renamed from: a */
    public static final String f141191a = "lakala";

    /* renamed from: b */
    public static final String f141192b = "bind_date";

    @NonNull
    /* renamed from: a */
    public static FileDirectory m158001a(@NonNull Context context) {
        return C39258a.m159707i(context, f141191a, new String[0]);
    }

    @NonNull
    /* renamed from: b */
    public static FileDirectory m158002b(@NonNull Context context, @Nullable String... types) {
        FileDirectory fileDirectoryM158001a = m158001a(context);
        if (types != null && types.length == 0) {
            for (String str : types) {
                fileDirectoryM158001a = fileDirectoryM158001a.createDirectory(str);
            }
        }
        return fileDirectoryM158001a;
    }
}
