package com.chaoxing.mobile.downloadspecial.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SubjectChapterItem implements Parcelable {
    public static final Parcelable.Creator<SubjectChapterItem> CREATOR = new C12078a();
    private int layer;
    private Resource resource;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem$a */
    public class C12078a implements Parcelable.Creator<SubjectChapterItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectChapterItem createFromParcel(Parcel source) {
            return new SubjectChapterItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectChapterItem[] newArray(int size) {
            return new SubjectChapterItem[size];
        }
    }

    public SubjectChapterItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubjectChapterItem(Parcel in2) {
        this.layer = in2.readInt();
        this.resource = (Resource) in2.readParcelable(Resource.class.getClassLoader());
    }

    public int getLayer() {
        return this.layer;
    }

    public Resource getResource() {
        return this.resource;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.layer);
        dest.writeParcelable(this.resource, flags);
    }
}
