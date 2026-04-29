package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverInfo implements Parcelable {
    public static final Parcelable.Creator<SelReceiverInfo> CREATOR = new C19056a();
    public static final int TYPE_CHATGROUP = 4;
    public static final int TYPE_CLAZZ = 5;
    public static final int TYPE_COMMON = 6;
    public static final int TYPE_DEPARTMENT = 3;
    public static final int TYPE_GROUP = 2;
    public static final int TYPE_PERSON = 1;
    private Parcelable obj;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.SelReceiverInfo$a */
    public class C19056a implements Parcelable.Creator<SelReceiverInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SelReceiverInfo createFromParcel(Parcel source) {
            return new SelReceiverInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SelReceiverInfo[] newArray(int size) {
            return new SelReceiverInfo[size];
        }
    }

    public SelReceiverInfo(Parcelable obj) {
        this.obj = obj;
        if (obj instanceof ContactPersonInfo) {
            this.type = 1;
            return;
        }
        if (obj instanceof Clazz) {
            this.type = 5;
            return;
        }
        if (obj instanceof AttChatGroup) {
            this.type = 4;
            return;
        }
        if (obj instanceof Group) {
            this.type = 2;
            return;
        }
        if (obj instanceof ContactsDepartmentInfo) {
            this.type = 3;
        } else if (obj instanceof CommonReceiver) {
            this.type = 6;
        } else {
            this.type = 0;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null) {
            return false;
        }
        return getClass() == o11.getClass() ? Objects.equals(this.obj, ((SelReceiverInfo) o11).obj) : o11.equals(this.obj);
    }

    public Parcelable getObj() {
        return this.obj;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.obj);
    }

    public void setObj(Parcelable obj) {
        this.obj = obj;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeParcelable(this.obj, flags);
    }

    public SelReceiverInfo() {
    }

    public SelReceiverInfo(Parcel in2) {
        this.type = in2.readInt();
        this.obj = in2.readParcelable(Parcelable.class.getClassLoader());
    }
}
