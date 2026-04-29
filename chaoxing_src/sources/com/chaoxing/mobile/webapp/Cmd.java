package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Cmd implements Parcelable {
    public static final Parcelable.Creator<Cmd> CREATOR = new C22840a();
    public int cmd;
    public ExecutorData data;
    public int lastCmd;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.Cmd$a */
    public class C22840a implements Parcelable.Creator<Cmd> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cmd createFromParcel(Parcel in2) {
            return new Cmd(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cmd[] newArray(int size) {
            return new Cmd[size];
        }
    }

    public Cmd() {
        this.cmd = 65535;
        this.lastCmd = 65535;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cmd);
        dest.writeInt(this.lastCmd);
        dest.writeParcelable(this.data, flags);
    }

    public Cmd(Parcel in2) {
        this.cmd = 65535;
        this.lastCmd = 65535;
        this.cmd = in2.readInt();
        this.lastCmd = in2.readInt();
        this.data = (ExecutorData) in2.readParcelable(ExecutorData.class.getClassLoader());
    }
}
