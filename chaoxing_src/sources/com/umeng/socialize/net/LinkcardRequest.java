package com.umeng.socialize.net;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.Config;
import com.umeng.socialize.media.BaseMediaObject;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMVideo;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMusic;
import com.umeng.socialize.net.base.SocializeRequest;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import l30.C37317b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LinkcardRequest extends SocializeRequest {

    /* renamed from: a */
    private static final String f120761a = "/share/linkcard/";

    /* renamed from: b */
    private String f120762b;

    /* renamed from: c */
    private BaseMediaObject f120763c;

    public LinkcardRequest(Context context) {
        super(context, "", LinkCardResponse.class, 0, URequest.RequestMethod.POST);
    }

    /* renamed from: g */
    private int[] m127135g() {
        int[] iArr = {120, 120};
        BaseMediaObject baseMediaObject = this.f120763c;
        if (baseMediaObject != null && baseMediaObject.getmExtra() != null) {
            Map<String, Object> map = this.f120763c.getmExtra();
            if (map.containsKey("width")) {
                iArr[0] = ((Integer) map.get("width")).intValue();
            }
            if (map.containsKey("height")) {
                iArr[1] = ((Integer) map.get("height")).intValue();
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private JSONObject m127129a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("display_name", this.f120763c.getTitle());
            jSONObject.put("image", m127134f());
            jSONObject.put("summary", m127132d());
            jSONObject.put(SocializeProtocolConstants.FULL_IMAGE, m127136h());
            jSONObject.put("url", this.f120763c.toUrl());
            jSONObject.put(SocializeProtocolConstants.LINKS, m127137i());
            jSONObject.put("tags", m127133e());
            jSONObject.put(SocializeProtocolConstants.CREATE_AT, m127131c());
            jSONObject.put(SocializeProtocolConstants.OBJECT_TYPE, m127130b());
            return jSONObject;
        } catch (JSONException e11) {
            SLog.error(e11);
            return jSONObject;
        }
    }

    /* renamed from: b */
    private String m127130b() {
        BaseMediaObject baseMediaObject = this.f120763c;
        return baseMediaObject instanceof UMWeb ? "webpage" : baseMediaObject instanceof UMVideo ? "video" : baseMediaObject instanceof UMusic ? "audio" : "webpage";
    }

    /* renamed from: c */
    private String m127131c() {
        return new SimpleDateFormat(C37317b.f137893b).format(new Date(System.currentTimeMillis()));
    }

    /* renamed from: d */
    private String m127132d() {
        return (TextUtils.isEmpty(this.f120763c.getDescription()) || this.f120763c.getDescription().length() <= 300) ? this.f120763c.getDescription() : this.f120763c.getDescription().substring(0, 300);
    }

    /* renamed from: e */
    private JSONArray m127133e() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("display_name", Config.Descriptor);
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (JSONException e11) {
            SLog.error(e11);
            return jSONArray;
        }
    }

    /* renamed from: f */
    private JSONObject m127134f() {
        JSONObject jSONObject = new JSONObject();
        try {
            UMImage thumbImage = this.f120763c.getThumbImage();
            if (thumbImage == null || !thumbImage.isUrlMedia()) {
                jSONObject.put("url", "https://mobile.umeng.com/images/pic/home/social/img-1.png");
            } else {
                jSONObject.put("url", thumbImage.asUrlImage());
            }
            int[] iArrM127135g = m127135g();
            jSONObject.put("width", iArrM127135g[0]);
            jSONObject.put("height", iArrM127135g[1]);
            return jSONObject;
        } catch (JSONException e11) {
            SLog.error(e11);
            return jSONObject;
        }
    }

    /* renamed from: h */
    private JSONObject m127136h() {
        JSONObject jSONObject = new JSONObject();
        try {
            UMImage thumbImage = this.f120763c.getThumbImage();
            if (thumbImage == null || !thumbImage.isUrlMedia()) {
                jSONObject.put("url", "https://mobile.umeng.com/images/pic/home/social/img-1.png");
            } else {
                jSONObject.put("url", thumbImage.asUrlImage());
            }
            int[] iArrM127135g = m127135g();
            jSONObject.put("width", iArrM127135g[0]);
            jSONObject.put("height", iArrM127135g[1]);
            return jSONObject;
        } catch (JSONException e11) {
            SLog.error(e11);
            return jSONObject;
        }
    }

    /* renamed from: i */
    private JSONObject m127137i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f120763c.toUrl());
            return jSONObject;
        } catch (JSONException e11) {
            SLog.error(e11);
            return jSONObject;
        }
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest
    public String getPath() {
        return f120761a + SocializeUtils.getAppkey(this.mContext) + "/" + Config.EntityKey + "/";
    }

    public void setMedia(BaseMediaObject baseMediaObject) {
        this.f120763c = baseMediaObject;
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest, com.umeng.socialize.net.utils.URequest
    public void onPrepareRequest() {
        super.onPrepareRequest();
        addStringParams("linkcard_info", m127129a().toString());
    }
}
