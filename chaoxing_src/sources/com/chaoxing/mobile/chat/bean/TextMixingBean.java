package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextMixingBean implements Parcelable {
    public static final Parcelable.Creator<TextMixingBean> CREATOR = new C8608a();
    public static final String TYPE_IMAGE = "image";
    public static final String TYPE_TXT = "text";
    private String content;
    private String image;
    private String preview;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.TextMixingBean$a */
    public class C8608a implements Parcelable.Creator<TextMixingBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextMixingBean createFromParcel(Parcel in2) {
            return new TextMixingBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextMixingBean[] newArray(int size) {
            return new TextMixingBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getImage() {
        return this.image;
    }

    public String getPreview() {
        return this.preview;
    }

    public String getType() {
        return this.type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.type);
        dest.writeString(this.image);
        dest.writeString(this.content);
        dest.writeString(this.preview);
    }

    public TextMixingBean(Parcel in2) {
        this.type = in2.readString();
        this.image = in2.readString();
        this.content = in2.readString();
        this.preview = in2.readString();
    }
}
