package ke;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.account.LoginParams;
import com.chaoxing.mobile.study.account.LoginActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ke.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35304b {

    /* renamed from: a */
    public static final String f133318a = "params";

    /* renamed from: a */
    public static Intent m140468a(Context context) {
        return new Intent(context, (Class<?>) LoginActivity.class);
    }

    /* renamed from: b */
    public static Intent m140469b(Context context, LoginParams params) {
        Intent intent = new Intent(context, (Class<?>) LoginActivity.class);
        intent.putExtra("params", params);
        return intent;
    }
}
