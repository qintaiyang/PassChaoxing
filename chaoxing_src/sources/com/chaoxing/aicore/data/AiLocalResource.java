package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiLocalResource implements Parcelable {
    public static final Parcelable.Creator<AiLocalResource> CREATOR = new C5733a();
    private AiResource resource;
    private int source;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Source {
        UNKNOWN,
        RECENT,
        NOTE,
        COURSE,
        NOTICE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiLocalResource$a */
    public class C5733a implements Parcelable.Creator<AiLocalResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiLocalResource createFromParcel(Parcel in2) {
            return new AiLocalResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiLocalResource[] newArray(int size) {
            return new AiLocalResource[size];
        }
    }

    public AiLocalResource() {
        this.source = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        AiResource aiResource = this.resource;
        return aiResource != null ? aiResource.getAuthor() : "";
    }

    public String getFrom() {
        return this.source == Source.NOTICE.ordinal() ? "来自-通知" : this.source == Source.NOTE.ordinal() ? "来自-笔记" : this.source == Source.COURSE.ordinal() ? "来自-课程" : this.source == Source.RECENT.ordinal() ? "来自-最近使用" : "";
    }

    public String getLogo() {
        AiResource aiResource = this.resource;
        if (aiResource == null) {
            return null;
        }
        return aiResource.getLogo();
    }

    public AiResource getResource() {
        return this.resource;
    }

    public int getSource() {
        return this.source;
    }

    public String getSubTitle() {
        AiResource aiResource = this.resource;
        return aiResource != null ? aiResource.getSubtitle() : "";
    }

    public String getTag() {
        return (this.resource == null || this.source == Source.UNKNOWN.ordinal()) ? "" : TextUtils.equals(this.resource.getResourceType(), "100000028") ? "通知" : TextUtils.equals(this.resource.getResourceType(), "100000021") ? "笔记" : TextUtils.equals(this.resource.getResourceType(), "100000002") ? "课程" : "最近使用";
    }

    public String getTitle() {
        AiResource aiResource = this.resource;
        return aiResource != null ? aiResource.getTitle() : "";
    }

    public void setResource(AiResource resource) {
        this.resource = resource;
    }

    public void setSource(int source) {
        this.source = source;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.source);
        dest.writeParcelable(this.resource, flags);
    }

    public AiLocalResource(Parcel in2) {
        this.source = -1;
        this.source = in2.readInt();
        this.resource = (AiResource) in2.readParcelable(AiResource.class.getClassLoader());
    }
}
