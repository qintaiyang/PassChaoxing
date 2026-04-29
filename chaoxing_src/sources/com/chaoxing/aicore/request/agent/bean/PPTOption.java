package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTOption implements Parcelable {
    public static final Parcelable.Creator<PPTOption> CREATOR = new C5885a();
    private String code;
    private String en_name;

    /* renamed from: id */
    private String f17251id;
    private int is_hot;
    private String name;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTOption$a */
    public class C5885a implements Parcelable.Creator<PPTOption> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTOption createFromParcel(Parcel in2) {
            return new PPTOption(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTOption[] newArray(int size) {
            return new PPTOption[size];
        }
    }

    public PPTOption() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTOption(Parcel in2) {
        this.f17251id = in2.readString();
        this.name = in2.readString();
        this.en_name = in2.readString();
        this.title = in2.readString();
        this.is_hot = in2.readInt();
        this.code = in2.readString();
    }

    public String getCode() {
        return this.code;
    }

    public String getEn_name() {
        return this.en_name;
    }

    public String getId() {
        return this.f17251id;
    }

    public int getIs_hot() {
        return this.is_hot;
    }

    public String getName() {
        return this.name;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setEn_name(String en_name) {
        this.en_name = en_name;
    }

    public void setId(String id2) {
        this.f17251id = id2;
    }

    public void setIs_hot(int is_hot) {
        this.is_hot = is_hot;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17251id);
        dest.writeString(this.name);
        dest.writeString(this.en_name);
        dest.writeString(this.title);
        dest.writeInt(this.is_hot);
        dest.writeString(this.code);
    }
}
