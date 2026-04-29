package com.umeng.socialize.media;

import android.os.Parcel;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMusic extends BaseMediaObject {

    /* renamed from: f */
    private String f120752f;

    /* renamed from: g */
    private String f120753g;

    /* renamed from: h */
    private String f120754h;

    /* renamed from: i */
    private String f120755i;

    /* renamed from: j */
    private int f120756j;

    /* renamed from: k */
    private String f120757k;

    public UMusic(String str) {
        super(str);
    }

    public UMusic(Parcel parcel) {
        super(parcel);
    }

    public int getDuration() {
        return this.f120756j;
    }

    public String getH5Url() {
        return this.f120754h;
    }

    public String getHighBandDataUrl() {
        return this.f120753g;
    }

    public String getLowBandDataUrl() {
        return this.f120752f;
    }

    public String getLowBandUrl() {
        return this.f120755i;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public UMediaObject.MediaType getMediaType() {
        return UMediaObject.MediaType.MUSIC;
    }

    @Override // com.umeng.socialize.media.BaseMediaObject
    public UMImage getThumbImage() {
        return this.f120707e;
    }

    public String getmTargetUrl() {
        return this.f120757k;
    }

    public void setDuration(int i11) {
        this.f120756j = i11;
    }

    public void setH5Url(String str) {
        this.f120754h = str;
    }

    public void setHighBandDataUrl(String str) {
        this.f120753g = str;
    }

    public void setLowBandDataUrl(String str) {
        this.f120752f = str;
    }

    public void setLowBandUrl(String str) {
        this.f120755i = str;
    }

    public void setmTargetUrl(String str) {
        this.f120757k = str;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public byte[] toByte() {
        UMImage uMImage = this.f120707e;
        if (uMImage != null) {
            return uMImage.toByte();
        }
        return null;
    }

    @Override // com.umeng.socialize.media.BaseMediaObject
    public String toString() {
        return "UMusic [title=" + this.f120704b + "media_url=" + this.f120703a + ", qzone_title=" + this.f120704b + ", qzone_thumb=]";
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public final Map<String, Object> toUrlExtraParams() {
        HashMap map = new HashMap();
        if (isUrlMedia()) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FURL, this.f120703a);
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FTYPE, getMediaType());
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_TITLE, this.f120704b);
        }
        return map;
    }
}
