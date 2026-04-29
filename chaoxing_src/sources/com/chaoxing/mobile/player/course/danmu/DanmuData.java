package com.chaoxing.mobile.player.course.danmu;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DanmuData implements Parcelable {
    public static final Parcelable.Creator<DanmuData> CREATOR = new C20541a();
    private String content;
    private String createUserId;

    /* renamed from: id */
    private String f75564id;
    private long timeline;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuData$a */
    public class C20541a implements Parcelable.Creator<DanmuData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DanmuData createFromParcel(Parcel in2) {
            return new DanmuData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DanmuData[] newArray(int size) {
            return new DanmuData[size];
        }
    }

    public DanmuData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DanmuData(Parcel in2) {
        this.createUserId = in2.readString();
        this.timeline = in2.readLong();
        this.f75564id = in2.readString();
        this.content = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateUserId() {
        return this.createUserId;
    }

    public String getId() {
        return this.f75564id;
    }

    public long getTimeline() {
        return this.timeline;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    public void setId(String id2) {
        this.f75564id = id2;
    }

    public void setTimeline(long timeline) {
        this.timeline = timeline;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.createUserId);
        dest.writeLong(this.timeline);
        dest.writeString(this.f75564id);
        dest.writeString(this.content);
    }
}
