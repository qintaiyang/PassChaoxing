package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.bean.OneKeyOptCreateGroupItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OneKeyOperationItem implements Parcelable {
    public static final Parcelable.Creator<OneKeyOperationItem> CREATOR = new C22883a();
    public static final int OPT_CREATE_CHAT = 2;
    public static final int OPT_CREATE_GROUP = 1;
    public static final int OPT_DEFAULT = 0;
    private String activeName;
    private String bbsId;
    private String creatorPuid;
    private String departmentId;
    private String groupChatId;
    private List<OneKeyOptCreateGroupItem> memberPuids;
    private String memberUrl;
    private int opt;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.OneKeyOperationItem$a */
    public class C22883a implements Parcelable.Creator<OneKeyOperationItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OneKeyOperationItem createFromParcel(Parcel in2) {
            return new OneKeyOperationItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OneKeyOperationItem[] newArray(int size) {
            return new OneKeyOperationItem[size];
        }
    }

    public OneKeyOperationItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OneKeyOperationItem(Parcel in2) {
        this.creatorPuid = in2.readString();
        this.bbsId = in2.readString();
        this.groupChatId = in2.readString();
        this.departmentId = in2.readString();
        this.activeName = in2.readString();
        this.memberUrl = in2.readString();
        this.memberPuids = in2.createTypedArrayList(OneKeyOptCreateGroupItem.CREATOR);
        this.opt = in2.readInt();
    }

    public String getActiveName() {
        return this.activeName;
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getDepartmentId() {
        return this.departmentId;
    }

    public String getGroupChatId() {
        return this.groupChatId;
    }

    public List<OneKeyOptCreateGroupItem> getMemberPuids() {
        return this.memberPuids;
    }

    public String getMemberUrl() {
        return this.memberUrl;
    }

    public List<OneKeyOptCreateGroupItem> getMemeberPaids() {
        return this.memberPuids;
    }

    public int getOpt() {
        return this.opt;
    }

    public void setActiveName(String activeName) {
        this.activeName = activeName;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setGroupChatId(String groupChatId) {
        this.groupChatId = groupChatId;
    }

    public void setMemberPuids(List<OneKeyOptCreateGroupItem> memberPuids) {
        this.memberPuids = memberPuids;
    }

    public void setMemberUrl(String memberUrl) {
        this.memberUrl = memberUrl;
    }

    public void setMemeberPaids(List<OneKeyOptCreateGroupItem> memeberPaids) {
        this.memberPuids = memeberPaids;
    }

    public void setOpt(int opt) {
        this.opt = opt;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.creatorPuid);
        dest.writeString(this.bbsId);
        dest.writeString(this.groupChatId);
        dest.writeString(this.departmentId);
        dest.writeString(this.activeName);
        dest.writeString(this.memberUrl);
        dest.writeTypedList(this.memberPuids);
        dest.writeInt(this.opt);
    }
}
