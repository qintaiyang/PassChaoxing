package com.chaoxing.android.scan;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScannerActivityResultContract extends ActivityResultContract<ScanOptions, ScanResult> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    @NonNull
    public Intent createIntent(@NonNull Context context, ScanOptions scanOptions) {
        Intent intent = new Intent(context, (Class<?>) ScannerActivity.class);
        intent.putExtra(C6475c.f19995b, scanOptions);
        return intent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public ScanResult parseResult(int i11, @Nullable Intent intent) {
        if (i11 != -1 || intent == null) {
            return null;
        }
        return (ScanResult) intent.getParcelableExtra("SCAN_RESULT");
    }
}
