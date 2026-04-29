package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommonLogList implements Parcelable {
    public static final Parcelable.Creator<CommonLogList> CREATOR = new C17274a();
    private List<CommonLog> groupList;
    private String logListMethod;
    private String managerMethod;
    private String noteSyncMethod;
    private String other;
    private String proIdStr;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.CommonLogList$a */
    public class C17274a implements Parcelable.Creator<CommonLogList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommonLogList createFromParcel(Parcel source) {
            return new CommonLogList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonLogList[] newArray(int size) {
            return new CommonLogList[size];
        }
    }

    public CommonLogList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommonLogList(Parcel in2) {
        this.groupList = in2.createTypedArrayList(CommonLog.CREATOR);
        this.logListMethod = in2.readString();
        this.managerMethod = in2.readString();
        this.noteSyncMethod = in2.readString();
        this.other = in2.readString();
        this.type = in2.readInt();
        this.proIdStr = in2.readString();
    }

    public List<CommonLog> getGroupList() {
        return this.groupList;
    }

    public String getLogListMethod() {
        return this.logListMethod;
    }

    public String getManagerMethod() {
        return this.managerMethod;
    }

    public String getNoteSyncMethod() {
        return this.noteSyncMethod;
    }

    public String getOther() {
        return this.other;
    }

    public String getProIdStr() {
        return this.proIdStr;
    }

    public int getType() {
        return this.type;
    }

    public void setGroupList(List<CommonLog> groupList) {
        this.groupList = groupList;
    }

    public void setLogListMethod(String logListMethod) {
        this.logListMethod = logListMethod;
    }

    public void setManagerMethod(String managerMethod) {
        this.managerMethod = managerMethod;
    }

    public void setNoteSyncMethod(String noteSyncMethod) {
        this.noteSyncMethod = noteSyncMethod;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public void setProIdStr(String proIdStr) {
        this.proIdStr = proIdStr;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.groupList);
        dest.writeString(this.logListMethod);
        dest.writeString(this.managerMethod);
        dest.writeString(this.noteSyncMethod);
        dest.writeString(this.other);
        dest.writeInt(this.type);
        dest.writeString(this.proIdStr);
    }
}
