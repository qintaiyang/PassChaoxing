package p878q9;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.file.FileDirectory;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39258a {

    /* renamed from: a */
    public static final String f142637a = "image";

    /* renamed from: b */
    public static final String f142638b = "video";

    /* renamed from: c */
    public static final String f142639c = "audio";

    /* renamed from: d */
    public static final String f142640d = "log";

    /* renamed from: e */
    public static final String f142641e = "temp";

    /* renamed from: h */
    public static FileDirectory m159706h(@NonNull Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        return new FileDirectory(externalFilesDir);
    }

    /* renamed from: a */
    public static FileDirectory m159699a(@NonNull Context context) {
        return new FileDirectory(context.getCacheDir());
    }

    /* renamed from: c */
    public static FileDirectory m159701c(@NonNull Context context) {
        return new FileDirectory(context.getFilesDir());
    }

    /* renamed from: e */
    public static FileDirectory m159703e(@NonNull FileDirectory moduleDir, @Nullable String... types) {
        if (types != null) {
            for (String str : types) {
                if (str != null) {
                    moduleDir = moduleDir.createDirectory(str);
                }
            }
        }
        return moduleDir;
    }

    /* renamed from: b */
    public static FileDirectory m159700b(@NonNull Context context, @NonNull String type, @Nullable String... types) {
        return m159703e(m159699a(context).createDirectory(type), types);
    }

    /* renamed from: d */
    public static FileDirectory m159702d(@NonNull Context context, @NonNull String type, @Nullable String... types) {
        return m159703e(m159701c(context).createDirectory(type), types);
    }

    /* renamed from: f */
    public static FileDirectory m159704f(@NonNull Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        return new FileDirectory(externalCacheDir);
    }

    /* renamed from: g */
    public static FileDirectory m159705g(@NonNull Context context, @NonNull String type, @Nullable String... types) {
        return m159703e(m159704f(context).createDirectory(type), types);
    }

    /* renamed from: i */
    public static FileDirectory m159707i(@NonNull Context context, @NonNull String type, @Nullable String... types) {
        return m159703e(m159706h(context).createDirectory(type), types);
    }
}
