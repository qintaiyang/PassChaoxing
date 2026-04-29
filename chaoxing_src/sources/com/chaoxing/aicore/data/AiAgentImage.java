package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentImage implements Parcelable {
    public static final Parcelable.Creator<AiAgentImage> CREATOR = new C5713a();
    private String actual_prompt;
    private float aspectRatio;
    private String cx_cs_objectId;
    private int height;
    private long length;
    private String length_str;
    private String localUri;
    private String mimeType;
    private String name;
    private String objectid;
    private String orig_prompt;
    private String simpleName;
    private transient int state;
    private String url;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiAgentImage$a */
    public class C5713a implements Parcelable.Creator<AiAgentImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAgentImage createFromParcel(Parcel in2) {
            return new AiAgentImage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAgentImage[] newArray(int size) {
            return new AiAgentImage[size];
        }
    }

    public AiAgentImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAgentImage(Parcel in2) {
        this.name = in2.readString();
        this.simpleName = in2.readString();
        this.length = in2.readLong();
        this.length_str = in2.readString();
        this.localUri = in2.readString();
        this.url = in2.readString();
        this.objectid = in2.readString();
        this.cx_cs_objectId = in2.readString();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.mimeType = in2.readString();
        this.orig_prompt = in2.readString();
        this.actual_prompt = in2.readString();
        this.aspectRatio = in2.readFloat();
    }

    public String getActual_prompt() {
        return this.actual_prompt;
    }

    public float getAspectRatio() {
        return this.aspectRatio;
    }

    public String getCx_cs_objectId() {
        return this.cx_cs_objectId;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLength() {
        return this.length;
    }

    public String getLength_str() {
        return this.length_str;
    }

    public String getLocalUri() {
        return this.localUri;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public String getOrig_prompt() {
        return this.orig_prompt;
    }

    public String getSimpleName() {
        return this.simpleName;
    }

    public int getState() {
        return this.state;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public void setActual_prompt(String actual_prompt) {
        this.actual_prompt = actual_prompt;
    }

    public void setAspectRatio(float aspectRatio) {
        this.aspectRatio = aspectRatio;
    }

    public void setCx_cs_objectId(String cx_cs_objectId) {
        this.cx_cs_objectId = cx_cs_objectId;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLength(long length) {
        this.length = length;
    }

    public void setLength_str(String length_str) {
        this.length_str = length_str;
    }

    public void setLocalUri(String uri) {
        this.localUri = uri;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setOrig_prompt(String orig_prompt) {
        this.orig_prompt = orig_prompt;
    }

    public void setSimpleName(String simpleName) {
        this.simpleName = simpleName;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.simpleName);
        dest.writeLong(this.length);
        dest.writeString(this.length_str);
        dest.writeString(this.localUri);
        dest.writeString(this.url);
        dest.writeString(this.objectid);
        dest.writeString(this.cx_cs_objectId);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.mimeType);
        dest.writeString(this.orig_prompt);
        dest.writeString(this.actual_prompt);
        dest.writeFloat(this.aspectRatio);
    }
}
