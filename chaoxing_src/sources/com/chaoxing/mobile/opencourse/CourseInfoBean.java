package com.chaoxing.mobile.opencourse;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseInfoBean implements Parcelable {
    public static final Parcelable.Creator<CourseInfoBean> CREATOR = new C20251a();
    private List<AttachmentBean> attachment;
    private int classId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AttachmentBean implements Parcelable {
        public static final Parcelable.Creator<AttachmentBean> CREATOR = new C20250a();
        private AttLessonBean att_lesson;
        private int attachmentType;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class AttLessonBean implements Parcelable {
            public static final Parcelable.Creator<AttLessonBean> CREATOR = new C20249a();

            /* renamed from: id */
            private int f74626id;
            private String imageurl;
            private String loginname;
            private String name;
            private String surl;
            private String uid;
            private String uname;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.opencourse.CourseInfoBean$AttachmentBean$AttLessonBean$a */
            public class C20249a implements Parcelable.Creator<AttLessonBean> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public AttLessonBean createFromParcel(Parcel in2) {
                    return new AttLessonBean(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public AttLessonBean[] newArray(int size) {
                    return new AttLessonBean[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public int getId() {
                return this.f74626id;
            }

            public String getImageurl() {
                return this.imageurl;
            }

            public String getLoginname() {
                return this.loginname;
            }

            public String getName() {
                return this.name;
            }

            public String getSurl() {
                return this.surl;
            }

            public String getUid() {
                return this.uid;
            }

            public String getUname() {
                return this.uname;
            }

            public void setId(int id2) {
                this.f74626id = id2;
            }

            public void setImageurl(String imageurl) {
                this.imageurl = imageurl;
            }

            public void setLoginname(String loginname) {
                this.loginname = loginname;
            }

            public void setName(String name) {
                this.name = name;
            }

            public void setSurl(String surl) {
                this.surl = surl;
            }

            public void setUid(String uid) {
                this.uid = uid;
            }

            public void setUname(String uname) {
                this.uname = uname;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.f74626id);
                dest.writeString(this.imageurl);
                dest.writeString(this.name);
                dest.writeString(this.uid);
                dest.writeString(this.loginname);
                dest.writeString(this.uname);
                dest.writeString(this.surl);
            }

            public AttLessonBean(Parcel in2) {
                this.f74626id = in2.readInt();
                this.imageurl = in2.readString();
                this.name = in2.readString();
                this.uid = in2.readString();
                this.loginname = in2.readString();
                this.uname = in2.readString();
                this.surl = in2.readString();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.opencourse.CourseInfoBean$AttachmentBean$a */
        public class C20250a implements Parcelable.Creator<AttachmentBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AttachmentBean createFromParcel(Parcel in2) {
                return new AttachmentBean(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AttachmentBean[] newArray(int size) {
                return new AttachmentBean[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AttLessonBean getAtt_lesson() {
            return this.att_lesson;
        }

        public int getAttachmentType() {
            return this.attachmentType;
        }

        public void setAtt_lesson(AttLessonBean att_lesson) {
            this.att_lesson = att_lesson;
        }

        public void setAttachmentType(int attachmentType) {
            this.attachmentType = attachmentType;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.att_lesson, flags);
            dest.writeInt(this.attachmentType);
        }

        public AttachmentBean(Parcel in2) {
            this.att_lesson = (AttLessonBean) in2.readParcelable(AttLessonBean.class.getClassLoader());
            this.attachmentType = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.CourseInfoBean$a */
    public class C20251a implements Parcelable.Creator<CourseInfoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseInfoBean createFromParcel(Parcel in2) {
            return new CourseInfoBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseInfoBean[] newArray(int size) {
            return new CourseInfoBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<AttachmentBean> getAttachment() {
        return this.attachment;
    }

    public int getClassId() {
        return this.classId;
    }

    public void setAttachment(List<AttachmentBean> attachment) {
        this.attachment = attachment;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.classId);
        dest.writeTypedList(this.attachment);
    }

    public CourseInfoBean(Parcel in2) {
        this.classId = in2.readInt();
        this.attachment = in2.createTypedArrayList(AttachmentBean.CREATOR);
    }
}
