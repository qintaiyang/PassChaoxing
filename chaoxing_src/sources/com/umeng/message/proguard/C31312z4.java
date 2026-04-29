package com.umeng.message.proguard;

import android.content.Intent;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.util.Vector;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31312z4 {

    /* renamed from: b */
    public static final C31312z4 f120396b = new C31312z4();

    /* renamed from: a */
    public final Vector f120397a = new Vector();

    /* renamed from: a */
    public final boolean m126913a(Intent intent) {
        String stringExtra = intent.getStringExtra("body");
        if (stringExtra != null && stringExtra.length() != 0) {
            try {
                UMessage uMessage = new UMessage(new JSONObject(stringExtra));
                if (this.f120397a.contains(uMessage.getMsgId())) {
                    return true;
                }
                this.f120397a.add(uMessage.getMsgId());
                AbstractC31173m8.m126779a(new RunnableC31311z3(uMessage));
                return true;
            } catch (Throwable th2) {
                UPLog.m126625e("DownloadResource", th2);
            }
        }
        return false;
    }
}
