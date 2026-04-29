package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactPersonGroup implements Parcelable, Comparable {
    public static final Parcelable.Creator<ContactPersonGroup> CREATOR = new C24119a();
    private String headPinyin;
    private ArrayList<ContactPersonInfo> personList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ContactPersonGroup$a */
    public class C24119a implements Parcelable.Creator<ContactPersonGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonGroup createFromParcel(Parcel in2) {
            return new ContactPersonGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactPersonGroup[] newArray(int size) {
            return new ContactPersonGroup[size];
        }
    }

    public ContactPersonGroup(String headPinyin) {
        this.headPinyin = headPinyin;
        this.personList = new ArrayList<>();
    }

    public static int getCharCode(String str) {
        return str.charAt(0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void addPersonInfo(ContactPersonInfo personInfo) {
        this.personList.add(personInfo);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object another) {
        if (TextUtils.isEmpty(this.headPinyin)) {
            return -1;
        }
        ContactPersonGroup contactPersonGroup = (ContactPersonGroup) another;
        if (TextUtils.isEmpty(contactPersonGroup.headPinyin)) {
            return -1;
        }
        boolean zIsLetter = isLetter(this.headPinyin);
        return zIsLetter == isLetter(contactPersonGroup.headPinyin) ? this.headPinyin.compareTo(contactPersonGroup.headPinyin) : zIsLetter ? -1 : 1;
    }

    public String getHeadPinyin() {
        return this.headPinyin;
    }

    public ArrayList<ContactPersonInfo> getPersonList() {
        return this.personList;
    }

    public void setHeadPinyin(String headPinyin) {
        this.headPinyin = headPinyin;
    }

    public void setPersonList(ArrayList<ContactPersonInfo> personList) {
        this.personList = personList;
    }

    public void sortPersonInfo() {
        Collections.sort(this.personList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.headPinyin);
        dest.writeTypedList(this.personList);
    }

    public static boolean isLetter(String str) {
        int charCode = getCharCode(str);
        if (charCode > 64 && charCode < 91) {
            return true;
        }
        return false;
    }

    public ContactPersonGroup(Parcel in2) {
        this.headPinyin = in2.readString();
        this.personList = in2.createTypedArrayList(ContactPersonInfo.CREATOR);
    }
}
