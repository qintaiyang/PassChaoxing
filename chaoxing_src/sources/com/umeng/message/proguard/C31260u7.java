package com.umeng.message.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.C30869a;
import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31260u7 implements ActionInfo {
    @Override // com.umeng.ccg.ActionInfo
    public final String getModule(Context context) {
        return "push";
    }

    @Override // com.umeng.ccg.ActionInfo
    public final String[] getSupportAction(Context context) {
        return new String[]{C30869a.f118754e};
    }

    @Override // com.umeng.ccg.ActionInfo
    public final boolean getSwitchState(Context context, String str) {
        if (TextUtils.equals(str, C30869a.f118754e)) {
            return AbstractC31273v9.f120310e;
        }
        return false;
    }

    @Override // com.umeng.ccg.ActionInfo
    public final void onCommand(Context context, String str, Object obj) {
        Future future;
        if (TextUtils.equals(str, C30869a.f118754e) && (obj instanceof JSONObject) && AbstractC31273v9.m126869c(context)) {
            JSONObject jSONObject = (JSONObject) obj;
            WeakReference weakReference = AbstractC31144k1.f120022b;
            if (weakReference == null || (future = (Future) weakReference.get()) == null || future.isDone() || future.isCancelled()) {
                AbstractC31144k1.f120022b = new WeakReference(AbstractC31173m8.m126781b(new RunnableC31143k0(jSONObject)));
            }
        }
    }
}
