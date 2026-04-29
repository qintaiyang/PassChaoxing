package com.chaoxing.mobile.activity;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.mobile.activity.C8255f;
import com.chaoxing.study.account.AccountManager;
import p011aa.C0117a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SplashViewModel extends AndroidViewModel {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.SplashViewModel$a */
    public class C8246a implements C8255f.c {
        public C8246a() {
        }

        @Override // com.chaoxing.mobile.activity.C8255f.c
        /* renamed from: a */
        public void mo31633a(String promotionDataJson) {
            PromotionData promotionDataM31637a;
            AgreeConfig agreeConfig;
            if (AccountManager.m97946E().m98012c0() && (promotionDataM31637a = C8251b.m31637a(SplashViewModel.this.getApplication())) != null && (agreeConfig = promotionDataM31637a.getAgreeConfig()) != null && !C0117a.m582d(agreeConfig.getAgreeVersion())) {
                PrivacyPolicyHelper.m31554k(SplashViewModel.this.getApplication(), agreeConfig.getAgreeVersion());
            }
        }
    }

    public SplashViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public C8214Ad m31631a(@NonNull Activity activity) {
        boolean z11;
        boolean z12;
        boolean z13;
        String graySer;
        PromotionData promotionDataM31637a = C8251b.m31637a(getApplication());
        if (promotionDataM31637a != null) {
            boolean z14 = true;
            if (promotionDataM31637a.getForbidShare() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            C39327a.f143009O = z11;
            if (promotionDataM31637a.getRealnameForAlbumAndCamera() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            C39327a.f143011Q = z12;
            if (promotionDataM31637a.getRealnameForYunpan() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            C39327a.f143010P = z13;
            if (promotionDataM31637a.getRealnameForGroup() != 1) {
                z14 = false;
            }
            C39327a.f143012R = z14;
            String grayVer = "";
            if (promotionDataM31637a.getGrayConfig() == null) {
                graySer = "";
            } else {
                graySer = promotionDataM31637a.getGrayConfig().getGraySer();
            }
            C39327a.f143014T = graySer;
            if (promotionDataM31637a.getGrayConfig() != null) {
                grayVer = promotionDataM31637a.getGrayConfig().getGrayVer();
            }
            C39327a.f143013S = grayVer;
        }
        if (promotionDataM31637a != null && promotionDataM31637a.getAd() != null && !promotionDataM31637a.getAd().isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8214Ad c8214Ad = promotionDataM31637a.getAd().get(0);
            if (c8214Ad.getExpire() > jCurrentTimeMillis && !c8214Ad.getSplashImageList(activity).isEmpty()) {
                return c8214Ad;
            }
            return null;
        }
        return null;
    }

    /* renamed from: b */
    public void m31632b() {
        if (!PrivacyPolicyHelper.m31548e(getApplication()) && AccountManager.m97946E().m98012c0()) {
            return;
        }
        C8255f.m31651c(getApplication(), new C8246a());
    }
}
