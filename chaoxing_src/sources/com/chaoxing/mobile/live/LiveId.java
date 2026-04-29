package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveId implements Parcelable {
    public static final Parcelable.Creator<LiveId> CREATOR = new C16472a();
    private String liveId;
    private String streamName;
    private String vdoid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveId$a */
    public class C16472a implements Parcelable.Creator<LiveId> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveId createFromParcel(Parcel in2) {
            return new LiveId(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveId[] newArray(int size) {
            return new LiveId[size];
        }
    }

    public LiveId() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveId(Parcel in2) {
        this.streamName = in2.readString();
        this.vdoid = in2.readString();
        this.liveId = in2.readString();
    }

    public boolean equals(Object o11) {
        if (o11 instanceof LiveId) {
            String streamName = getStreamName();
            if (C26117w.m106865q(streamName)) {
                streamName = "";
            }
            LiveId liveId = (LiveId) o11;
            String streamName2 = liveId.getStreamName();
            if (C26117w.m106865q(streamName2)) {
                streamName2 = "";
            }
            boolean zM106852d = C26117w.m106852d(streamName, streamName2);
            String vdoid = getVdoid();
            if (C26117w.m106865q(vdoid)) {
                vdoid = "";
            }
            String vdoid2 = liveId.getVdoid();
            if (C26117w.m106865q(vdoid2)) {
                vdoid2 = "";
            }
            boolean zM106852d2 = C26117w.m106852d(vdoid, vdoid2);
            String liveId2 = getLiveId();
            if (C26117w.m106865q(liveId2)) {
                liveId2 = "";
            }
            String liveId3 = liveId.getLiveId();
            boolean zM106852d3 = C26117w.m106852d(liveId2, C26117w.m106865q(liveId3) ? "" : liveId3);
            if (zM106852d && zM106852d2 && zM106852d3) {
                return true;
            }
        }
        return false;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getVdoid() {
        return this.vdoid;
    }

    public int hashCode() {
        int iHashCode = C26117w.m106865q(this.streamName) ? 0 : this.streamName.hashCode();
        if (!C26117w.m106865q(this.vdoid)) {
            iHashCode = (C26117w.m106865q(this.liveId) ? 0 : this.liveId.hashCode()) + this.vdoid.hashCode();
        }
        return iHashCode + iHashCode;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setVdoid(String vdoid) {
        this.vdoid = vdoid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.streamName);
        dest.writeString(this.vdoid);
        dest.writeString(this.liveId);
    }
}
