package com.chaoxing.mobile.notify;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverInfo;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.util.C26104j;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotifyHistory implements Parcelable {
    public static final Parcelable.Creator<NotifyHistory> CREATOR = new C19013b();
    public static final int TARGET_TYPE_CHAT_GROUP = 6;
    public static final int TARGET_TYPE_COURSE = 4;
    public static final int TARGET_TYPE_DEPT = 3;
    public static final int TARGET_TYPE_GROUP = 2;
    public static final int TARGET_TYPE_NOTICE_RECEIVER_GROUP = 7;
    public static final int TARGET_TYPE_PERSON = 1;
    public static final int TARGET_TYPE_STRUCTURE_DEPT = 16;
    public static final int TARGET_TYPE_UNIT = 14;
    public static final int TARGET_TYPE_UNIT_CONTACT = 17;
    public static final int TARGET_TYPE_UNIT_CONTACT_AND_STRUCTURE = 18;
    public static final int TARGET_TYPE_UNIT_DEPT = 15;
    public static final int TARGET_TYPE_UNIT_STRUCTURE_ROLE = 20;
    public static final int TARGET_TYPE_UNIT_STRUCTURE_ROLE_GROUP = 19;
    private AttChatGroup attChatGroup;
    private Clazz clazz;
    private ContactPersonInfo contactPersonInfo;
    private ContactsDepartmentInfo contactsDepartmentInfo;
    private Group group;

    /* renamed from: id */
    private String f69620id;
    private long insertTime;
    private String json;
    private List<NotifyHistory> listReceverGroup;
    private CommonReceiver mCommonReceiver;
    private String puid;
    private List<NoticeRecentReceiverInfo> receiver;
    private String receiverJson;
    private int sourceType;
    private int targetType;

    /* renamed from: top, reason: collision with root package name */
    private int f152687top;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistory$a */
    public class C19012a extends C2815a<ArrayList<NotifyHistory>> {
        public C19012a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistory$b */
    public class C19013b implements Parcelable.Creator<NotifyHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotifyHistory createFromParcel(Parcel source) {
            return new NotifyHistory(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NotifyHistory[] newArray(int size) {
            return new NotifyHistory[size];
        }
    }

    public NotifyHistory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NotifyHistory(Parcel in2) {
        this.f69620id = in2.readString();
        this.targetType = in2.readInt();
        this.json = in2.readString();
        this.updateTime = in2.readLong();
        this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
        this.contactsDepartmentInfo = (ContactsDepartmentInfo) in2.readParcelable(ContactsDepartmentInfo.class.getClassLoader());
        this.clazz = (Clazz) in2.readParcelable(Clazz.class.getClassLoader());
        this.contactPersonInfo = (ContactPersonInfo) in2.readParcelable(ContactPersonInfo.class.getClassLoader());
        this.attChatGroup = (AttChatGroup) in2.readParcelable(AttChatGroup.class.getClassLoader());
        this.listReceverGroup = in2.createTypedArrayList(CREATOR);
        this.mCommonReceiver = (CommonReceiver) in2.readParcelable(CommonReceiver.class.getClassLoader());
        this.insertTime = in2.readLong();
        this.puid = in2.readString();
        this.receiver = in2.createTypedArrayList(NoticeRecentReceiverInfo.CREATOR);
        this.sourceType = in2.readInt();
        this.f152687top = in2.readInt();
        this.uuid = in2.readString();
        this.receiverJson = in2.readString();
    }

    public String createReceverGroupId() throws NoSuchAlgorithmException {
        List<NotifyHistory> list = this.listReceverGroup;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (NotifyHistory notifyHistory : this.listReceverGroup) {
            if (!TextUtils.isEmpty(notifyHistory.getId())) {
                arrayList.add(notifyHistory.getId());
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList);
        String strM106657c = C26104j.m106657c(C41243d.m166798a().m107913D(arrayList).toString());
        this.f69620id = strM106657c;
        return strM106657c;
    }

    public AttChatGroup getAttChatGroup() {
        if (this.attChatGroup == null) {
            this.attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(getJson(), AttChatGroup.class);
        }
        return this.attChatGroup;
    }

    public Clazz getClazz() {
        if (this.clazz == null) {
            this.clazz = (Clazz) C41243d.m166798a().m107935r(getJson(), Clazz.class);
        }
        return this.clazz;
    }

    public CommonReceiver getCommonReceiver() {
        if (this.mCommonReceiver == null) {
            this.mCommonReceiver = (CommonReceiver) C41243d.m166798a().m107935r(getJson(), CommonReceiver.class);
        }
        return this.mCommonReceiver;
    }

    public ContactPersonInfo getContactPersonInfo() {
        if (this.contactPersonInfo == null) {
            this.contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(getJson(), ContactPersonInfo.class);
        }
        return this.contactPersonInfo;
    }

    public ContactsDepartmentInfo getContactsDepartmentInfo() {
        if (this.contactsDepartmentInfo == null) {
            this.contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(getJson(), ContactsDepartmentInfo.class);
        }
        return this.contactsDepartmentInfo;
    }

    public Group getGroup() {
        if (this.group == null) {
            this.group = (Group) C41243d.m166798a().m107935r(getJson(), Group.class);
        }
        return this.group;
    }

    public String getId() {
        return this.f69620id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getJson() {
        return this.json;
    }

    public List<NotifyHistory> getListReceverGroup() {
        if (this.listReceverGroup == null) {
            this.listReceverGroup = (List) C41243d.m166798a().m107936s(this.json, new C19012a().m2969g());
        }
        return this.listReceverGroup;
    }

    public String getName() {
        int i11 = this.targetType;
        if (i11 == 2) {
            return getGroup().getName();
        }
        if (i11 == 3) {
            return getContactsDepartmentInfo().getName();
        }
        if (i11 == 1) {
            return getContactPersonInfo().getName();
        }
        if (i11 == 4) {
            return getClazz().name;
        }
        if (i11 == 6) {
            return getAttChatGroup().getGroupName();
        }
        if (i11 != 7) {
            return (i11 == 14 || i11 == 15 || i11 == 17 || i11 == 18) ? getCommonReceiver().getName() : getCommonReceiver().getName();
        }
        List<NotifyHistory> list = this.listReceverGroup;
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<NotifyHistory> it = this.listReceverGroup.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getName());
            sb2.append("、");
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public String getPuid() {
        return this.puid;
    }

    public List<NoticeRecentReceiverInfo> getReceiver() {
        return this.receiver;
    }

    public String getReceiverJson() {
        String str = this.receiverJson;
        return (str != null || this.receiver == null) ? str : C41243d.m166798a().m107913D(this.receiver);
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getTargetType() {
        return this.targetType;
    }

    public int getTop() {
        return this.f152687top;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAttChatGroup(AttChatGroup attChatGroup) {
        this.attChatGroup = attChatGroup;
    }

    public void setClazz(Clazz clazz) {
        this.clazz = clazz;
    }

    public void setContactPersonInfo(ContactPersonInfo contactPersonInfo) {
        this.contactPersonInfo = contactPersonInfo;
    }

    public void setContactsDepartmentInfo(ContactsDepartmentInfo contactsDepartmentInfo) {
        this.contactsDepartmentInfo = contactsDepartmentInfo;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void setId(String id2) {
        this.f69620id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public void setListReceverGroup(List<NotifyHistory> listReceverGroup) {
        this.listReceverGroup = listReceverGroup;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setReceiver(List<NoticeRecentReceiverInfo> receiver) {
        this.receiver = receiver;
    }

    public void setReceiverJson(String receiverJson) {
        this.receiverJson = receiverJson;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setTargetType(int targetType) {
        this.targetType = targetType;
    }

    public void setTop(int top2) {
        this.f152687top = top2;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f69620id);
        dest.writeInt(this.targetType);
        dest.writeString(this.json);
        dest.writeLong(this.updateTime);
        dest.writeParcelable(this.group, flags);
        dest.writeParcelable(this.contactsDepartmentInfo, flags);
        dest.writeParcelable(this.clazz, flags);
        dest.writeParcelable(this.contactPersonInfo, flags);
        dest.writeParcelable(this.attChatGroup, flags);
        dest.writeTypedList(this.listReceverGroup);
        dest.writeParcelable(this.mCommonReceiver, flags);
        dest.writeLong(this.insertTime);
        dest.writeString(this.puid);
        dest.writeTypedList(this.receiver);
        dest.writeInt(this.sourceType);
        dest.writeInt(this.f152687top);
        dest.writeString(this.uuid);
        dest.writeString(this.receiverJson);
    }
}
