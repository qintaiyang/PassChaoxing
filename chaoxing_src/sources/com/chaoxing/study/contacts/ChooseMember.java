package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.Group;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChooseMember implements Parcelable {
    public static final Parcelable.Creator<ChooseMember> CREATOR = new C24116a();
    private ContactsDepartmentInfo department;
    private Group group;
    private int memberType;
    private ContactPersonInfo personal;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MEMBER_TYPE {
        PERSONAL,
        DEPARTMENT,
        GROUP
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ChooseMember$a */
    public class C24116a implements Parcelable.Creator<ChooseMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChooseMember createFromParcel(Parcel in2) {
            return new ChooseMember(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChooseMember[] newArray(int size) {
            return new ChooseMember[size];
        }
    }

    public ChooseMember() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChooseMember(Parcel in2) {
        this.memberType = in2.readInt();
        this.personal = (ContactPersonInfo) in2.readParcelable(ContactPersonInfo.class.getClassLoader());
        this.department = (ContactsDepartmentInfo) in2.readParcelable(ContactsDepartmentInfo.class.getClassLoader());
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
    }

    public ContactsDepartmentInfo getDepartment() {
        return this.department;
    }

    public Group getGroup() {
        return this.group;
    }

    public int getMemberType() {
        return this.memberType;
    }

    public ContactPersonInfo getPersonal() {
        return this.personal;
    }

    public void setDepartment(ContactsDepartmentInfo department) {
        this.department = department;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setMemberType(int memberType) {
        this.memberType = memberType;
    }

    public void setPersonal(ContactPersonInfo personal) {
        this.personal = personal;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.memberType);
        dest.writeParcelable(this.personal, flags);
        dest.writeParcelable(this.department, flags);
        dest.writeParcelable(this.group, flags);
    }
}
