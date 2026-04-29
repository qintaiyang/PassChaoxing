package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Curriculum implements Parcelable {
    public static final Parcelable.Creator<Curriculum> CREATOR = new C11538a();
    private String attachmentArr;
    private String attendanceUrl;
    private String classId;
    private String className;
    private ClassRoomLive classRoomLive;
    private String courseId;
    private String courseName;
    private String courseNoteCid;
    private String courseNoteContent;
    private String courseNoteTitle;
    private String curriculumId;
    private List<CustomItem> customList;
    private String editUrl;
    private String fid;
    private int hasLocationHistory;
    private int isMirror;
    private String lessonConfigUuid;
    private String lessonId;
    private String lessonTime;
    private String location;
    private String meetCode;
    private String noteCid;
    private String onlineLocation;
    private String onlineLocationUrl;
    private List<OnlineWay> onlineWayList;
    private PunchButton punchButton;
    private int showPunchButton;
    private int showZhiBoButton;
    private int supportCXMeet;
    private int supportTXMeet;
    private String teachPlanId;
    private String teachPlanName;
    private String teachPlanPPT;
    private String teacherName;
    private String title;
    private String unitNoteUrl;
    private String weeks;
    private ZhiBoButton zhiBoButton;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassRoomLive implements Parcelable {
        public static final Parcelable.Creator<ClassRoomLive> CREATOR = new C11529a();
        private LiveButton liveButton;
        private LivePlatform livePlatform;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$ClassRoomLive$a */
        public class C11529a implements Parcelable.Creator<ClassRoomLive> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ClassRoomLive createFromParcel(Parcel in2) {
                return new ClassRoomLive(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ClassRoomLive[] newArray(int size) {
                return new ClassRoomLive[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LiveButton getLiveButton() {
            return this.liveButton;
        }

        public LivePlatform getLivePlatform() {
            return this.livePlatform;
        }

        public void setLiveButton(LiveButton liveButton) {
            this.liveButton = liveButton;
        }

        public void setLivePlatform(LivePlatform livePlatform) {
            this.livePlatform = livePlatform;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.liveButton, flags);
            dest.writeParcelable(this.livePlatform, flags);
        }

        public ClassRoomLive(Parcel in2) {
            this.liveButton = (LiveButton) in2.readParcelable(LiveButton.class.getClassLoader());
            this.livePlatform = (LivePlatform) in2.readParcelable(LivePlatform.class.getClassLoader());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CustomItem implements Parcelable {
        public static final Parcelable.Creator<CustomItem> CREATOR = new C11533a();
        private LeftContent leftContent;
        private RightContent rightContent;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class LeftContent implements Parcelable {
            public static final Parcelable.Creator<LeftContent> CREATOR = new C11530a();
            private String color;
            private String leftText;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$CustomItem$LeftContent$a */
            public class C11530a implements Parcelable.Creator<LeftContent> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public LeftContent createFromParcel(Parcel in2) {
                    return new LeftContent(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public LeftContent[] newArray(int size) {
                    return new LeftContent[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String getColor() {
                return this.color;
            }

            public String getLeftText() {
                return this.leftText;
            }

            public void setColor(String color) {
                this.color = color;
            }

            public void setLeftText(String leftText) {
                this.leftText = leftText;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.leftText);
                dest.writeString(this.color);
            }

            public LeftContent(Parcel in2) {
                this.leftText = in2.readString();
                this.color = in2.readString();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class RightContent implements Parcelable {
            public static final Parcelable.Creator<RightContent> CREATOR = new C11532a();
            private Accessory accessory;
            private Attachment attachment;
            private int click;
            private String color;
            private String text;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static class Accessory implements Parcelable {
                public static final Parcelable.Creator<Accessory> CREATOR = new C11531a();
                private String action;
                private Attachment attachment;
                private String color;
                private String extraData;
                private int openState;
                private int style;
                private String text;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$CustomItem$RightContent$Accessory$a */
                public class C11531a implements Parcelable.Creator<Accessory> {
                    @Override // android.os.Parcelable.Creator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Accessory createFromParcel(Parcel in2) {
                        return new Accessory(in2);
                    }

                    @Override // android.os.Parcelable.Creator
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Accessory[] newArray(int size) {
                        return new Accessory[size];
                    }
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public String getAction() {
                    return this.action;
                }

                public Attachment getAttachment() {
                    return this.attachment;
                }

                public String getColor() {
                    return this.color;
                }

                public String getExtraData() {
                    return this.extraData;
                }

                public int getOpenState() {
                    return this.openState;
                }

                public int getStyle() {
                    return this.style;
                }

                public String getText() {
                    return this.text;
                }

                public void setAction(String action) {
                    this.action = action;
                }

                public void setAttachment(Attachment attachment) {
                    this.attachment = attachment;
                }

                public void setColor(String color) {
                    this.color = color;
                }

                public void setExtraData(String extraData) {
                    this.extraData = extraData;
                }

                public void setOpenState(int openState) {
                    this.openState = openState;
                }

                public void setStyle(int style) {
                    this.style = style;
                }

                public void setText(String text) {
                    this.text = text;
                }

                @Override // android.os.Parcelable
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(this.text);
                    dest.writeInt(this.style);
                    dest.writeInt(this.openState);
                    dest.writeString(this.action);
                    dest.writeString(this.extraData);
                    dest.writeString(this.color);
                    dest.writeParcelable(this.attachment, flags);
                }

                public Accessory(Parcel in2) {
                    this.text = in2.readString();
                    this.style = in2.readInt();
                    this.openState = in2.readInt();
                    this.action = in2.readString();
                    this.extraData = in2.readString();
                    this.color = in2.readString();
                    this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$CustomItem$RightContent$a */
            public class C11532a implements Parcelable.Creator<RightContent> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public RightContent createFromParcel(Parcel in2) {
                    return new RightContent(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public RightContent[] newArray(int size) {
                    return new RightContent[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public Accessory getAccessory() {
                return this.accessory;
            }

            public Attachment getAttachment() {
                return this.attachment;
            }

            public int getClick() {
                return this.click;
            }

            public String getColor() {
                return this.color;
            }

            public String getText() {
                return this.text;
            }

            public void setAccessory(Accessory accessory) {
                this.accessory = accessory;
            }

            public void setAttachment(Attachment attachment) {
                this.attachment = attachment;
            }

            public void setClick(int click) {
                this.click = click;
            }

            public void setColor(String color) {
                this.color = color;
            }

            public void setText(String text) {
                this.text = text;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.text);
                dest.writeInt(this.click);
                dest.writeString(this.color);
                dest.writeParcelable(this.attachment, flags);
                dest.writeParcelable(this.accessory, flags);
            }

            public RightContent(Parcel in2) {
                this.text = in2.readString();
                this.click = in2.readInt();
                this.color = in2.readString();
                this.attachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
                this.accessory = (Accessory) in2.readParcelable(Accessory.class.getClassLoader());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$CustomItem$a */
        public class C11533a implements Parcelable.Creator<CustomItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomItem createFromParcel(Parcel in2) {
                return new CustomItem(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomItem[] newArray(int size) {
                return new CustomItem[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LeftContent getLeftContent() {
            return this.leftContent;
        }

        public RightContent getRightContent() {
            return this.rightContent;
        }

        public void setLeftContent(LeftContent leftContent) {
            this.leftContent = leftContent;
        }

        public void setRightContent(RightContent rightContent) {
            this.rightContent = rightContent;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.leftContent, flags);
            dest.writeParcelable(this.rightContent, flags);
        }

        public CustomItem(Parcel in2) {
            this.leftContent = (LeftContent) in2.readParcelable(LeftContent.class.getClassLoader());
            this.rightContent = (RightContent) in2.readParcelable(RightContent.class.getClassLoader());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LiveButton implements Parcelable {
        public static final Parcelable.Creator<LiveButton> CREATOR = new C11534a();
        private String description;
        private String title;
        private String webUrl;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$LiveButton$a */
        public class C11534a implements Parcelable.Creator<LiveButton> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LiveButton createFromParcel(Parcel in2) {
                return new LiveButton(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LiveButton[] newArray(int size) {
                return new LiveButton[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getDescription() {
            return this.description;
        }

        public String getTitle() {
            return this.title;
        }

        public String getWebUrl() {
            return this.webUrl;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setWebUrl(String webUrl) {
            this.webUrl = webUrl;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.title);
            dest.writeString(this.webUrl);
            dest.writeString(this.description);
        }

        public LiveButton(Parcel in2) {
            this.title = in2.readString();
            this.webUrl = in2.readString();
            this.description = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LivePlatform implements Parcelable {
        public static final Parcelable.Creator<LivePlatform> CREATOR = new C11535a();
        private String description;
        private String title;
        private String webUrl;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$LivePlatform$a */
        public class C11535a implements Parcelable.Creator<LivePlatform> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LivePlatform createFromParcel(Parcel in2) {
                return new LivePlatform(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LivePlatform[] newArray(int size) {
                return new LivePlatform[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getDescription() {
            return this.description;
        }

        public String getTitle() {
            return this.title;
        }

        public String getWebUrl() {
            return this.webUrl;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setWebUrl(String webUrl) {
            this.webUrl = webUrl;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.title);
            dest.writeString(this.webUrl);
            dest.writeString(this.description);
        }

        public LivePlatform(Parcel in2) {
            this.title = in2.readString();
            this.webUrl = in2.readString();
            this.description = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PunchButton implements Parcelable {
        public static final Parcelable.Creator<PunchButton> CREATOR = new C11536a();
        private String text;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$PunchButton$a */
        public class C11536a implements Parcelable.Creator<PunchButton> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PunchButton createFromParcel(Parcel in2) {
                return new PunchButton(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public PunchButton[] newArray(int size) {
                return new PunchButton[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getText() {
            return this.text;
        }

        public String getUrl() {
            return this.url;
        }

        public void setText(String text) {
            this.text = text;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.text);
            dest.writeString(this.url);
        }

        public PunchButton(Parcel in2) {
            this.text = in2.readString();
            this.url = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ZhiBoButton implements Parcelable {
        public static final Parcelable.Creator<ZhiBoButton> CREATOR = new C11537a();
        private String appurl;
        private int code;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$ZhiBoButton$a */
        public class C11537a implements Parcelable.Creator<ZhiBoButton> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ZhiBoButton createFromParcel(Parcel in2) {
                return new ZhiBoButton(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ZhiBoButton[] newArray(int size) {
                return new ZhiBoButton[size];
            }
        }

        public ZhiBoButton() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ZhiBoButton(Parcel in2) {
            this.code = in2.readInt();
            this.appurl = in2.readString();
        }

        public String getAppurl() {
            return this.appurl;
        }

        public int getCode() {
            return this.code;
        }

        public void setAppurl(String appurl) {
            this.appurl = appurl;
        }

        public void setCode(int text) {
            this.code = text;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.code);
            dest.writeString(this.appurl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.Curriculum$a */
    public class C11538a implements Parcelable.Creator<Curriculum> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Curriculum createFromParcel(Parcel in2) {
            return new Curriculum(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Curriculum[] newArray(int size) {
            return new Curriculum[size];
        }
    }

    public Curriculum() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Curriculum(String courseId, String teachPlanId, String teachPlanPPT, String teachPlanName) {
        this.courseId = courseId;
        this.teachPlanId = teachPlanId;
        this.teachPlanPPT = teachPlanPPT;
        this.teachPlanName = teachPlanName;
    }

    public String getAttachmentArr() {
        return this.attachmentArr;
    }

    public String getAttendanceUrl() {
        return this.attendanceUrl;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getClassName() {
        return this.className;
    }

    public ClassRoomLive getClassRoomLive() {
        return this.classRoomLive;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseNoteCid() {
        return this.courseNoteCid;
    }

    public String getCourseNoteContent() {
        return this.courseNoteContent;
    }

    public String getCourseNoteTitle() {
        return this.courseNoteTitle;
    }

    public String getCurriculumId() {
        return this.curriculumId;
    }

    public List<CustomItem> getCustomList() {
        return this.customList;
    }

    public String getEditUrl() {
        return this.editUrl;
    }

    public String getFid() {
        return this.fid;
    }

    public int getHasLocationHistory() {
        return this.hasLocationHistory;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getLessonConfigUuid() {
        return this.lessonConfigUuid;
    }

    public String getLessonId() {
        return this.lessonId;
    }

    public String getLessonTime() {
        return this.lessonTime;
    }

    public String getLocation() {
        return this.location;
    }

    public String getMeetCode() {
        return this.meetCode;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getOnlineLocation() {
        return this.onlineLocation;
    }

    public String getOnlineLocationUrl() {
        return this.onlineLocationUrl;
    }

    public List<OnlineWay> getOnlineWayList() {
        return this.onlineWayList;
    }

    public PunchButton getPunchButton() {
        return this.punchButton;
    }

    public int getShowPunchButton() {
        return this.showPunchButton;
    }

    public int getShowZhiBoButton() {
        return this.showZhiBoButton;
    }

    public int getSupportCXMeet() {
        return this.supportCXMeet;
    }

    public int getSupportTXMeet() {
        return this.supportTXMeet;
    }

    public String getTeachPlanId() {
        return this.teachPlanId;
    }

    public String getTeachPlanName() {
        return this.teachPlanName;
    }

    public String getTeachPlanPPT() {
        return this.teachPlanPPT;
    }

    public String getTeacherName() {
        return this.teacherName;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnitNoteUrl() {
        return this.unitNoteUrl;
    }

    public String getWeeks() {
        return this.weeks;
    }

    public ZhiBoButton getZhiBoButton() {
        return this.zhiBoButton;
    }

    public void setAttachmentArr(String attachmentArr) {
        this.attachmentArr = attachmentArr;
    }

    public void setAttendanceUrl(String attendanceUrl) {
        this.attendanceUrl = attendanceUrl;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setClassRoomLive(ClassRoomLive classRoomLive) {
        this.classRoomLive = classRoomLive;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseNoteCid(String courseNoteCid) {
        this.courseNoteCid = courseNoteCid;
    }

    public void setCourseNoteContent(String courseNoteContent) {
        this.courseNoteContent = courseNoteContent;
    }

    public void setCourseNoteTitle(String courseNoteTitle) {
        this.courseNoteTitle = courseNoteTitle;
    }

    public void setCurriculumId(String curriculumId) {
        this.curriculumId = curriculumId;
    }

    public void setCustomList(List<CustomItem> customList) {
        this.customList = customList;
    }

    public void setEditUrl(String editUrl) {
        this.editUrl = editUrl;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setHasLocationHistory(int hasLocationHistory) {
        this.hasLocationHistory = hasLocationHistory;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setLessonConfigUuid(String lessonConfigUuid) {
        this.lessonConfigUuid = lessonConfigUuid;
    }

    public void setLessonId(String lessonId) {
        this.lessonId = lessonId;
    }

    public void setLessonTime(String lessonTime) {
        this.lessonTime = lessonTime;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setMeetCode(String meetCode) {
        this.meetCode = meetCode;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setOnlineLocation(String onlineLocation) {
        this.onlineLocation = onlineLocation;
    }

    public void setOnlineLocationUrl(String onlineLocationUrl) {
        this.onlineLocationUrl = onlineLocationUrl;
    }

    public void setOnlineWayList(List<OnlineWay> onlineWayList) {
        this.onlineWayList = onlineWayList;
    }

    public void setPunchButton(PunchButton punchButton) {
        this.punchButton = punchButton;
    }

    public void setShowPunchButton(int showPunchButton) {
        this.showPunchButton = showPunchButton;
    }

    public void setShowZhiBoButton(int showZhiBoButton) {
        this.showZhiBoButton = showZhiBoButton;
    }

    public void setSupportCXMeet(int supportCXMeet) {
        this.supportCXMeet = supportCXMeet;
    }

    public void setSupportTXMeet(int supportTXMeet) {
        this.supportTXMeet = supportTXMeet;
    }

    public void setTeachPlanId(String teachPlanId) {
        this.teachPlanId = teachPlanId;
    }

    public void setTeachPlanName(String teachPlanName) {
        this.teachPlanName = teachPlanName;
    }

    public void setTeachPlanPPT(String teachPlanPPT) {
        this.teachPlanPPT = teachPlanPPT;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUnitNoteUrl(String unitNoteUrl) {
        this.unitNoteUrl = unitNoteUrl;
    }

    public void setWeeks(String weeks) {
        this.weeks = weeks;
    }

    public void setZhiBoButton(ZhiBoButton zhiBoButton) {
        this.zhiBoButton = zhiBoButton;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.curriculumId);
        dest.writeString(this.courseId);
        dest.writeString(this.courseName);
        dest.writeString(this.classId);
        dest.writeString(this.className);
        dest.writeString(this.lessonId);
        dest.writeString(this.lessonConfigUuid);
        dest.writeString(this.courseNoteTitle);
        dest.writeString(this.courseNoteContent);
        dest.writeString(this.attachmentArr);
        dest.writeString(this.lessonTime);
        dest.writeString(this.onlineLocationUrl);
        dest.writeString(this.courseNoteCid);
        dest.writeString(this.unitNoteUrl);
        dest.writeString(this.location);
        dest.writeString(this.onlineLocation);
        dest.writeString(this.meetCode);
        dest.writeString(this.noteCid);
        dest.writeString(this.teacherName);
        dest.writeString(this.editUrl);
        dest.writeString(this.teachPlanId);
        dest.writeString(this.teachPlanPPT);
        dest.writeString(this.teachPlanName);
        dest.writeString(this.title);
        dest.writeString(this.weeks);
        dest.writeString(this.attendanceUrl);
        dest.writeInt(this.isMirror);
        dest.writeString(this.fid);
        dest.writeInt(this.hasLocationHistory);
        dest.writeInt(this.supportCXMeet);
        dest.writeInt(this.supportTXMeet);
        dest.writeParcelable(this.punchButton, flags);
        dest.writeInt(this.showPunchButton);
        dest.writeInt(this.showZhiBoButton);
        dest.writeParcelable(this.zhiBoButton, flags);
        dest.writeTypedList(this.onlineWayList);
        dest.writeParcelable(this.classRoomLive, flags);
        dest.writeTypedList(this.customList);
    }

    public Curriculum(Parcel in2) {
        this.curriculumId = in2.readString();
        this.courseId = in2.readString();
        this.courseName = in2.readString();
        this.classId = in2.readString();
        this.className = in2.readString();
        this.lessonId = in2.readString();
        this.lessonConfigUuid = in2.readString();
        this.courseNoteTitle = in2.readString();
        this.courseNoteContent = in2.readString();
        this.attachmentArr = in2.readString();
        this.lessonTime = in2.readString();
        this.onlineLocationUrl = in2.readString();
        this.courseNoteCid = in2.readString();
        this.unitNoteUrl = in2.readString();
        this.location = in2.readString();
        this.onlineLocation = in2.readString();
        this.meetCode = in2.readString();
        this.noteCid = in2.readString();
        this.teacherName = in2.readString();
        this.editUrl = in2.readString();
        this.teachPlanId = in2.readString();
        this.teachPlanPPT = in2.readString();
        this.teachPlanName = in2.readString();
        this.title = in2.readString();
        this.weeks = in2.readString();
        this.attendanceUrl = in2.readString();
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
        this.hasLocationHistory = in2.readInt();
        this.supportCXMeet = in2.readInt();
        this.supportTXMeet = in2.readInt();
        this.punchButton = (PunchButton) in2.readParcelable(PunchButton.class.getClassLoader());
        this.showPunchButton = in2.readInt();
        this.showZhiBoButton = in2.readInt();
        this.zhiBoButton = (ZhiBoButton) in2.readParcelable(ZhiBoButton.class.getClassLoader());
        this.onlineWayList = in2.createTypedArrayList(OnlineWay.CREATOR);
        this.classRoomLive = (ClassRoomLive) in2.readParcelable(ClassRoomLive.class.getClassLoader());
        this.customList = in2.createTypedArrayList(CustomItem.CREATOR);
    }
}
