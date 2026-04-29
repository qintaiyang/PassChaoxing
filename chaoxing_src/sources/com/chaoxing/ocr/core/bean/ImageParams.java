package com.chaoxing.ocr.core.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageParams implements Parcelable {
    public static final Parcelable.Creator<ImageParams> CREATOR = new C23447a();
    private List<OcrImage> images;
    private int nonce;
    private String secretId;
    private long timestamp;
    private OcrUser user;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OcrImage implements Parcelable {
        public static final Parcelable.Creator<OcrImage> CREATOR = new C23445a();
        public String data;
        public String dataId;
        public String name;
        public int type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.ocr.core.bean.ImageParams$OcrImage$a */
        public class C23445a implements Parcelable.Creator<OcrImage> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OcrImage createFromParcel(Parcel parcel) {
                return new OcrImage(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public OcrImage[] newArray(int i11) {
                return new OcrImage[i11];
            }
        }

        public OcrImage() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public OcrImage(Parcel parcel) {
            this.data = parcel.readString();
            this.name = parcel.readString();
            this.type = parcel.readInt();
            this.dataId = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.data);
            parcel.writeString(this.name);
            parcel.writeInt(this.type);
            parcel.writeString(this.dataId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OcrUser implements Parcelable {
        public static final Parcelable.Creator<OcrUser> CREATOR = new C23446a();
        public String account;

        /* renamed from: ip */
        public String f86721ip;
        public String phone;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.ocr.core.bean.ImageParams$OcrUser$a */
        public class C23446a implements Parcelable.Creator<OcrUser> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OcrUser createFromParcel(Parcel parcel) {
                return new OcrUser(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public OcrUser[] newArray(int i11) {
                return new OcrUser[i11];
            }
        }

        public OcrUser() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public OcrUser(Parcel parcel) {
            this.account = parcel.readString();
            this.phone = parcel.readString();
            this.f86721ip = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.account);
            parcel.writeString(this.phone);
            parcel.writeString(this.f86721ip);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.core.bean.ImageParams$a */
    public class C23447a implements Parcelable.Creator<ImageParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageParams createFromParcel(Parcel parcel) {
            return new ImageParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageParams[] newArray(int i11) {
            return new ImageParams[i11];
        }
    }

    public ImageParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageParams(Parcel parcel) {
        this.images = parcel.createTypedArrayList(OcrImage.CREATOR);
        this.user = (OcrUser) parcel.readParcelable(OcrUser.class.getClassLoader());
        this.secretId = parcel.readString();
        this.nonce = parcel.readInt();
        this.timestamp = parcel.readLong();
    }

    public List<OcrImage> getImages() {
        return this.images;
    }

    public int getNonce() {
        return this.nonce;
    }

    public String getSecretId() {
        return this.secretId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public OcrUser getUser() {
        return this.user;
    }

    public void setImages(List<OcrImage> list) {
        this.images = list;
    }

    public void setNonce(int i11) {
        this.nonce = i11;
    }

    public void setSecretId(String str) {
        this.secretId = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void setUser(OcrUser ocrUser) {
        this.user = ocrUser;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.images);
        parcel.writeParcelable(this.user, i11);
        parcel.writeString(this.secretId);
        parcel.writeInt(this.nonce);
        parcel.writeLong(this.timestamp);
    }
}
