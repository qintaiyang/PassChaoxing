package com.chaoxing.mobile.clouddisk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.CloudChooseFolderActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10365p {

    /* renamed from: a */
    public static a f35030a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.p$a */
    public interface a {
        /* renamed from: a */
        void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder);

        void onCancel();
    }

    /* renamed from: a */
    public static void m39541a(Context context, a callback) {
        f35030a = callback;
        Intent intent = new Intent(context, (Class<?>) CloudChooseFolderActivity.class);
        intent.putExtra("mode", CloudFolderAdapter.f35702i);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m39542b(Context context, int from, a callback) {
        f35030a = callback;
        Intent intent = new Intent(context, (Class<?>) CloudChooseFolderActivity.class);
        intent.putExtra("mode", CloudFolderAdapter.f35702i);
        intent.putExtra("from", from);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m39543c() {
        a aVar = f35030a;
        if (aVar != null) {
            aVar.onCancel();
        }
        f35030a = null;
    }

    /* renamed from: d */
    public static void m39544d(CloudDiskFile1 folder) {
        a aVar = f35030a;
        if (aVar != null) {
            aVar.mo34946a(null, folder);
        }
        f35030a = null;
    }

    /* renamed from: e */
    public static void m39545e(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        a aVar = f35030a;
        if (aVar != null) {
            aVar.mo34946a(chooseFolder, rootFolder);
        }
        f35030a = null;
    }
}
