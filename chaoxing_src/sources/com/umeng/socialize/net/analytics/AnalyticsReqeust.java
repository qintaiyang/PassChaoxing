package com.umeng.socialize.net.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.Config;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMMin;
import com.umeng.socialize.media.UMVideo;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.media.UMusic;
import com.umeng.socialize.net.base.SocializeRequest;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.utils.SocializeUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnalyticsReqeust extends SocializeRequest {

    /* renamed from: a */
    private static final String f120765a = "/share/multi_add/";

    /* renamed from: b */
    private static final int f120766b = 9;

    /* renamed from: c */
    private String f120767c;

    /* renamed from: d */
    private String f120768d;

    /* renamed from: e */
    private String f120769e;

    /* renamed from: f */
    private String f120770f;

    /* renamed from: g */
    private String f120771g;

    /* renamed from: h */
    private String f120772h;

    /* renamed from: i */
    private String f120773i;

    /* renamed from: j */
    private UMediaObject f120774j;

    public AnalyticsReqeust(Context context, String str, String str2) {
        super(context, "", AnalyticsResponse.class, 9, URequest.RequestMethod.POST);
        this.mContext = context;
        this.f120768d = str;
        this.f120773i = str2;
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest
    public String getPath() {
        return f120765a + SocializeUtils.getAppkey(this.mContext) + "/" + Config.EntityKey + "/";
    }

    public void setMedia(UMediaObject uMediaObject) {
        if (uMediaObject instanceof UMImage) {
            this.f120774j = uMediaObject;
            return;
        }
        if (uMediaObject instanceof UMusic) {
            UMusic uMusic = (UMusic) uMediaObject;
            this.f120771g = uMusic.getTitle();
            this.f120772h = uMusic.toUrl();
            this.f120773i = uMusic.getDescription();
            this.f120774j = uMusic.getThumbImage();
            return;
        }
        if (uMediaObject instanceof UMVideo) {
            UMVideo uMVideo = (UMVideo) uMediaObject;
            this.f120771g = uMVideo.getTitle();
            this.f120772h = uMVideo.toUrl();
            this.f120773i = uMVideo.getDescription();
            this.f120774j = uMVideo.getThumbImage();
            return;
        }
        if (uMediaObject instanceof UMWeb) {
            UMWeb uMWeb = (UMWeb) uMediaObject;
            this.f120771g = uMWeb.getTitle();
            this.f120772h = uMWeb.toUrl();
            this.f120773i = uMWeb.getDescription();
            this.f120774j = uMWeb.getThumbImage();
            return;
        }
        if (uMediaObject instanceof UMMin) {
            UMMin uMMin = (UMMin) uMediaObject;
            this.f120771g = uMMin.getTitle();
            this.f120772h = uMMin.toUrl();
            this.f120773i = uMMin.getDescription();
            this.f120774j = uMMin.getThumbImage();
        }
    }

    public void setPlatform(String str) {
        this.f120768d = str;
    }

    public void setText(String str) {
        this.f120773i = str;
    }

    public void setType(String str) {
        this.f120770f = str;
    }

    public void setUID(String str) {
        this.f120769e = str;
    }

    public void setmUsid(String str) {
        this.f120767c = str;
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest, com.umeng.socialize.net.utils.URequest
    public void onPrepareRequest() {
        super.onPrepareRequest();
        String str = this.f120768d;
        String str2 = this.f120767c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = String.format("{\"%s\":\"%s\"}", str, str2);
        String appkey = SocializeUtils.getAppkey(this.mContext);
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_DESCRIPTOR, Config.Descriptor);
        addStringParams("to", str3);
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_SHARE_SNS, str3);
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_AK, appkey);
        addStringParams("type", this.f120770f);
        addStringParams("usid", this.f120767c);
        addStringParams(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, this.f120773i);
        if (!TextUtils.isEmpty(this.f120772h)) {
            addStringParams("url", this.f120772h);
        }
        if (!TextUtils.isEmpty(this.f120771g)) {
            addStringParams("title", this.f120771g);
        }
        addMediaParams(this.f120774j);
    }
}
