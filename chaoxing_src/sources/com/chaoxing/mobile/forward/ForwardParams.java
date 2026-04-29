package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardParams implements Parcelable {
    public static final Parcelable.Creator<ForwardParams> CREATOR = new C13412a();
    private List<Attachment> attachmentList;
    private int forwardMode;
    private SourceData sourceData;
    private int sourceType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardParams$a */
    public class C13412a implements Parcelable.Creator<ForwardParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ForwardParams createFromParcel(Parcel in2) {
            return new ForwardParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ForwardParams[] newArray(int size) {
            return new ForwardParams[size];
        }
    }

    public ForwardParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ForwardParams(Parcel in2) {
        this.sourceType = in2.readInt();
        this.forwardMode = in2.readInt();
        this.sourceData = (SourceData) in2.readParcelable(SourceData.class.getClassLoader());
        this.attachmentList = in2.createTypedArrayList(Attachment.CREATOR);
    }

    public List<Attachment> getAttachmentList() {
        return this.attachmentList;
    }

    public int getForwardMode() {
        return this.forwardMode;
    }

    public SourceData getSourceData() {
        return this.sourceData;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setAttachmentList(List<Attachment> attachmentList) {
        this.attachmentList = attachmentList;
    }

    public void setForwardMode(int forwardMode) {
        this.forwardMode = forwardMode;
    }

    public void setSourceData(SourceData sourceData) {
        this.sourceData = sourceData;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.sourceType);
        dest.writeInt(this.forwardMode);
        dest.writeParcelable(this.sourceData, flags);
        dest.writeTypedList(this.attachmentList);
    }
}
