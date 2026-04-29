package com.umeng.message.proguard;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.rongkecloud.p435av.RKCloudAVErrorCode;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31157l3 extends AbstractC31062c7 {

    /* renamed from: d */
    public static final C31157l3 f120051d = new C31157l3();

    /* renamed from: a */
    public volatile C31159l5 f120052a;

    /* renamed from: b */
    public volatile C31119h9 f120053b;

    /* renamed from: c */
    public volatile boolean f120054c;

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final String mo126687a() {
        return "dl";
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: b */
    public final void mo126690b(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            C31159l5 c31159l5 = this.f120052a;
            if (c31159l5 == null || c31159l5.f120062g || !TextUtils.equals(activity.toString(), c31159l5.f120056a)) {
                return;
            }
            c31159l5.f120062g = true;
            c31159l5.f120063h = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", "onActivityPaused");
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("activity", c31159l5.f120057b);
            jSONObject.put("uuid", c31159l5.f120058c);
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = c31159l5.f120059d;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, RKCloudAVErrorCode.AV_CAMERA_NOT_OPEN, jSONObject));
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("DLMonitor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final void mo126688a(Activity activity) {
        C31159l5 c31159l5;
        if (activity == null || (c31159l5 = this.f120052a) == null || !TextUtils.equals(activity.toString(), c31159l5.f120056a)) {
            return;
        }
        this.f120052a = null;
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: c */
    public final void mo126691c(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            C31159l5 c31159l5 = this.f120052a;
            if (c31159l5 == null || c31159l5.f120061f || !TextUtils.equals(activity.toString(), c31159l5.f120056a)) {
                return;
            }
            c31159l5.f120061f = true;
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", "onActivityResumed");
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("activity", c31159l5.f120057b);
            jSONObject.put("uuid", c31159l5.f120058c);
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = c31159l5.f120059d;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, RKCloudAVErrorCode.AV_MICROPHONE_NOT_OPEN, jSONObject));
            c31159l5.m126770a();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("DLMonitor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: e */
    public final void mo126693e(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            C31159l5 c31159l5 = this.f120052a;
            if (c31159l5 == null || c31159l5.f120064i || !TextUtils.equals(activity.toString(), c31159l5.f120056a)) {
                return;
            }
            c31159l5.f120064i = true;
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", "onActivityStopped");
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put("activity", c31159l5.f120057b);
            jSONObject.put("uuid", c31159l5.f120058c);
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = c31159l5.f120059d;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, 3023, jSONObject));
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("DLMonitor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: b */
    public final void mo126689b() {
        C31119h9 c31119h9 = this.f120053b;
        if (c31119h9 != null) {
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, RKCloudAVErrorCode.AV_CALLING_NOT_EXIST, null));
            this.f120053b = null;
        }
    }
}
