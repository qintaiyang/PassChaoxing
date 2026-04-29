package com.umeng.socialize.media;

import android.os.Parcel;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseMediaObject implements UMediaObject {

    /* renamed from: a */
    protected String f120703a;

    /* renamed from: b */
    protected String f120704b;

    /* renamed from: c */
    protected Map<String, Object> f120705c;

    /* renamed from: d */
    protected String f120706d;

    /* renamed from: e */
    protected UMImage f120707e;
    public String mText;

    public BaseMediaObject() {
        this.mText = null;
        this.f120703a = "";
        this.f120704b = "";
        this.f120705c = new HashMap();
        this.f120706d = "";
    }

    public String getDescription() {
        return this.f120706d;
    }

    public UMImage getThumbImage() {
        return this.f120707e;
    }

    public String getTitle() {
        return this.f120704b;
    }

    public Map<String, Object> getmExtra() {
        return this.f120705c;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public boolean isUrlMedia() {
        return !TextUtils.isEmpty(this.f120703a);
    }

    public void setDescription(String str) {
        this.f120706d = str;
    }

    public void setThumb(UMImage uMImage) {
        this.f120707e = uMImage;
    }

    public void setTitle(String str) {
        this.f120704b = str;
    }

    public void setmExtra(String str, Object obj) {
        this.f120705c.put(str, obj);
    }

    public String toString() {
        return "BaseMediaObject [media_url=" + this.f120703a + ", qzone_title=" + this.f120704b + ", qzone_thumb=]";
    }

    @Override // com.umeng.socialize.media.UMediaObject
    public String toUrl() {
        return this.f120703a;
    }

    public BaseMediaObject(String str) {
        this.mText = null;
        this.f120703a = "";
        this.f120704b = "";
        this.f120705c = new HashMap();
        this.f120706d = "";
        this.f120703a = str;
    }

    public BaseMediaObject(Parcel parcel) {
        this.mText = null;
        this.f120703a = "";
        this.f120704b = "";
        this.f120705c = new HashMap();
        this.f120706d = "";
        if (parcel != null) {
            this.f120703a = parcel.readString();
            this.f120704b = parcel.readString();
        }
    }
}
