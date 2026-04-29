package com.chaoxing.mobile.group.participate;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.GroupPraise;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.UserAuth;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListLong implements Parcelable {
    public static final Parcelable.Creator<TopicListLong> CREATOR = new C14213a();
    private int allCount;
    private GroupPraise circle;
    private List<TopicFolder> folder_list;
    private int lastPage;
    private long lastValue;
    private List<Topic> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private long update_time;
    private UserAuth userAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.TopicListLong$a */
    public class C14213a implements Parcelable.Creator<TopicListLong> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicListLong createFromParcel(Parcel source) {
            return new TopicListLong(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicListLong[] newArray(int size) {
            return new TopicListLong[size];
        }
    }

    public TopicListLong() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicListLong(Parcel in2) {
        this.circle = (GroupPraise) in2.readSerializable();
        this.folder_list = in2.createTypedArrayList(TopicFolder.CREATOR);
        this.list = in2.createTypedArrayList(Topic.CREATOR);
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
        this.update_time = in2.readLong();
        this.allCount = in2.readInt();
        this.pageCount = in2.readInt();
        this.page = in2.readInt();
        this.pageSize = in2.readInt();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readLong();
    }

    public int getAllCount() {
        return this.allCount;
    }

    public GroupPraise getCircle() {
        return this.circle;
    }

    public List<TopicFolder> getFolder_list() {
        return this.folder_list;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public List<Topic> getList() {
        return this.list;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public long getUpdate_time() {
        return this.update_time;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setCircle(GroupPraise circle) {
        this.circle = circle;
    }

    public void setFolder_list(List<TopicFolder> folder_list) {
        this.folder_list = folder_list;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<Topic> list) {
        this.list = list;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setUpdate_time(long update_time) {
        this.update_time = update_time;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeSerializable(this.circle);
        dest.writeTypedList(this.folder_list);
        dest.writeTypedList(this.list);
        dest.writeParcelable(this.userAuth, flags);
        dest.writeLong(this.update_time);
        dest.writeInt(this.allCount);
        dest.writeInt(this.pageCount);
        dest.writeInt(this.page);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.lastPage);
        dest.writeLong(this.lastValue);
    }
}
