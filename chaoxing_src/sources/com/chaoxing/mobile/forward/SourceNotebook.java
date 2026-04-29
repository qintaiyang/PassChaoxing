package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SourceNotebook implements Parcelable {
    public static final Parcelable.Creator<SourceNotebook> CREATOR = new C13433a();
    private String notebookCid;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.SourceNotebook$a */
    public class C13433a implements Parcelable.Creator<SourceNotebook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceNotebook createFromParcel(Parcel in2) {
            return new SourceNotebook(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceNotebook[] newArray(int size) {
            return new SourceNotebook[size];
        }
    }

    public SourceNotebook() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceNotebook(Parcel in2) {
        this.notebookCid = in2.readString();
        this.uuid = in2.readString();
    }

    public String getNotebookCid() {
        return this.notebookCid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setNotebookCid(String notebookCid) {
        this.notebookCid = notebookCid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.notebookCid);
        dest.writeString(this.uuid);
    }
}
