package com.chaoxing.study.mine;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import p583fs.C33140i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.mine.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24702w {
    /* renamed from: a */
    public static Intent m101054a(Context context, String puid) {
        return m101055b(context, puid, null);
    }

    /* renamed from: c */
    public static void m101056c(Activity activity, String puid) {
        if (activity == null) {
            return;
        }
        activity.startActivity(m101054a(activity, puid));
    }

    /* renamed from: b */
    public static Intent m101055b(Context context, String puid, String uid) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if ((puid == null && uid == null) || ((puid != null && puid.equals(accountM97969F.getPuid())) || (uid != null && uid.equals(accountM97969F.getUid())))) {
            return new Intent(context, (Class<?>) MyInfoActivity.class);
        }
        Intent intent = new Intent(context, (Class<?>) PersonalInfoActivity.class);
        intent.putExtra("puid", puid);
        intent.putExtra("uid", uid);
        C33140i.m134546m(context).m134553o(context, false);
        return intent;
    }
}
