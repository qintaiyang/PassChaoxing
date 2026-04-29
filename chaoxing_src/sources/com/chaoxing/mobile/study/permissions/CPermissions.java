package com.chaoxing.mobile.study.permissions;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.ActivityCompat;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.datamigration.DataMigrationActivity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CPermissions {

    /* renamed from: a */
    public static List<Class<?>> f83702a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Permission {
        CAMERA(C8207R.string.cx_permission_prompt_camera, C8207R.string.cx_permission_prompt_camera_desc),
        STORAGE(C8207R.string.cx_permission_prompt_storage, C8207R.string.cx_permission_prompt_storage_desc),
        MIC(C8207R.string.cx_permission_prompt_mic, C8207R.string.cx_permission_prompt_mic_desc),
        FLOAT_WINDOW(C8207R.string.cx_permission_prompt_float_window, C8207R.string.cx_permission_prompt_float_window_desc),
        LOCATION(C8207R.string.cx_permission_prompt_location, C8207R.string.cx_permission_prompt_location_desc),
        UNKNOWN(0, 0);


        @StringRes
        int descResId;

        @StringRes
        int resId;

        Permission(@StringRes int resId, @StringRes int descResId) {
            this.resId = resId;
            this.descResId = descResId;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.permissions.CPermissions$a */
    public class C22654a implements ActivityCompat.PermissionCompatDelegate {
        @Override // androidx.core.app.ActivityCompat.PermissionCompatDelegate
        public boolean onActivityResult(@NonNull Activity activity, int requestCode, int resultCode, @Nullable Intent data) {
            return false;
        }

        @Override // androidx.core.app.ActivityCompat.PermissionCompatDelegate
        public boolean requestPermissions(@NonNull Activity activity, @NonNull String[] permissions, int requestCode) {
            return PermissionManager.m90719d().m90721e(activity, permissions, requestCode);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f83702a = arrayList;
        arrayList.add(DataMigrationActivity.class);
    }

    /* renamed from: a */
    public static Permission m90715a(String permission) {
        return "android.permission.CAMERA".equals(permission) ? Permission.CAMERA : ("android.permission.WRITE_EXTERNAL_STORAGE".equals(permission) || "android.permission.READ_EXTERNAL_STORAGE".equals(permission)) ? Permission.STORAGE : "android.permission.RECORD_AUDIO".equals(permission) ? Permission.MIC : ("android.permission.ACCESS_COARSE_LOCATION".equals(permission) || "android.permission.ACCESS_FINE_LOCATION".equals(permission)) ? Permission.LOCATION : Permission.UNKNOWN;
    }

    /* renamed from: b */
    public static void m90716b() {
        ActivityCompat.setPermissionCompatDelegate(new C22654a());
    }
}
