package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PrefixItem implements Parcelable {
    public static final Parcelable.Creator<PrefixItem> CREATOR = new C13716a();
    private PrefixFolder prefixFolder;
    private int prefixType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PrefixFolder implements Parcelable {
        public static final Parcelable.Creator<PrefixFolder> CREATOR = new C13715a();
        public String circleId;
        public long folderId;
        public String folderName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.bean.PrefixItem$PrefixFolder$a */
        public class C13715a implements Parcelable.Creator<PrefixFolder> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PrefixFolder createFromParcel(Parcel in2) {
                return new PrefixFolder(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public PrefixFolder[] newArray(int size) {
                return new PrefixFolder[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.folderName);
            dest.writeString(this.circleId);
            dest.writeLong(this.folderId);
        }

        public PrefixFolder(Parcel in2) {
            this.folderName = in2.readString();
            this.circleId = in2.readString();
            this.folderId = in2.readLong();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PrefixItem$a */
    public class C13716a implements Parcelable.Creator<PrefixItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrefixItem createFromParcel(Parcel in2) {
            return new PrefixItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrefixItem[] newArray(int size) {
            return new PrefixItem[size];
        }
    }

    public PrefixItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PrefixItem(Parcel in2) {
        this.prefixType = in2.readInt();
        this.prefixFolder = (PrefixFolder) in2.readParcelable(PrefixFolder.class.getClassLoader());
    }

    public PrefixFolder getPrefixFolder() {
        return this.prefixFolder;
    }

    public int getPrefixType() {
        return this.prefixType;
    }

    public void setPrefixFolder(PrefixFolder prefixFolder) {
        this.prefixFolder = prefixFolder;
    }

    public void setPrefixType(int prefixType) {
        this.prefixType = prefixType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.prefixType);
        dest.writeParcelable(this.prefixFolder, flags);
    }
}
