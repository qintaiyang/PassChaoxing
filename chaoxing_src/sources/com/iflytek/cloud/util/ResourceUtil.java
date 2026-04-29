package com.iflytek.cloud.util;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResourceUtil {
    public static final String ASR_RES_PATH = "asr_res_path";
    public static final String ENGINE_DESTROY = "engine_destroy";
    public static final String ENGINE_START = "engine_start";
    public static final String GRM_BUILD_PATH = "grm_build_path";
    public static final String IVW_RES_PATH = "ivw_res_path";
    public static final String TTS_RES_PATH = "tts_res_path";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RESOURCE_TYPE {
        assets,
        res,
        path
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.content.res.AssetFileDescriptor] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.content.res.AssetFileDescriptor] */
    /* renamed from: a */
    private static String m113315a(Context context, RESOURCE_TYPE resource_type, String str) throws Throwable {
        long startOffset;
        long length;
        AssetFileDescriptor assetFileDescriptor = null;
        if (TextUtils.isEmpty(str) || context == 0) {
            return null;
        }
        String packageResourcePath = context.getPackageResourcePath();
        try {
        } catch (Throwable th2) {
            th = th2;
            assetFileDescriptor = context;
        }
        try {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
            try {
                if (resource_type == RESOURCE_TYPE.assets) {
                    AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
                    startOffset = assetFileDescriptorOpenFd.getStartOffset();
                    length = assetFileDescriptorOpenFd.getLength();
                    context = assetFileDescriptorOpenFd;
                } else {
                    AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(Integer.valueOf(str).intValue());
                    startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
                    length = assetFileDescriptorOpenRawResourceFd.getLength();
                    context = assetFileDescriptorOpenRawResourceFd;
                }
                String str2 = "fo|" + packageResourcePath + "|" + startOffset + "|" + length;
                context.close();
                return str2;
            } catch (Exception e12) {
                e = e12;
                DebugLog.LogE(e);
                if (context != 0) {
                    context.close();
                }
                return null;
            }
        } catch (Exception e13) {
            e = e13;
            context = 0;
        } catch (Throwable th3) {
            th = th3;
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String generateResourcePath(Context context, RESOURCE_TYPE resource_type, String str) {
        return resource_type == RESOURCE_TYPE.path ? m113316a(str) : m113315a(context, resource_type, str);
    }

    /* renamed from: a */
    private static String m113316a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        return "fo|" + str + "|0|" + file.length();
    }
}
