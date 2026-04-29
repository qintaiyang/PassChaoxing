package com.reconova.facesdk.util;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ModelsUtil {
    private static final String TAG = "ModelsUtil";
    private static final String VERSION_FILE = "version.txt";

    public static boolean extractModels(@NotNull Context context, @NotNull String assetsModel, @NotNull String modelsPath) throws Throwable {
        C35645f0.m144277q(context, "context");
        C35645f0.m144277q(assetsModel, "assetsModel");
        C35645f0.m144277q(modelsPath, "modelsPath");
        if (!isSameVersion(context, assetsModel, modelsPath)) {
            Log.d(TAG, "extractModels: local version is not same with assets version");
            AssetFileUtil.extract(context, assetsModel, modelsPath);
            return true;
        }
        if (!missModelFile(context, assetsModel, modelsPath)) {
            Log.d(TAG, "extractModels: no need to extract models to device");
            return false;
        }
        Log.d(TAG, "extractModels: miss model file");
        AssetFileUtil.extract(context, assetsModel, modelsPath);
        return true;
    }

    public static boolean isSameVersion(@NotNull Context context, @NotNull String assetsModel, @NotNull String modelsPath) throws Throwable {
        C35645f0.m144277q(context, "context");
        C35645f0.m144277q(assetsModel, "assetsModel");
        C35645f0.m144277q(modelsPath, "modelsPath");
        String fileContent = AssetFileUtil.readFileContent(context, assetsModel, VERSION_FILE);
        String fileContent2 = FileUtil.readFileContent(modelsPath, VERSION_FILE);
        Log.d(TAG, "extractModels: localVersion " + fileContent2 + ", assetsVersion " + fileContent);
        return fileContent2.equals(fileContent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean missModelFile(@NotNull Context context, @NotNull String assetsModel, @NotNull String modelsPath) throws IOException {
        C35645f0.m144277q(context, "context");
        C35645f0.m144277q(assetsModel, "assetsModel");
        C35645f0.m144277q(modelsPath, "modelsPath");
        String[] list = AssetFileUtil.list(context, assetsModel);
        String[] list2 = FileUtil.list(modelsPath);
        int length = list.length;
        int i11 = 0;
        while (i11 < length) {
            String str = list[i11];
            for (String str2 : list2) {
                if (str.equals(str2)) {
                    break;
                }
            }
            Log.d(TAG, "missModelFile: can not found " + str);
            return true;
        }
        return false;
    }
}
