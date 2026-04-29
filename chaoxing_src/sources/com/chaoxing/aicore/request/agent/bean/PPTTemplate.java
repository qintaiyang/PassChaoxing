package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTTemplate implements Parcelable {
    public static final Parcelable.Creator<PPTTemplate> CREATOR = new C5889a();
    private String cover_img;

    /* renamed from: id */
    private String f17254id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTTemplate$a */
    public class C5889a implements Parcelable.Creator<PPTTemplate> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTTemplate createFromParcel(Parcel in2) {
            return new PPTTemplate(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTTemplate[] newArray(int size) {
            return new PPTTemplate[size];
        }
    }

    public PPTTemplate() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTTemplate(Parcel in2) {
        this.f17254id = in2.readString();
        this.cover_img = in2.readString();
    }

    public String getCover_img() {
        return this.cover_img;
    }

    public String getId() {
        return this.f17254id;
    }

    public void setCover_img(String cover_img) {
        this.cover_img = cover_img;
    }

    public void setId(String id2) {
        this.f17254id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17254id);
        dest.writeString(this.cover_img);
    }
}
