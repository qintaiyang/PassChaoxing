package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ServicePickConfig implements Parcelable {
    public static final Parcelable.Creator<ServicePickConfig> CREATOR = new C24151a();
    private String appid;
    private ChatAuth chatAuth;
    private ContactsAuth contactsAuth;
    private CourseAuth courseAuth;
    private int fid;
    private GroupAuth groupAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.ServicePickConfig$a */
    public class C24151a implements Parcelable.Creator<ServicePickConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServicePickConfig createFromParcel(Parcel in2) {
            return new ServicePickConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServicePickConfig[] newArray(int size) {
            return new ServicePickConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppid() {
        return this.appid;
    }

    public ChatAuth getChatAuth() {
        return this.chatAuth;
    }

    public ContactsAuth getContactsAuth() {
        return this.contactsAuth;
    }

    public CourseAuth getCourseAuth() {
        return this.courseAuth;
    }

    public int getFid() {
        return this.fid;
    }

    public GroupAuth getGroupAuth() {
        return this.groupAuth;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setChatAuth(ChatAuth chatAuth) {
        this.chatAuth = chatAuth;
    }

    public void setContactsAuth(ContactsAuth contactsAuth) {
        this.contactsAuth = contactsAuth;
    }

    public void setCourseAuth(CourseAuth courseAuth) {
        this.courseAuth = courseAuth;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setGroupAuth(GroupAuth groupAuth) {
        this.groupAuth = groupAuth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.appid);
        dest.writeParcelable(this.chatAuth, flags);
        dest.writeParcelable(this.contactsAuth, flags);
        dest.writeParcelable(this.courseAuth, flags);
        dest.writeInt(this.fid);
        dest.writeParcelable(this.groupAuth, flags);
    }

    public ServicePickConfig(Parcel in2) {
        this.appid = in2.readString();
        this.chatAuth = (ChatAuth) in2.readParcelable(ChatAuth.class.getClassLoader());
        this.contactsAuth = (ContactsAuth) in2.readParcelable(ContactsAuth.class.getClassLoader());
        this.courseAuth = (CourseAuth) in2.readParcelable(CourseAuth.class.getClassLoader());
        this.fid = in2.readInt();
        this.groupAuth = (GroupAuth) in2.readParcelable(GroupAuth.class.getClassLoader());
    }
}
