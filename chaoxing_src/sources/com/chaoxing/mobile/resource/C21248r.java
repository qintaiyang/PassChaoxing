package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Intent;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21248r {

    /* renamed from: a */
    public static a f78142a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.r$a */
    public interface a {
        /* renamed from: a */
        void mo51407a(Resource folder);
    }

    /* renamed from: c */
    public static void m83932c() {
        f78142a = null;
    }

    /* renamed from: a */
    public static void m83930a(Activity activity, a callback) {
        f78142a = callback;
        activity.startActivity(new Intent(activity, (Class<?>) ResourceFolderChooserActivity.class));
    }

    /* renamed from: b */
    public static void m83931b(Activity activity, String placeholderFolderKey, ArrayList<Resource> holdResourceListWithCataidAndKey, a callback) {
        f78142a = callback;
        Intent intent = new Intent(activity, (Class<?>) ResourceFolderChooserActivity.class);
        intent.putExtra(FolderChooserFragment.f76457v, placeholderFolderKey);
        intent.putExtra(FolderChooserFragment.f76458w, holdResourceListWithCataidAndKey);
        activity.startActivity(intent);
    }

    /* renamed from: d */
    public static void m83933d(Resource folder) {
        a aVar = f78142a;
        if (aVar != null) {
            aVar.mo51407a(folder);
        }
        f78142a = null;
    }
}
