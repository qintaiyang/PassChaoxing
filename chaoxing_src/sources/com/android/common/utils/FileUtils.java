package com.android.common.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.List;
import p010a9.C0112b;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FileUtils {
    public static void openFile(Context context, String fileType, File filePath) {
        Uri uriForFile = FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", filePath);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(uriForFile, MimeTypes.getMIMETypeByFileType(fileType));
        context.startActivity(intent);
    }

    public static boolean canOpenFileType(Context context, String type) {
        String mIMETypeByFileType = MimeTypes.getMIMETypeByFileType(type);
        if ("*/*".equals(mIMETypeByFileType)) {
            return false;
        }
        Uri uriForFile = FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", new File(C39258a.m159706h(context).getDirectory(), "a." + type));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        intent.setDataAndType(uriForFile, mIMETypeByFileType);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities != null) {
            for (int size = listQueryIntentActivities.size() - 1; size >= 0; size--) {
                if ("com.tencent.mobileqq".equals(listQueryIntentActivities.get(size).activityInfo.packageName)) {
                    listQueryIntentActivities.remove(size);
                }
            }
        }
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            return false;
        }
        return true;
    }
}
