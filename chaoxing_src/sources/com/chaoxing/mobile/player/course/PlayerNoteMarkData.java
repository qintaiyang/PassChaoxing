package com.chaoxing.mobile.player.course;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.attachment.Attachment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PlayerNoteMarkData implements Parcelable {
    public static final Parcelable.Creator<PlayerNoteMarkData> CREATOR = new C20524a();
    private Attachment attachment;
    private String cid;
    private String comeFrom;
    private long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.PlayerNoteMarkData$a */
    public class C20524a implements Parcelable.Creator<PlayerNoteMarkData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlayerNoteMarkData createFromParcel(Parcel in2) {
            return new PlayerNoteMarkData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlayerNoteMarkData[] newArray(int size) {
            return new PlayerNoteMarkData[size];
        }
    }

    public PlayerNoteMarkData() {
        this.comeFrom = ChapterDetailActivity.f21979P;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Attachment getAttachment() {
        return this.attachment;
    }

    public String getCid() {
        return this.cid;
    }

    public String getComeFrom() {
        return this.comeFrom;
    }

    public long getTime() {
        return this.time;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setComeFrom(String comeFrom) {
        this.comeFrom = comeFrom;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.attachment, flags);
        dest.writeLong(this.time);
        dest.writeString(this.cid);
        dest.writeString(this.comeFrom);
    }

    public PlayerNoteMarkData(Parcel in2) {
        this.comeFrom = ChapterDetailActivity.f21979P;
        this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.time = in2.readLong();
        this.cid = in2.readString();
        this.comeFrom = in2.readString();
    }
}
