package com.chaoxing.android.cxfile.filepicker;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.cxfile.CxFile;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FilePickerActivityResultContracts {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PickFile extends ActivityResultContract<PickOptions, CxFile[]> {
        @Override // androidx.activity.result.contract.ActivityResultContract
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CxFile[] parseResult(int i11, @Nullable Intent intent) {
            if (i11 != -1 || intent == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return (CxFile[]) intent.getParcelableArrayExtra("files", CxFile.class);
            }
            Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("files");
            if (parcelableArrayExtra != null) {
                return (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
            }
            return null;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(@NonNull Context context, PickOptions pickOptions) {
            Intent intent = new Intent(context, (Class<?>) FilePickerActivity.class);
            intent.putExtra("options", pickOptions);
            return intent;
        }
    }
}
