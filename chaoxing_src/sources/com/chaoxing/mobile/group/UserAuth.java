package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserAuth implements Parcelable {
    public static final Parcelable.Creator<UserAuth> CREATOR = new C13650a();
    private GroupAuth groupAuth;
    private OperationAuth operationAuth;
    private ReplyAuth replyAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.UserAuth$a */
    public class C13650a implements Parcelable.Creator<UserAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserAuth createFromParcel(Parcel source) {
            return new UserAuth(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserAuth[] newArray(int size) {
            return new UserAuth[size];
        }
    }

    public UserAuth() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserAuth(Parcel source) {
        this.operationAuth = (OperationAuth) source.readParcelable(OperationAuth.class.getClassLoader());
        this.groupAuth = (GroupAuth) source.readParcelable(GroupAuth.class.getClassLoader());
        this.replyAuth = (ReplyAuth) source.readParcelable(ReplyAuth.class.getClassLoader());
    }

    public GroupAuth getGroupAuth() {
        return this.groupAuth;
    }

    public OperationAuth getOperationAuth() {
        return this.operationAuth;
    }

    public ReplyAuth getReplyAuth() {
        return this.replyAuth;
    }

    public void setGroupAuth(GroupAuth groupAuth) {
        this.groupAuth = groupAuth;
    }

    public void setOperationAuth(OperationAuth operationAuth) {
        this.operationAuth = operationAuth;
    }

    public void setReplyAuth(ReplyAuth replyAuth) {
        this.replyAuth = replyAuth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.operationAuth, flags);
        dest.writeParcelable(this.groupAuth, flags);
        dest.writeParcelable(this.replyAuth, flags);
    }
}
