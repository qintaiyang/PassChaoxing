package com.umeng.socialize.p459a;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.UMShareAPI;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31338e implements ActionInfo {

    /* renamed from: a */
    public static boolean f120544a = false;

    /* renamed from: b */
    private static final String f120545b = "Action";

    @Override // com.umeng.ccg.ActionInfo
    public String[] getSupportAction(Context context) {
        return new String[]{C30869a.f118754e};
    }

    @Override // com.umeng.ccg.ActionInfo
    public boolean getSwitchState(Context context, String str) {
        if (TextUtils.equals(str, C30869a.f118754e)) {
            return UMShareAPI.getSmartEnableFlag();
        }
        return false;
    }

    @Override // com.umeng.ccg.ActionInfo
    public void onCommand(Context context, String str, Object obj) {
        try {
            if (TextUtils.equals(str, C30869a.f118754e) && (obj instanceof JSONObject) && UMUtils.isMainProgress(context)) {
                C31343j.m127009a((JSONObject) obj);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.ccg.ActionInfo
    public String getModule(Context context) {
        return "share";
    }
}
