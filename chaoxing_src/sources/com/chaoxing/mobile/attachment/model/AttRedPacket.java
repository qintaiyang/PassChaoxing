package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.utils.JsonStringTypeAdapter;
import p1101xw.InterfaceC41490b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttRedPacket implements Parcelable {
    public static final Parcelable.Creator<AttRedPacket> CREATOR = new C8322a();

    @InterfaceC41490b(JsonStringTypeAdapter.class)
    private String attachs;

    /* renamed from: id */
    private String f27092id;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttRedPacket$a */
    public class C8322a implements Parcelable.Creator<AttRedPacket> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttRedPacket createFromParcel(Parcel parcel) {
            return new AttRedPacket(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttRedPacket[] newArray(int i11) {
            return new AttRedPacket[i11];
        }
    }

    public AttRedPacket() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttRedPacket(Parcel parcel) {
        this.f27092id = parcel.readString();
        this.title = parcel.readString();
        this.attachs = parcel.readString();
    }

    public String getId() {
        return this.f27092id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(String str) {
        this.f27092id = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27092id);
        parcel.writeString(this.title);
        parcel.writeString(this.attachs);
    }
}
