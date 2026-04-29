package com.chaoxing.mobile.chat;

import af.C0138e;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.List;
import p1101xw.InterfaceC41489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationInfo implements Parcelable {
    public static final int TOP_ALWAYS = -3;
    public static final int TOP_CAN_NOT = -2;
    public static final int TOP_NOT = -1;
    public static final int TYPE_APPROVAL_ASSISTANT = 25;
    public static final int TYPE_AT_ME = 9;
    public static final int TYPE_CHAT_COURSE = 11;
    public static final int TYPE_CHAT_GOURP = 2;
    public static final int TYPE_CHAT_GROUP_VALIDATE = 32;
    public static final int TYPE_CHAT_SINGLE = 1;
    public static final int TYPE_CONTACTS = 13;
    public static final int TYPE_CONVERSATION_FOLDER = 21;
    public static final int TYPE_COURSE = 19;
    public static final int TYPE_FRIEND_INFO_RANK = 14;
    public static final int TYPE_GROUP_INVITATION = 33;
    public static final int TYPE_GROUP_VALIDATE = 7;
    public static final int TYPE_HOME_EXAM = 6;
    public static final int TYPE_HOME_WORK = 4;
    public static final int TYPE_MAIL = 15;
    public static final int TYPE_MESSAGE_SPECIES = 10;
    public static final int TYPE_MY_ATTENTION_PERSON = 27;
    public static final int TYPE_NEW_ATTENTION = 24;
    public static final int TYPE_NOTICE = 3;
    public static final int TYPE_OPEN_URL = 20;
    public static final int TYPE_PERSON = 8;
    public static final int TYPE_PERSON_IN_SELF_CONTACT = 29;
    public static final int TYPE_PERSON_IN_UNIT_CONTACT = 28;
    public static final int TYPE_PERSON_SERACH = 16;
    public static final int TYPE_REMIND = 22;
    public static final int TYPE_REPLY_ME = 12;
    public static final int TYPE_SEARCH_EXPAND = 30;
    public static final int TYPE_SEARCH_EXPAND_GROUP = 301;
    public static final int TYPE_SEARCH_TAG = 31;
    public static final int TYPE_SYS_PERSON = 17;
    public static final int TYPE_TASK = 23;
    public static final int TYPE_TO_DO = 26;
    public static final int TYPE_VALIDATE = 18;
    private static SparseIntArray mapType;
    private long cacheMsgTime;

    @InterfaceC41489a
    private ChatCourseInfo chatCourseInfo;
    private Spannable content;

    @InterfaceC41489a
    private String contentStr;
    private C0138e emConversation;
    private String fullpinyin;

    /* renamed from: id */
    @InterfaceC41489a
    private String f28047id;

    @InterfaceC41489a
    private int imageResourse;

    @InterfaceC41489a
    private boolean isAtMe;

    @InterfaceC41489a
    private boolean isDraft;

    @InterfaceC41489a
    private boolean isGroupGroup;

    @InterfaceC41489a
    private boolean isMyCareMessage;

    @InterfaceC41489a
    private boolean isMyGroup;

    @InterfaceC41489a
    private boolean isNoDisturbing;

    @InterfaceC41489a
    private boolean isReplyMe;

    @InterfaceC41489a
    private boolean isShake;

    @InterfaceC41489a
    private boolean isSmartService;

    @InterfaceC41489a
    private long lastMsgTime;

    @InterfaceC41489a
    private List<String> listPic;
    private int msgStatus;

    @InterfaceC41489a
    private boolean needUpdateGroup;

    @InterfaceC41489a
    private String pic;

    @InterfaceC41489a
    private int showNum;

    @InterfaceC41489a
    private String tag;
    private Parcelable tagObj;
    private Parcelable tagObj2;

    @InterfaceC41489a
    private String title;

    @InterfaceC41489a
    private String title2;

    /* renamed from: top, reason: collision with root package name */
    @InterfaceC41489a
    private int f152668top;

    @InterfaceC41489a
    private int type;

    @InterfaceC41489a
    private int unReadCount;
    private static Gson gosn = new C26861d().m107985k().m107979e();
    public static final Parcelable.Creator<ConversationInfo> CREATOR = new C8548a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ConversationInfo$a */
    public class C8548a implements Parcelable.Creator<ConversationInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConversationInfo createFromParcel(Parcel source) {
            return new ConversationInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConversationInfo[] newArray(int size) {
            return new ConversationInfo[size];
        }
    }

    public ConversationInfo() {
        this.isNoDisturbing = false;
        this.showNum = 1;
        this.imageResourse = 0;
        this.f152668top = -2;
        this.isAtMe = false;
        this.isMyCareMessage = false;
        this.isShake = false;
        this.isReplyMe = false;
        this.isDraft = false;
        this.msgStatus = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private static void initMapType() {
        if (mapType == null) {
            SparseIntArray sparseIntArray = new SparseIntArray();
            mapType = sparseIntArray;
            sparseIntArray.put(10, 1);
            mapType.put(3, 3);
            mapType.put(7, 4);
            mapType.put(9, 5);
            mapType.put(12, 6);
            mapType.put(15, 7);
            mapType.put(14, 8);
            mapType.put(18, 9);
            mapType.put(20, 10);
            mapType.put(22, 13);
            mapType.put(23, 14);
            mapType.put(24, 15);
            mapType.put(25, 16);
            mapType.put(33, 17);
            mapType.put(26, BookShelfFragment.f20175m);
        }
    }

    public ChatCourseInfo getChatCourseInfo() {
        return this.chatCourseInfo;
    }

    public Spannable getContent() {
        return this.content;
    }

    public String getContentStr() {
        return this.contentStr;
    }

    public C0138e getEmConversation() {
        return this.emConversation;
    }

    public String getFullpinyin() {
        return this.fullpinyin;
    }

    public String getId() {
        return this.f28047id;
    }

    public int getImageResourse() {
        return this.imageResourse;
    }

    public long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public long getLastSortTime() {
        long j11 = this.cacheMsgTime;
        long j12 = this.lastMsgTime;
        return j11 > j12 ? j11 : j12;
    }

    public List<String> getListPic() {
        return this.listPic;
    }

    public int getMsgStatus() {
        return this.msgStatus;
    }

    public String getPic() {
        return this.pic;
    }

    public int getShowNum() {
        return this.showNum;
    }

    public String getTag() {
        return this.tag;
    }

    public Parcelable getTagObj() {
        return this.tagObj;
    }

    public Parcelable getTagObj2() {
        return this.tagObj2;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitle2() {
        return this.title2;
    }

    public int getTop() {
        return this.f152668top;
    }

    public int getType() {
        return this.type;
    }

    public int getUnReadCount() {
        return this.unReadCount;
    }

    public boolean isAtMe() {
        return this.isAtMe;
    }

    public boolean isDraft() {
        return this.isDraft;
    }

    public boolean isGroupGroup() {
        return this.isGroupGroup;
    }

    public boolean isMyCareMessage() {
        return this.isMyCareMessage;
    }

    public boolean isMyGroup() {
        return this.isMyGroup;
    }

    public boolean isNeedUpdateGroup() {
        return this.needUpdateGroup;
    }

    public boolean isNoDisturbing() {
        return this.isNoDisturbing;
    }

    public boolean isReplyMe() {
        return this.isReplyMe;
    }

    public boolean isShake() {
        return this.isShake;
    }

    public boolean isSmartService() {
        return this.isSmartService;
    }

    public void setAtMe(boolean atMe) {
        this.isAtMe = atMe;
    }

    public void setCacheMsgTime(long cacheMsgTime) {
        this.cacheMsgTime = cacheMsgTime;
    }

    public void setChatCourseInfo(ChatCourseInfo chatCourseInfo) {
        this.chatCourseInfo = chatCourseInfo;
    }

    public void setContent(Spannable content) {
        this.content = content;
    }

    public void setContentStr(String contentStr) {
        this.contentStr = contentStr;
    }

    public void setDraft(boolean draft) {
        this.isDraft = draft;
    }

    public void setEmConversation(C0138e emConversation) {
        this.emConversation = emConversation;
    }

    public void setFullpinyin(String fullpinyin) {
        this.fullpinyin = fullpinyin;
    }

    public void setGroupGroup(boolean groupGroup) {
        this.isGroupGroup = groupGroup;
    }

    public void setId(String id2) {
        this.f28047id = id2;
    }

    public void setImageResourse(int imageResourse) {
        this.imageResourse = imageResourse;
    }

    public void setLastMsgTime(long lastMsgTime) {
        this.lastMsgTime = lastMsgTime;
    }

    public void setListPic(List<String> listPic) {
        this.listPic = listPic;
    }

    public void setMsgStatus(int msgStatus) {
        this.msgStatus = msgStatus;
    }

    public void setMyCareMessage(boolean myCareMessage) {
        this.isMyCareMessage = myCareMessage;
    }

    public void setMyGroup(boolean myGroup) {
        this.isMyGroup = myGroup;
    }

    public void setNeedUpdateGroup(boolean needUpdateGroup) {
        this.needUpdateGroup = needUpdateGroup;
    }

    public void setNoDisturbing(boolean noDisturbing) {
        this.isNoDisturbing = noDisturbing;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setReplyMe(boolean replyMe) {
        this.isReplyMe = replyMe;
    }

    public void setShake(boolean shake) {
        this.isShake = shake;
    }

    public void setShowNum(int showNum) {
        this.showNum = showNum;
    }

    public void setSmartService(boolean smartService) {
        this.isSmartService = smartService;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setTagObj(Parcelable tagObj) {
        this.tagObj = tagObj;
    }

    public void setTagObj2(Parcelable tagObj2) {
        this.tagObj2 = tagObj2;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTitle2(String title2) {
        this.title2 = title2;
    }

    public void setTop(int top2) {
        this.f152668top = top2;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnReadCount(int unReadCount) {
        this.unReadCount = unReadCount;
    }

    public String toJsonStr() {
        try {
            return gosn.m107913D(this);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f28047id);
        parcel.writeString(this.title);
        parcel.writeString(this.title2);
        parcel.writeString(this.fullpinyin);
        parcel.writeInt(this.type);
        parcel.writeInt(this.unReadCount);
        parcel.writeByte(this.isNoDisturbing ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.lastMsgTime);
        parcel.writeString(this.pic);
        parcel.writeStringList(this.listPic);
        parcel.writeInt(this.imageResourse);
        parcel.writeInt(this.f152668top);
        parcel.writeInt(this.showNum);
        parcel.writeString(this.tag);
        parcel.writeString(this.contentStr);
        parcel.writeByte(this.isSmartService ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isGroupGroup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needUpdateGroup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMyGroup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDraft ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isShake ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.chatCourseInfo, i11);
    }

    public static int convertFromMessageSpeciesType(int messageSpeciesType) {
        initMapType();
        for (int i11 = 0; i11 < mapType.size(); i11++) {
            if (mapType.valueAt(i11) == messageSpeciesType) {
                return mapType.keyAt(i11);
            }
        }
        return 0;
    }

    public static int convertToMessageSpeciesType(int conversationType) {
        initMapType();
        return mapType.get(conversationType);
    }

    public static ConversationInfo fromJsonStr(String jsonStr) {
        ConversationInfo conversationInfo;
        if (TextUtils.isEmpty(jsonStr)) {
            return null;
        }
        try {
            conversationInfo = (ConversationInfo) gosn.m107935r(jsonStr, ConversationInfo.class);
        } catch (JsonSyntaxException e11) {
            e11.printStackTrace();
            conversationInfo = null;
        }
        if (conversationInfo != null && conversationInfo.getType() == 0) {
            return null;
        }
        return conversationInfo;
    }

    public ConversationInfo(Parcel in2) {
        this.isNoDisturbing = false;
        this.showNum = 1;
        this.imageResourse = 0;
        this.f152668top = -2;
        this.isAtMe = false;
        this.isMyCareMessage = false;
        this.isShake = false;
        this.isReplyMe = false;
        this.isDraft = false;
        this.msgStatus = -1;
        this.f28047id = in2.readString();
        this.title = in2.readString();
        this.title2 = in2.readString();
        this.fullpinyin = in2.readString();
        this.type = in2.readInt();
        this.unReadCount = in2.readInt();
        this.isNoDisturbing = in2.readByte() != 0;
        this.lastMsgTime = in2.readLong();
        this.pic = in2.readString();
        this.listPic = in2.createStringArrayList();
        this.imageResourse = in2.readInt();
        this.f152668top = in2.readInt();
        this.showNum = in2.readInt();
        this.tag = in2.readString();
        this.contentStr = in2.readString();
        this.isSmartService = in2.readByte() != 0;
        this.isGroupGroup = in2.readByte() != 0;
        this.needUpdateGroup = in2.readByte() != 0;
        this.isMyGroup = in2.readByte() != 0;
        this.isShake = in2.readByte() != 0;
        this.isDraft = in2.readByte() != 0;
        this.chatCourseInfo = (ChatCourseInfo) in2.readParcelable(ChatCourseInfo.class.getClassLoader());
    }
}
