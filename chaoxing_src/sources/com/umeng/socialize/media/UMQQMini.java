package com.umeng.socialize.media;

import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMQQMini extends BaseMediaObject {

    /* renamed from: f */
    private String f120743f;

    /* renamed from: g */
    private String f120744g;

    /* renamed from: h */
    private String f120745h;

    @Override // com.umeng.socialize.media.UMediaObject
    public UMediaObject.MediaType getMediaType() {
        return UMediaObject.MediaType.WEBPAGE;
    }

    public String getMiniAppId() {
        return this.f120743f;
    }

    public String getPath() {
        return this.f120744g;
    }

    public String getType() {
        return this.f120745h;
    }

    public void setMiniAppId(String str) {
        this.f120743f = str;
    }

    public void setPath(String str) {
        this.f120744g = str;
    }

    public void setType(String str) {
        this.f120745h = str;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public byte[] toByte() {
        UMImage uMImage = this.f120707e;
        if (uMImage != null) {
            return uMImage.toByte();
        }
        return null;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public Map<String, Object> toUrlExtraParams() {
        HashMap map = new HashMap();
        if (isUrlMedia()) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FURL, this.f120703a);
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FTYPE, getMediaType());
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_TITLE, this.f120704b);
        }
        return map;
    }

    public UMQQMini(String str) {
        super(str);
        this.f120743f = "";
        this.f120744g = "";
        this.f120745h = "";
    }
}
