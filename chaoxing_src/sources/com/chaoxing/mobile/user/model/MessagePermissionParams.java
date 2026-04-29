package com.chaoxing.mobile.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.user.bean.CourseRoles;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.UnitList;
import com.chaoxing.mobile.user.bean.User;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MessagePermissionParams implements Parcelable {
    public static final Parcelable.Creator<MessagePermissionParams> CREATOR = new C22734a();
    private CourseRoles courseRoles;
    private FollowStatus followStatus;
    private UnitList unitList;
    private User user;
    private User user2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.model.MessagePermissionParams$a */
    public class C22734a implements Parcelable.Creator<MessagePermissionParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessagePermissionParams createFromParcel(Parcel parcel) {
            return new MessagePermissionParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessagePermissionParams[] newArray(int i11) {
            return new MessagePermissionParams[i11];
        }
    }

    public MessagePermissionParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessagePermissionParams(Parcel parcel) {
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.user2 = (User) parcel.readParcelable(User.class.getClassLoader());
        this.followStatus = (FollowStatus) parcel.readParcelable(FollowStatus.class.getClassLoader());
        this.unitList = (UnitList) parcel.readParcelable(UnitList.class.getClassLoader());
        this.courseRoles = (CourseRoles) parcel.readParcelable(CourseRoles.class.getClassLoader());
    }

    public CourseRoles getCourseRoles() {
        return this.courseRoles;
    }

    public FollowStatus getFollowStatus() {
        return this.followStatus;
    }

    public UnitList getUnitList() {
        return this.unitList;
    }

    public User getUser() {
        return this.user;
    }

    public User getUser2() {
        return this.user2;
    }

    public void setCourseRoles(CourseRoles courseRoles) {
        this.courseRoles = courseRoles;
    }

    public void setFollowStatus(FollowStatus followStatus) {
        this.followStatus = followStatus;
    }

    public void setUnitList(UnitList unitList) {
        this.unitList = unitList;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setUser2(User user) {
        this.user2 = user;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeParcelable(this.user, i11);
        parcel.writeParcelable(this.user2, i11);
        parcel.writeParcelable(this.followStatus, i11);
        parcel.writeParcelable(this.unitList, i11);
        parcel.writeParcelable(this.courseRoles, i11);
    }
}
