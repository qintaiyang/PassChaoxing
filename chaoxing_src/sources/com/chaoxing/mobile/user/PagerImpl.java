package com.chaoxing.mobile.user;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.user.settings.FreezeSettingsActivity;
import com.chaoxing.mobile.user.settings.FreezeSettingsParams;
import com.chaoxing.mobile.user.settings.PersonalCertificatesActivity;
import com.chaoxing.mobile.user.settings.PersonalCertificatesParams;
import com.chaoxing.mobile.user.settings.RemarkSettingsActivity;
import com.chaoxing.mobile.user.settings.RemarkSettingsParams;
import com.chaoxing.mobile.user.settings.UserSettingsActivity;
import com.chaoxing.mobile.user.settings.UserSettingsParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PagerImpl implements Pager {
    @Override // com.chaoxing.mobile.user.Pager
    /* renamed from: a */
    public Intent mo91060a(@NonNull Context context, @NonNull PersonalCertificatesParams params) {
        Intent intent = new Intent(context, (Class<?>) PersonalCertificatesActivity.class);
        intent.putExtra("params", params);
        return intent;
    }

    @Override // com.chaoxing.mobile.user.Pager
    /* renamed from: b */
    public Intent mo91061b(@NonNull Context context, @NonNull FreezeSettingsParams params) {
        Intent intent = new Intent(context, (Class<?>) FreezeSettingsActivity.class);
        intent.putExtra("params", params);
        return intent;
    }

    @Override // com.chaoxing.mobile.user.Pager
    /* renamed from: c */
    public Intent mo91062c(@NonNull Context context, @NonNull RemarkSettingsParams params) {
        Intent intent = new Intent(context, (Class<?>) RemarkSettingsActivity.class);
        intent.putExtra("params", params);
        return intent;
    }

    @Override // com.chaoxing.mobile.user.Pager
    /* renamed from: d */
    public Intent mo91063d(@NonNull Context context, @NonNull UserSettingsParams params) {
        Intent intent = new Intent(context, (Class<?>) UserSettingsActivity.class);
        intent.putExtra("params", params);
        return intent;
    }
}
