package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelPersonInfo implements Parcelable {
    public ArrayListObj<AttChatGroup> list_chat_group;
    public ArrayListObj<Clazz> list_clazz;
    public ArrayListObj<CommonReceiver> list_common;
    public ArrayListObj<ContactsDepartmentInfo> list_dept;
    public ArrayListObj<Group> list_group;
    public ArrayListObj<ContactPersonInfo> list_person;
    private transient ArrayListObj<ContactPersonInfo> list_person_all;
    private SelDataInfo selDataInfo;
    private boolean useStaticData;
    private static ArrayList<ContactPersonInfo> TEMP_LIST_PERSON = new ArrayList<>();
    public static final Parcelable.Creator<SelPersonInfo> CREATOR = new C24134a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ArrayListObj<T extends Parcelable> extends ArrayList<T> {
        private static final String DATA_KEY = "data_key";

        public ArrayListObj() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object o11) {
            if (o11 == null || !(o11 instanceof ArrayListObj)) {
                return false;
            }
            ArrayListObj arrayListObj = (ArrayListObj) o11;
            return size() == arrayListObj.size() && !new ArrayList(this).retainAll(arrayListObj);
        }

        public ArrayListObj(@NonNull Collection<? extends T> c11) {
            super(c11);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(T t11) {
            SelPersonInfo.this.selDataInfo.addItem(t11);
            return super.add((ArrayListObj<T>) t11);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public T remove(int index) {
            SelPersonInfo.this.selDataInfo.remove(get(index));
            return (T) super.remove(index);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends T> c11) {
            Iterator it = c11.iterator();
            while (it.hasNext()) {
                SelPersonInfo.this.selDataInfo.addItem((Parcelable) it.next());
            }
            return super.addAll(c11);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            if (size() == 0) {
                return;
            }
            int i11 = 0;
            Class<?> cls = get(0).getClass();
            while (i11 < SelPersonInfo.this.selDataInfo.size()) {
                if (SelPersonInfo.this.selDataInfo.get(i11).getObj().getClass() == cls) {
                    SelPersonInfo.this.selDataInfo.remove(i11);
                    i11--;
                }
                i11++;
            }
            super.clear();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object o11) {
            SelPersonInfo.this.selDataInfo.remove(o11);
            return super.remove(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.SelPersonInfo$a */
    public class C24134a implements Parcelable.Creator<SelPersonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SelPersonInfo createFromParcel(Parcel source) {
            return new SelPersonInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SelPersonInfo[] newArray(int size) {
            return new SelPersonInfo[size];
        }
    }

    public SelPersonInfo() {
        this.useStaticData = false;
        this.selDataInfo = new SelDataInfo();
        TEMP_LIST_PERSON.clear();
        this.list_person = new ArrayListObj<>();
        this.list_person_all = new ArrayListObj<>();
        this.list_dept = new ArrayListObj<>();
        this.list_group = new ArrayListObj<>();
        this.list_clazz = new ArrayListObj<>();
        this.list_chat_group = new ArrayListObj<>();
        this.list_common = new ArrayListObj<>();
    }

    public void addPersonList(List<ContactPersonInfo> list, int type) {
        if (list == null) {
            return;
        }
        Iterator<ContactPersonInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().setType(type);
        }
        addPersonList(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof SelPersonInfo)) {
            return false;
        }
        SelPersonInfo selPersonInfo = (SelPersonInfo) obj;
        return selPersonInfo.selDataInfo.size() == this.selDataInfo.size() && selPersonInfo.list_person.equals(this.list_person) && selPersonInfo.list_clazz.equals(this.list_clazz) && selPersonInfo.list_dept.equals(this.list_dept) && selPersonInfo.list_group.equals(this.list_group) && selPersonInfo.list_chat_group.equals(this.list_chat_group) && selPersonInfo.list_common.equals(this.list_common);
    }

    public void addDepartmentInfoList(List<ContactsDepartmentInfo> list, boolean unitContact) {
        ArrayList arrayList = new ArrayList(list);
        for (ContactsDepartmentInfo contactsDepartmentInfo : list) {
            Iterator<ContactsDepartmentInfo> it = this.list_dept.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (contactsDepartmentInfo.equals(it.next())) {
                        arrayList.remove(contactsDepartmentInfo);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.list_dept.addAll(arrayList);
    }

    public void addGroupList(List<Group> list) {
        this.list_group.addAll(list);
        Iterator<Group> it = list.iterator();
        while (it.hasNext()) {
            this.selDataInfo.addItem(it.next());
        }
    }

    public void addItem(Object obj) {
        if (obj instanceof ContactPersonInfo) {
            if (this.list_person.contains(obj)) {
                return;
            }
            this.list_person.add((ArrayListObj<ContactPersonInfo>) obj);
            return;
        }
        if (obj instanceof ContactsDepartmentInfo) {
            if (this.list_dept.contains(obj)) {
                return;
            }
            this.list_dept.add((ArrayListObj<ContactsDepartmentInfo>) obj);
            return;
        }
        if (obj instanceof Group) {
            if (this.list_group.contains(obj)) {
                return;
            }
            this.list_group.add((ArrayListObj<Group>) obj);
        } else if (obj instanceof Clazz) {
            if (this.list_clazz.contains(obj)) {
                return;
            }
            this.list_clazz.add((ArrayListObj<Clazz>) obj);
        } else if (obj instanceof AttChatGroup) {
            if (this.list_chat_group.contains(obj)) {
                return;
            }
            this.list_chat_group.add((ArrayListObj<AttChatGroup>) obj);
        } else {
            if (!(obj instanceof CommonReceiver) || this.list_common.contains(obj)) {
                return;
            }
            this.list_common.add((ArrayListObj<CommonReceiver>) obj);
        }
    }

    public void clear() {
        TEMP_LIST_PERSON.clear();
        this.list_person.clear();
        this.list_dept.clear();
        this.list_group.clear();
        this.list_chat_group.clear();
        this.list_common.clear();
        this.list_clazz.clear();
        this.list_person_all.clear();
        this.selDataInfo.clear();
    }

    public ArrayList<ContactsDepartmentInfo> getDepartmentList(boolean unitContact) {
        ArrayList<ContactsDepartmentInfo> arrayList = new ArrayList<>();
        Iterator<ContactsDepartmentInfo> it = this.list_dept.iterator();
        while (it.hasNext()) {
            ContactsDepartmentInfo next = it.next();
            if ((next.getCustom() == 1) == (true ^ unitContact)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public Object getItem(int postion) {
        int size = this.list_group.size();
        if (postion < size) {
            return this.list_group.get(postion);
        }
        int size2 = this.list_dept.size() + size;
        return postion < size2 ? this.list_dept.get(postion - size) : this.list_person_all.get(postion - size2);
    }

    public ArrayList<Group> getList_group() {
        ArrayList<Group> arrayList = new ArrayList<>();
        arrayList.addAll(this.list_group);
        return arrayList;
    }

    public ArrayList<ContactPersonInfo> getList_person_all() {
        return this.list_person_all;
    }

    public ArrayList<ContactPersonInfo> getPersonList(int... types) {
        if (types == null || types.length == 0) {
            return this.list_person;
        }
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        Iterator<ContactPersonInfo> it = this.list_person.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            int length = types.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    if (next.getType() == types[i11]) {
                        arrayList.add(next);
                        break;
                    }
                    i11++;
                }
            }
        }
        return arrayList;
    }

    public SelDataInfo getSelDataInfo() {
        if (this.selDataInfo.isEmpty() && getSize() > 0) {
            Iterator<Group> it = this.list_group.iterator();
            while (it.hasNext()) {
                this.selDataInfo.addItem(it.next());
            }
            Iterator<AttChatGroup> it2 = this.list_chat_group.iterator();
            while (it2.hasNext()) {
                this.selDataInfo.addItem(it2.next());
            }
            Iterator<CommonReceiver> it3 = this.list_common.iterator();
            while (it3.hasNext()) {
                this.selDataInfo.addItem(it3.next());
            }
            Iterator<ContactsDepartmentInfo> it4 = this.list_dept.iterator();
            while (it4.hasNext()) {
                this.selDataInfo.addItem(it4.next());
            }
            Iterator<Clazz> it5 = this.list_clazz.iterator();
            while (it5.hasNext()) {
                this.selDataInfo.addItem(it5.next());
            }
            Iterator<ContactPersonInfo> it6 = this.list_person.iterator();
            while (it6.hasNext()) {
                this.selDataInfo.addItem(it6.next());
            }
        }
        return this.selDataInfo;
    }

    public int getSize() {
        return this.list_person.size() + this.list_dept.size() + this.list_group.size() + this.list_clazz.size() + this.list_chat_group.size() + this.list_common.size();
    }

    public boolean isUseStaticData() {
        return this.useStaticData;
    }

    public void removeItem(Object obj) {
        if (obj instanceof ContactPersonInfo) {
            this.list_person.remove(obj);
        } else if (obj instanceof ContactsDepartmentInfo) {
            this.list_dept.remove(obj);
        } else if (obj instanceof Group) {
            this.list_group.remove(obj);
        } else if (obj instanceof AttChatGroup) {
            this.list_chat_group.remove(obj);
        } else if (obj instanceof CommonReceiver) {
            this.list_common.remove(obj);
        } else if (obj instanceof Clazz) {
            this.list_clazz.remove(obj);
        }
        this.selDataInfo.remove(obj);
    }

    public void setDepartmentInfoList(List<ContactsDepartmentInfo> list, boolean unitContact) {
        for (int size = this.list_dept.size() - 1; size >= 0; size--) {
            if ((this.list_dept.get(size).getCustom() == 1) == (!unitContact)) {
                this.list_dept.remove(size);
            }
        }
        addDepartmentInfoList(list, unitContact);
    }

    public void setPersonList(List<ContactPersonInfo> list, int type) {
        for (int size = this.list_person.size() - 1; size >= 0; size--) {
            ContactPersonInfo contactPersonInfo = this.list_person.get(size);
            if (contactPersonInfo.getType() == type) {
                this.list_person.remove(size);
                this.selDataInfo.remove(contactPersonInfo);
            }
        }
        addPersonList(list, type);
    }

    public void setStaticPersonData(List<ContactPersonInfo> list) {
        TEMP_LIST_PERSON.clear();
        TEMP_LIST_PERSON.addAll(list);
        this.useStaticData = true;
    }

    public void setUseStaticData(boolean useStaticData) {
        this.useStaticData = useStaticData;
    }

    public void updateData(boolean de_weight) {
        this.list_person_all.clear();
        if (!de_weight) {
            this.list_person_all.addAll(this.list_person);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = this.list_person.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            int type = next.getType();
            if (type == 6 || type == 7 || type == 9 || type == 0 || type == 12 || type == 13 || type == 14 || type == 15) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList.add(next);
                        break;
                    } else if (next.equals((ContactPersonInfo) it2.next())) {
                        break;
                    }
                }
            } else {
                arrayList.add(next);
            }
        }
        this.list_person_all.addAll(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.list_person);
        parcel.writeTypedList(this.list_dept);
        parcel.writeTypedList(this.list_group);
        parcel.writeTypedList(this.list_chat_group);
        parcel.writeTypedList(this.list_common);
        parcel.writeTypedList(this.list_clazz);
        parcel.writeTypedList(this.list_person_all);
        parcel.writeByte(this.useStaticData ? (byte) 1 : (byte) 0);
    }

    public void removeAllPersonByPuid(String puid) {
        if (!C26117w.m106867s(puid)) {
            for (int size = this.list_person.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = this.list_person.get(size);
                if (puid.equals(contactPersonInfo.getPuid())) {
                    this.list_person.remove(size);
                    this.selDataInfo.remove(contactPersonInfo);
                }
            }
        }
    }

    public void removeAllPersonByUid(String uid) {
        if (!C26117w.m106867s(uid)) {
            for (int size = this.list_person.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = this.list_person.get(size);
                if (uid.equals(contactPersonInfo.getUid())) {
                    this.list_person.remove(size);
                    this.selDataInfo.remove(contactPersonInfo);
                }
            }
        }
    }

    public void addPersonList(List<ContactPersonInfo> list) {
        this.list_person.addAll(list);
        Iterator<ContactPersonInfo> it = list.iterator();
        while (it.hasNext()) {
            this.selDataInfo.addItem(it.next());
        }
    }

    public SelPersonInfo(Parcel in2) {
        this.useStaticData = false;
        this.selDataInfo = new SelDataInfo();
        Parcelable.Creator<ContactPersonInfo> creator = ContactPersonInfo.CREATOR;
        this.list_person = new ArrayListObj<>(in2.createTypedArrayList(creator));
        this.list_dept = new ArrayListObj<>(in2.createTypedArrayList(ContactsDepartmentInfo.CREATOR));
        this.list_group = new ArrayListObj<>(in2.createTypedArrayList(Group.CREATOR));
        this.list_chat_group = new ArrayListObj<>(in2.createTypedArrayList(AttChatGroup.CREATOR));
        this.list_common = new ArrayListObj<>(in2.createTypedArrayList(CommonReceiver.CREATOR));
        this.list_clazz = new ArrayListObj<>(in2.createTypedArrayList(Clazz.CREATOR));
        this.list_person_all = new ArrayListObj<>(in2.createTypedArrayList(creator));
        this.useStaticData = in2.readByte() != 0;
        this.selDataInfo = new SelDataInfo();
        if (this.useStaticData) {
            this.list_person.addAll(TEMP_LIST_PERSON);
        }
        TEMP_LIST_PERSON.clear();
    }
}
