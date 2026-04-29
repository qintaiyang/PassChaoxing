package com.chaoxing.mobile.user;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.user.settings.FreezeSettingsParams;
import com.chaoxing.mobile.user.settings.PersonalCertificatesParams;
import com.chaoxing.mobile.user.settings.RemarkSettingsParams;
import com.chaoxing.mobile.user.settings.UserSettingsParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface Pager {
    /* renamed from: a */
    Intent mo91060a(@NonNull Context context, @NonNull PersonalCertificatesParams personalCertificatesParams);

    /* renamed from: b */
    Intent mo91061b(@NonNull Context context, @NonNull FreezeSettingsParams freezeSettingsParams);

    /* renamed from: c */
    Intent mo91062c(@NonNull Context context, @NonNull RemarkSettingsParams remarkSettingsParams);

    /* renamed from: d */
    Intent mo91063d(@NonNull Context context, @NonNull UserSettingsParams userSettingsParams);
}
