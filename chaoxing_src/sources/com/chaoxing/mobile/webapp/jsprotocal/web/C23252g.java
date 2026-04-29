package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WEB_EXTRAINFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23252g extends AbstractC22898a {

    /* renamed from: A */
    public static final String f85744A = "CXWEB_DATA_COURSE_VIDEO_WORK";

    /* renamed from: B */
    public static final String f85745B = "CXWEB_DATA_COURSE_VIDEO_ANNOTATION";

    /* renamed from: C */
    public static final String f85746C = "CXWEB_DATA_ADDRESS";

    /* renamed from: D */
    public static final String f85747D = "CXWEB_DATA_MEET";

    /* renamed from: E */
    public static final String f85748E = "CXWEB_DATA_CREAT_COURSE";

    /* renamed from: F */
    public static final String f85749F = "CXWEB_COURSE_SEMESTER_MANAGE";

    /* renamed from: G */
    public static final String f85750G = "CX_CLIENT_CLAZZ";

    /* renamed from: H */
    public static final String f85751H = "CXWEB_DATA_AGORARTMSEND_MESSAGE";

    /* renamed from: I */
    public static final String f85752I = "CXWEB_DATA_AGORARTMGROUP_TALK";

    /* renamed from: J */
    public static final String f85753J = "CXWEB_DATA_LIVEINFO_START";

    /* renamed from: K */
    public static final String f85754K = "CXWEB_DATA_LIVEINFO_END";

    /* renamed from: L */
    public static final String f85755L = "CXWEB_DATA_SET_VIRTURE_BG";

    /* renamed from: M */
    public static final String f85756M = "CXWEB_DATA_CLASSSPACE";

    /* renamed from: N */
    public static final String f85757N = "CXWEB_PASSPORT_AUTH";

    /* renamed from: k */
    public static final int f85758k = 14720;

    /* renamed from: l */
    public static final String f85759l = "CX_SELECT_CLOUDRES";

    /* renamed from: m */
    public static final String f85760m = "CX_SELECT_RESLIB";

    /* renamed from: n */
    public static final String f85761n = "CXWEB_DATA_CLASS_PERSON";

    /* renamed from: o */
    public static final String f85762o = "CX_BINDUNIT";

    /* renamed from: p */
    public static final String f85763p = "CXWEB_DATA_TYPE_RESLIB_PPT";

    /* renamed from: q */
    public static final String f85764q = "CXWEB_DATA_TYPE_RESLIB_RESOURCE";

    /* renamed from: r */
    public static final String f85765r = "CXWEB_DATA_TYPE_RESLIB_CHAPTER";

    /* renamed from: s */
    public static final String f85766s = "CXWEB_DATA_TYPE_ATTACHMENT";

    /* renamed from: t */
    public static final String f85767t = "CXWEB_DATA_CLASS_CHANGE";

    /* renamed from: u */
    public static final String f85768u = "CXWEB_DATA_SEARCH_RESOURCE";

    /* renamed from: v */
    public static final String f85769v = "CXWEB_DATA_CHAPTER_CONTENT";

    /* renamed from: w */
    public static final String f85770w = "CXWEB_DATA_TEACHINGPLAN";

    /* renamed from: x */
    public static final String f85771x = "CXWEB_DATA_RELOAD";

    /* renamed from: y */
    public static final String f85772y = "CXWEB_DATA_POPUP_AGREEMENT";

    /* renamed from: z */
    public static final String f85773z = "CXWEB_DATA_CONTINUE_STUDY_VIDEO";

    /* renamed from: G */
    public final boolean m93152G(String value, Bundle args) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (f85757N.equals(jSONObject.optString("typeflag")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m)) != null) {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = jSONObjectOptJSONObject.optInt("result", 0);
                String strOptString = jSONObjectOptJSONObject.optString("clientId");
                jSONObject2.put("status", iOptInt);
                jSONObject2.put("clientId", strOptString);
                jSONObject2.put("message", iOptInt == 0 ? "授权成功" : "授权失败");
                args.putString("result", jSONObject2.toString());
                Intent intent = new Intent();
                intent.putExtras(args);
                this.f84530a.setResult(-1, intent);
                this.f84530a.finish();
                return true;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return false;
    }

    public C23252g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            EventBus.getDefault().post(value);
            Bundle bundle = new Bundle();
            bundle.putString("value", value);
            if (!m93152G(value, bundle)) {
                ComponentCallbacks2 componentCallbacks2 = this.f84530a;
                if (componentCallbacks2 instanceof InterfaceC8100a) {
                    ComponentCallbacks2 componentCallbacks2PreviousActivity = ((InterfaceC8100a) componentCallbacks2).previousActivity();
                    if (componentCallbacks2PreviousActivity instanceof InterfaceC8100a) {
                        ((InterfaceC8100a) componentCallbacks2PreviousActivity).sendMessage(14720, bundle);
                    }
                }
            }
        }
    }
}
