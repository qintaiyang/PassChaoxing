package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SourceInfo implements Parcelable {
    public static final Parcelable.Creator<SourceInfo> CREATOR = new C13432a();
    private List<Attachment> attachment;
    private String source_circles;
    private String source_createrId;
    private String source_topicId;
    private int source_type;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.SourceInfo$a */
    public class C13432a implements Parcelable.Creator<SourceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceInfo createFromParcel(Parcel in2) {
            return new SourceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceInfo[] newArray(int size) {
            return new SourceInfo[size];
        }
    }

    public SourceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceInfo(Parcel in2) {
        this.source_type = in2.readInt();
        this.type = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.source_circles = in2.readString();
        this.source_topicId = in2.readString();
        this.source_createrId = in2.readString();
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getSource_circles() {
        return this.source_circles;
    }

    public String getSource_createrId() {
        return this.source_createrId;
    }

    public String getSource_topicId() {
        return this.source_topicId;
    }

    public int getSource_type() {
        return this.source_type;
    }

    public int getType() {
        return this.type;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setSource_circles(String source_circles) {
        this.source_circles = source_circles;
    }

    public void setSource_createrId(String source_createrId) {
        this.source_createrId = source_createrId;
    }

    public void setSource_topicId(String source_topicId) {
        this.source_topicId = source_topicId;
    }

    public void setSource_type(int source_type) {
        this.source_type = source_type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.source_type);
        dest.writeInt(this.type);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.source_circles);
        dest.writeString(this.source_topicId);
        dest.writeString(this.source_createrId);
    }
}
