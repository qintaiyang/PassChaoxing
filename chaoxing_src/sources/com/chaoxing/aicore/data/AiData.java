package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.media.MediaBrowserServiceCompat;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1101xw.InterfaceC41489a;
import p1101xw.InterfaceC41491c;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiData implements Parcelable {
    public static final Parcelable.Creator<AiData> CREATOR = new C5724a();
    private String answer;
    private String answerType;
    private String askText;
    private String cmdAnswer;

    @InterfaceC41489a
    private CmdAnswer cmdAnswerObj;
    private String conversationId;
    private String extParams;
    private String hitType;

    @InterfaceC41491c("isChainExport")
    private boolean isChainExpand;

    @InterfaceC41491c("isExport")
    private boolean isRefExpand;
    private List<MenuItem> items;
    private String messageId;
    private List<MicroApp> microApps;
    private String mobileIframeUrl;
    private String picUrl;

    @InterfaceC41491c(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)
    private List<AiSearchTextResult> realtimeSources;

    @InterfaceC41491c("refSourceList")
    private List<AiSearchTextResult> refSources;

    @InterfaceC41491c("searchRecommends")
    private List<AiRelationQuestion> relQuestions;
    private String robotId;
    private String robotNickname;
    private String robotUid;
    private int serviceCode;
    private TaskInfo taskInfo;
    private String thoughtChain;
    private long thoughtChainTime;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CmdAnswer implements Parcelable {
        public static final Parcelable.Creator<CmdAnswer> CREATOR = new C5716a();
        private String cmd;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiData$CmdAnswer$a */
        public class C5716a implements Parcelable.Creator<CmdAnswer> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CmdAnswer createFromParcel(Parcel in2) {
                return new CmdAnswer(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CmdAnswer[] newArray(int size) {
                return new CmdAnswer[size];
            }
        }

        public CmdAnswer() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public CmdAnswer(Parcel in2) {
            this.cmd = in2.readString();
        }

        public String getCmd() {
            return this.cmd;
        }

        public void setCmd(String cmd) {
            this.cmd = cmd;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.cmd);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MenuItem implements Parcelable {
        public static final Parcelable.Creator<MenuItem> CREATOR = new C5722a();
        private String content;
        private ExtParam extParam;
        private String extParams;

        /* renamed from: id */
        private String f16989id;
        private Menu menu;
        private Roboot robot;
        private Task task;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class ExtParam implements Parcelable {
            public static final Parcelable.Creator<ExtParam> CREATOR = new C5717a();
            private String basic_cover_url;
            private String basic_enauthor;
            private String basic_link_url;
            private String basic_publisher;
            private String basic_source_name;
            private String basic_title;
            private String mobile_link_url;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$ExtParam$a */
            public class C5717a implements Parcelable.Creator<ExtParam> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ExtParam createFromParcel(Parcel in2) {
                    return new ExtParam(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public ExtParam[] newArray(int size) {
                    return new ExtParam[size];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String getBasic_cover_url() {
                return this.basic_cover_url;
            }

            public String getBasic_enauthor() {
                return this.basic_enauthor;
            }

            public String getBasic_link_url() {
                return this.basic_link_url;
            }

            public String getBasic_publisher() {
                return this.basic_publisher;
            }

            public String getBasic_source_name() {
                return this.basic_source_name;
            }

            public String getBasic_title() {
                return this.basic_title;
            }

            public String getMobile_link_url() {
                return this.mobile_link_url;
            }

            public void setBasic_cover_url(String basic_cover_url) {
                this.basic_cover_url = basic_cover_url;
            }

            public void setBasic_enauthor(String basic_enauthor) {
                this.basic_enauthor = basic_enauthor;
            }

            public void setBasic_link_url(String basic_link_url) {
                this.basic_link_url = basic_link_url;
            }

            public void setBasic_publisher(String basic_publisher) {
                this.basic_publisher = basic_publisher;
            }

            public void setBasic_source_name(String basic_source_name) {
                this.basic_source_name = basic_source_name;
            }

            public void setBasic_title(String basic_title) {
                this.basic_title = basic_title;
            }

            public void setMobile_link_url(String mobile_link_url) {
                this.mobile_link_url = mobile_link_url;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.basic_source_name);
                dest.writeString(this.basic_title);
                dest.writeString(this.basic_cover_url);
                dest.writeString(this.basic_publisher);
                dest.writeString(this.basic_enauthor);
                dest.writeString(this.basic_link_url);
                dest.writeString(this.mobile_link_url);
            }

            public ExtParam(Parcel in2) {
                this.basic_source_name = in2.readString();
                this.basic_title = in2.readString();
                this.basic_cover_url = in2.readString();
                this.basic_publisher = in2.readString();
                this.basic_enauthor = in2.readString();
                this.basic_link_url = in2.readString();
                this.mobile_link_url = in2.readString();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Menu implements Parcelable {
            public static final Parcelable.Creator<Menu> CREATOR = new C5718a();
            private String menuAnswerType;
            private String menuId;
            private String menuName;
            private String menuParentId;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$Menu$a */
            public class C5718a implements Parcelable.Creator<Menu> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Menu createFromParcel(Parcel in2) {
                    return new Menu(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Menu[] newArray(int size) {
                    return new Menu[size];
                }
            }

            public Menu() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public Menu(Parcel in2) {
                this.menuId = in2.readString();
                this.menuParentId = in2.readString();
                this.menuAnswerType = in2.readString();
                this.menuName = in2.readString();
            }

            public String getMenuAnswerType() {
                return this.menuAnswerType;
            }

            public String getMenuId() {
                return this.menuId;
            }

            public String getMenuName() {
                return this.menuName;
            }

            public String getMenuParentId() {
                return this.menuParentId;
            }

            public void setMenuAnswerType(String menuAnswerType) {
                this.menuAnswerType = menuAnswerType;
            }

            public void setMenuId(String menuId) {
                this.menuId = menuId;
            }

            public void setMenuName(String menuName) {
                this.menuName = menuName;
            }

            public void setMenuParentId(String menuParentId) {
                this.menuParentId = menuParentId;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.menuId);
                dest.writeString(this.menuParentId);
                dest.writeString(this.menuAnswerType);
                dest.writeString(this.menuName);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Roboot implements Parcelable {
            public static final Parcelable.Creator<Roboot> CREATOR = new C5720a();
            private String extend;

            @InterfaceC41489a
            private PayLoadObj payLoadObj;
            private String payload;
            private int scene;
            private int spage;
            private String subject;
            private String type;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            public static class PayLoadObj implements Parcelable {
                public static final Parcelable.Creator<PayLoadObj> CREATOR = new C5719a();
                private String channels;
                private String keywords;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$Roboot$PayLoadObj$a */
                public class C5719a implements Parcelable.Creator<PayLoadObj> {
                    @Override // android.os.Parcelable.Creator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public PayLoadObj createFromParcel(Parcel in2) {
                        return new PayLoadObj(in2);
                    }

                    @Override // android.os.Parcelable.Creator
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public PayLoadObj[] newArray(int size) {
                        return new PayLoadObj[size];
                    }
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                public String getChannels() {
                    return this.channels;
                }

                public String getKeywords() {
                    return this.keywords;
                }

                public void setChannels(String channels) {
                    this.channels = channels;
                }

                public void setKeywords(String keywords) {
                    this.keywords = keywords;
                }

                @Override // android.os.Parcelable
                public void writeToParcel(@NonNull Parcel dest, int flags) {
                    dest.writeString(this.keywords);
                    dest.writeString(this.channels);
                }

                public PayLoadObj(Parcel in2) {
                    this.keywords = in2.readString();
                    this.channels = in2.readString();
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$Roboot$a */
            public class C5720a implements Parcelable.Creator<Roboot> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Roboot createFromParcel(Parcel in2) {
                    return new Roboot(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Roboot[] newArray(int size) {
                    return new Roboot[size];
                }
            }

            public Roboot() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public Roboot(Parcel in2) {
                this.scene = in2.readInt();
                this.type = in2.readString();
                this.extend = in2.readString();
                this.subject = in2.readString();
                this.payload = in2.readString();
                this.spage = in2.readInt();
            }

            public String getExtend() {
                return this.extend;
            }

            public PayLoadObj getPayLoadObj() {
                if (this.payLoadObj == null) {
                    this.payLoadObj = (PayLoadObj) C41869a.m169301a(this.payload, PayLoadObj.class);
                }
                return this.payLoadObj;
            }

            public String getPayload() {
                return this.payload;
            }

            public int getScene() {
                return this.scene;
            }

            public int getSpage() {
                return this.spage;
            }

            public String getSubject() {
                return this.subject;
            }

            public String getType() {
                return this.type;
            }

            public void setExtend(String extend) {
                this.extend = extend;
            }

            public void setPayload(String payload) {
                this.payload = payload;
            }

            public void setScene(int scene) {
                this.scene = scene;
            }

            public void setSpage(int spage) {
                this.spage = spage;
            }

            public void setSubject(String subject) {
                this.subject = subject;
            }

            public void setType(String type) {
                this.type = type;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.scene);
                dest.writeString(this.type);
                dest.writeString(this.extend);
                dest.writeString(this.subject);
                dest.writeString(this.payload);
                dest.writeInt(this.spage);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Task implements Parcelable {
            public static final Parcelable.Creator<Task> CREATOR = new C5721a();
            private String stepId;
            private String taskToken;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$Task$a */
            public class C5721a implements Parcelable.Creator<Task> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Task createFromParcel(Parcel in2) {
                    return new Task(in2);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Task[] newArray(int size) {
                    return new Task[size];
                }
            }

            public Task() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public Task(Parcel in2) {
                this.stepId = in2.readString();
                this.taskToken = in2.readString();
            }

            public String getStepId() {
                return this.stepId;
            }

            public String getTaskToken() {
                return this.taskToken;
            }

            public void setStepId(String stepId) {
                this.stepId = stepId;
            }

            public void setTaskToken(String taskToken) {
                this.taskToken = taskToken;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.stepId);
                dest.writeString(this.taskToken);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiData$MenuItem$a */
        public class C5722a implements Parcelable.Creator<MenuItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MenuItem createFromParcel(Parcel in2) {
                return new MenuItem(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MenuItem[] newArray(int size) {
                return new MenuItem[size];
            }
        }

        public MenuItem() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MenuItem(Parcel in2) {
            this.robot = (Roboot) in2.readParcelable(Roboot.class.getClassLoader());
            this.f16989id = in2.readString();
            this.content = in2.readString();
            this.url = in2.readString();
            this.menu = (Menu) in2.readParcelable(Menu.class.getClassLoader());
            this.task = (Task) in2.readParcelable(Task.class.getClassLoader());
            this.extParams = in2.readString();
        }

        public String getContent() {
            return this.content;
        }

        public ExtParam getExtParam() {
            if (this.extParam == null) {
                this.extParam = (ExtParam) C41869a.m169301a(this.extParams, ExtParam.class);
            }
            return this.extParam;
        }

        public String getExtParams() {
            return this.extParams;
        }

        public String getId() {
            return this.f16989id;
        }

        public Menu getItem() {
            return this.menu;
        }

        public Roboot getRobot() {
            return this.robot;
        }

        public Task getTask() {
            return this.task;
        }

        public String getUrl() {
            return this.url;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setExtParam(ExtParam extParam) {
            this.extParam = extParam;
        }

        public void setExtParams(String extParams) {
            this.extParams = extParams;
        }

        public void setId(String id2) {
            this.f16989id = id2;
        }

        public void setItems(Menu menu) {
            this.menu = menu;
        }

        public void setRobot(Roboot robot) {
            this.robot = robot;
        }

        public void setTask(Task task) {
            this.task = task;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.robot, flags);
            dest.writeString(this.f16989id);
            dest.writeString(this.content);
            dest.writeString(this.url);
            dest.writeParcelable(this.menu, flags);
            dest.writeParcelable(this.task, flags);
            dest.writeString(this.extParams);
        }

        public boolean isBook() {
            return "图书".equals(getExtParam().getBasic_source_name());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MicroApp implements Parcelable {
        public static final Parcelable.Creator<MicroApp> CREATOR = new C5723a();
        public int appId;
        public String appType;
        public String icon;

        /* renamed from: id */
        public int f16990id;
        public int mobileType;
        public String mobileUrl;
        public String name;
        public int pcType;
        public String status;
        public int unitId;
        public int wechatType;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiData$MicroApp$a */
        public class C5723a implements Parcelable.Creator<MicroApp> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MicroApp createFromParcel(Parcel in2) {
                return new MicroApp(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MicroApp[] newArray(int size) {
                return new MicroApp[size];
            }
        }

        public MicroApp() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MicroApp(Parcel in2) {
            this.f16990id = in2.readInt();
            this.appId = in2.readInt();
            this.name = in2.readString();
            this.icon = in2.readString();
            this.appType = in2.readString();
            this.mobileUrl = in2.readString();
            this.unitId = in2.readInt();
            this.status = in2.readString();
            this.pcType = in2.readInt();
            this.mobileType = in2.readInt();
            this.wechatType = in2.readInt();
        }

        public int getAppId() {
            return this.appId;
        }

        public String getAppType() {
            return this.appType;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getId() {
            return this.f16990id;
        }

        public int getMobileType() {
            return this.mobileType;
        }

        public String getMobileUrl() {
            return this.mobileUrl;
        }

        public String getName() {
            return this.name;
        }

        public int getPcType() {
            return this.pcType;
        }

        public String getStatus() {
            return this.status;
        }

        public int getUnitId() {
            return this.unitId;
        }

        public int getWechatType() {
            return this.wechatType;
        }

        public void setAppId(int appId) {
            this.appId = appId;
        }

        public void setAppType(String appType) {
            this.appType = appType;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public void setId(int id2) {
            this.f16990id = id2;
        }

        public void setMobileType(int mobileType) {
            this.mobileType = mobileType;
        }

        public void setMobileUrl(String mobileUrl) {
            this.mobileUrl = mobileUrl;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPcType(int pcType) {
            this.pcType = pcType;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public void setUnitId(int unitId) {
            this.unitId = unitId;
        }

        public void setWechatType(int wechatType) {
            this.wechatType = wechatType;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeInt(this.f16990id);
            dest.writeInt(this.appId);
            dest.writeString(this.name);
            dest.writeString(this.icon);
            dest.writeString(this.appType);
            dest.writeString(this.mobileUrl);
            dest.writeInt(this.unitId);
            dest.writeString(this.status);
            dest.writeInt(this.pcType);
            dest.writeInt(this.mobileType);
            dest.writeInt(this.wechatType);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiData$a */
    public class C5724a implements Parcelable.Creator<AiData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiData createFromParcel(Parcel in2) {
            return new AiData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiData[] newArray(int size) {
            return new AiData[size];
        }
    }

    public AiData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiData(Parcel in2) {
        this.askText = in2.readString();
        this.thoughtChain = in2.readString();
        this.thoughtChainTime = in2.readLong();
        this.answer = in2.readString();
        this.answerType = in2.readString();
        this.extParams = in2.readString();
        this.items = in2.createTypedArrayList(MenuItem.CREATOR);
        this.microApps = in2.createTypedArrayList(MicroApp.CREATOR);
        this.mobileIframeUrl = in2.readString();
        this.cmdAnswer = in2.readString();
        this.serviceCode = in2.readInt();
        this.conversationId = in2.readString();
        this.messageId = in2.readString();
        this.url = in2.readString();
        this.picUrl = in2.readString();
        this.title = in2.readString();
        this.hitType = in2.readString();
        this.taskInfo = (TaskInfo) in2.readParcelable(TaskInfo.class.getClassLoader());
        this.robotUid = in2.readString();
        this.robotId = in2.readString();
        this.robotNickname = in2.readString();
        Parcelable.Creator<AiSearchTextResult> creator = AiSearchTextResult.CREATOR;
        this.realtimeSources = in2.createTypedArrayList(creator);
        this.relQuestions = in2.createTypedArrayList(AiRelationQuestion.CREATOR);
        this.refSources = in2.createTypedArrayList(creator);
        this.isRefExpand = in2.readByte() != 0;
        this.isChainExpand = in2.readByte() != 0;
    }

    @NonNull
    public String getAnswer() {
        String str = this.answer;
        return str == null ? "" : str;
    }

    public String getAnswerType() {
        return this.answerType;
    }

    public String getAskText() {
        return this.askText;
    }

    public String getCmdAnswer() {
        return this.cmdAnswer;
    }

    public CmdAnswer getCmdAnswerObj() {
        return (TextUtils.isEmpty(this.cmdAnswer) || this.cmdAnswerObj != null) ? this.cmdAnswerObj : (CmdAnswer) C41869a.m169301a(this.cmdAnswer, CmdAnswer.class);
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public String getExtParams() {
        return this.extParams;
    }

    public String getHitType() {
        return this.hitType;
    }

    public List<MenuItem> getItems() {
        return this.items;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public List<MicroApp> getMicroApps() {
        return this.microApps;
    }

    public String getMobileIframeUrl() {
        return this.mobileIframeUrl;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public List<AiSearchTextResult> getRealtimeSources() {
        return this.realtimeSources;
    }

    public List<AiSearchTextResult> getRefSources() {
        return this.refSources;
    }

    public List<AiRelationQuestion> getRelQuestions() {
        return this.relQuestions;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getRobotNickname() {
        return this.robotNickname;
    }

    public String getRobotUid() {
        return this.robotUid;
    }

    public int getServiceCode() {
        return this.serviceCode;
    }

    public String getTaskFinishFlag() {
        if (TextUtils.isEmpty(this.extParams)) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(this.extParams);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                if ("taskFinishFlag".equals(jSONObject.getString("name"))) {
                    return jSONObject.getString("value");
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return "";
    }

    public TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @NonNull
    public String getThoughtChain() {
        String str = this.thoughtChain;
        return str == null ? "" : str;
    }

    public long getThoughtChainTime() {
        return this.thoughtChainTime;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isChainExpand() {
        return this.isChainExpand;
    }

    public boolean isRefExpand() {
        return this.isRefExpand;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setAnswerType(String answerType) {
        this.answerType = answerType;
    }

    public void setAskText(String askText) {
        this.askText = askText;
    }

    public void setChainExpand(boolean chainExpand) {
        this.isChainExpand = chainExpand;
    }

    public void setCmdAnswer(String cmdAnswer) {
        this.cmdAnswer = cmdAnswer;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setExtParams(String extParams) {
        this.extParams = extParams;
    }

    public void setHitType(String hitType) {
        this.hitType = hitType;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setMicroApps(List<MicroApp> microApps) {
        this.microApps = microApps;
    }

    public void setMobileIframeUrl(String mobileIframeUrl) {
        this.mobileIframeUrl = mobileIframeUrl;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public void setRealtimeSources(List<AiSearchTextResult> realtimeSources) {
        this.realtimeSources = realtimeSources;
    }

    public void setRefExpand(boolean refExpand) {
        this.isRefExpand = refExpand;
    }

    public void setRefSources(List<AiSearchTextResult> refSources) {
        this.refSources = refSources;
    }

    public void setRelQuestions(List<AiRelationQuestion> relQuestions) {
        this.relQuestions = relQuestions;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setRobotNickname(String robotNickname) {
        this.robotNickname = robotNickname;
    }

    public void setRobotUid(String robotUid) {
        this.robotUid = robotUid;
    }

    public void setServiceCode(int serviceCode) {
        this.serviceCode = serviceCode;
    }

    public void setTaskInfo(TaskInfo taskInfo) {
        this.taskInfo = taskInfo;
    }

    public void setThoughtChain(String thoughtChain) {
        this.thoughtChain = thoughtChain;
    }

    public void setThoughtChainTime(long thoughtChainTime) {
        this.thoughtChainTime = thoughtChainTime;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.askText);
        parcel.writeString(this.thoughtChain);
        parcel.writeLong(this.thoughtChainTime);
        parcel.writeString(this.answer);
        parcel.writeString(this.answerType);
        parcel.writeString(this.extParams);
        parcel.writeTypedList(this.items);
        parcel.writeTypedList(this.microApps);
        parcel.writeString(this.mobileIframeUrl);
        parcel.writeString(this.cmdAnswer);
        parcel.writeInt(this.serviceCode);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.messageId);
        parcel.writeString(this.url);
        parcel.writeString(this.picUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.hitType);
        parcel.writeParcelable(this.taskInfo, i11);
        parcel.writeString(this.robotUid);
        parcel.writeString(this.robotId);
        parcel.writeString(this.robotNickname);
        parcel.writeTypedList(this.realtimeSources);
        parcel.writeTypedList(this.relQuestions);
        parcel.writeTypedList(this.refSources);
        parcel.writeByte(this.isRefExpand ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isChainExpand ? (byte) 1 : (byte) 0);
    }
}
