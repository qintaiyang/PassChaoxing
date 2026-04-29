package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTSaveResult implements Parcelable {
    public static final Parcelable.Creator<PPTSaveResult> CREATOR = new C5887a();
    private String cover_url;

    /* renamed from: id */
    private String f17252id;
    private String name;
    private String size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTSaveResult$a */
    public class C5887a implements Parcelable.Creator<PPTSaveResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTSaveResult createFromParcel(Parcel in2) {
            return new PPTSaveResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTSaveResult[] newArray(int size) {
            return new PPTSaveResult[size];
        }
    }

    public PPTSaveResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTSaveResult(Parcel in2) {
        this.f17252id = in2.readString();
        this.name = in2.readString();
        this.cover_url = in2.readString();
        this.size = in2.readString();
    }

    public String getCover_url() {
        return this.cover_url;
    }

    public String getId() {
        return this.f17252id;
    }

    public String getName() {
        return this.name;
    }

    public String getSize() {
        return this.size;
    }

    public void setCover_url(String cover_url) {
        this.cover_url = cover_url;
    }

    public void setId(String id2) {
        this.f17252id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17252id);
        dest.writeString(this.name);
        dest.writeString(this.cover_url);
        dest.writeString(this.size);
    }
}
