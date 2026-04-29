package com.yancy.imageselector;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reminder.C23932R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yancy.imageselector.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32233a {

    /* renamed from: a */
    public static final int f124316a = 1002;

    /* renamed from: b */
    public static final int f124317b = 1003;

    /* renamed from: c */
    public static ImageConfig f124318c;

    /* renamed from: a */
    public static ImageConfig m131314a() {
        return f124318c;
    }

    /* renamed from: b */
    public static void m131315b(Activity activity, ImageConfig imageConfig) {
        if (imageConfig == null) {
            return;
        }
        f124318c = imageConfig;
        if (imageConfig.m131267d() == null) {
            C6518a.m23605j(activity, C23932R.string.open_camera_fail).m23623s();
        } else {
            activity.startActivityForResult(new Intent(activity, (Class<?>) ImageSelectorActivity.class), 1002);
        }
    }

    /* renamed from: c */
    public static void m131316c(Fragment fragment, ImageConfig imageConfig) {
        if (imageConfig == null) {
            return;
        }
        f124318c = imageConfig;
        if (imageConfig.m131267d() == null) {
            C6518a.m23605j(fragment.getActivity(), C23932R.string.open_camera_fail).m23623s();
        } else {
            fragment.startActivityForResult(new Intent(fragment.getActivity(), (Class<?>) ImageSelectorActivity.class), 1002);
        }
    }
}
