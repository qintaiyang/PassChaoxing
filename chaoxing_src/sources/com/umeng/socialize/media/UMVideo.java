package com.umeng.socialize.media;

import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMVideo extends BaseMediaObject {

    /* renamed from: f */
    private String f120746f;

    /* renamed from: g */
    private String f120747g;

    /* renamed from: h */
    private String f120748h;

    /* renamed from: i */
    private String f120749i;

    /* renamed from: j */
    private int f120750j;

    /* renamed from: k */
    private File f120751k;

    public UMVideo(String str) {
        super(str);
    }

    public UMVideo(File file) {
        this.f120751k = file;
    }

    public int getDuration() {
        return this.f120750j;
    }

    public String getH5Url() {
        return this.f120749i;
    }

    public String getHighBandDataUrl() {
        return this.f120748h;
    }

    public File getLocalVideoFile() {
        return this.f120751k;
    }

    public String getLowBandDataUrl() {
        return this.f120747g;
    }

    public String getLowBandUrl() {
        return this.f120746f;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public UMediaObject.MediaType getMediaType() {
        return UMediaObject.MediaType.VEDIO;
    }

    public void setDuration(int i11) {
        this.f120750j = i11;
    }

    public void setH5Url(String str) {
        this.f120749i = str;
    }

    public void setHighBandDataUrl(String str) {
        this.f120748h = str;
    }

    public void setLowBandDataUrl(String str) {
        this.f120747g = str;
    }

    public void setLowBandUrl(String str) {
        this.f120746f = str;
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
        return "UMVedio [media_url=" + this.f120703a + ", qzone_title=" + this.f120704b + ", qzone_thumb=media_url=" + this.f120703a + ", qzone_title=" + this.f120704b + ", qzone_thumb=]";
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public final Map<String, Object> toUrlExtraParams() {
        HashMap map = new HashMap();
        if (isUrlMedia()) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FURL, this.f120703a);
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_FTYPE, getMediaType());
        }
        return map;
    }
}
