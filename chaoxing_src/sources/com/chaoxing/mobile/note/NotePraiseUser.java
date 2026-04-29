package com.chaoxing.mobile.note;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.study.contacts.ContactPersonInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotePraiseUser extends ContactPersonInfo {
    public static final Parcelable.Creator<NotePraiseUser> CREATOR = new C17293a();
    private String createUserName;
    private int createrPuid;
    private int createrUserId;
    private String schoolName;
    private String uphoto;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.NotePraiseUser$a */
    public class C17293a implements Parcelable.Creator<NotePraiseUser> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotePraiseUser createFromParcel(Parcel source) {
            return new NotePraiseUser(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NotePraiseUser[] newArray(int size) {
            return new NotePraiseUser[size];
        }
    }

    public NotePraiseUser() {
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass() || !super.equals(o11)) {
            return false;
        }
        NotePraiseUser notePraiseUser = (NotePraiseUser) o11;
        return this.createrUserId == notePraiseUser.createrUserId || this.createrPuid == notePraiseUser.createrPuid;
    }

    public NotePraiseUser(Parcel in2) {
        this.createrUserId = in2.readInt();
        this.createUserName = in2.readString();
        this.uphoto = in2.readString();
        this.schoolName = in2.readString();
        this.createrPuid = in2.readInt();
    }

    public String getCreateUserName() {
        return this.createUserName;
    }

    public int getCreaterPuid() {
        return this.createrPuid;
    }

    public int getCreaterUserId() {
        return this.createrUserId;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getName() {
        return this.createUserName;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getPuid() {
        return this.createrPuid + "";
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getSchoolname() {
        return this.schoolName;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getShowName() {
        return this.createUserName;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getUid() {
        return this.createrUserId + "";
    }

    public String getUphoto() {
        return this.uphoto;
    }

    public void setCreateUserName(String createUserName) {
        this.createUserName = createUserName;
    }

    public void setCreaterPuid(int createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setCreaterUserId(int createrUserId) {
        this.createrUserId = createrUserId;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setUphoto(String uphoto) {
        this.uphoto = uphoto;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.createrUserId);
        dest.writeString(this.createUserName);
        dest.writeString(this.uphoto);
        dest.writeString(this.schoolName);
        dest.writeInt(this.createrPuid);
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public String getPic() {
        if (TextUtils.isEmpty(super.getPic())) {
            super.setPic(this.uphoto);
        }
        return super.getPic();
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public int hashCode() {
        return (super.hashCode() * 31) + this.createrPuid;
    }
}
