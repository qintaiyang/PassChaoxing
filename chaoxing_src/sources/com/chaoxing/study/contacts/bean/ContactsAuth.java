package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactsAuth implements Parcelable {
    public static final Parcelable.Creator<ContactsAuth> CREATOR = new C24141a();
    private int chooseAll;
    private int chooseCata;
    private int chooseContact;
    private int chooseCourseClazz;
    private int choosePerson;
    private int chooseStruct;
    private int chooseTeam;
    private int chooseUnit;
    private int manageRange;
    private int multiple;
    private List<SecondAuths> secondAuths;
    private int show;
    private int showAllDept;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.ContactsAuth$a */
    public class C24141a implements Parcelable.Creator<ContactsAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactsAuth createFromParcel(Parcel in2) {
            return new ContactsAuth(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactsAuth[] newArray(int size) {
            return new ContactsAuth[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getChooseAll() {
        return this.chooseAll;
    }

    public int getChooseCata() {
        return this.chooseCata;
    }

    public int getChooseContact() {
        return this.chooseContact;
    }

    public int getChooseCourseClazz() {
        return this.chooseCourseClazz;
    }

    public int getChoosePerson() {
        return this.choosePerson;
    }

    public int getChooseStruct() {
        return this.chooseStruct;
    }

    public int getChooseTeam() {
        return this.chooseTeam;
    }

    public int getChooseUnit() {
        return this.chooseUnit;
    }

    public int getManageRange() {
        return this.manageRange;
    }

    public int getMultiple() {
        return this.multiple;
    }

    public List<SecondAuths> getSecondAuths() {
        return this.secondAuths;
    }

    public int getShow() {
        return this.show;
    }

    public int getShowAllDept() {
        return this.showAllDept;
    }

    public String getTitle() {
        return this.title;
    }

    public void setChooseAll(int chooseAll) {
        this.chooseAll = chooseAll;
    }

    public void setChooseCata(int chooseCata) {
        this.chooseCata = chooseCata;
    }

    public void setChooseContact(int chooseContact) {
        this.chooseContact = chooseContact;
    }

    public void setChooseCourseClazz(int chooseCourseClazz) {
        this.chooseCourseClazz = chooseCourseClazz;
    }

    public void setChoosePerson(int choosePerson) {
        this.choosePerson = choosePerson;
    }

    public void setChooseStruct(int chooseStruct) {
        this.chooseStruct = chooseStruct;
    }

    public void setChooseTeam(int chooseTeam) {
        this.chooseTeam = chooseTeam;
    }

    public void setChooseUnit(int chooseUnit) {
        this.chooseUnit = chooseUnit;
    }

    public void setManageRange(int manageRange) {
        this.manageRange = manageRange;
    }

    public void setMultiple(int multiple) {
        this.multiple = multiple;
    }

    public void setSecondAuths(List<SecondAuths> secondAuths) {
        this.secondAuths = secondAuths;
    }

    public void setShow(int show) {
        this.show = show;
    }

    public void setShowAllDept(int showAllDept) {
        this.showAllDept = showAllDept;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.chooseAll);
        dest.writeInt(this.chooseCata);
        dest.writeInt(this.choosePerson);
        dest.writeInt(this.chooseStruct);
        dest.writeInt(this.chooseUnit);
        dest.writeInt(this.multiple);
        dest.writeInt(this.show);
        dest.writeInt(this.chooseContact);
        dest.writeInt(this.chooseCourseClazz);
        dest.writeInt(this.chooseTeam);
        dest.writeInt(this.manageRange);
        dest.writeTypedList(this.secondAuths);
        dest.writeInt(this.showAllDept);
        dest.writeString(this.title);
    }

    public ContactsAuth(Parcel in2) {
        this.chooseAll = in2.readInt();
        this.chooseCata = in2.readInt();
        this.choosePerson = in2.readInt();
        this.chooseStruct = in2.readInt();
        this.chooseUnit = in2.readInt();
        this.multiple = in2.readInt();
        this.show = in2.readInt();
        this.chooseContact = in2.readInt();
        this.chooseCourseClazz = in2.readInt();
        this.chooseTeam = in2.readInt();
        this.manageRange = in2.readInt();
        this.secondAuths = in2.createTypedArrayList(SecondAuths.CREATOR);
        this.showAllDept = in2.readInt();
        this.title = in2.readString();
    }
}
