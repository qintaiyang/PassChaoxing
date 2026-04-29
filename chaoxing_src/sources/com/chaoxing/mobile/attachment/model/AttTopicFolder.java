package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.AttGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttTopicFolder implements Parcelable {
    public static final Parcelable.Creator<AttTopicFolder> CREATOR = new C8330a();
    private int circleId;
    private String folder_uuid;
    private AttGroup groupInfo;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttTopicFolder$a */
    public class C8330a implements Parcelable.Creator<AttTopicFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttTopicFolder createFromParcel(Parcel parcel) {
            return new AttTopicFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttTopicFolder[] newArray(int i11) {
            return new AttTopicFolder[i11];
        }
    }

    public AttTopicFolder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttTopicFolder(Parcel parcel) {
        this.circleId = parcel.readInt();
        this.folder_uuid = parcel.readString();
        this.name = parcel.readString();
        this.groupInfo = (AttGroup) parcel.readParcelable(AttGroup.class.getClassLoader());
    }

    public int getCircleId() {
        return this.circleId;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public AttGroup getGroupInfo() {
        return this.groupInfo;
    }

    public String getName() {
        return this.name;
    }

    public void setCircleId(int i11) {
        this.circleId = i11;
    }

    public void setFolder_uuid(String str) {
        this.folder_uuid = str;
    }

    public void setGroupInfo(AttGroup attGroup) {
        this.groupInfo = attGroup;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.circleId);
        parcel.writeString(this.folder_uuid);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.groupInfo, i11);
    }
}
