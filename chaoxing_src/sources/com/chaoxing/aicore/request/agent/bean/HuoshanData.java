package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HuoshanData implements Parcelable {
    public static final Parcelable.Creator<HuoshanData> CREATOR = new C5883a();
    private String chat_id;
    private String content;
    private String content_type;
    private String role;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.HuoshanData$a */
    public class C5883a implements Parcelable.Creator<HuoshanData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HuoshanData createFromParcel(Parcel in2) {
            return new HuoshanData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HuoshanData[] newArray(int size) {
            return new HuoshanData[size];
        }
    }

    public HuoshanData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HuoshanData(Parcel in2) {
        this.chat_id = in2.readString();
        this.role = in2.readString();
        this.content_type = in2.readString();
        this.type = in2.readString();
        this.content = in2.readString();
    }

    public String getChat_id() {
        return this.chat_id;
    }

    public String getContent() {
        return this.content;
    }

    public String getContent_type() {
        return this.content_type;
    }

    public String getRole() {
        return this.role;
    }

    public String getType() {
        return this.type;
    }

    public void setChat_id(String chat_id) {
        this.chat_id = chat_id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContent_type(String content_type) {
        this.content_type = content_type;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.chat_id);
        dest.writeString(this.role);
        dest.writeString(this.content_type);
        dest.writeString(this.type);
        dest.writeString(this.content);
    }
}
