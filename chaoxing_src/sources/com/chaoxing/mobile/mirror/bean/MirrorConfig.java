package com.chaoxing.mobile.mirror.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MirrorConfig implements Parcelable {
    public static final Parcelable.Creator<MirrorConfig> CREATOR = new C17181a();
    private String fid;
    private int isMirror;
    private String mirrorConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mirror.bean.MirrorConfig$a */
    public class C17181a implements Parcelable.Creator<MirrorConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MirrorConfig createFromParcel(Parcel in2) {
            return new MirrorConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MirrorConfig[] newArray(int size) {
            return new MirrorConfig[size];
        }
    }

    public MirrorConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MirrorConfig(String fid, int isMirror, String mirrorConfig) {
        this.fid = fid;
        this.isMirror = isMirror;
        this.mirrorConfig = mirrorConfig;
    }

    public String getFid() {
        return this.fid;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeInt(this.isMirror);
        dest.writeString(this.mirrorConfig);
    }

    public MirrorConfig(Parcel in2) {
        this.fid = in2.readString();
        this.isMirror = in2.readInt();
        this.mirrorConfig = in2.readString();
    }
}
