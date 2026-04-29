package com.chaoxing.mobile.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.activity.Ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class C8214Ad implements Parcelable {
    public static final Parcelable.Creator<C8214Ad> CREATOR = new a();
    private int adType;
    private long duration;
    private long expire;
    private String groupId;
    private List<String> imgs;
    private List<String> imgsHd;
    private String link;
    private String linkKey;
    private String noteCid;
    private String noteUid;
    private String title;
    private String topicId;
    private String topicUuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.Ad$a */
    public class a implements Parcelable.Creator<C8214Ad> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8214Ad createFromParcel(Parcel in2) {
            return new C8214Ad(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8214Ad[] newArray(int size) {
            return new C8214Ad[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private boolean isFoldDevice(Activity activity) {
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
            Size size = new Size(bounds.width(), bounds.height());
            if (size.getWidth() / size.getHeight() >= 0.6f) {
                return true;
            }
        }
        return false;
    }

    public int getAdType() {
        return this.adType;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getExpire() {
        return this.expire;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public List<String> getImgsHd() {
        return this.imgsHd;
    }

    public String getLink() {
        return this.link;
    }

    public String getLinkKey() {
        return this.linkKey;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNoteUid() {
        return this.noteUid;
    }

    @NonNull
    public List<String> getSplashImageList(@NonNull Activity activity) {
        ArrayList arrayList = new ArrayList();
        if (isFoldDevice(activity)) {
            List<String> list = this.imgsHd;
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(this.imgsHd);
                return arrayList;
            }
            List<String> list2 = this.imgs;
            if (list2 != null) {
                arrayList.addAll(list2);
                return arrayList;
            }
        } else {
            List<String> list3 = this.imgs;
            if (list3 != null) {
                arrayList.addAll(list3);
            }
        }
        return arrayList;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTopicId() {
        return this.topicId;
    }

    public String getTopicUuid() {
        return this.topicUuid;
    }

    public void setAdType(int adType) {
        this.adType = adType;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setExpire(long expire) {
        this.expire = expire;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setImgsHd(List<String> imgsHd) {
        this.imgsHd = imgsHd;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setLinkKey(String linkKey) {
        this.linkKey = linkKey;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNoteUid(String noteUid) {
        this.noteUid = noteUid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public void setTopicUuid(String topicUuid) {
        this.topicUuid = topicUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.duration);
        dest.writeLong(this.expire);
        dest.writeStringList(this.imgs);
        dest.writeStringList(this.imgsHd);
        dest.writeString(this.link);
        dest.writeString(this.linkKey);
        dest.writeString(this.title);
        dest.writeString(this.groupId);
        dest.writeString(this.topicId);
        dest.writeString(this.topicUuid);
        dest.writeString(this.noteUid);
        dest.writeString(this.noteCid);
        dest.writeInt(this.adType);
    }

    public C8214Ad(Parcel in2) {
        this.duration = in2.readLong();
        this.expire = in2.readLong();
        this.imgs = in2.createStringArrayList();
        this.imgsHd = in2.createStringArrayList();
        this.link = in2.readString();
        this.linkKey = in2.readString();
        this.title = in2.readString();
        this.groupId = in2.readString();
        this.topicId = in2.readString();
        this.topicUuid = in2.readString();
        this.noteUid = in2.readString();
        this.noteCid = in2.readString();
        this.adType = in2.readInt();
    }
}
