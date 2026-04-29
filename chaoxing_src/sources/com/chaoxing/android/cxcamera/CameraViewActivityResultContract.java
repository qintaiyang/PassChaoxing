package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraViewActivityResultContract extends ActivityResultContract<CameraViewActivityOptions, Capture> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Capture parseResult(int i11, @Nullable Intent intent) {
        if (i11 != -1 || intent == null) {
            return null;
        }
        return (Capture) intent.getParcelableExtra(CameraViewActivity.f18956J);
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(@NonNull Context context, CameraViewActivityOptions cameraViewActivityOptions) {
        Intent intent = new Intent(context, (Class<?>) CameraViewActivity.class);
        intent.putExtra("options", cameraViewActivityOptions);
        return intent;
    }
}
