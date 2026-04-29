package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAnnouncement implements Parcelable {
    public static final Parcelable.Creator<GroupAnnouncement> CREATOR = new C13517a();
    private String announcementId;
    private String announcementUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupAnnouncement$a */
    public class C13517a implements Parcelable.Creator<GroupAnnouncement> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAnnouncement createFromParcel(Parcel in2) {
            return new GroupAnnouncement(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAnnouncement[] newArray(int size) {
            return new GroupAnnouncement[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnnouncementId() {
        return this.announcementId;
    }

    public String getAnnouncementUrl() {
        return this.announcementUrl;
    }

    public void setAnnouncementId(String announcementId) {
        this.announcementId = announcementId;
    }

    public void setAnnouncementUrl(String announcementUrl) {
        this.announcementUrl = announcementUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.announcementId);
        dest.writeString(this.announcementUrl);
    }

    public GroupAnnouncement(Parcel in2) {
        this.announcementId = in2.readString();
        this.announcementUrl = in2.readString();
    }
}
