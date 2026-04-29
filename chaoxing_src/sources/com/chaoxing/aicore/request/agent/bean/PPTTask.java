package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTTask implements Parcelable {
    public static final Parcelable.Creator<PPTTask> CREATOR = new C5888a();
    private String api_key;
    private String create_at;

    /* renamed from: id */
    private String f17253id;
    private String title;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTTask$a */
    public class C5888a implements Parcelable.Creator<PPTTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTTask createFromParcel(Parcel in2) {
            return new PPTTask(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTTask[] newArray(int size) {
            return new PPTTask[size];
        }
    }

    public PPTTask() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTTask(Parcel in2) {
        this.f17253id = in2.readString();
        this.type = in2.readInt();
        this.title = in2.readString();
        this.api_key = in2.readString();
        this.create_at = in2.readString();
    }

    public String getApi_key() {
        return this.api_key;
    }

    public String getCreate_at() {
        return this.create_at;
    }

    public String getId() {
        return this.f17253id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setApi_key(String api_key) {
        this.api_key = api_key;
    }

    public void setCreate_at(String create_at) {
        this.create_at = create_at;
    }

    public void setId(String id2) {
        this.f17253id = id2;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17253id);
        dest.writeInt(this.type);
        dest.writeString(this.title);
        dest.writeString(this.api_key);
        dest.writeString(this.create_at);
    }
}
