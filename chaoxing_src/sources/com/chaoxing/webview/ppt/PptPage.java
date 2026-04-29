package com.chaoxing.webview.ppt;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PptPage implements Parcelable {
    public static final Parcelable.Creator<PptPage> CREATOR = new C25095a();

    /* renamed from: id */
    private String f95633id;
    private String pptId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webview.ppt.PptPage$a */
    public class C25095a implements Parcelable.Creator<PptPage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PptPage createFromParcel(Parcel in2) {
            return new PptPage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PptPage[] newArray(int size) {
            return new PptPage[size];
        }
    }

    public PptPage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PptPage(Parcel in2) {
        this.pptId = in2.readString();
        this.f95633id = in2.readString();
    }

    public String getId() {
        return this.f95633id;
    }

    public String getPptId() {
        return this.pptId;
    }

    public void setId(String id2) {
        this.f95633id = id2;
    }

    public void setPptId(String pptId) {
        this.pptId = pptId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.pptId);
        dest.writeString(this.f95633id);
    }
}
