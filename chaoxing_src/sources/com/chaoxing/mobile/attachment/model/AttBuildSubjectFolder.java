package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttBuildSubjectFolder implements Parcelable {
    public static final Parcelable.Creator<AttBuildSubjectFolder> CREATOR = new C8300a();
    private String content;
    private String creatorId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttBuildSubjectFolder$a */
    public class C8300a implements Parcelable.Creator<AttBuildSubjectFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttBuildSubjectFolder createFromParcel(Parcel parcel) {
            return new AttBuildSubjectFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttBuildSubjectFolder[] newArray(int i11) {
            return new AttBuildSubjectFolder[i11];
        }
    }

    public AttBuildSubjectFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttBuildSubjectFolder(Parcel parcel) {
        this.content = parcel.readString();
        this.creatorId = parcel.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.content);
        parcel.writeString(this.creatorId);
    }
}
