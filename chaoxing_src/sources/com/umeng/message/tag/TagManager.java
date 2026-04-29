package com.umeng.message.tag;

import android.app.Application;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.PushAgent;
import com.umeng.message.api.UPushTagCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.inter.ITagManager;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31268v4;
import com.umeng.message.proguard.AbstractC31269v5;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.RunnableC31036b7;
import com.umeng.message.proguard.RunnableC31037b8;
import com.umeng.message.proguard.RunnableC31038b9;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TagManager {

    /* renamed from: a */
    public static volatile TagManager f120404a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface TCallBack extends UPushTagCallback<ITagManager.Result> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface TagListCallBack extends UPushTagCallback<List<String>> {
    }

    /* renamed from: c */
    public static ITagManager.Result m126922c(TagManager tagManager) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", "ok");
            jSONObject.put("remain", MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(64, "tag_remain"));
        } catch (Exception e11) {
            UPLog.m126625e("TagManager", e11);
        }
        return new ITagManager.Result(jSONObject);
    }

    public static TagManager getInstance() {
        if (f120404a == null) {
            synchronized (TagManager.class) {
                try {
                    if (f120404a == null) {
                        f120404a = new TagManager();
                    }
                } finally {
                }
            }
        }
        return f120404a;
    }

    public void addTags(UPushTagCallback<ITagManager.Result> uPushTagCallback, String... strArr) {
        AbstractC31173m8.m126781b(new RunnableC31036b7(this, strArr, uPushTagCallback));
    }

    public void deleteTags(UPushTagCallback<ITagManager.Result> uPushTagCallback, String... strArr) {
        AbstractC31173m8.m126781b(new RunnableC31037b8(this, strArr, uPushTagCallback));
    }

    public void getTags(UPushTagCallback<List<String>> uPushTagCallback) {
        AbstractC31173m8.m126781b(new RunnableC31038b9(this, uPushTagCallback));
    }

    /* renamed from: a */
    public static boolean m126920a(TagManager tagManager) {
        if (TextUtils.isEmpty(AbstractC31268v4.m126857g(AbstractC31313z5.m126914a()))) {
            UPLog.m126626e("TagManager", "utdid empty.");
            return true;
        }
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("TagManager", "check tag failed, silent mode!");
            return true;
        }
        if (!TextUtils.isEmpty(PushAgent.getInstance(AbstractC31313z5.m126914a()).getRegistrationId())) {
            return false;
        }
        UPLog.m126626e("TagManager", "deviceToken empty.");
        return true;
    }

    /* renamed from: b */
    public static boolean m126921b(TagManager tagManager) {
        boolean z11;
        if (MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(-1, "tag_send_policy") == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            UPLog.m126627i("TagManager", "tag server disable!");
        }
        return z11;
    }

    /* renamed from: d */
    public static JSONObject m126923d(TagManager tagManager) throws JSONException {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", AbstractC31269v5.m126859a());
        jSONObject.put("utdid", AbstractC31268v4.m126857g(applicationM126914a));
        jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, MessageSharedPrefs.getInstance(applicationM126914a).m126609a());
        jSONObject.put("ts", System.currentTimeMillis());
        return jSONObject;
    }
}
