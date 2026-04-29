package com.chaoxing.aivoice;

import android.app.Activity;
import com.chaoxing.aicore.web.AiWebParams;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class ShareTool {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SharePlatform {
        wechat,
        qq,
        study,
        more
    }

    /* renamed from: a */
    public abstract void mo20241a(Activity activity, File file, SharePlatform sharePlatform);

    /* renamed from: b */
    public abstract void mo20242b(Activity activity, String text, SharePlatform sharePlatform);

    /* renamed from: c */
    public abstract void mo20243c(Activity activity, AiWebParams webParams, SharePlatform sharePlatform);
}
