package com.chaoxing.mobile.login;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.login.p231ui.CompleteUserNameActivity;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16758f {
    /* renamed from: a */
    public static boolean m64957a(Context context, boolean isForceInput) {
        if (!AccountManager.m97946E().m98012c0() && C33960f.m137129e(AccountManager.m97946E().m97969F().getName())) {
            Intent intent = new Intent(context, (Class<?>) CompleteUserNameActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("isForceInput", isForceInput);
            intent.putExtra("args", bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return false;
        }
        return true;
    }
}
