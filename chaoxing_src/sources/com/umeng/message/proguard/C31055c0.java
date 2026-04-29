package com.umeng.message.proguard;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.inter.ITagManager;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31055c0 {
    /* renamed from: a */
    public static ITagManager.Result m126682a(JSONObject jSONObject, String... strArr) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        ITagManager.Result result = new ITagManager.Result(AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/tag/add", UMUtils.getAppkey(applicationM126914a)));
        if (TextUtils.equals(result.status, "ok")) {
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
            messageSharedPrefs.getClass();
            if (strArr != null && strArr.length != 0) {
                Set setM126876a = messageSharedPrefs.f119613b.m126876a(new HashSet());
                setM126876a.addAll(Arrays.asList(strArr));
                messageSharedPrefs.f119613b.m126877a(setM126876a);
            }
            C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("tag_remain"), String.valueOf(result.remain));
            messageSharedPrefs.m126614a("tag_add_", result.interval);
        }
        return result;
    }

    /* renamed from: b */
    public static ITagManager.Result m126683b(JSONObject jSONObject, String... strArr) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        ITagManager.Result result = new ITagManager.Result(AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/tag/delete", UMUtils.getAppkey(applicationM126914a)));
        if (TextUtils.equals(result.status, "ok")) {
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
            messageSharedPrefs.getClass();
            if (strArr != null && strArr.length != 0) {
                Set setM126876a = messageSharedPrefs.f119613b.m126876a(new HashSet());
                for (String str : strArr) {
                    ((HashSet) setM126876a).remove(str);
                }
                messageSharedPrefs.f119613b.m126877a(setM126876a);
            }
            C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("tag_remain"), String.valueOf(result.remain));
            messageSharedPrefs.m126614a("tag_del_", result.interval);
        }
        return result;
    }

    /* renamed from: a */
    public static Pair m126681a(JSONObject jSONObject) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObjectM126894a = AbstractC31298y1.m126894a(jSONObject, "https://msg.umengcloud.com/v3/tag/get", UMUtils.getAppkey(applicationM126914a));
        if (jSONObjectM126894a == null) {
            return new Pair(Boolean.FALSE, null);
        }
        ITagManager.Result result = new ITagManager.Result(jSONObjectM126894a);
        boolean zEquals = TextUtils.equals(result.status, "ok");
        if (zEquals) {
            MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
            C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("tag_remain"), String.valueOf(result.remain));
            messageSharedPrefs.m126614a("tag_get_", result.interval);
            String strOptString = jSONObjectM126894a.optString("tags");
            if (strOptString.length() > 0) {
                String[] strArrSplit = strOptString.split(",");
                List listAsList = Arrays.asList(strArrSplit);
                messageSharedPrefs.f119613b.m126879b("tags");
                if (strArrSplit != null && strArrSplit.length != 0) {
                    Set setM126876a = messageSharedPrefs.f119613b.m126876a(new HashSet());
                    setM126876a.addAll(Arrays.asList(strArrSplit));
                    messageSharedPrefs.f119613b.m126877a(setM126876a);
                }
                return new Pair(Boolean.TRUE, listAsList);
            }
        }
        return new Pair(Boolean.valueOf(zEquals), null);
    }
}
