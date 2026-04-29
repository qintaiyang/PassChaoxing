package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DataFolderTeamResponse implements Parcelable {
    public static final Parcelable.Creator<DataFolderTeamResponse> CREATOR = new C11541a();
    private List<TeacherTeam> allTeacherTeamArr;
    private List<Clazz> classList;
    private String folderCreatorId;
    private int folderStatus;
    private String isOpen;
    private int openPartClass;
    private int openPartTeacherTeam;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Clazz implements Parcelable {
        public static final Parcelable.Creator<Clazz> CREATOR = new C11539a();
        private String classId;
        private String className;
        private boolean isSelected;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.DataFolderTeamResponse$Clazz$a */
        public class C11539a implements Parcelable.Creator<Clazz> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Clazz createFromParcel(Parcel in2) {
                return new Clazz(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Clazz[] newArray(int size) {
                return new Clazz[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getClassId() {
            return this.classId;
        }

        public String getClassName() {
            return this.className;
        }

        public boolean isSelected() {
            return this.isSelected;
        }

        public void setClassId(String classId) {
            this.classId = classId;
        }

        public void setClassName(String className) {
            this.className = className;
        }

        public void setSelected(boolean selected) {
            this.isSelected = selected;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.classId);
            parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
            parcel.writeString(this.className);
        }

        public Clazz(Parcel in2) {
            boolean z11;
            this.classId = in2.readString();
            if (in2.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.isSelected = z11;
            this.className = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TeacherTeam implements Parcelable {
        public static final Parcelable.Creator<TeacherTeam> CREATOR = new C11540a();

        /* renamed from: id */
        private String f39529id;
        private boolean isFolderCreator;
        private boolean isSelected;
        private String phoneAvatar;
        private String userName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.DataFolderTeamResponse$TeacherTeam$a */
        public class C11540a implements Parcelable.Creator<TeacherTeam> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TeacherTeam createFromParcel(Parcel in2) {
                return new TeacherTeam(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public TeacherTeam[] newArray(int size) {
                return new TeacherTeam[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getId() {
            return this.f39529id;
        }

        public String getPhoneAvatar() {
            return this.phoneAvatar;
        }

        public String getUserName() {
            return this.userName;
        }

        public boolean isFolderCreator() {
            return this.isFolderCreator;
        }

        public boolean isSelected() {
            return this.isSelected;
        }

        public void setFolderCreator(boolean folderCreator) {
            this.isFolderCreator = folderCreator;
        }

        public void setId(String id2) {
            this.f39529id = id2;
        }

        public void setPhoneAvatar(String phoneAvatar) {
            this.phoneAvatar = phoneAvatar;
        }

        public void setSelected(boolean selected) {
            this.isSelected = selected;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            parcel.writeByte(this.isFolderCreator ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
            parcel.writeString(this.phoneAvatar);
            parcel.writeString(this.f39529id);
            parcel.writeString(this.userName);
        }

        public TeacherTeam(Parcel in2) {
            boolean z11;
            if (in2.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.isFolderCreator = z11;
            this.isSelected = in2.readByte() != 0;
            this.phoneAvatar = in2.readString();
            this.f39529id = in2.readString();
            this.userName = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.DataFolderTeamResponse$a */
    public class C11541a implements Parcelable.Creator<DataFolderTeamResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataFolderTeamResponse createFromParcel(Parcel in2) {
            return new DataFolderTeamResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DataFolderTeamResponse[] newArray(int size) {
            return new DataFolderTeamResponse[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TeacherTeam> getAllTeacherTeamArr() {
        return this.allTeacherTeamArr;
    }

    public List<Clazz> getClassList() {
        return this.classList;
    }

    public String getFolderCreatorId() {
        return this.folderCreatorId;
    }

    public int getFolderStatus() {
        return this.folderStatus;
    }

    public String getIsOpen() {
        return this.isOpen;
    }

    public int getOpenPartClass() {
        return this.openPartClass;
    }

    public int getOpenPartTeacherTeam() {
        return this.openPartTeacherTeam;
    }

    public void setAllTeacherTeamArr(List<TeacherTeam> allTeacherTeamArr) {
        this.allTeacherTeamArr = allTeacherTeamArr;
    }

    public void setClassList(List<Clazz> classList) {
        this.classList = classList;
    }

    public void setFolderCreatorId(String folderCreatorId) {
        this.folderCreatorId = folderCreatorId;
    }

    public void setFolderStatus(int folderStatus) {
        this.folderStatus = folderStatus;
    }

    public void setIsOpen(String isOpen) {
        this.isOpen = isOpen;
    }

    public void setOpenPartClass(int openPartClass) {
        this.openPartClass = openPartClass;
    }

    public void setOpenPartTeacherTeam(int openPartTeacherTeam) {
        this.openPartTeacherTeam = openPartTeacherTeam;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.allTeacherTeamArr);
        dest.writeTypedList(this.classList);
        dest.writeString(this.folderCreatorId);
        dest.writeInt(this.folderStatus);
    }

    public DataFolderTeamResponse(Parcel in2) {
        this.allTeacherTeamArr = in2.createTypedArrayList(TeacherTeam.CREATOR);
        this.classList = in2.createTypedArrayList(Clazz.CREATOR);
        this.folderCreatorId = in2.readString();
        this.folderStatus = in2.readInt();
    }
}
