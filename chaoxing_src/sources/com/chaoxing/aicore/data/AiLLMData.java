package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiLLMData implements Parcelable {
    public static final Parcelable.Creator<AiLLMData> CREATOR = new C5732a();
    public AckMsgData ackMsgData;
    public String answer;
    public String answerContentType;
    public String answerType;
    public String cmdAnswer;
    public String communicateType;
    public String conversationId;
    private transient boolean isInterrupt;
    private transient boolean isStop;
    public int isTransfer;
    public String messageId;
    public String mobileIframeUrl;
    public MobileProperties mobileProperties;
    public String module;
    public int option;
    private transient String particleText;
    public int qid;
    public int questionMessageId;
    private transient List<AiSearchTextResult> refSourceList;
    public Robot robot;
    public boolean taskEnd;
    public long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AckMsgData implements Parcelable {
        public static final Parcelable.Creator<AckMsgData> CREATOR = new C5729a();
        public String ackStatus;
        public String msgTimeId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiLLMData$AckMsgData$a */
        public class C5729a implements Parcelable.Creator<AckMsgData> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AckMsgData createFromParcel(Parcel in2) {
                return new AckMsgData(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AckMsgData[] newArray(int size) {
                return new AckMsgData[size];
            }
        }

        public AckMsgData() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AckMsgData(Parcel in2) {
            this.msgTimeId = in2.readString();
            this.ackStatus = in2.readString();
        }

        public String getAckStatus() {
            return this.ackStatus;
        }

        public String getMsgTimeId() {
            return this.msgTimeId;
        }

        public void setAckStatus(String ackStatus) {
            this.ackStatus = ackStatus;
        }

        public void setMsgTimeId(String msgTimeId) {
            this.msgTimeId = msgTimeId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeString(this.msgTimeId);
            dest.writeString(this.ackStatus);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MobileProperties implements Parcelable {
        public static final Parcelable.Creator<MobileProperties> CREATOR = new C5730a();
        public String content;
        public String type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiLLMData$MobileProperties$a */
        public class C5730a implements Parcelable.Creator<MobileProperties> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MobileProperties createFromParcel(Parcel in2) {
                return new MobileProperties(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MobileProperties[] newArray(int size) {
                return new MobileProperties[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeString(this.type);
            dest.writeString(this.content);
        }

        public MobileProperties(Parcel in2) {
            this.type = in2.readString();
            this.content = in2.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Robot implements Parcelable {
        public static final Parcelable.Creator<Robot> CREATOR = new C5731a();
        public int scene;
        public int spage;
        public String subject;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiLLMData$Robot$a */
        public class C5731a implements Parcelable.Creator<Robot> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Robot createFromParcel(Parcel in2) {
                return new Robot(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Robot[] newArray(int size) {
                return new Robot[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.scene);
            dest.writeString(this.subject);
            dest.writeInt(this.spage);
        }

        public Robot(Parcel in2) {
            this.scene = in2.readInt();
            this.subject = in2.readString();
            this.spage = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiLLMData$a */
    public class C5732a implements Parcelable.Creator<AiLLMData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiLLMData createFromParcel(Parcel in2) {
            return new AiLLMData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiLLMData[] newArray(int size) {
            return new AiLLMData[size];
        }
    }

    public AiLLMData() {
        this.taskEnd = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AckMsgData getAckMsgData() {
        return this.ackMsgData;
    }

    public String getAnswer() {
        return this.answer;
    }

    public String getAnswerContentType() {
        return this.answerContentType;
    }

    public String getAnswerType() {
        return this.answerType;
    }

    public String getCmdAnswer() {
        return this.cmdAnswer;
    }

    public String getCommunicateType() {
        return this.communicateType;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public int getIsTransfer() {
        return this.isTransfer;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMobileIframeUrl() {
        return this.mobileIframeUrl;
    }

    public MobileProperties getMobileProperties() {
        return this.mobileProperties;
    }

    public String getModule() {
        return this.module;
    }

    public int getOption() {
        return this.option;
    }

    public String getParticleText() {
        return this.particleText;
    }

    public int getQid() {
        return this.qid;
    }

    public int getQuestionMessageId() {
        return this.questionMessageId;
    }

    public List<AiSearchTextResult> getRefSourceList() {
        return this.refSourceList;
    }

    public Robot getRobot() {
        return this.robot;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isInterrupt() {
        return this.isInterrupt;
    }

    public boolean isStop() {
        return this.isStop;
    }

    public boolean isTaskEnd() {
        return this.taskEnd;
    }

    public void setAckMsgData(AckMsgData ackMsgData) {
        this.ackMsgData = ackMsgData;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setAnswerContentType(String answerContentType) {
        this.answerContentType = answerContentType;
    }

    public void setAnswerType(String answerType) {
        this.answerType = answerType;
    }

    public void setCmdAnswer(String cmdAnswer) {
        this.cmdAnswer = cmdAnswer;
    }

    public void setCommunicateType(String communicateType) {
        this.communicateType = communicateType;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setInterrupt(boolean interrupt) {
        this.isInterrupt = interrupt;
    }

    public void setIsTransfer(int isTransfer) {
        this.isTransfer = isTransfer;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setMobileIframeUrl(String mobileIframeUrl) {
        this.mobileIframeUrl = mobileIframeUrl;
    }

    public void setMobileProperties(MobileProperties mobileProperties) {
        this.mobileProperties = mobileProperties;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public void setOption(int option) {
        this.option = option;
    }

    public void setParticleText(String particleText) {
        this.particleText = particleText;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    public void setQuestionMessageId(int questionMessageId) {
        this.questionMessageId = questionMessageId;
    }

    public void setRefSourceList(List<AiSearchTextResult> refSourceList) {
        this.refSourceList = refSourceList;
    }

    public void setRobot(Robot robot) {
        this.robot = robot;
    }

    public void setStop(boolean stop) {
        this.isStop = stop;
    }

    public void setTaskEnd(boolean taskEnd) {
        this.taskEnd = taskEnd;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.answer);
        parcel.writeString(this.cmdAnswer);
        parcel.writeString(this.answerContentType);
        parcel.writeString(this.answerType);
        parcel.writeString(this.module);
        parcel.writeString(this.messageId);
        parcel.writeInt(this.qid);
        parcel.writeInt(this.option);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.communicateType);
        parcel.writeLong(this.time);
        parcel.writeParcelable(this.ackMsgData, i11);
        parcel.writeParcelable(this.robot, i11);
        parcel.writeInt(this.isTransfer);
        parcel.writeParcelable(this.mobileProperties, i11);
        parcel.writeInt(this.questionMessageId);
        parcel.writeString(this.mobileIframeUrl);
        parcel.writeByte(this.taskEnd ? (byte) 1 : (byte) 0);
    }

    public AiLLMData(Parcel in2) {
        this.taskEnd = false;
        this.answer = in2.readString();
        this.cmdAnswer = in2.readString();
        this.answerContentType = in2.readString();
        this.answerType = in2.readString();
        this.module = in2.readString();
        this.messageId = in2.readString();
        this.qid = in2.readInt();
        this.option = in2.readInt();
        this.conversationId = in2.readString();
        this.communicateType = in2.readString();
        this.time = in2.readLong();
        this.ackMsgData = (AckMsgData) in2.readParcelable(AckMsgData.class.getClassLoader());
        this.robot = (Robot) in2.readParcelable(Robot.class.getClassLoader());
        this.isTransfer = in2.readInt();
        this.mobileProperties = (MobileProperties) in2.readParcelable(MobileProperties.class.getClassLoader());
        this.questionMessageId = in2.readInt();
        this.mobileIframeUrl = in2.readString();
        this.taskEnd = in2.readByte() != 0;
    }
}
