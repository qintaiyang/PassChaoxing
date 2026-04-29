package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.notify.NoticeInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TNoticeData implements Parcelable {
    public static final Parcelable.Creator<TNoticeData> CREATOR = new C19060a();
    private List<Folders> folders;
    private NoticeInfo mySendNotice;
    private int mySendNoticeCount;
    private Notices notices;
    private List<NoticeInfo> topNotices;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.TNoticeData$a */
    public class C19060a implements Parcelable.Creator<TNoticeData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TNoticeData createFromParcel(Parcel source) {
            return new TNoticeData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TNoticeData[] newArray(int size) {
            return new TNoticeData[size];
        }
    }

    public TNoticeData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TNoticeData(Parcel in2) {
        this.notices = (Notices) in2.readParcelable(Notices.class.getClassLoader());
        this.topNotices = in2.createTypedArrayList(NoticeInfo.CREATOR);
        this.mySendNotice = (NoticeInfo) in2.readParcelable(NoticeInfo.class.getClassLoader());
        this.folders = in2.createTypedArrayList(Folders.CREATOR);
        this.mySendNoticeCount = in2.readInt();
    }

    public List<Folders> getFolders() {
        return this.folders;
    }

    public NoticeInfo getMySendNotice() {
        return this.mySendNotice;
    }

    public int getMySendNoticeCount() {
        return this.mySendNoticeCount;
    }

    public Notices getNotices() {
        return this.notices;
    }

    public List<NoticeInfo> getTopNotices() {
        return this.topNotices;
    }

    public void setFolders(List<Folders> folders) {
        this.folders = folders;
    }

    public void setMySendNotice(NoticeInfo mySendNotice) {
        this.mySendNotice = mySendNotice;
    }

    public void setMySendNoticeCount(int mySendNoticeCount) {
        this.mySendNoticeCount = mySendNoticeCount;
    }

    public void setNotices(Notices notices) {
        this.notices = notices;
    }

    public void setTopNotices(List<NoticeInfo> topNotices) {
        this.topNotices = topNotices;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.notices, flags);
        dest.writeTypedList(this.topNotices);
        dest.writeParcelable(this.mySendNotice, flags);
        dest.writeTypedList(this.folders);
        dest.writeInt(this.mySendNoticeCount);
    }
}
