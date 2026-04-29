package com.rongkecloud.chat.impl;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import bf.C2964q;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
import com.chaoxing.mobile.forward.C13436b;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.rongkecloud.chat.AudioMessage;
import com.rongkecloud.chat.CustomMessage;
import com.rongkecloud.chat.FileMessage;
import com.rongkecloud.chat.GroupChat;
import com.rongkecloud.chat.ImageMessage;
import com.rongkecloud.chat.LocalMessage;
import com.rongkecloud.chat.RKCloudChatBaseChat;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.RKCloudChatConfigManager;
import com.rongkecloud.chat.RKCloudChatErrorCode;
import com.rongkecloud.chat.RKCloudChatMessageManager;
import com.rongkecloud.chat.SingleChat;
import com.rongkecloud.chat.TextMessage;
import com.rongkecloud.chat.TipMessage;
import com.rongkecloud.chat.VideoMessage;
import com.rongkecloud.chat.entity.ChatPushMsg;
import com.rongkecloud.chat.entity.GMG;
import com.rongkecloud.chat.entity.MCS;
import com.rongkecloud.chat.entity.MMS;
import com.rongkecloud.chat.entity.MRD;
import com.rongkecloud.chat.entity.MRV;
import com.rongkecloud.chat.entity.ODR;
import com.rongkecloud.chat.interfaces.RKCloudChatContactCallBack;
import com.rongkecloud.chat.interfaces.RKCloudChatGroupCallBack;
import com.rongkecloud.chat.interfaces.RKCloudChatReceivedMsgCallBack;
import com.rongkecloud.chat.interfaces.RKCloudChatRequestCallBack;
import com.rongkecloud.chat.interfaces.RKCloudChatResult;
import com.rongkecloud.chat.p437db.table.ChatTableChats;
import com.rongkecloud.chat.p437db.table.ChatTableMsgs;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p693js.C35197k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudChatMessageManagerImpl extends RKCloudChatMessageManager {
    private static final int ACCOUNT_MAXLENGTH = 50;
    private static final int CREATE_GROUP_GROUPNAME_MAX_LENGTH = 30;
    private static final String DATABASE_NAME_PREFIX = "rkcloud_chatsdk_db_";
    public static final String DIR_AUDIO_FLAG = "audios";
    public static final String DIR_BG_FLAG = "bgs";
    public static final String DIR_FILE_FLAG = "files";
    public static final String DIR_IMAGE_FLAG = "images";
    public static final String DIR_VIDEO_FLAG = "videos";
    private static final int DOWNING_FAILED_INTERVAL_TIME = 120000;
    private static final int GET_ALL_GROUPS_INFO_MAX_COUNT = 10;
    private static final int GET_MSG_REMIND_MAX_COUNT = 10;
    public static final int MMS_EXTENSION_MAX_LENGTH = 1024;
    public static final int MMS_SEND_CONTENT_MAX_LENGTH = 1024;
    private static final int MSGSERIALNUM_MAXLENGTH = 100;
    private static String ROOT_DIR = null;
    private static final String SDK_VERSION = "2.0.2";
    private static final int SET_MSG_REMIND_MAX_COUNT = 10;
    public static final int SYNC_GROUP_INFO_OR_USERS_INTERVAL = 600000;
    private static final String TAG = "RKCloudChatMessageManagerImpl";
    private static RKCloudChatMessageManagerImpl mInstance;
    private ChatDao mChatDao;
    private RKCloudChatConfigManager mConfig;
    protected RKCloudChatContactCallBack mContactListener;
    protected Map<String, Long> mDownMedaiMsgs;
    protected Map<String, Long> mDownThumbMsgs;
    private Timer mGetAllGroupInfoTimer;
    private Timer mGetMsgRemindTimer;
    protected RKCloudChatGroupCallBack mGroupListener;
    private String mLastUserAccount;
    protected RKCloudChatReceivedMsgCallBack mReceivedMsgListener;
    private Timer mSetMsgRemindTimer;
    static final String SDK_ROOT_DIR = "com.rongkecloud.foundation.sdk";
    public static final String TEMP_DIR = String.format("%s/temp/", SDK_ROOT_DIR);
    protected static List<String> mRecordGroupIds = null;
    private int mGetAllGroupsInfoCount = 0;
    private int mGetMsgRemindCount = 0;
    private int mSetMsgRemindCount = 0;
    private HttpCacheSend httpCacheSend = new HttpCacheSend();
    private Context mContext = RKCloud.getContext();

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long modifyGroupDescription(String str, String str2) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str) || str2.length() > 30) {
            RKCloudLog.m121570w(TAG, "modifyGroupRemark--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "modifyGroupRemark -- groupId = " + str + ", remark = " + str2);
        ContentValues contentValues = new ContentValues();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        contentValues.put("remark", str2);
        return this.mChatDao.updateChatInfo(str, contentValues);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long modifyGroupName(String str, String str2) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str) || str2.length() > 30) {
            RKCloudLog.m121570w(TAG, "modifyGroupName--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "modifyGroupName -- groupId = " + str + ", name = " + str2);
        ContentValues contentValues = new ContentValues();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        contentValues.put("name", str2);
        return this.mChatDao.updateChatInfo(str, contentValues);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryLocalChatMsgs(String str, long j11) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (TextUtils.isEmpty(str) || j11 <= 0) {
            RKCloudLog.m121570w(TAG, "queryLocalChatMsgs--param is error.");
            return new ArrayList();
        }
        String str2 = TAG;
        RKCloudLog.m121568i(str2, "queryLocalChatMsgs -- chatId = " + str + ", minMsgCreasingId = " + j11);
        String lowerCase = str.toLowerCase(Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<RKCloudChatBaseMessage> listQueryMsgsInChat = this.mChatDao.queryMsgsInChat(lowerCase, j11);
        RKCloudLog.m121565d(str2, String.format("queryLocalChatMsgs--minMsgId=%d, time=%dms", Long.valueOf(j11), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return updateDowningOrSendingMsg(listQueryMsgsInChat);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl$28 */
    public static /* synthetic */ class C3004128 {

        /* renamed from: $SwitchMap$com$rongkecloud$chat$RKCloudChatBaseMessage$MSG_STATUS */
        static final /* synthetic */ int[] f113877x9f0d5488;

        static {
            int[] iArr = new int[RKCloudChatBaseMessage.MSG_STATUS.values().length];
            f113877x9f0d5488 = iArr;
            try {
                iArr[RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113877x9f0d5488[RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static RKCloudChatMessageManagerImpl getInstance() {
        String str = TAG;
        RKCloudLog.m121568i(str, "getInstance --sdk version = 2.0.2");
        if (RKCloud.getContext() == null) {
            RKCloudLog.m121570w(str, "getInstance--context forbid to null.");
            return null;
        }
        if (mInstance == null) {
            mInstance = new RKCloudChatMessageManagerImpl();
        }
        return mInstance;
    }

    private void realSendMsg(final RKCloudChatBaseMessage rKCloudChatBaseMessage, boolean z11, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str = TAG;
        RKCloudLog.m121565d(str, "realSendMsg--begin");
        Request request = null;
        if ((rKCloudChatBaseMessage instanceof TipMessage) || (rKCloudChatBaseMessage instanceof LocalMessage)) {
            rKCloudChatRequestCallBack.onFailed(2004, null);
            RKCloudLog.m121570w(str, "sendChatMsg--end, reason:unsupport type of send msg.");
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(rKCloudChatBaseMessage.mChatId);
        final String chatType = rKCloudChatBaseChatQueryChatBaseInfo == null ? SingleChat.CHAT_TYPE : rKCloudChatBaseChatQueryChatBaseInfo.getChatType();
        if (z11) {
            rKCloudChatBaseMessage.mMsgTime = System.currentTimeMillis() / 1000;
            RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
            rKCloudChatBaseMessage.mStatus = msg_status;
            updateChatMsgStatus(rKCloudChatBaseMessage.mMsgSerialNum, msg_status, true);
        } else {
            this.mChatDao.addChatMsg(chatType, rKCloudChatBaseMessage);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (SingleChat.CHAT_TYPE.equals(chatType)) {
            if ((rKCloudChatBaseMessage instanceof TextMessage) || (rKCloudChatBaseMessage instanceof CustomMessage)) {
                request = new Request(ChatHttpType.SEND_MESSAGE, RKCloud.getAPIHost(), ChatHttpApi.SEND_MESSAGE_URL);
            } else if ((rKCloudChatBaseMessage instanceof ImageMessage) || (rKCloudChatBaseMessage instanceof AudioMessage) || (rKCloudChatBaseMessage instanceof VideoMessage) || (rKCloudChatBaseMessage instanceof FileMessage)) {
                request = new Request(ChatHttpType.SEND_MMS, RKCloud.getAPIHost(), ChatHttpApi.SEND_MMS_URL);
            }
        } else if (GroupChat.CHAT_TYPE.equals(chatType)) {
            if ((rKCloudChatBaseMessage instanceof TextMessage) || (rKCloudChatBaseMessage instanceof CustomMessage)) {
                request = new Request(ChatHttpType.SEND_GROUP_MESSAGE, RKCloud.getAPIHost(), ChatHttpApi.SEND_GROUP_MESSAGE_URL);
            } else if ((rKCloudChatBaseMessage instanceof ImageMessage) || (rKCloudChatBaseMessage instanceof AudioMessage) || (rKCloudChatBaseMessage instanceof VideoMessage) || (rKCloudChatBaseMessage instanceof FileMessage)) {
                request = new Request(ChatHttpType.SEND_GROUP_MMS, RKCloud.getAPIHost(), ChatHttpApi.SEND_GROUP_MMS_URL);
            }
        }
        request.params = new HashMap<>();
        request.files = new HashMap<>();
        String strNotificationDisplayName = RKCloud.notificationDisplayName();
        HashMap<String, String> map = request.params;
        if (TextUtils.isEmpty(strNotificationDisplayName)) {
            strNotificationDisplayName = "";
        }
        map.put("srcname", strNotificationDisplayName);
        if (GroupChat.CHAT_TYPE.equals(chatType)) {
            request.params.put(C35197k.f132975C, rKCloudChatBaseMessage.mChatId);
            if (rKCloudChatBaseMessage instanceof TextMessage) {
                request.params.put("remind", ((TextMessage) rKCloudChatBaseMessage).getAtUser());
            }
        } else {
            request.params.put("dest", rKCloudChatBaseMessage.mChatId);
        }
        request.params.put("mime", rKCloudChatBaseMessage.getType().toLowerCase(Locale.US));
        request.params.put("id", rKCloudChatBaseMessage.mMsgSerialNum);
        request.params.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, TextUtils.isEmpty(rKCloudChatBaseMessage.mExtension) ? "" : rKCloudChatBaseMessage.mExtension);
        request.params.put("msgsum", TextUtils.isEmpty(rKCloudChatBaseMessage.getmMsgSummary()) ? "" : rKCloudChatBaseMessage.getmMsgSummary());
        if ((rKCloudChatBaseMessage instanceof TextMessage) || (rKCloudChatBaseMessage instanceof CustomMessage)) {
            request.params.put("text", rKCloudChatBaseMessage.mContent);
        }
        if ((rKCloudChatBaseMessage instanceof ImageMessage) || (rKCloudChatBaseMessage instanceof AudioMessage) || (rKCloudChatBaseMessage instanceof FileMessage)) {
            request.params.put("filename", rKCloudChatBaseMessage.mFileName);
            request.params.put("size", String.valueOf(rKCloudChatBaseMessage.mFileSize));
            request.files.put("file", new File(rKCloudChatBaseMessage.mFilePath));
        } else if (rKCloudChatBaseMessage instanceof VideoMessage) {
            request.params.put("filename", rKCloudChatBaseMessage.mFileName);
            request.params.put("size", String.valueOf(rKCloudChatBaseMessage.mFileSize));
            request.files.put("file", new File(rKCloudChatBaseMessage.mFilePath));
            request.files.put(C12045c.f41447j, new File(rKCloudChatBaseMessage.mThumbPath));
        }
        if ((rKCloudChatBaseMessage instanceof AudioMessage) || (rKCloudChatBaseMessage instanceof VideoMessage)) {
            request.params.put("duration", String.valueOf(rKCloudChatBaseMessage.mDuration));
        }
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.5
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
                RKCloudChatRequestCallBack rKCloudChatRequestCallBack2 = rKCloudChatRequestCallBack;
                int i11 = progress.value;
                if (i11 >= 100) {
                    i11 = 99;
                }
                rKCloudChatRequestCallBack2.onProgress(i11);
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "realSendMsg()--onThreadResponse--opCode=" + result.getResultCode());
                if (1006 == result.getResultCode()) {
                    if (SingleChat.CHAT_TYPE.equals(chatType)) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessage.mChatId);
                        rKCloudChatRequestCallBack.onFailed(5, null);
                        return;
                    }
                } else {
                    if (3006 == result.getResultCode()) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessage.mChatId);
                        rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                        return;
                    }
                    if (3004 == result.getResultCode()) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessage.mChatId);
                        rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    if (result.getResultCode() == 0) {
                        try {
                            contentValues.put("file_id", Long.valueOf(new JSONObject(result.getJsonResult()).optLong("fileid", 0L)));
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                        contentValues.put("status", RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDED.name());
                    } else {
                        contentValues.put("status", RKCloudChatBaseMessage.MSG_STATUS.SEND_FAILED.name());
                    }
                    RKCloudChatMessageManagerImpl.this.mChatDao.updateChatMsg(rKCloudChatBaseMessage.mMsgSerialNum, contentValues);
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 2001) {
                            if (resultCode != 9999) {
                                i11 = 1;
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = 2003;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("realSendMsg--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str, "realSendMsg--end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncGroupUsers(final String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "syncGroupUsers--begin");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_GROUP_USERS, RKCloud.getAPIHost(), ChatHttpApi.GET_GROUP_USERS_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.16
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "syncGroupUsers--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    if (!RKCloudChatMessageManagerImpl.this.mChatDao.isExistGroupChat(str)) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(result.getJsonResult()).optJSONArray("result");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i11 = 0; i11 < length; i11++) {
                                arrayList.add(jSONArrayOptJSONArray.getString(i11));
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    if (arrayList.size() > 0) {
                        if (arrayList.contains(RKCloud.getUserName())) {
                            arrayList.remove(RKCloud.getUserName());
                        }
                        if (RKCloudChatMessageManagerImpl.this.mChatDao.syncGroupUsers(str, arrayList) > 0) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(ChatTableChats.USERS_LAST_SYNCTIME, Long.valueOf(System.currentTimeMillis()));
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(str, contentValues);
                            RKCloudChatGroupCallBack rKCloudChatGroupCallBack = RKCloudChatMessageManagerImpl.this.mGroupListener;
                            if (rKCloudChatGroupCallBack != null) {
                                rKCloudChatGroupCallBack.onGroupInfoChanged(str);
                                RKCloudChatMessageManagerImpl.this.mGroupListener.onGroupInfoChanged(str, 6);
                                RKCloudChatMessageManagerImpl.this.mGroupListener.onGroupUsersChanged(str);
                            }
                        }
                    }
                } else if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    RKCloudChatGroupCallBack rKCloudChatGroupCallBack2 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                    if (rKCloudChatGroupCallBack2 != null) {
                        rKCloudChatGroupCallBack2.onGroupRemoved(str, 0);
                    }
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("syncGroupUsers--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "syncGroupUsers--end");
    }

    private long updateMsg(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack;
        long jUpdateChatMsg = this.mChatDao.updateChatMsg(rKCloudChatBaseMessage);
        if (jUpdateChatMsg > 0 && (rKCloudChatReceivedMsgCallBack = this.mReceivedMsgListener) != null) {
            rKCloudChatReceivedMsgCallBack.onMsgHasChanged(rKCloudChatBaseMessage.getMsgSerialNum());
        }
        return jUpdateChatMsg;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void applyGroup(List<String> list, final String str, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "applyGroup--begin");
        if (list == null || list.size() < 2 || TextUtils.isEmpty(str) || str.length() > 30 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "applyGroup--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        if (list.size() >= getMaxNumOfGroupUsers()) {
            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NUMBER_EXCEED_LIMIT, null);
            RKCloudLog.m121570w(str2, "applyGroup--end, reason:users count beyond.");
            return;
        }
        final ArrayList arrayList = new ArrayList(list.size());
        for (String str3 : list) {
            if (TextUtils.isEmpty(str3)) {
                rKCloudChatRequestCallBack.onFailed(3, null);
            }
            String lowerCase = str3.trim().toLowerCase(Locale.US);
            if (lowerCase.length() <= 0 || lowerCase.length() > 50) {
                rKCloudChatRequestCallBack.onFailed(3, null);
                RKCloudLog.m121570w(TAG, "applyGroup--end, reason:accounts is empty or repeat, or contain yourself account.");
                return;
            } else if (lowerCase.equals(RKCloud.getUserName()) || arrayList.contains(lowerCase)) {
                RKCloudLog.m121570w(TAG, "applyGroup--userName not add members account = " + lowerCase);
            } else {
                arrayList.add(lowerCase);
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.APPLY_GROUP, RKCloud.getAPIHost(), ChatHttpApi.APPLY_GROUP_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("gname", str);
        request.params.put(C2964q.f3067f, ChatUtils.joinStrings(arrayList));
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.18
            /* JADX WARN: Removed duplicated region for block: B:15:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
            @Override // com.rongkecloud.sdkbase.HttpCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onThreadResponse(Result result) {
                String strOptString;
                JSONObject jSONObject;
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "applyGroup--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    try {
                        jSONObject = new JSONObject(result.getJsonResult());
                        strOptString = jSONObject.optString(C35197k.f132975C, "");
                    } catch (JSONException e11) {
                        e = e11;
                        strOptString = null;
                    }
                    try {
                        GroupChat groupChat = new GroupChat();
                        groupChat.mChatId = strOptString;
                        groupChat.mCreater = RKCloud.getUserName();
                        groupChat.mChatName = str;
                        groupChat.mCreatedTime = System.currentTimeMillis();
                        groupChat.mRemindStatus = 1;
                        groupChat.mInviteAuth = jSONObject.optInt(C10256w.f34845x, 1);
                        groupChat.mInfoLastSyncTime = System.currentTimeMillis();
                        groupChat.mUserLastSyncTime = System.currentTimeMillis();
                        groupChat.mTotalUsersCount = jSONObject.optInt("total", 0);
                        RKCloudChatBaseMessage rKCloudChatBaseMessageCreateJoinEventMsg = RKCloudChatMessageManagerImpl.this.createJoinEventMsg(strOptString, RKCloud.getUserName(), arrayList, System.currentTimeMillis() / 1000);
                        RKCloudChatMessageManagerImpl.this.mChatDao.addChatMsg(GroupChat.CHAT_TYPE, rKCloudChatBaseMessageCreateJoinEventMsg);
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatSl(strOptString, -1L);
                        groupChat.mLastMsgId = 0L;
                        groupChat.mLastMsgCreatedTime = rKCloudChatBaseMessageCreateJoinEventMsg.mCreatedTime;
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(groupChat);
                        RKCloudChatMessageManagerImpl.this.mChatDao.syncGroupUsers(strOptString, arrayList);
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatLastMsgInfo(strOptString);
                    } catch (JSONException e12) {
                        e = e12;
                        e.printStackTrace();
                        if (result.getResultCode() != 0) {
                        }
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("applyGroup--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    }
                } else {
                    strOptString = null;
                }
                if (result.getResultCode() != 0) {
                    rKCloudChatRequestCallBack.onSuccess(strOptString);
                } else if (3003 == result.getResultCode()) {
                    try {
                        rKCloudChatRequestCallBack.onFailed(5, new JSONObject(result.getJsonResult()).optString("fail", ""));
                    } catch (JSONException e13) {
                        e13.printStackTrace();
                    }
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 9999) {
                            if (resultCode != 3001) {
                                if (resultCode != 3002) {
                                    i11 = 1;
                                } else {
                                    i11 = RKCloudChatErrorCode.CHAT_GROUP_COUNT_EXCEED_LIMIT;
                                }
                            } else {
                                i11 = RKCloudChatErrorCode.CHAT_GROUP_USER_NUMBER_EXCEED_LIMIT;
                            }
                        } else {
                            i11 = 3;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("applyGroup--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(TAG, "applyGroup--end");
    }

    public RKCloudChatBaseMessage buildReceivedGMG(GMG gmg) {
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildReceivedMsg = null;
        if (gmg == null) {
            return null;
        }
        if ("TEXT".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = TextMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.content, gmg.atUser, gmg.time);
        } else if ("IMAGE".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = ImageMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.fileId, gmg.fileName, gmg.fileSize, gmg.time, gmg.imgWidth, gmg.imgHeight);
        } else if ("AUDIO".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = AudioMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.fileId, gmg.fileName, gmg.fileSize, gmg.duration, gmg.time);
        } else if ("VIDEO".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = VideoMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.fileId, gmg.thumbFileId, gmg.fileName, gmg.fileSize, gmg.duration, gmg.time);
        } else if ("FILE".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = FileMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.fileId, gmg.fileName, gmg.fileSize, gmg.time);
        } else if ("CUSTOM".equals(gmg.msgType)) {
            rKCloudChatBaseMessageBuildReceivedMsg = CustomMessage.buildReceivedMsg(gmg.groupId, gmg.sender, gmg.msgSerialNum, gmg.content, gmg.time);
        }
        if (rKCloudChatBaseMessageBuildReceivedMsg != null) {
            rKCloudChatBaseMessageBuildReceivedMsg.f113878sl = gmg.f113874sl;
            rKCloudChatBaseMessageBuildReceivedMsg.mChatType = GroupChat.CHAT_TYPE;
            rKCloudChatBaseMessageBuildReceivedMsg.mCreatedTime = System.currentTimeMillis();
            rKCloudChatBaseMessageBuildReceivedMsg.mExtension = gmg.extension;
            rKCloudChatBaseMessageBuildReceivedMsg.setmMsgSummary(gmg.msgSummary);
        }
        return rKCloudChatBaseMessageBuildReceivedMsg;
    }

    public RKCloudChatBaseMessage buildReceivedMMS(MMS mms) {
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildReceivedMsg = null;
        if (mms == null) {
            return null;
        }
        if ("TEXT".equals(mms.msgType)) {
            String str = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = TextMessage.buildReceivedMsg(str, str, mms.msgSerialNum, mms.content, "", mms.time);
        } else if ("IMAGE".equals(mms.msgType)) {
            String str2 = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = ImageMessage.buildReceivedMsg(str2, str2, mms.msgSerialNum, mms.fileId, mms.fileName, mms.fileSize, mms.time, mms.imgWidth, mms.imgHeight);
        } else if ("AUDIO".equals(mms.msgType)) {
            String str3 = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = AudioMessage.buildReceivedMsg(str3, str3, mms.msgSerialNum, mms.fileId, mms.fileName, mms.fileSize, mms.duration, mms.time);
        } else if ("VIDEO".equals(mms.msgType)) {
            String str4 = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = VideoMessage.buildReceivedMsg(str4, str4, mms.msgSerialNum, mms.fileId, mms.thumbFileId, mms.fileName, mms.fileSize, mms.duration, mms.time);
        } else if ("FILE".equals(mms.msgType)) {
            String str5 = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = FileMessage.buildReceivedMsg(str5, str5, mms.msgSerialNum, mms.fileId, mms.fileName, mms.fileSize, mms.time);
        } else if ("CUSTOM".equals(mms.msgType)) {
            String str6 = mms.sender;
            rKCloudChatBaseMessageBuildReceivedMsg = CustomMessage.buildReceivedMsg(str6, str6, mms.msgSerialNum, mms.content, mms.time);
        }
        if (rKCloudChatBaseMessageBuildReceivedMsg != null) {
            if (mms.sender.equals(RKCloud.getUserName())) {
                rKCloudChatBaseMessageBuildReceivedMsg.mChatId = mms.dest;
                rKCloudChatBaseMessageBuildReceivedMsg.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                rKCloudChatBaseMessageBuildReceivedMsg.setStatus(RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDED);
            }
            rKCloudChatBaseMessageBuildReceivedMsg.f113878sl = mms.f113874sl;
            rKCloudChatBaseMessageBuildReceivedMsg.mChatType = SingleChat.CHAT_TYPE;
            rKCloudChatBaseMessageBuildReceivedMsg.mCreatedTime = System.currentTimeMillis();
            rKCloudChatBaseMessageBuildReceivedMsg.mExtension = mms.extension;
            rKCloudChatBaseMessageBuildReceivedMsg.setmMsgSummary(mms.msgSummary);
        }
        return rKCloudChatBaseMessageBuildReceivedMsg;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void clearOtherPlatformNewMMSCounts(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "clearOtherPlatformNewMMSCounts--begin");
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121565d(str2, "clearOtherPlatformNewMMSCounts--end, reason:some params is null.");
            return;
        }
        if (RKCloud.isSDKInitSuccess()) {
            if (this.mChatDao.queryChatBaseInfo(str) == null) {
                RKCloudLog.m121565d(str2, "clearOtherPlatformNewMMSCounts--end, reason:msgobj not exist");
                return;
            }
            final ODR odr = new ODR();
            odr.chatId = str;
            Request request = new Request(ChatHttpType.PUSH_MESSAGE, RKCloud.getAPIHost(), "/3.0/pushMessage.do");
            request.method = Request.Method.POST;
            HashMap<String, String> map = new HashMap<>();
            map.put("dest", RKCloud.getUserName());
            map.put("text", odr.getJson());
            map.put("type", odr.getType());
            request.params = map;
            request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.10
                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadResponse(Result result) {
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("clearOtherPlatformNewMMSCounts--result=%s, json=%s", Integer.valueOf(result.getResultCode()), odr.getJson()));
                }

                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadProgress(Progress progress) {
                }
            };
            this.httpCacheSend.sendRequest(request);
        }
    }

    public RKCloudChatBaseMessage createJoinEventMsg(String str, String str2, List<String> list, long j11) {
        HashMap map = new HashMap();
        if (this.mContactListener != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            arrayList.addAll(list);
            Map<String, String> contactNames = this.mContactListener.getContactNames(arrayList);
            if (contactNames != null && contactNames.size() > 0) {
                for (String str3 : contactNames.keySet()) {
                    map.put(str3.toLowerCase(Locale.US), contactNames.get(str3));
                }
            }
        }
        String userName = RKCloud.getUserName();
        StringBuffer stringBuffer = new StringBuffer();
        if (str2.equalsIgnoreCase(userName)) {
            stringBuffer.append("您邀请 ");
            stringBuffer.append(ChatUtils.assembleContactNames(list, map));
            stringBuffer.append(" 加入了群聊");
        } else if (list.contains(userName)) {
            list.remove(userName);
            stringBuffer.append(ChatUtils.getContactName(str2, map));
            stringBuffer.append(" 邀请您");
            if (list.size() > 0) {
                stringBuffer.append(",");
                stringBuffer.append(ChatUtils.assembleContactNames(list, map));
            }
            stringBuffer.append(" 加入了群聊");
        } else {
            stringBuffer.append(ChatUtils.getContactName(str2, map));
            stringBuffer.append(" 邀请 ");
            stringBuffer.append(ChatUtils.assembleContactNames(list, map));
            stringBuffer.append(" 加入了群聊");
        }
        TipMessage tipMessageBuildMsg = TipMessage.buildMsg(str, stringBuffer.toString(), j11);
        tipMessageBuildMsg.mExtension = TipMessage.FLAG_JOIN_GROUP;
        return tipMessageBuildMsg;
    }

    public RKCloudChatBaseMessage createLeaveEventMsg(int i11, String str, String str2, long j11) {
        RKCloudChatContactCallBack rKCloudChatContactCallBack = this.mContactListener;
        String contactName = rKCloudChatContactCallBack != null ? rKCloudChatContactCallBack.getContactName(str2) : null;
        String str3 = i11 == 2 ? " 被请出群" : " 退出群聊";
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(contactName)) {
            str2 = contactName;
        }
        sb2.append(str2);
        sb2.append(str3);
        TipMessage tipMessageBuildMsg = TipMessage.buildMsg(str, sb2.toString(), j11);
        tipMessageBuildMsg.mExtension = i11 == 2 ? TipMessage.FLAG_PASSIVE_LEAVE_GROUP : TipMessage.FLAG_ATIVE_LEAVE_GROUP;
        return tipMessageBuildMsg;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0088 A[PHI: r11
  0x0088: PHI (r11v4 com.rongkecloud.chat.RKCloudChatBaseMessage$MSG_STATUS) = 
  (r11v3 com.rongkecloud.chat.RKCloudChatBaseMessage$MSG_STATUS)
  (r11v6 com.rongkecloud.chat.RKCloudChatBaseMessage$MSG_STATUS)
 binds: [B:39:0x0092, B:34:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void downMediaFile(String str, RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        RKCloudChatBaseMessage.MSG_STATUS msg_status;
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "downMediaFile--begin");
        if (TextUtils.isEmpty(str) || str.length() > 100 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "downMediaFile--end, reason:some params is null.");
            return;
        }
        RKCloudChatBaseMessage.MSG_STATUS msg_status2 = null;
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        long jLongValue = this.mDownMedaiMsgs.containsKey(str) ? this.mDownMedaiMsgs.get(str).longValue() : 0L;
        if (jLongValue > 0 && System.currentTimeMillis() - jLongValue < 120000) {
            rKCloudChatRequestCallBack.onFailed(10, null);
            return;
        }
        this.mDownMedaiMsgs.remove(str);
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = TextUtils.isEmpty(str) ? null : this.mChatDao.queryChatMsg(str);
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            rKCloudChatRequestCallBack.onFailed(2001, null);
            RKCloudLog.m121570w(str2, "downMediaFile--end, reason:mms is not exist.");
            return;
        }
        if (realDownMediaMMS(rKCloudChatBaseMessageQueryChatMsg, false, rKCloudChatRequestCallBack) > 0) {
            RKCloudChatBaseMessage.MSG_STATUS msg_status3 = RKCloudChatBaseMessage.MSG_STATUS.READED;
            RKCloudChatBaseMessage.MSG_STATUS msg_status4 = rKCloudChatBaseMessageQueryChatMsg.mStatus;
            if (msg_status3 != msg_status4 && (msg_status = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNING) != msg_status4) {
                msg_status2 = msg_status;
            }
        } else {
            RKCloudChatBaseMessage.MSG_STATUS msg_status5 = RKCloudChatBaseMessage.MSG_STATUS.READED;
            RKCloudChatBaseMessage.MSG_STATUS msg_status6 = rKCloudChatBaseMessageQueryChatMsg.mStatus;
            if (msg_status5 != msg_status6 && (msg_status = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNFAILED) != msg_status6) {
            }
        }
        if (msg_status2 != null) {
            updateChatMsgStatus(str, msg_status2, false);
        }
        RKCloudLog.m121565d(str2, "downMediaFile--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void downThumbImage(String str, RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "downThumbImage--begin");
        if (TextUtils.isEmpty(str) || str.length() > 100 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "downThumbImage--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        long jLongValue = this.mDownThumbMsgs.containsKey(str) ? this.mDownThumbMsgs.get(str).longValue() : 0L;
        if (jLongValue > 0 && System.currentTimeMillis() - jLongValue < 120000) {
            rKCloudChatRequestCallBack.onFailed(10, null);
            return;
        }
        this.mDownThumbMsgs.remove(str);
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = TextUtils.isEmpty(str) ? null : this.mChatDao.queryChatMsg(str);
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            rKCloudChatRequestCallBack.onFailed(2001, null);
            RKCloudLog.m121570w(str2, "downThumbImage--end, reason:mms is not exist.");
        } else {
            realDownMediaMMS(rKCloudChatBaseMessageQueryChatMsg, true, rKCloudChatRequestCallBack);
            RKCloudLog.m121565d(str2, "downThumbImage--end");
        }
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void forwardChatMsg(String str, String str2, RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "forwardChatMsg--begin");
        if (TextUtils.isEmpty(str) || str.length() > 100 || TextUtils.isEmpty(str2) || str2.length() > 50 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str3, "forwardChatMsg--end, reason:some params is null.");
            return;
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsg = null;
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            RKCloudLog.m121565d(str3, "forwardChatMsg--end");
            return;
        }
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(str);
        if (rKCloudChatBaseMessageQueryChatMsg == null || (rKCloudChatBaseMessageQueryChatMsg instanceof TipMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof LocalMessage)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "forwardChatMsg--end, reason:param is error.");
            return;
        }
        boolean z11 = rKCloudChatBaseMessageQueryChatMsg instanceof ImageMessage;
        if ((z11 || (rKCloudChatBaseMessageQueryChatMsg instanceof AudioMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof VideoMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof FileMessage)) && !new File(rKCloudChatBaseMessageQueryChatMsg.mFilePath).exists()) {
            rKCloudChatRequestCallBack.onFailed(2001, null);
            RKCloudLog.m121570w(str3, "forwardChatMsg--end, reason:msg's media file has not exist.");
            return;
        }
        if (rKCloudChatBaseMessageQueryChatMsg instanceof TextMessage) {
            rKCloudChatBaseMessageBuildMsg = TextMessage.buildMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mContent);
        } else if (z11) {
            rKCloudChatBaseMessageBuildMsg = ImageMessage.buildForwardMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mFilePath);
        } else if (rKCloudChatBaseMessageQueryChatMsg instanceof AudioMessage) {
            rKCloudChatBaseMessageBuildMsg = AudioMessage.buildForwardMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mFilePath);
        } else if (rKCloudChatBaseMessageQueryChatMsg instanceof VideoMessage) {
            rKCloudChatBaseMessageBuildMsg = VideoMessage.buildForwardMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mFilePath);
        } else if (rKCloudChatBaseMessageQueryChatMsg instanceof FileMessage) {
            rKCloudChatBaseMessageBuildMsg = FileMessage.buildForwardMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mFilePath);
        } else if (rKCloudChatBaseMessageQueryChatMsg instanceof CustomMessage) {
            rKCloudChatBaseMessageBuildMsg = CustomMessage.buildMsg(lowerCase, rKCloudChatBaseMessageQueryChatMsg.mContent);
        }
        if (rKCloudChatBaseMessageBuildMsg != null) {
            rKCloudChatBaseMessageBuildMsg.mExtension = rKCloudChatBaseMessageQueryChatMsg.mExtension;
            rKCloudChatBaseMessageBuildMsg.mFileName = rKCloudChatBaseMessageQueryChatMsg.mFileName;
            realSendMsg(rKCloudChatBaseMessageBuildMsg, false, rKCloudChatRequestCallBack);
        }
        RKCloudLog.m121565d(str3, "forwardChatMsg--end");
    }

    public void getAllGroupsInfoReTry() {
        int i11 = this.mGetAllGroupsInfoCount + 1;
        this.mGetAllGroupsInfoCount = i11;
        if (i11 <= 10) {
            long j11 = i11 % 4 == 0 ? 20000L : (i11 % 4) * 5000;
            Timer timer = this.mGetAllGroupInfoTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.mGetAllGroupInfoTimer = null;
            Timer timer2 = new Timer();
            this.mGetAllGroupInfoTimer = timer2;
            timer2.schedule(new TimerTask() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.13
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    RKCloudChatMessageManagerImpl.this.getAllGroupInfos();
                }
            }, j11);
        }
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getExtensionMaxLength() {
        return 1024;
    }

    public void getMsgRemind() {
        String str = TAG;
        RKCloudLog.m121565d(str, "getMsgRemind--begin");
        if (!RKCloud.isSDKInitSuccess()) {
            RKCloudLog.m121565d(str, "getMsgRemind--end");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_MSG_REMIND, RKCloud.getAPIHost(), ChatHttpApi.GET_MSG_REMIND_URL);
        request.params = new HashMap<>();
        request.files = new HashMap<>();
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.3
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "getMsgRemind()--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(result.getJsonResult()).getJSONObject("result");
                        RKCloudChatConfigManager rKCloudChatConfigManager = RKCloudChatMessageManagerImpl.this.mConfig;
                        if (1 == jSONObject.optInt("notifytype", 1)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        rKCloudChatConfigManager.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_SHOW_IN_NOTIFICATIONBAR, z11);
                        RKCloudChatConfigManager rKCloudChatConfigManager2 = RKCloudChatMessageManagerImpl.this.mConfig;
                        if (1 == jSONObject.optInt("soundtype", 1)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        rKCloudChatConfigManager2.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND, z12);
                        RKCloudChatConfigManager rKCloudChatConfigManager3 = RKCloudChatMessageManagerImpl.this.mConfig;
                        if (1 == jSONObject.optInt("vibra", 1)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        rKCloudChatConfigManager3.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_VIBRATION, z13);
                        RKCloudChatConfigManager rKCloudChatConfigManager4 = RKCloudChatMessageManagerImpl.this.mConfig;
                        if (1 == jSONObject.optInt("msgsumtype", 1)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        rKCloudChatConfigManager4.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_MSGCONTENT, z14);
                        RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindString(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND_URI, jSONObject.optString("soundname"));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    Timer timer = RKCloudChatMessageManagerImpl.this.mGetMsgRemindTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    RKCloudChatMessageManagerImpl.this.mGetMsgRemindTimer = null;
                } else {
                    RKCloudChatMessageManagerImpl.this.getMsgRemindReTry();
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("getMsgRemind--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str, "getMsgRemind--end");
    }

    public void getMsgRemindReTry() {
        int i11 = this.mGetMsgRemindCount + 1;
        this.mGetMsgRemindCount = i11;
        if (i11 <= 10) {
            long j11 = i11 % 4 == 0 ? 20000L : (i11 % 4) * 5000;
            Timer timer = this.mGetMsgRemindTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.mGetMsgRemindTimer = null;
            Timer timer2 = new Timer();
            this.mGetMsgRemindTimer = timer2;
            timer2.schedule(new TimerTask() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    RKCloudChatMessageManagerImpl.this.getMsgRemind();
                }
            }, j11);
        }
    }

    public void getMyGroupsInfo() {
        String str = TAG;
        RKCloudLog.m121565d(str, "getMyGroupsInfo--begin");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_MY_GROUPS, RKCloud.getAPIHost(), ChatHttpApi.GET_MY_GROUPS_URL);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.14
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "getMyGroupsInfo--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    ArrayList arrayList = null;
                    try {
                        JSONArray jSONArray = new JSONObject(result.getJsonResult()).getJSONArray("result");
                        int length = jSONArray.length();
                        if (length > 0) {
                            ArrayList arrayList2 = new ArrayList(length);
                            for (int i11 = 0; i11 < length; i11++) {
                                try {
                                    JSONObject jSONObject = new JSONObject(jSONArray.get(i11).toString());
                                    GroupChat groupChat = new GroupChat();
                                    groupChat.mChatId = jSONObject.optString(C35197k.f132975C, "");
                                    groupChat.mChatName = jSONObject.optString("gname", "");
                                    groupChat.mCreater = jSONObject.optString("owner", "");
                                    groupChat.mCreatedTime = jSONObject.has(CozeBaseRequester.f17200k) ? jSONObject.getLong(CozeBaseRequester.f17200k) * 1000 : System.currentTimeMillis();
                                    groupChat.mTotalUsersCount = jSONObject.optInt("total", 0);
                                    groupChat.mInviteAuth = jSONObject.optInt(C10256w.f34845x, 1);
                                    groupChat.mInfoLastSyncTime = System.currentTimeMillis();
                                    groupChat.mRemindStatus = 1;
                                    arrayList2.add(groupChat);
                                } catch (Exception e11) {
                                    e = e11;
                                    arrayList = arrayList2;
                                    RKCloudLog.m121570w(RKCloudChatMessageManagerImpl.TAG, "getMyGroupsInfo--onThreadResponse--error info=" + e.getMessage());
                                    e.getStackTrace();
                                    RKCloudChatMessageManagerImpl.this.mChatDao.batchAddGroups(arrayList);
                                    RKCloudChatMessageManagerImpl.this.mConfig.setSyncMyGroupsLastTime();
                                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("getMyGroupsInfo--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                                }
                            }
                            arrayList = arrayList2;
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                    RKCloudChatMessageManagerImpl.this.mChatDao.batchAddGroups(arrayList);
                    RKCloudChatMessageManagerImpl.this.mConfig.setSyncMyGroupsLastTime();
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("getMyGroupsInfo--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str, "getMyGroupsInfo--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getTextMaxLength() {
        return 1024;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void inviteUsers(final String str, List<String> list, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "inviteUsers--begin");
        if (TextUtils.isEmpty(str) || list == null || list.size() == 0 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "inviteUsers--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        final ArrayList arrayList = new ArrayList(list.size());
        for (String str3 : list) {
            if (TextUtils.isEmpty(str3)) {
                rKCloudChatRequestCallBack.onFailed(3, null);
            }
            String lowerCase = str3.trim().toLowerCase(Locale.US);
            if (lowerCase.length() <= 0 || lowerCase.length() > 50) {
                rKCloudChatRequestCallBack.onFailed(3, null);
                RKCloudLog.m121570w(TAG, "applyGroup--end, reason:accounts is empty or repeat, or contain yourself account.");
                return;
            }
            if (lowerCase.equals(RKCloud.getUserName())) {
                rKCloudChatRequestCallBack.onFailed(2006, null);
                RKCloudLog.m121570w(TAG, "applyGroup--userName not add members account = " + lowerCase);
                return;
            }
            if (arrayList.contains(lowerCase)) {
                RKCloudLog.m121570w(TAG, "applyGroup--userName not add members account = " + lowerCase);
            } else {
                arrayList.add(lowerCase);
            }
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null || !(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(TAG, "inviteUsers--end, reason:some params are error.");
            return;
        }
        if (list.size() + rKCloudChatBaseChatQueryChatBaseInfo.mTotalUsersCount > getMaxNumOfGroupUsers()) {
            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NUMBER_EXCEED_LIMIT, null);
            RKCloudLog.m121570w(TAG, "inviteUsers--end, reason:users count beyond.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.INVITE_USERS_TO_GROUP, RKCloud.getAPIHost(), ChatHttpApi.INVITE_USERS_TO_GROUP_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.params.put(C2964q.f3067f, ChatUtils.joinStrings(arrayList));
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.22
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudChatBaseMessage rKCloudChatBaseMessageCreateJoinEventMsg;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "inviteUsers--onThreadResponse--opCode=" + result.getResultCode());
                if (3006 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                    return;
                }
                if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                    return;
                }
                if (result.getResultCode() == 0) {
                    if (RKCloudChatMessageManagerImpl.this.mChatDao.addGroupUsers(str, arrayList) > 0 && (rKCloudChatBaseMessageCreateJoinEventMsg = RKCloudChatMessageManagerImpl.this.createJoinEventMsg(str, RKCloud.getUserName(), arrayList, System.currentTimeMillis() / 1000)) != null) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.addChatMsg(GroupChat.CHAT_TYPE, rKCloudChatBaseMessageCreateJoinEventMsg);
                    }
                    try {
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateGroupUserCount(str, new JSONObject(result.getJsonResult()).optInt("total"));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                } else if (3005 == result.getResultCode()) {
                    try {
                        rKCloudChatRequestCallBack.onFailed(5, new JSONObject(result.getJsonResult()).optString("fail", ""));
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                } else if (3010 == result.getResultCode()) {
                    try {
                        rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_HAS_EXIST, new JSONObject(result.getJsonResult()).optString("fail", ""));
                    } catch (JSONException e13) {
                        e13.printStackTrace();
                    }
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 3001) {
                            if (resultCode != 3009) {
                                if (resultCode != 9999) {
                                    i11 = 1;
                                } else {
                                    i11 = 3;
                                }
                            } else {
                                i11 = RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_INVITE;
                            }
                        } else {
                            i11 = RKCloudChatErrorCode.CHAT_GROUP_USER_NUMBER_EXCEED_LIMIT;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("inviteUsers--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(TAG, "inviteUsers--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void kickUser(final String str, String str2, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "kickUser--begin");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() > 50 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str3, "kickUser--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        final String lowerCase = str2.toLowerCase(Locale.US);
        if (lowerCase.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "kickUser--end, reason:param is error.");
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null || !(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "kickUser--end, reason:group is not exist.");
            return;
        }
        if (!rKCloudChatBaseChatQueryChatBaseInfo.mCreater.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER, null);
            RKCloudLog.m121570w(str3, "kickUser--end, reason:forbidden kick operation.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.KICK_USER_FROM_GROUP, RKCloud.getAPIHost(), ChatHttpApi.KICK_USER_FROM_GROUP_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.params.put("member", lowerCase);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.24
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "kickUser--onThreadResponse--opCode=" + result.getResultCode());
                if (3006 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                    return;
                }
                if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                    return;
                }
                if (result.getResultCode() == 0) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.deleteGroupUsers(str, lowerCase);
                    RKCloudChatMessageManagerImpl.this.mChatDao.addChatMsg(GroupChat.CHAT_TYPE, RKCloudChatMessageManagerImpl.this.createLeaveEventMsg(2, str, lowerCase, System.currentTimeMillis() / 1000));
                    try {
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateGroupUserCount(str, new JSONObject(result.getJsonResult()).optInt("total"));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 3008) {
                            if (resultCode != 9999) {
                                i11 = 1;
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("kickUser--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str3, "kickUser--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void maskGroupMsgRemind(final String str, final boolean z11, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "maskGroupMsgRemind--begin");
        if (TextUtils.isEmpty(str) || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "maskGroupMsgRemind--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null || !(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str2, "maskGroupMsgRemind--end, reason:group is not exist.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.MASK_MSG_REMIND, RKCloud.getAPIHost(), ChatHttpApi.MASK_MSG_REMIND_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.params.put("mask", z11 ? "0" : "1");
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.26
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "maskGroupMsgRemind--onThreadResponse--opCode=" + result.getResultCode());
                if (3006 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                    return;
                }
                if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                    return;
                }
                if (result.getResultCode() == 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ChatTableChats.REMIND_STATUS, Integer.valueOf(z11 ? 1 : 0));
                    RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(str, contentValues);
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(str);
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 3008) {
                            if (resultCode != 9999) {
                                i11 = 1;
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("maskGroupMsgRemind--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "maskGroupMsgRemind--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void modifyGroupInviteAuth(final String str, final boolean z11, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "modifyGroupInviteAuth--begin");
        if (TextUtils.isEmpty(str) || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "modifyGroupInviteAuth--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null || !(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str2, "modifyGroupInviteAuth--end, reason:some params are error.");
            return;
        }
        if (!rKCloudChatBaseChatQueryChatBaseInfo.mCreater.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_MODIFYINVITE, null);
            RKCloudLog.m121570w(str2, "modifyGroupInviteAuth--end, reason:you are not group creater.");
            return;
        }
        if ((1 == rKCloudChatBaseChatQueryChatBaseInfo.mInviteAuth) == z11) {
            rKCloudChatRequestCallBack.onSuccess(null);
            RKCloudLog.m121570w(str2, "modifyGroupInviteAuth--end, reason:invite auth is not changed.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.MODIFY_GROUP_INVITE_AUTH, RKCloud.getAPIHost(), ChatHttpApi.MODIFY_GROUP_INVITE_AUTH_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.params.put("status", z11 ? "1" : "0");
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.21
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "modifyGroupInviteAuth--onThreadResponse--opCode=" + result.getResultCode());
                if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                    return;
                }
                if (result.getResultCode() == 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ChatTableChats.INVITE_AUTHORITY, Integer.valueOf(z11 ? 1 : 0));
                    RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(str, contentValues);
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(str);
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 3011) {
                            if (resultCode != 9999) {
                                i11 = 1;
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = RKCloudChatErrorCode.CHAT_GROUP_UNMASTER;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("modifyGroupInviteAuth--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "modifyGroupInviteAuth--end");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x018d  */
    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void queryChatMsgs(final String str, String str2, final long j11, final int i11, final RKCloudChatResult<List<RKCloudChatBaseMessage>> rKCloudChatResult) {
        long j12;
        List<RKCloudChatBaseMessage> listQueryChatMsgs;
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "queryChatMsgs chatId = " + str + ", chatType = " + str2 + ", id = " + j11 + ", limit = " + i11);
        if (rKCloudChatResult == null) {
            RKCloudLog.m121570w(str3, "queryChatMsgs listener was null.");
            return;
        }
        if (!SingleChat.CHAT_TYPE.equals(str2) && !GroupChat.CHAT_TYPE.equals(str2)) {
            RKCloudLog.m121570w(str3, "queryChatMsgs chattype error chatType = " + str2);
            rKCloudChatResult.onResult(new ArrayList());
            return;
        }
        if (!isBaseSDKInit()) {
            RKCloudLog.m121570w(str3, "queryChatMsgs user not init");
            rKCloudChatResult.onResult(new ArrayList());
            return;
        }
        if (TextUtils.isEmpty(str) || i11 <= 0 || i11 > 100) {
            RKCloudLog.m121570w(str3, "queryChatMsgs paramter error");
            rKCloudChatResult.onResult(new ArrayList());
            return;
        }
        if (!RKCloud.isSupportHistoryMessage()) {
            RKCloudLog.m121568i(str3, "queryChatMsgs not support history message.");
            List<RKCloudChatBaseMessage> listQueryChatMsgs2 = this.mChatDao.queryChatMsgs(str, j11, i11);
            Collections.reverse(listQueryChatMsgs2);
            rKCloudChatResult.onResult(listQueryChatMsgs2);
            return;
        }
        long chatSl = this.mChatDao.getChatSl(str);
        RKCloudLog.m121568i(str3, "queryChatMsgs support history message sl = " + chatSl);
        if (-1 == chatSl) {
            RKCloudLog.m121568i(str3, "queryChatMsgs support history message and history message sync finish.");
            List<RKCloudChatBaseMessage> listQueryChatMsgs3 = this.mChatDao.queryChatMsgs(str, j11, i11);
            Collections.reverse(listQueryChatMsgs3);
            rKCloudChatResult.onResult(listQueryChatMsgs3);
            return;
        }
        if (0 != chatSl) {
            List<RKCloudChatBaseMessage> listQueryChatMsgs4 = this.mChatDao.queryChatMsgs(str, j11, i11);
            if (listQueryChatMsgs4.size() > 0) {
                long minSl = getMinSl(listQueryChatMsgs4);
                long minMsgTime = getMinMsgTime(listQueryChatMsgs4);
                RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsgBySl = this.mChatDao.queryChatMsgBySl(chatSl);
                if (rKCloudChatBaseMessageQueryChatMsgBySl == null) {
                    RKCloudLog.m121570w(str3, "queryChatMsgs by sl not find message. sl = " + chatSl);
                    this.mChatDao.updateChatSl(str, 0L);
                    rKCloudChatResult.onResult(new ArrayList());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("minSl = ");
                sb2.append(minSl);
                sb2.append(", minMsgTime = ");
                sb2.append(minMsgTime);
                sb2.append(", sl = ");
                sb2.append(chatSl);
                sb2.append(", msgTime = ");
                j12 = chatSl;
                sb2.append(rKCloudChatBaseMessageQueryChatMsgBySl.getMsgTime());
                RKCloudLog.m121565d(str3, sb2.toString());
                if (minSl >= j12 && minMsgTime >= rKCloudChatBaseMessageQueryChatMsgBySl.getMsgTime() && (listQueryChatMsgs = this.mChatDao.queryChatMsgs(str, j11, i11)) != null && listQueryChatMsgs.size() >= i11) {
                    RKCloudLog.m121568i(str3, "db message is limit ok");
                    Collections.reverse(listQueryChatMsgs);
                    rKCloudChatResult.onResult(listQueryChatMsgs);
                    return;
                }
            } else {
                j12 = chatSl;
            }
        }
        Request request = new Request(ChatHttpType.QUERY_HISTORY_MESSAGE, RKCloud.getAPIHost(), ChatHttpApi.QUERY_HISTORY_MESSAGE);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("dst", str);
        request.params.put(ConfigurationName.CELLINFO_LIMIT, String.valueOf(i11));
        request.params.put("sl", String.valueOf(j12));
        request.params.put("type", SingleChat.CHAT_TYPE.equals(str2) ? "1" : "2");
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.27
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
                rKCloudChatResult.onResult(new ArrayList());
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                long j13;
                long j14;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "queryChatMsgs()--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() != 0) {
                    rKCloudChatResult.onResult(new ArrayList());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(result.getJsonResult()).getJSONObject("result");
                    JSONArray jSONArray = jSONObject.getJSONArray("msg");
                    int i12 = jSONObject.getInt("hasmsg");
                    long chatSl2 = RKCloudChatMessageManagerImpl.this.mChatDao.getChatSl(str);
                    if (jSONArray == null || jSONArray.length() <= 0) {
                        j13 = -1;
                    } else {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int length = jSONArray.length();
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "msglength = " + length);
                        int i13 = 0;
                        while (true) {
                            RKCloudChatBaseMessage rKCloudChatBaseMessageBuildReceivedGMG = null;
                            if (i13 >= length) {
                                break;
                            }
                            ChatPushMsg chatPushMsgBuild = ChatPushMsg.build(jSONArray.getJSONObject(i13).toString());
                            if (chatPushMsgBuild != null) {
                                if (MMS.TYPE.equals(chatPushMsgBuild.getType())) {
                                    rKCloudChatBaseMessageBuildReceivedGMG = RKCloudChatMessageManagerImpl.this.buildReceivedMMS((MMS) chatPushMsgBuild);
                                } else if (GMG.TYPE.equals(chatPushMsgBuild.getType())) {
                                    rKCloudChatBaseMessageBuildReceivedGMG = RKCloudChatMessageManagerImpl.this.buildReceivedGMG((GMG) chatPushMsgBuild);
                                }
                                if (rKCloudChatBaseMessageBuildReceivedGMG != null && !hashSet.contains(rKCloudChatBaseMessageBuildReceivedGMG.getMsgSerialNum())) {
                                    hashSet.add(rKCloudChatBaseMessageBuildReceivedGMG.getMsgSerialNum());
                                    if (RKCloudChatMessageManagerImpl.this.mChatDao.queryChatMsg(rKCloudChatBaseMessageBuildReceivedGMG.getMsgSerialNum()) != null) {
                                        ContentValues contentValues = new ContentValues();
                                        j14 = -1;
                                        contentValues.put(ChatTableMsgs.SYN_SL, Long.valueOf(rKCloudChatBaseMessageBuildReceivedGMG.f113878sl));
                                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatMsg(rKCloudChatBaseMessageBuildReceivedGMG.getMsgSerialNum(), contentValues);
                                    } else {
                                        j14 = -1;
                                        if (rKCloudChatBaseMessageBuildReceivedGMG.getSender().equals(RKCloud.getUserName())) {
                                            rKCloudChatBaseMessageBuildReceivedGMG.setStatus(RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDED);
                                        } else {
                                            rKCloudChatBaseMessageBuildReceivedGMG.setStatus(RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED);
                                        }
                                        rKCloudChatBaseMessageBuildReceivedGMG.mIsHistory = 1;
                                        arrayList.add(rKCloudChatBaseMessageBuildReceivedGMG);
                                    }
                                    if (("IMAGE".equals(rKCloudChatBaseMessageBuildReceivedGMG.getType()) || "VIDEO".equals(rKCloudChatBaseMessageBuildReceivedGMG.getType())) && TextUtils.isEmpty(rKCloudChatBaseMessageBuildReceivedGMG.mThumbPath) && !RKCloudChatMessageManagerImpl.this.mDownThumbMsgs.containsKey(rKCloudChatBaseMessageBuildReceivedGMG.mMsgSerialNum)) {
                                        arrayList2.add(rKCloudChatBaseMessageBuildReceivedGMG);
                                    }
                                    if (0 == chatSl2 || j14 == chatSl2) {
                                        chatSl2 = rKCloudChatBaseMessageBuildReceivedGMG.f113878sl;
                                    } else {
                                        long j15 = rKCloudChatBaseMessageBuildReceivedGMG.f113878sl;
                                        if (j15 < chatSl2) {
                                            chatSl2 = j15;
                                        }
                                    }
                                }
                            }
                            i13++;
                        }
                        j13 = -1;
                        if (arrayList.size() != 0) {
                            RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "msgList = " + arrayList);
                            if (RKCloudChatMessageManagerImpl.this.mChatDao.batchAddChatMsgsByChatId(str, arrayList) <= 0) {
                                return;
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            RKCloudChatMessageManagerImpl.this.realDownMediaMMS((RKCloudChatBaseMessage) it.next(), true, null);
                        }
                    }
                    if (i12 > 0) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatSl(str, chatSl2);
                    } else {
                        RKCloudChatMessageManagerImpl.this.mChatDao.updateChatSl(str, j13);
                    }
                    List<RKCloudChatBaseMessage> listQueryChatMsgs5 = RKCloudChatMessageManagerImpl.this.mChatDao.queryChatMsgs(str, j11, i11);
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "listsize = " + listQueryChatMsgs5.size() + ",   list = " + listQueryChatMsgs5);
                    Collections.reverse(listQueryChatMsgs5);
                    rKCloudChatResult.onResult(listQueryChatMsgs5);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        };
        RKCloud.chatRequest(request);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void queryGroupInfo(final String str, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "syncGroupInfo--begin, groupId=" + str);
        if (TextUtils.isEmpty(str) || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "syncGroupInfo--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_GROUP_INFO, RKCloud.getAPIHost(), ChatHttpApi.GET_GROUP_INFO_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.17
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack;
                RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack2;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "syncGroupInfo--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(result.getJsonResult());
                        GroupChat groupChat = new GroupChat();
                        groupChat.mChatId = str;
                        groupChat.mChatName = jSONObject.optString("gname", "");
                        groupChat.mCreater = jSONObject.optString("owner", "");
                        groupChat.mCreatedTime = jSONObject.has(CozeBaseRequester.f17200k) ? jSONObject.getLong(CozeBaseRequester.f17200k) * 1000 : System.currentTimeMillis();
                        groupChat.mTotalUsersCount = jSONObject.optInt("total", 0);
                        groupChat.mInviteAuth = jSONObject.optInt(C10256w.f34845x, 1);
                        groupChat.mInfoLastSyncTime = System.currentTimeMillis();
                        groupChat.mRemindStatus = jSONObject.optInt("mask", 0) == 0 ? 1 : 0;
                        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = RKCloudChatMessageManagerImpl.this.mChatDao.queryChatBaseInfo(str);
                        if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(groupChat);
                            if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime <= 0) {
                                RKCloudChatGroupCallBack rKCloudChatGroupCallBack = RKCloudChatMessageManagerImpl.this.mGroupListener;
                                if (rKCloudChatGroupCallBack != null) {
                                    rKCloudChatGroupCallBack.onGroupCreated(str);
                                }
                                RKCloudChatBaseMessage rKCloudChatBaseMessageQueryLastMsgInfoInGroup = RKCloudChatMessageManagerImpl.this.mChatDao.queryLastMsgInfoInGroup(str);
                                if (rKCloudChatBaseMessageQueryLastMsgInfoInGroup != null && (("TIP".equals(rKCloudChatBaseMessageQueryLastMsgInfoInGroup.getType()) || RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessageQueryLastMsgInfoInGroup.mDirection) && (rKCloudChatReceivedMsgCallBack = RKCloudChatMessageManagerImpl.this.mReceivedMsgListener) != null)) {
                                    rKCloudChatReceivedMsgCallBack.onReceivedMsg(groupChat, rKCloudChatBaseMessageQueryLastMsgInfoInGroup);
                                }
                            } else {
                                RKCloudChatGroupCallBack rKCloudChatGroupCallBack2 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                                if (rKCloudChatGroupCallBack2 != null) {
                                    rKCloudChatGroupCallBack2.onGroupInfoChanged(str);
                                    RKCloudChatMessageManagerImpl.this.mGroupListener.onGroupInfoChanged(str, 6);
                                }
                            }
                            if (rKCloudChatBaseChatQueryChatBaseInfo.mUserLastSyncTime <= 0) {
                                RKCloudChatMessageManagerImpl.this.syncGroupUsers(str);
                            }
                        } else if (RKCloudChatMessageManagerImpl.this.mChatDao.addGroupInfo(groupChat) > 0) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatLastMsgInfo(str);
                            RKCloudChatGroupCallBack rKCloudChatGroupCallBack3 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                            if (rKCloudChatGroupCallBack3 != null) {
                                rKCloudChatGroupCallBack3.onGroupCreated(str);
                            }
                            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryLastMsgInfoInGroup2 = RKCloudChatMessageManagerImpl.this.mChatDao.queryLastMsgInfoInGroup(str);
                            if (rKCloudChatBaseMessageQueryLastMsgInfoInGroup2 != null && (("TIP".equals(rKCloudChatBaseMessageQueryLastMsgInfoInGroup2.getType()) || RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessageQueryLastMsgInfoInGroup2.mDirection) && (rKCloudChatReceivedMsgCallBack2 = RKCloudChatMessageManagerImpl.this.mReceivedMsgListener) != null)) {
                                rKCloudChatReceivedMsgCallBack2.onReceivedMsg(groupChat, rKCloudChatBaseMessageQueryLastMsgInfoInGroup2);
                            }
                            RKCloudChatMessageManagerImpl.this.syncGroupUsers(str);
                        }
                        rKCloudChatRequestCallBack.onSuccess(groupChat);
                    } catch (Exception e11) {
                        RKCloudLog.m121570w(RKCloudChatMessageManagerImpl.TAG, "syncGroupInfo--onThreadResponse--exception info=" + e11.getMessage());
                        e11.getStackTrace();
                    }
                } else if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    RKCloudChatGroupCallBack rKCloudChatGroupCallBack4 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                    if (rKCloudChatGroupCallBack4 != null) {
                        rKCloudChatGroupCallBack4.onGroupRemoved(str, 0);
                    }
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                } else {
                    int resultCode = result.getResultCode();
                    rKCloudChatRequestCallBack.onFailed(resultCode != 1 ? resultCode != 3008 ? resultCode != 9999 ? 1 : 3 : RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER : 2, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("syncGroupInfo--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "syncGroupInfo--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void quitGroup(final String str, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "quitGroup--begin");
        if (TextUtils.isEmpty(str) || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "quitGroup--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null) {
            rKCloudChatRequestCallBack.onSuccess(null);
            return;
        }
        if (!(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str2, "quitGroup--end, reason:param is error.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.QUIT_GROUP, RKCloud.getAPIHost(), ChatHttpApi.QUIT_GROUP_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.23
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "quitGroup--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                }
                if (result.getResultCode() != 0 && 3004 != result.getResultCode() && 3006 != result.getResultCode()) {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 9999) {
                            i11 = 1;
                        } else {
                            i11 = 3;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                } else {
                    rKCloudChatRequestCallBack.onSuccess(null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("quitGroup--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "quitGroup--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void reSendChatMsg(String str, RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "reSendChatMsg--begin");
        if (TextUtils.isEmpty(str) || str.length() > 100 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str2, "reSendChatMsg--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            RKCloudLog.m121565d(str2, "reSendChatMsg--end");
            return;
        }
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(str);
        if (rKCloudChatBaseMessageQueryChatMsg == null || RKCloudChatBaseMessage.MSG_DIRECTION.SEND != rKCloudChatBaseMessageQueryChatMsg.mDirection || RKCloudChatBaseMessage.MSG_STATUS.SEND_FAILED != rKCloudChatBaseMessageQueryChatMsg.mStatus) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str2, "reSendChatMsg--end, reason:param is error.");
        } else if (((rKCloudChatBaseMessageQueryChatMsg instanceof ImageMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof AudioMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof VideoMessage) || (rKCloudChatBaseMessageQueryChatMsg instanceof FileMessage)) && !new File(rKCloudChatBaseMessageQueryChatMsg.mFilePath).exists()) {
            rKCloudChatRequestCallBack.onFailed(2001, null);
            RKCloudLog.m121570w(str2, "reSendChatMsg--end, reason:msg's media file has not exist.");
        } else {
            realSendMsg(rKCloudChatBaseMessageQueryChatMsg, true, rKCloudChatRequestCallBack);
            RKCloudLog.m121565d(str2, "reSendChatMsg()--end");
        }
    }

    public long realDownMediaMMS(final RKCloudChatBaseMessage rKCloudChatBaseMessage, final boolean z11, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str = TAG;
        RKCloudLog.m121565d(str, "realDownMediaMMS--begin");
        if (rKCloudChatBaseMessage.mFileId > 0) {
            String str2 = rKCloudChatBaseMessage.mFileName;
            String str3 = "";
            String strSubstring = (TextUtils.isEmpty(str2) || -1 == str2.lastIndexOf(C3734b.f7400h)) ? "" : str2.substring(str2.lastIndexOf(C3734b.f7400h));
            String str4 = rKCloudChatBaseMessage.mMsgSerialNum;
            if (rKCloudChatBaseMessage instanceof ImageMessage) {
                if (z11) {
                    str4 = rKCloudChatBaseMessage.mMsgSerialNum + "_thumb";
                }
                str3 = "images";
                strSubstring = "";
            } else if (rKCloudChatBaseMessage instanceof AudioMessage) {
                str3 = DIR_AUDIO_FLAG;
            } else if (rKCloudChatBaseMessage instanceof VideoMessage) {
                if (z11) {
                    str4 = rKCloudChatBaseMessage.mMsgSerialNum + "_thumb";
                    strSubstring = "";
                }
                str3 = DIR_VIDEO_FLAG;
            } else if (rKCloudChatBaseMessage instanceof FileMessage) {
                str3 = "files";
            }
            if (!TextUtils.isEmpty(str3)) {
                String str5 = String.format("%s%s/%s_%s%s", getUserRootDir(), str3, str4, Integer.valueOf(new Random().nextInt(99)), strSubstring);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Request request = z11 ? new Request(ChatHttpType.MMS_DOWN_THUMBIMG, RKCloud.getAPIHost(), "/3.0/getMms.do") : new Request(ChatHttpType.MMS_DOWN_ATTACH, RKCloud.getAPIHost(), "/3.0/getMms.do");
                request.arg0 = str5;
                request.requestType = Request.RequestType.FILE;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(rKCloudChatBaseMessage.mMsgSerialNum);
                sb2.append(z11 ? "-1" : "-0");
                request.requesterId = sb2.toString();
                request.filePath = str5;
                HashMap<String, String> map = new HashMap<>();
                request.params = map;
                if (z11 && (rKCloudChatBaseMessage instanceof VideoMessage)) {
                    map.put("id", String.valueOf(rKCloudChatBaseMessage.mThumbFileId));
                    request.params.put(C12045c.f41447j, "0");
                } else {
                    map.put("id", String.valueOf(rKCloudChatBaseMessage.mFileId));
                    request.params.put(C12045c.f41447j, z11 ? "1" : "0");
                }
                request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.7
                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    public void onThreadProgress(Progress progress) {
                        RKCloudChatRequestCallBack rKCloudChatRequestCallBack2;
                        if (z11 || (rKCloudChatRequestCallBack2 = rKCloudChatRequestCallBack) == null) {
                            return;
                        }
                        int i11 = progress.value;
                        if (i11 >= 100) {
                            i11 = 99;
                        }
                        rKCloudChatRequestCallBack2.onProgress(i11);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onThreadResponse(Result result) {
                        String str6;
                        RKCloudChatBaseMessage.MSG_STATUS msg_status;
                        long jUpdateDownMsgContent;
                        String str7;
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "realDownMediaMMS--onThreadResponse--opCode=" + result.getResultCode());
                        if (z11) {
                            RKCloudChatMessageManagerImpl.this.mDownThumbMsgs.remove(rKCloudChatBaseMessage.mMsgSerialNum);
                        } else {
                            RKCloudChatMessageManagerImpl.this.mDownMedaiMsgs.remove(rKCloudChatBaseMessage.mMsgSerialNum);
                        }
                        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = RKCloudChatMessageManagerImpl.this.mChatDao.queryChatMsg(rKCloudChatBaseMessage.mMsgSerialNum);
                        int i11 = 2001;
                        if (rKCloudChatBaseMessageQueryChatMsg == null) {
                            RKCloudChatRequestCallBack rKCloudChatRequestCallBack2 = rKCloudChatRequestCallBack;
                            if (rKCloudChatRequestCallBack2 != null) {
                                rKCloudChatRequestCallBack2.onFailed(2001, null);
                                return;
                            }
                            return;
                        }
                        if (z11) {
                            if (result.getResultCode() == 0 && (str7 = result.arg0) != null) {
                                jUpdateDownMsgContent = RKCloudChatMessageManagerImpl.this.mChatDao.updateDownMsgContent(rKCloudChatBaseMessage.mMsgSerialNum, true, null, str7);
                            } else {
                                jUpdateDownMsgContent = -1;
                            }
                        } else {
                            RKCloudChatBaseMessage.MSG_STATUS msg_status2 = RKCloudChatBaseMessage.MSG_STATUS.READED;
                            RKCloudChatBaseMessage.MSG_STATUS msg_status3 = rKCloudChatBaseMessageQueryChatMsg.mStatus;
                            if (msg_status2 != msg_status3 && RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNED != msg_status3) {
                                if (result.getResultCode() == 0) {
                                    str6 = result.arg0;
                                    msg_status = msg_status2;
                                } else {
                                    msg_status = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNFAILED;
                                    if (msg_status != rKCloudChatBaseMessageQueryChatMsg.mStatus) {
                                        str6 = null;
                                    }
                                }
                                if (msg_status == null) {
                                }
                                long jUpdateDownMsgContent2 = RKCloudChatMessageManagerImpl.this.mChatDao.updateDownMsgContent(rKCloudChatBaseMessage.mMsgSerialNum, false, msg_status, str6);
                                if (msg_status2 == msg_status) {
                                }
                                jUpdateDownMsgContent = jUpdateDownMsgContent2;
                            } else {
                                if (result.getResultCode() == 0) {
                                    str6 = result.arg0;
                                    msg_status = null;
                                } else {
                                    str6 = null;
                                    msg_status = null;
                                }
                                if (msg_status == null || str6 != null) {
                                    long jUpdateDownMsgContent22 = RKCloudChatMessageManagerImpl.this.mChatDao.updateDownMsgContent(rKCloudChatBaseMessage.mMsgSerialNum, false, msg_status, str6);
                                    if (msg_status2 == msg_status) {
                                        RKCloudChatMessageManagerImpl.this.queryChat(rKCloudChatBaseMessage.mMsgSerialNum);
                                    }
                                    jUpdateDownMsgContent = jUpdateDownMsgContent22;
                                }
                            }
                        }
                        if (rKCloudChatRequestCallBack != null) {
                            if (result.getResultCode() == 0) {
                                rKCloudChatRequestCallBack.onSuccess(null);
                            } else {
                                int resultCode = result.getResultCode();
                                if (resultCode != 1) {
                                    if (resultCode != 2006) {
                                        if (resultCode != 9999) {
                                            i11 = 1;
                                        } else {
                                            i11 = 3;
                                        }
                                    }
                                } else {
                                    i11 = 2;
                                }
                                rKCloudChatRequestCallBack.onFailed(i11, null);
                            }
                        } else {
                            RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack = RKCloudChatMessageManagerImpl.this.mReceivedMsgListener;
                            if (rKCloudChatReceivedMsgCallBack != null && jUpdateDownMsgContent > 0) {
                                rKCloudChatReceivedMsgCallBack.onMsgHasChanged(rKCloudChatBaseMessage.mMsgSerialNum);
                            }
                        }
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("realDownMediaMMS--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    }
                };
                RKCloud.chatRequest(request);
                if (z11) {
                    this.mDownThumbMsgs.put(rKCloudChatBaseMessage.mMsgSerialNum, Long.valueOf(System.currentTimeMillis()));
                } else {
                    this.mDownMedaiMsgs.put(rKCloudChatBaseMessage.mMsgSerialNum, Long.valueOf(System.currentTimeMillis()));
                }
                RKCloudLog.m121565d(str, "realDownMediaMMS--end");
                return 1L;
            }
            if (rKCloudChatRequestCallBack != null) {
                rKCloudChatRequestCallBack.onFailed(3, null);
            }
        } else if (rKCloudChatRequestCallBack != null) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            return -1L;
        }
        return -1L;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void registerRKCloudChatGroupCallBack(RKCloudChatGroupCallBack rKCloudChatGroupCallBack) {
        this.mGroupListener = rKCloudChatGroupCallBack;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void registerRKCloudChatReceivedMsgCallBack(RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack) {
        this.mReceivedMsgListener = rKCloudChatReceivedMsgCallBack;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void registerRKCloudContactCallBack(RKCloudChatContactCallBack rKCloudChatContactCallBack) {
        this.mContactListener = rKCloudChatContactCallBack;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void revokeMessage(String str, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "revokeMessage--begin");
        try {
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (!TextUtils.isEmpty(str) && rKCloudChatRequestCallBack != null) {
            if (!RKCloud.isSDKInitSuccess()) {
                rKCloudChatRequestCallBack.onFailed(4, null);
                RKCloudLog.m121565d(str2, "revokeMessage--end");
                return;
            }
            final RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(str);
            if (RKCloudChatBaseMessage.MSG_DIRECTION.SEND != rKCloudChatBaseMessageQueryChatMsg.getDirection() || !rKCloudChatBaseMessageQueryChatMsg.getSender().equalsIgnoreCase(RKCloud.getUserName()) || (RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDED != rKCloudChatBaseMessageQueryChatMsg.getStatus() && RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED != rKCloudChatBaseMessageQueryChatMsg.getStatus() && RKCloudChatBaseMessage.MSG_STATUS.READED != rKCloudChatBaseMessageQueryChatMsg.getStatus())) {
                rKCloudChatRequestCallBack.onFailed(3, null);
                RKCloudLog.m121570w(str2, "revokeMessage--end, reason:some params are error.");
                return;
            }
            RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(rKCloudChatBaseMessageQueryChatMsg.mChatId);
            final String chatType = rKCloudChatBaseChatQueryChatBaseInfo == null ? SingleChat.CHAT_TYPE : rKCloudChatBaseChatQueryChatBaseInfo.getChatType();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "1");
            jSONObject.put("id", str);
            Request request = new Request(ChatHttpType.MMS_REVOKE, RKCloud.getAPIHost(), ChatHttpApi.MMS_REVOKE_URL);
            request.params = new HashMap<>();
            if (GroupChat.CHAT_TYPE.equals(chatType)) {
                request.params.put(C35197k.f132975C, rKCloudChatBaseMessageQueryChatMsg.mChatId);
            } else {
                request.params.put("dst", rKCloudChatBaseMessageQueryChatMsg.mChatId);
            }
            request.params.put("id", ChatUtils.createMsgSerialNum());
            request.params.put("revokeid", rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum());
            request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.6
                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadProgress(Progress progress) {
                    RKCloudChatRequestCallBack rKCloudChatRequestCallBack2 = rKCloudChatRequestCallBack;
                    int i11 = progress.value;
                    if (i11 >= 100) {
                        i11 = 99;
                    }
                    rKCloudChatRequestCallBack2.onProgress(i11);
                }

                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadResponse(Result result) {
                    int i11;
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "revokeMessage()--onThreadResponse--opCode=" + result.getResultCode());
                    if (1006 == result.getResultCode()) {
                        if (SingleChat.CHAT_TYPE.equals(chatType)) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessageQueryChatMsg.mChatId);
                            rKCloudChatRequestCallBack.onFailed(5, null);
                            return;
                        }
                    } else if (3006 == result.getResultCode()) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessageQueryChatMsg.mChatId);
                        rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                        return;
                    } else if (3004 == result.getResultCode()) {
                        RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(rKCloudChatBaseMessageQueryChatMsg.mChatId);
                        rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                        return;
                    } else if (result.getResultCode() == 0) {
                        RKCloudChatBaseMessage rKCloudChatBaseMessage = rKCloudChatBaseMessageQueryChatMsg;
                        RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.MESSAGE_REVOKE;
                        rKCloudChatBaseMessage.mStatus = msg_status;
                        RKCloudChatMessageManagerImpl.this.updateChatMsgStatus(rKCloudChatBaseMessage.mMsgSerialNum, msg_status, true);
                    }
                    if (result.getResultCode() == 0) {
                        rKCloudChatRequestCallBack.onSuccess(null);
                    } else {
                        int resultCode = result.getResultCode();
                        if (resultCode != 1) {
                            i11 = 2007;
                            if (resultCode != 2007) {
                                if (resultCode != 9999) {
                                    i11 = 1;
                                } else {
                                    i11 = 3;
                                }
                            }
                        } else {
                            i11 = 2;
                        }
                        rKCloudChatRequestCallBack.onFailed(i11, null);
                    }
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("revokeMessage--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                }
            };
            RKCloud.chatRequest(request);
            RKCloudLog.m121565d(TAG, "revokeMessage--end");
            return;
        }
        RKCloudLog.m121570w(str2, "revokeMessage--end, reason:some params is null.");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void sendArrivedReceipt(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        String str = TAG;
        RKCloudLog.m121565d(str, "sendArrivedReceipt--begin");
        if (rKCloudChatBaseMessage == null) {
            RKCloudLog.m121565d(str, "sendArrivedReceipt--end, reason:some params is null.");
            return;
        }
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(rKCloudChatBaseMessage.getMsgSerialNum());
            if (rKCloudChatBaseMessageQueryChatMsg == null) {
                RKCloudLog.m121565d(str, "sendArrivedReceipt--end, reason:msgobj not exist");
                return;
            }
            if (RKCloudChatBaseMessage.MSG_STATUS.MESSAGE_REVOKE == rKCloudChatBaseMessageQueryChatMsg.getStatus()) {
                RKCloudLog.m121565d(str, "sendArrivedReceipt--end, reason:msgobj is revoke");
                return;
            }
            RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            rKCloudChatBaseMessage.setStatus(msg_status);
            updateChatMsgStatus(rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum(), msg_status, false);
            final MRV mrv = new MRV();
            mrv.msgSerialNum = rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum();
            Request request = new Request(ChatHttpType.PUSH_MESSAGE, RKCloud.getAPIHost(), "/3.0/pushMessage.do");
            request.method = Request.Method.POST;
            HashMap<String, String> map = new HashMap<>();
            map.put("dest", rKCloudChatBaseMessageQueryChatMsg.getSender());
            map.put("text", mrv.getJson());
            map.put("type", mrv.getType());
            request.params = map;
            request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.9
                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadResponse(Result result) {
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("sendArrivedReceipt--result=%s, json=%s", Integer.valueOf(result.getResultCode()), mrv.getJson()));
                }

                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadProgress(Progress progress) {
                }
            };
            this.httpCacheSend.sendRequest(request);
        }
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void sendChatMsg(RKCloudChatBaseMessage rKCloudChatBaseMessage, RKCloudChatRequestCallBack rKCloudChatRequestCallBack) throws Throwable {
        String str = TAG;
        RKCloudLog.m121565d(str, "sendChatMsg--begin");
        if (rKCloudChatBaseMessage == null || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str, "sendChatMsg--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            RKCloudLog.m121565d(str, "sendChatMsg--end");
            return;
        }
        if (RKCloudChatBaseMessage.MSG_DIRECTION.SEND != rKCloudChatBaseMessage.mDirection || RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING != rKCloudChatBaseMessage.mStatus || !rKCloudChatBaseMessage.mSender.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str, "sendChatMsg--end, reason:some params are error.");
            return;
        }
        if ((rKCloudChatBaseMessage instanceof TextMessage) && "rkcloud_export_chatcontent_!@#$%^&*()".equals(rKCloudChatBaseMessage.mContent)) {
            ChatUtils.exportChatSdkDB(this.mLastUserAccount, ROOT_DIR);
            return;
        }
        boolean z11 = rKCloudChatBaseMessage instanceof AudioMessage;
        if (z11 || (rKCloudChatBaseMessage instanceof VideoMessage)) {
            if (rKCloudChatBaseMessage.mDuration > (z11 ? getAudioMaxDuration() : getVideoMaxDuration())) {
                rKCloudChatRequestCallBack.onFailed(2002, null);
                RKCloudLog.m121570w(str, "sendChatMsg--media file's duration exceed.");
                return;
            }
        }
        if (((rKCloudChatBaseMessage instanceof ImageMessage) || z11 || (rKCloudChatBaseMessage instanceof VideoMessage) || (rKCloudChatBaseMessage instanceof FileMessage)) && new File(rKCloudChatBaseMessage.mFilePath).length() > getMediaMmsMaxSize()) {
            rKCloudChatRequestCallBack.onFailed(2003, null);
            RKCloudLog.m121570w(str, "sendChatMsg--end, reason:media file is empty or beyond size.");
        } else {
            realSendMsg(rKCloudChatBaseMessage, false, rKCloudChatRequestCallBack);
            RKCloudLog.m121565d(str, "sendChatMsg--end");
        }
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void sendCustomReceipt(RKCloudChatBaseMessage rKCloudChatBaseMessage, String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "sendCustomReceipt--begin");
        if (rKCloudChatBaseMessage == null || TextUtils.isEmpty(str)) {
            RKCloudLog.m121565d(str2, "sendCustomReceipt--end, reason:some params is null.");
            return;
        }
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(rKCloudChatBaseMessage.getMsgSerialNum());
            if (rKCloudChatBaseMessageQueryChatMsg == null) {
                RKCloudLog.m121565d(str2, "sendCustomReceipt--end, reason:msgobj not exist");
                return;
            }
            rKCloudChatBaseMessage.setCustomReceipt(str);
            ContentValues contentValues = new ContentValues();
            contentValues.put(ChatTableMsgs.CUSTOM_RECEIPT, str);
            this.mChatDao.updateChatMsg(rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum(), contentValues);
            final MCS mcs = new MCS();
            mcs.msgSerialNum = rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum();
            mcs.receiptValue = str;
            Request request = new Request(ChatHttpType.PUSH_MESSAGE, RKCloud.getAPIHost(), "/3.0/pushMessage.do");
            request.method = Request.Method.POST;
            HashMap<String, String> map = new HashMap<>();
            map.put("dest", rKCloudChatBaseMessage.getSender());
            map.put("text", mcs.getJson());
            map.put("type", mcs.getType());
            request.params = map;
            request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.11
                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadResponse(Result result) {
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("sendCustomReceipt--result=%s, json=%s", Integer.valueOf(result.getResultCode()), mcs.getJson()));
                }

                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadProgress(Progress progress) {
                }
            };
            this.httpCacheSend.sendRequest(request);
        }
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void sendReadedReceipt(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        String str = TAG;
        RKCloudLog.m121565d(str, "sendReadedReceipt--begin");
        if (rKCloudChatBaseMessage == null) {
            RKCloudLog.m121565d(str, "sendReadedReceipt--end, reason:some params is null.");
            return;
        }
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(rKCloudChatBaseMessage.getMsgSerialNum());
            if (rKCloudChatBaseMessageQueryChatMsg == null) {
                RKCloudLog.m121565d(str, "sendReadedReceipt--end, reason:msgObj not exist");
                return;
            }
            RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.READED;
            rKCloudChatBaseMessage.setStatus(msg_status);
            updateChatMsgStatus(rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum(), msg_status, false);
            final MRD mrd = new MRD();
            mrd.msgSerialNum = rKCloudChatBaseMessageQueryChatMsg.getMsgSerialNum();
            Request request = new Request(ChatHttpType.PUSH_MESSAGE, RKCloud.getAPIHost(), "/3.0/pushMessage.do");
            request.method = Request.Method.POST;
            HashMap<String, String> map = new HashMap<>();
            map.put("dest", rKCloudChatBaseMessageQueryChatMsg.getSender());
            map.put("text", mrd.getJson());
            map.put("type", mrd.getType());
            request.params = map;
            request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.8
                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadResponse(Result result) {
                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("sendReadedReceipt--result=%s, json=%s", Integer.valueOf(result.getResultCode()), mrd.getJson()));
                }

                @Override // com.rongkecloud.sdkbase.HttpCallback
                public void onThreadProgress(Progress progress) {
                }
            };
            this.httpCacheSend.sendRequest(request);
        }
    }

    public void setMsgRemind(final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "setMsgRemind--begin");
        if (!RKCloud.isSDKInitSuccess()) {
            RKCloudLog.m121565d(str2, "setMsgRemind--end");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.SET_MSG_REMIND, RKCloud.getAPIHost(), ChatHttpApi.SET_MSG_REMIND_URL);
        request.params = new HashMap<>();
        request.files = new HashMap<>();
        request.params.put("notifytype", z11 ? "1" : "0");
        request.params.put("msgsumtype", z12 ? "1" : "0");
        request.params.put("soundtype", z13 ? "1" : "0");
        request.params.put("vibra", z14 ? "1" : "0");
        request.params.put("soundname", str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.1
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "setMsgRemind()--onThreadResponse--opCode=" + result.getResultCode());
                RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_SHOW_IN_NOTIFICATIONBAR, z11);
                RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND, z13);
                RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_VIBRATION, z14);
                RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_MSGCONTENT, z12);
                RKCloudChatMessageManagerImpl.this.mConfig.setMsgRemindString(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND_URI, str);
                if (result.getResultCode() == 0) {
                    Timer timer = RKCloudChatMessageManagerImpl.this.mSetMsgRemindTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    RKCloudChatMessageManagerImpl.this.mSetMsgRemindTimer = null;
                } else {
                    RKCloudChatMessageManagerImpl.this.setMsgRemindReTry();
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("setMsgRemind--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "setMsgRemind--end");
    }

    public void setMsgRemindReTry() {
        int i11 = this.mSetMsgRemindCount + 1;
        this.mSetMsgRemindCount = i11;
        if (i11 <= 10) {
            long j11 = i11 % 4 == 0 ? 20000L : (i11 % 4) * 5000;
            Timer timer = this.mSetMsgRemindTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.mSetMsgRemindTimer = null;
            Timer timer2 = new Timer();
            this.mSetMsgRemindTimer = timer2;
            timer2.schedule(new TimerTask() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    RKCloudChatMessageManagerImpl rKCloudChatMessageManagerImpl = RKCloudChatMessageManagerImpl.this;
                    rKCloudChatMessageManagerImpl.setMsgRemind(rKCloudChatMessageManagerImpl.mConfig.getBoolean(RKCloudChatConfigManager.NEWMSG_SHOW_IN_NOTIFICATIONBAR), RKCloudChatMessageManagerImpl.this.mConfig.getBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_MSGCONTENT), RKCloudChatMessageManagerImpl.this.mConfig.getBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND), RKCloudChatMessageManagerImpl.this.mConfig.getBoolean(RKCloudChatConfigManager.NEWMSG_NOTICE_VIBRATION), RKCloudChatMessageManagerImpl.this.mConfig.getString(RKCloudChatConfigManager.NEWMSG_NOTICE_SOUND_URI));
                }
            }, j11);
        }
    }

    public void syncGroupInfo(final String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "syncGroupInfo--begin, groupId=" + str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_GROUP_INFO, RKCloud.getAPIHost(), ChatHttpApi.GET_GROUP_INFO_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.15
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack;
                RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack2;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "syncGroupInfo--onThreadResponse--opCode=" + result.getResultCode());
                if (result.getResultCode() == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(result.getJsonResult());
                        GroupChat groupChat = new GroupChat();
                        groupChat.mChatId = str;
                        groupChat.mChatName = jSONObject.optString("gname", "");
                        groupChat.mCreater = jSONObject.optString("owner", "");
                        groupChat.mCreatedTime = jSONObject.has(CozeBaseRequester.f17200k) ? jSONObject.getLong(CozeBaseRequester.f17200k) * 1000 : System.currentTimeMillis();
                        groupChat.mTotalUsersCount = jSONObject.optInt("total", 0);
                        groupChat.mInviteAuth = jSONObject.optInt(C10256w.f34845x, 1);
                        groupChat.mInfoLastSyncTime = System.currentTimeMillis();
                        groupChat.mRemindStatus = jSONObject.optInt("mask", 0) == 0 ? 1 : 0;
                        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = RKCloudChatMessageManagerImpl.this.mChatDao.queryChatBaseInfo(str);
                        if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(groupChat);
                            if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime <= 0) {
                                RKCloudChatGroupCallBack rKCloudChatGroupCallBack = RKCloudChatMessageManagerImpl.this.mGroupListener;
                                if (rKCloudChatGroupCallBack != null) {
                                    rKCloudChatGroupCallBack.onGroupCreated(str);
                                }
                                RKCloudChatBaseMessage rKCloudChatBaseMessageQueryLastMsgInfoInGroup = RKCloudChatMessageManagerImpl.this.mChatDao.queryLastMsgInfoInGroup(str);
                                if (rKCloudChatBaseMessageQueryLastMsgInfoInGroup != null && (("TIP".equals(rKCloudChatBaseMessageQueryLastMsgInfoInGroup.getType()) || RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessageQueryLastMsgInfoInGroup.mDirection) && (rKCloudChatReceivedMsgCallBack = RKCloudChatMessageManagerImpl.this.mReceivedMsgListener) != null)) {
                                    rKCloudChatReceivedMsgCallBack.onReceivedMsg(groupChat, rKCloudChatBaseMessageQueryLastMsgInfoInGroup);
                                }
                            } else {
                                RKCloudChatGroupCallBack rKCloudChatGroupCallBack2 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                                if (rKCloudChatGroupCallBack2 != null) {
                                    rKCloudChatGroupCallBack2.onGroupInfoChanged(str);
                                    RKCloudChatMessageManagerImpl.this.mGroupListener.onGroupInfoChanged(str, 6);
                                }
                            }
                            if (rKCloudChatBaseChatQueryChatBaseInfo.mUserLastSyncTime <= 0) {
                                RKCloudChatMessageManagerImpl.this.syncGroupUsers(str);
                            }
                        } else if (RKCloudChatMessageManagerImpl.this.mChatDao.addGroupInfo(groupChat) > 0) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatLastMsgInfo(str);
                            RKCloudChatGroupCallBack rKCloudChatGroupCallBack3 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                            if (rKCloudChatGroupCallBack3 != null) {
                                rKCloudChatGroupCallBack3.onGroupCreated(str);
                            }
                            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryLastMsgInfoInGroup2 = RKCloudChatMessageManagerImpl.this.mChatDao.queryLastMsgInfoInGroup(str);
                            if (rKCloudChatBaseMessageQueryLastMsgInfoInGroup2 != null && (("TIP".equals(rKCloudChatBaseMessageQueryLastMsgInfoInGroup2.getType()) || RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessageQueryLastMsgInfoInGroup2.mDirection) && (rKCloudChatReceivedMsgCallBack2 = RKCloudChatMessageManagerImpl.this.mReceivedMsgListener) != null)) {
                                rKCloudChatReceivedMsgCallBack2.onReceivedMsg(groupChat, rKCloudChatBaseMessageQueryLastMsgInfoInGroup2);
                            }
                            RKCloudChatMessageManagerImpl.this.syncGroupUsers(str);
                        }
                    } catch (Exception e11) {
                        RKCloudLog.m121570w(RKCloudChatMessageManagerImpl.TAG, "syncGroupInfo--onThreadResponse--exception info=" + e11.getMessage());
                        e11.getStackTrace();
                    }
                } else if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    RKCloudChatGroupCallBack rKCloudChatGroupCallBack4 = RKCloudChatMessageManagerImpl.this.mGroupListener;
                    if (rKCloudChatGroupCallBack4 != null) {
                        rKCloudChatGroupCallBack4.onGroupRemoved(str, 0);
                    }
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("syncGroupInfo--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str2, "syncGroupInfo--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void transferGroup(final String str, String str2, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "transferGroup--begin");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() > 50 || rKCloudChatRequestCallBack == null) {
            RKCloudLog.m121570w(str3, "transferGroup--end, reason:some params is null.");
            return;
        }
        if (!RKCloud.isSDKInitSuccess()) {
            rKCloudChatRequestCallBack.onFailed(4, null);
            return;
        }
        final String lowerCase = str2.toLowerCase(Locale.US);
        if (lowerCase.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "transferGroup--end, reason:param is error.");
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null || !(rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "transferGroup--end, reason:group is not exist.");
            return;
        }
        if (!rKCloudChatBaseChatQueryChatBaseInfo.mCreater.equalsIgnoreCase(RKCloud.getUserName())) {
            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER, null);
            RKCloudLog.m121570w(str3, "transferGroup--end, reason:forbidden kick operation.");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.TRANSFER_GROUP, RKCloud.getAPIHost(), ChatHttpApi.TRANSFER_GROUP_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C35197k.f132975C, str);
        request.params.put("toname", lowerCase);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.25
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "transferGroup--onThreadResponse--opCode=" + result.getResultCode());
                if (3006 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST, null);
                    return;
                }
                if (3004 == result.getResultCode()) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str);
                    rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                    return;
                }
                if (result.getResultCode() == 0) {
                    RKCloudChatMessageManagerImpl.this.mChatDao.updateGroupCreater(str, lowerCase);
                }
                if (result.getResultCode() == 0) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                } else {
                    int resultCode = result.getResultCode();
                    if (resultCode != 1) {
                        if (resultCode != 3008) {
                            if (resultCode != 9999) {
                                i11 = 1;
                            } else {
                                i11 = 3;
                            }
                        } else {
                            i11 = RKCloudChatErrorCode.CHAT_GROUP_UNAUTH_KICKUSER;
                        }
                    } else {
                        i11 = 2;
                    }
                    rKCloudChatRequestCallBack.onFailed(i11, null);
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("transferGroup--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str3, "transferGroup--end");
    }

    public void unInit() {
        Timer timer = this.mGetMsgRemindTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.mGetMsgRemindTimer = null;
        Timer timer2 = this.mSetMsgRemindTimer;
        if (timer2 != null) {
            timer2.cancel();
        }
        this.mSetMsgRemindTimer = null;
        Timer timer3 = this.mGetAllGroupInfoTimer;
        if (timer3 != null) {
            timer3.cancel();
        }
        this.mGetAllGroupInfoTimer = null;
        RKCloud.setMessageCallBack(1, null);
        ChatDao chatDao = this.mChatDao;
        if (chatDao != null) {
            chatDao.resetChatSl();
        }
        HttpCacheSend httpCacheSend = this.httpCacheSend;
        if (httpCacheSend != null) {
            httpCacheSend.stop();
        }
        this.mLastUserAccount = "";
        this.mGetMsgRemindCount = 0;
        this.mSetMsgRemindCount = 0;
        this.mGetAllGroupsInfoCount = 0;
    }

    public long updateChatMsgStatus(String str, RKCloudChatBaseMessage.MSG_STATUS msg_status, boolean z11) {
        RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack;
        if (RKCloudChatBaseMessage.MSG_STATUS.MESSAGE_REVOKE == this.mChatDao.queryChatMsg(str).mStatus) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", msg_status.name());
        long jUpdateChatMsg = this.mChatDao.updateChatMsg(str, contentValues);
        if (z11 && jUpdateChatMsg > 0 && (rKCloudChatReceivedMsgCallBack = this.mReceivedMsgListener) != null) {
            rKCloudChatReceivedMsgCallBack.onMsgHasChanged(str);
        }
        return jUpdateChatMsg;
    }

    public long updateChatUnReadCount(String str) {
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo.getUnReadMsgCnt() == 0) {
            return 0L;
        }
        return rKCloudChatBaseChatQueryChatBaseInfo.getUnReadMsgCnt() + (-1) <= 0 ? this.mChatDao.updateMsgsReadedInChat(str) : this.mChatDao.updateUnReadCountInChat(str, rKCloudChatBaseChatQueryChatBaseInfo.getUnReadMsgCnt() - 1);
    }

    private RKCloudChatMessageManagerImpl() {
    }

    private List<RKCloudChatBaseMessage> updateDowningOrSendingMsg(List<RKCloudChatBaseMessage> list) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(list.size());
        for (RKCloudChatBaseMessage rKCloudChatBaseMessage : list) {
            int i11 = C3004128.f113877x9f0d5488[rKCloudChatBaseMessage.mStatus.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (this.mDownMedaiMsgs.containsKey(rKCloudChatBaseMessage.mMsgSerialNum)) {
                        jLongValue = this.mDownMedaiMsgs.get(rKCloudChatBaseMessage.mMsgSerialNum).longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue <= 0 || jCurrentTimeMillis - jLongValue >= 120000) {
                        String str = rKCloudChatBaseMessage.mMsgSerialNum;
                        RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_DOWNFAILED;
                        updateChatMsgStatus(str, msg_status, false);
                        rKCloudChatBaseMessage.mStatus = msg_status;
                        this.mDownMedaiMsgs.remove(rKCloudChatBaseMessage.mMsgSerialNum);
                    }
                }
            } else if (jCurrentTimeMillis - (rKCloudChatBaseMessage.mMsgTime * 1000) >= 120000) {
                String str2 = rKCloudChatBaseMessage.mMsgSerialNum;
                RKCloudChatBaseMessage.MSG_STATUS msg_status2 = RKCloudChatBaseMessage.MSG_STATUS.SEND_FAILED;
                updateChatMsgStatus(str2, msg_status2, false);
                rKCloudChatBaseMessage.mStatus = msg_status2;
            }
            if (((rKCloudChatBaseMessage instanceof ImageMessage) || (rKCloudChatBaseMessage instanceof VideoMessage)) && !this.mDownThumbMsgs.containsKey(rKCloudChatBaseMessage.mMsgSerialNum)) {
                if (TextUtils.isEmpty(rKCloudChatBaseMessage.mThumbPath)) {
                    realDownMediaMMS(rKCloudChatBaseMessage, true, null);
                } else if (!new File(rKCloudChatBaseMessage.mThumbPath).exists()) {
                    realDownMediaMMS(rKCloudChatBaseMessage, true, null);
                }
            }
            arrayList.add(rKCloudChatBaseMessage);
        }
        RKCloudLog.m121565d(TAG, String.format("updateDowningOrSendingMsg--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return arrayList;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long addLocalMsg(LocalMessage localMessage, Class<? extends RKCloudChatBaseChat> cls) {
        String chatType;
        if (!isBaseSDKInit() || localMessage == null || TextUtils.isEmpty(localMessage.mChatId) || cls == null) {
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "addLocalMsg -- msgObj = " + localMessage + ", chatClassObj = " + cls);
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(localMessage.mChatId);
        if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
            chatType = rKCloudChatBaseChatQueryChatBaseInfo.getChatType();
            if ((rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat) && rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime <= 0) {
                syncGroupInfo(localMessage.getChatId());
            }
        } else if (SingleChat.class.equals(cls)) {
            chatType = SingleChat.CHAT_TYPE;
        } else if (GroupChat.class.equals(cls)) {
            syncGroupInfo(localMessage.getChatId());
            chatType = GroupChat.CHAT_TYPE;
        } else {
            chatType = null;
        }
        return this.mChatDao.addChatMsg(chatType, localMessage);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long clearChatsAndMsgs(boolean z11) {
        List<String> listQueryResFiles;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "clearChatsAndMsgs -- delFile = " + z11);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z11) {
            listQueryResFiles = this.mChatDao.queryResFiles("-1");
        } else {
            listQueryResFiles = null;
        }
        long jClearChatsDataOfUser = this.mChatDao.clearChatsDataOfUser();
        if (jClearChatsDataOfUser > 0 && listQueryResFiles != null) {
            Iterator<String> it = listQueryResFiles.iterator();
            while (it.hasNext()) {
                new File(it.next()).delete();
            }
        }
        RKCloudLog.m121565d(TAG, String.format("clearChatsAndMsgs--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return jClearChatsDataOfUser;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long deleteAllMsgsInChat(String str, boolean z11) {
        List<String> listQueryResFiles;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "deleteAllMsgsInChat--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "deleteAllMsgsInChat -- chatId = " + str + ", delFile = " + z11);
        String lowerCase = str.toLowerCase(Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z11) {
            listQueryResFiles = this.mChatDao.queryResFiles(lowerCase);
        } else {
            listQueryResFiles = null;
        }
        long jDeleteAllMsgsInChat = this.mChatDao.deleteAllMsgsInChat(lowerCase);
        if (jDeleteAllMsgsInChat > 0 && listQueryResFiles != null) {
            Iterator<String> it = listQueryResFiles.iterator();
            while (it.hasNext()) {
                new File(it.next()).delete();
            }
        }
        RKCloudLog.m121565d(TAG, String.format("deleteAllMsgsInChat--delete count=%d, time=%dms", Long.valueOf(jDeleteAllMsgsInChat), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return jDeleteAllMsgsInChat;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long deleteChat(String str, boolean z11) {
        List<String> listQueryResFiles;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "deleteChat--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "deleteChat -- chatId = " + str + ", delFile = " + z11);
        String lowerCase = str.toLowerCase(Locale.US);
        if (z11) {
            listQueryResFiles = this.mChatDao.queryResFiles(lowerCase);
        } else {
            listQueryResFiles = null;
        }
        long jDeleteChat = this.mChatDao.deleteChat(lowerCase);
        if (jDeleteChat > 0 && listQueryResFiles != null) {
            Iterator<String> it = listQueryResFiles.iterator();
            while (it.hasNext()) {
                new File(it.next()).delete();
            }
        }
        return jDeleteChat;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long deleteChatMsg(String str, String str2, boolean z11) {
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            RKCloudLog.m121568i(TAG, "deleteChatMsg -- chatId = " + str + ", msgSerialNum = " + str2 + ", delFile = " + z11);
            String lowerCase = str.toLowerCase(Locale.US);
            if (z11) {
                rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(str2);
            } else {
                rKCloudChatBaseMessageQueryChatMsg = null;
            }
            long jDeleteChatMsg = this.mChatDao.deleteChatMsg(lowerCase, str2);
            if (jDeleteChatMsg > 0 && rKCloudChatBaseMessageQueryChatMsg != null) {
                if (!TextUtils.isEmpty(rKCloudChatBaseMessageQueryChatMsg.mThumbPath)) {
                    new File(rKCloudChatBaseMessageQueryChatMsg.mThumbPath).delete();
                }
                if (!TextUtils.isEmpty(rKCloudChatBaseMessageQueryChatMsg.mFilePath)) {
                    new File(rKCloudChatBaseMessageQueryChatMsg.mFilePath).delete();
                }
            }
            return jDeleteChatMsg;
        }
        RKCloudLog.m121570w(TAG, "deleteChatMsg--param is error.");
        return 0L;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long deleteChatMsgs(String str, List<String> list, boolean z11) {
        List<String> listQueryResFiles;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (!TextUtils.isEmpty(str) && list != null && list.size() != 0) {
            RKCloudLog.m121568i(TAG, "deleteChatMsgs -- chatId = " + str + ", msgSerialNums = " + list + ", delFile = " + z11);
            String lowerCase = str.toLowerCase(Locale.US);
            if (z11) {
                listQueryResFiles = this.mChatDao.queryResFiles(lowerCase, list);
            } else {
                listQueryResFiles = null;
            }
            long jDeleteChatMsgs = this.mChatDao.deleteChatMsgs(lowerCase, list);
            if (jDeleteChatMsgs > 0 && z11 && listQueryResFiles != null) {
                Iterator<String> it = listQueryResFiles.iterator();
                while (it.hasNext()) {
                    new File(it.next()).delete();
                }
            }
            return jDeleteChatMsgs;
        }
        RKCloudLog.m121570w(TAG, "deleteChatMsgs--param is error.");
        return 0L;
    }

    public void getAllGroupInfos() {
        if (!RKCloud.isSDKInitSuccess()) {
            RKCloudLog.m121565d(TAG, "......................getAllGroupInfos--sdk uninit so return.................");
            return;
        }
        String str = TAG;
        RKCloudLog.m121565d(str, "getAllGroupInfos--begin");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Request request = new Request(ChatHttpType.GET_ALL_GROUPS_INFO, RKCloud.getAPIHost(), ChatHttpApi.GET_ALL_GROUPS_INFO_URL);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.12
            /* JADX WARN: Removed duplicated region for block: B:40:0x0157  */
            @Override // com.rongkecloud.sdkbase.HttpCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onThreadResponse(Result result) {
                ArrayList arrayList;
                Timer timer;
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "getAllGroupInfos--onThreadResponse--opCode=" + result.getResultCode());
                int i11 = 1;
                int i12 = 0;
                if (result.getResultCode() == 0) {
                    try {
                        JSONArray jSONArray = new JSONObject(result.getJsonResult()).getJSONArray("result");
                        int length = jSONArray.length();
                        if (length > 0) {
                            arrayList = new ArrayList(length);
                            int i13 = 0;
                            while (i13 < length) {
                                try {
                                    JSONObject jSONObject = new JSONObject(jSONArray.get(i13).toString());
                                    GroupChat groupChat = new GroupChat();
                                    groupChat.mChatId = jSONObject.optString(C35197k.f132975C, "");
                                    groupChat.mChatName = jSONObject.optString("gname", "");
                                    groupChat.mCreater = jSONObject.optString("owner", "");
                                    groupChat.mCreatedTime = jSONObject.has(CozeBaseRequester.f17200k) ? jSONObject.getLong(CozeBaseRequester.f17200k) * 1000 : System.currentTimeMillis();
                                    groupChat.mTotalUsersCount = jSONObject.optInt("total", i12);
                                    groupChat.mInviteAuth = jSONObject.optInt(C10256w.f34845x, i11);
                                    groupChat.mGroupDescription = jSONObject.optString("descri", "");
                                    groupChat.mInfoLastSyncTime = System.currentTimeMillis();
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C2964q.f3067f);
                                    ArrayList arrayList2 = new ArrayList();
                                    if (jSONArrayOptJSONArray != null) {
                                        int length2 = jSONArrayOptJSONArray.length();
                                        for (int i14 = 0; i14 < length2; i14++) {
                                            JSONObject jSONObject2 = new JSONObject(jSONArrayOptJSONArray.get(i14).toString());
                                            arrayList2.add(jSONObject2.getString(C13436b.f46171h));
                                            if (jSONObject2.getString(C13436b.f46171h).equals(RKCloud.getUserName())) {
                                                groupChat.mRemindStatus = jSONObject2.optInt("mask", 0) == 0 ? 1 : 0;
                                            }
                                        }
                                    }
                                    if (arrayList2.size() > 0 && arrayList2.contains(RKCloud.getUserName())) {
                                        arrayList2.remove(RKCloud.getUserName());
                                    }
                                    RKCloudChatMessageManagerImpl.this.mChatDao.syncGroupUsers(groupChat.mChatId, arrayList2);
                                    arrayList.add(groupChat);
                                    i13++;
                                    i11 = 1;
                                    i12 = 0;
                                } catch (Exception e11) {
                                    e = e11;
                                    RKCloudLog.m121570w(RKCloudChatMessageManagerImpl.TAG, "getAllGroupInfos--onThreadResponse--error info=" + e.getMessage());
                                    e.getStackTrace();
                                    timer = RKCloudChatMessageManagerImpl.this.mGetAllGroupInfoTimer;
                                    if (timer != null) {
                                    }
                                    RKCloudChatMessageManagerImpl.this.mGetAllGroupInfoTimer = null;
                                    RKCloudChatMessageManagerImpl.this.mChatDao.batchAddGroups(arrayList);
                                    RKCloudChatMessageManagerImpl.this.mGroupListener.onAllGroupInfoSynComplete();
                                    RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("getAllGroupInfos--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        arrayList = null;
                    }
                    timer = RKCloudChatMessageManagerImpl.this.mGetAllGroupInfoTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    RKCloudChatMessageManagerImpl.this.mGetAllGroupInfoTimer = null;
                    RKCloudChatMessageManagerImpl.this.mChatDao.batchAddGroups(arrayList);
                    RKCloudChatMessageManagerImpl.this.mGroupListener.onAllGroupInfoSynComplete();
                } else if (RKCloud.isSDKInitSuccess()) {
                    RKCloudChatMessageManagerImpl.this.getAllGroupsInfoReTry();
                }
                RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("getAllGroupInfos--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.chatRequest(request);
        RKCloudLog.m121565d(str, "getAllGroupInfos--end");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getAllUnReadMsgsCount() {
        if (!isBaseSDKInit()) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iQueryAllUnReadCount = this.mChatDao.queryAllUnReadCount();
        RKCloudLog.m121565d(TAG, String.format("getAllUnReadMsgsCount--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return iQueryAllUnReadCount;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getAudioMaxDuration() {
        return RKCloud.getAudioMmsMaxDuration();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public String getDraft(String str) {
        if (!isBaseSDKInit()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "getDraft--param is error.");
            return null;
        }
        RKCloudLog.m121568i(TAG, "getDraft -- chatId = " + str);
        return this.mChatDao.getDraftContent(str.toLowerCase(Locale.US));
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long getLeastMsgIdOfUnreadMsgs(String str, int i11) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (!TextUtils.isEmpty(str) && i11 > 0) {
            RKCloudLog.m121568i(TAG, "getLeastMsgIdOfUnreadMsgs -- chatId = " + str + ", unreadcnt = " + i11);
            return this.mChatDao.getLeastMsgIdOfUnreadMsgs(str.toLowerCase(Locale.US), i11);
        }
        RKCloudLog.m121570w(TAG, "getLeastMsgIdOfUnreadMsgs--param is error.");
        return 0L;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getMaxNumOfCreateGroups() {
        return RKCloud.getMaxNumOfCreateGroups();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getMaxNumOfGroupUsers() {
        return RKCloud.getMaxNumOfGroupUsers();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long getMediaMmsMaxSize() {
        return RKCloud.getMediaMmsMaxSize();
    }

    public long getMinMsgTime(List<RKCloudChatBaseMessage> list) {
        long msgTime = Long.MAX_VALUE;
        for (RKCloudChatBaseMessage rKCloudChatBaseMessage : list) {
            if (rKCloudChatBaseMessage.getMsgTime() < msgTime) {
                msgTime = rKCloudChatBaseMessage.getMsgTime();
            }
        }
        return msgTime;
    }

    public long getMinSl(List<RKCloudChatBaseMessage> list) {
        Iterator<RKCloudChatBaseMessage> it = list.iterator();
        long j11 = Long.MAX_VALUE;
        while (it.hasNext()) {
            long j12 = it.next().f113878sl;
            if (j12 > 0 && j12 < j11) {
                j11 = j12;
            }
        }
        return j11;
    }

    public String getUserRootDir() {
        String packageName;
        String userName = RKCloud.getUserName();
        if (TextUtils.isEmpty(userName)) {
            userName = "tempuser";
        }
        String str = ROOT_DIR;
        if (str == null) {
            Context context = this.mContext;
            if (context != null) {
                packageName = context.getPackageName();
            } else {
                packageName = SDK_ROOT_DIR;
            }
            str = String.format("%s/Android/data/%s/%s/chat/", ChatUtils.getSdCardPath(), packageName, SDK_ROOT_DIR);
        }
        return String.format(Locale.US, "%s%s/", str, userName);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public int getVideoMaxDuration() {
        return RKCloud.getVideoMmsMaxDuration();
    }

    public void init() {
        this.mContext = RKCloud.getContext();
        this.mLastUserAccount = RKCloud.getUserName();
        mRecordGroupIds = new ArrayList();
        this.mDownThumbMsgs = new HashMap();
        this.mDownMedaiMsgs = new HashMap();
        if (!TextUtils.isEmpty(this.mLastUserAccount)) {
            ChatDao chatDao = new ChatDao(this.mContext);
            this.mChatDao = chatDao;
            chatDao.openDB(String.format(Locale.US, "%s%s", DATABASE_NAME_PREFIX, this.mLastUserAccount));
            this.httpCacheSend.start(this.mChatDao.getSQLiteDatabase());
            this.mConfig = RKCloudChatConfigManager.getInstance(this.mContext);
        }
        ROOT_DIR = String.format(Locale.US, "%s/Android/data/%s/%s/chat/", ChatUtils.getSdCardPath(), this.mContext.getPackageName(), SDK_ROOT_DIR);
        RKCloud.setMessageCallBack(1, new MessageReceiverProcess(this, this.mChatDao));
    }

    public boolean isBaseSDKInit() {
        if (!TextUtils.isEmpty(RKCloud.getUserName()) && this.mChatDao != null) {
            return true;
        }
        RKCloudLog.m121570w(TAG, "rkcloud basesdk is uninit.");
        return false;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseChat> queryAllChats() {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<RKCloudChatBaseChat> listQueryAllChats = this.mChatDao.queryAllChats();
        String str = TAG;
        RKCloudLog.m121565d(str, String.format("queryAllChats--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        RKCloudLog.m121565d(str, "results = " + listQueryAllChats);
        return listQueryAllChats;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseChat> queryAllGroups() {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<RKCloudChatBaseChat> listQueryAllGroupsInfo = this.mChatDao.queryAllGroupsInfo(RKCloud.getUserName(), 0);
        RKCloudLog.m121565d(TAG, String.format("queryAllGroups--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return listQueryAllGroupsInfo;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryAllMsgsByType(String str, String str2) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            RKCloudLog.m121568i(TAG, "queryAllMsgsByType -- chatId = " + str + ", type = " + str2);
            return this.mChatDao.queryAllMsgsByType(str.toLowerCase(Locale.US), str2);
        }
        RKCloudLog.m121570w(TAG, "queryAllMsgsByType--param is error.");
        return new ArrayList();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseChat> queryAllMyAttendedGroups() {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<RKCloudChatBaseChat> listQueryAllGroupsInfo = this.mChatDao.queryAllGroupsInfo(RKCloud.getUserName(), 2);
        RKCloudLog.m121565d(TAG, String.format("queryAllMyAttendedGroups--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return listQueryAllGroupsInfo;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseChat> queryAllMyCreatedGroups() {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<RKCloudChatBaseChat> listQueryAllGroupsInfo = this.mChatDao.queryAllGroupsInfo(RKCloud.getUserName(), 1);
        RKCloudLog.m121565d(TAG, String.format("queryAllMyCreatedGroups--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return listQueryAllGroupsInfo;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public RKCloudChatBaseChat queryChat(String str) {
        if (!isBaseSDKInit()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "queryChat--param is error.");
            return null;
        }
        RKCloudLog.m121568i(TAG, "queryChat -- chatId = " + str);
        String lowerCase = str.toLowerCase(Locale.US);
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(lowerCase);
        if (rKCloudChatBaseChatQueryChatBaseInfo != null && (rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
            if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime <= 0) {
                return null;
            }
            if (rKCloudChatBaseChatQueryChatBaseInfo.mUserLastSyncTime <= 0) {
                syncGroupUsers(lowerCase);
            }
        }
        return rKCloudChatBaseChatQueryChatBaseInfo;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public RKCloudChatBaseMessage queryChatMsg(String str) {
        if (!isBaseSDKInit()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "queryChatMsg--param is error.");
            return null;
        }
        RKCloudLog.m121568i(TAG, "queryChatMsg -- msgSerialNum = " + str);
        return this.mChatDao.queryChatMsg(str);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<String> queryGroupUsers(String str) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "queryGroupUsers--param is error.");
            return new ArrayList();
        }
        String str2 = TAG;
        RKCloudLog.m121568i(str2, "queryGroupUsers -- groupId = " + str);
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo != null && !(rKCloudChatBaseChatQueryChatBaseInfo instanceof SingleChat)) {
            if (rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat) {
                List<String> listQueryChatUsers = this.mChatDao.queryChatUsers(str);
                String userName = RKCloud.getUserName();
                if (listQueryChatUsers.contains(RKCloud.getUserName())) {
                    listQueryChatUsers.remove(RKCloud.getUserName());
                }
                listQueryChatUsers.add(0, userName);
                if (!TextUtils.isEmpty(rKCloudChatBaseChatQueryChatBaseInfo.mCreater) && !userName.equalsIgnoreCase(rKCloudChatBaseChatQueryChatBaseInfo.mCreater)) {
                    if (listQueryChatUsers.contains(rKCloudChatBaseChatQueryChatBaseInfo.mCreater)) {
                        listQueryChatUsers.remove(rKCloudChatBaseChatQueryChatBaseInfo.mCreater);
                    }
                    listQueryChatUsers.add(1, rKCloudChatBaseChatQueryChatBaseInfo.mCreater);
                }
                return listQueryChatUsers;
            }
            return null;
        }
        RKCloudLog.m121570w(str2, "queryGroupUsers--group is not exist.");
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(RKCloud.getUserName());
        arrayList.add(str);
        return arrayList;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryLocalHistoryChatMsgs(String str, long j11, int i11) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (!TextUtils.isEmpty(str) && j11 > 0 && i11 > 0) {
            String str2 = TAG;
            RKCloudLog.m121568i(str2, "queryLocalHistoryChatMsgs -- chatId = " + str + ", maxMsgCreasingId = " + j11 + ", limit = " + i11);
            String lowerCase = str.toLowerCase(Locale.US);
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<RKCloudChatBaseMessage> listQueryHistoryMsgsInChat = this.mChatDao.queryHistoryMsgsInChat(lowerCase, j11, i11);
            RKCloudLog.m121565d(str2, String.format("queryLocalHistoryChatMsgs--maxMsgId=%d, limit=%d, time=%dms", Long.valueOf(j11), Integer.valueOf(i11), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            return updateDowningOrSendingMsg(listQueryHistoryMsgsInChat);
        }
        RKCloudLog.m121570w(TAG, "queryLocalHistoryChatMsgs--param is error.");
        return new ArrayList();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<HashMap<RKCloudChatBaseChat, List<RKCloudChatBaseMessage>>> queryMessageKeyWord(String str) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "queryMessageKeyWord--param is error.");
            return new ArrayList();
        }
        RKCloudLog.m121568i(TAG, "queryMessageKeyWord -- keyword = " + str);
        return this.mChatDao.queryMessageKeyWord(str);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryNewChatMsgs(String str, long j11, int i11) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (!TextUtils.isEmpty(str) && 0 != j11 && i11 != 0) {
            RKCloudLog.m121568i(TAG, "queryNewChatMsgs -- chatId = " + str + ", minMsgId = " + j11 + ", limit = " + i11);
            return this.mChatDao.queryNewChatMsgs(str, j11, i11);
        }
        RKCloudLog.m121570w(TAG, "queryNewChatMsgs--param is error.");
        return new ArrayList();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long saveDraft(String str, String str2) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (!TextUtils.isEmpty(str) && (TextUtils.isEmpty(str2) || str2.length() <= 1024)) {
            RKCloudLog.m121568i(TAG, "saveDraft -- chatId = " + str + ", content = " + str2);
            return this.mChatDao.saveDraftContent(str.toLowerCase(Locale.US), str2);
        }
        RKCloudLog.m121570w(TAG, "saveDraft--param is error.");
        return 0L;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long setChatIsTop(String str, boolean z11) {
        long jCurrentTimeMillis = 0;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "setChatIsTop--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "setChatIsTop -- chatId = " + str + ", isTop = " + z11);
        String lowerCase = str.toLowerCase(Locale.US);
        this.mChatDao.addSingleChat(lowerCase);
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChats.IS_TOP, Integer.valueOf(z11 ? 1 : 0));
        if (z11) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        contentValues.put(ChatTableChats.SET_TOP_TIME, Long.valueOf(jCurrentTimeMillis));
        return this.mChatDao.updateChatInfo(lowerCase, contentValues);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long setRemindStatusInChat(String str, boolean z11) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "setRemindStatusInChat--param is error.");
            return 0L;
        }
        RKCloudLog.m121568i(TAG, "setRemindStatusInChat -- chatId = " + str + ", isRemind = " + z11);
        String lowerCase = str.toLowerCase(Locale.US);
        this.mChatDao.addSingleChat(lowerCase);
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChats.REMIND_STATUS, Integer.valueOf(z11 ? 1 : 0));
        return this.mChatDao.updateChatInfo(lowerCase, contentValues);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long updateBackgroundImageInChat(String str, String str2) {
        String str3;
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "updateBackgroundImageInChat--param is error.");
            return 0L;
        }
        String str4 = TAG;
        RKCloudLog.m121568i(str4, "updateBackgroundImageInChat -- chatId = " + str + ", imagePath = " + str2);
        String lowerCase = str.toLowerCase(Locale.US);
        if (!TextUtils.isEmpty(str2)) {
            File file = new File(str2);
            if (!file.exists()) {
                RKCloudLog.m121570w(str4, "updateBackgroundImageInChat--imagepath not exist.");
                return -1L;
            }
            str3 = String.format("%s%s/%s_%s", getUserRootDir(), DIR_BG_FLAG, lowerCase, Long.valueOf(System.currentTimeMillis()));
            File file2 = new File(str3);
            if (!file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
                RKCloudLog.m121570w(str4, "updateBackgroundImageInChat--create directory is error.");
                return -1L;
            }
            if (str2.contains(TEMP_DIR)) {
                if (!file.renameTo(file2)) {
                    RKCloudLog.m121570w(str4, "updateBackgroundImageInChat--rename file is error.");
                    return -1L;
                }
            } else if (!ChatUtils.copyFile(file, file2)) {
                RKCloudLog.m121570w(str4, "updateBackgroundImageInChat--copy file is error.");
                return -1L;
            }
        } else {
            str3 = "";
        }
        this.mChatDao.addSingleChat(lowerCase);
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChats.BGIMG_PATH, str3);
        return this.mChatDao.updateChatInfo(lowerCase, contentValues);
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long updateMsgStatusHasReaded(String str) {
        if (isBaseSDKInit() && !TextUtils.isEmpty(str)) {
            RKCloudLog.m121568i(TAG, "updateMsgStatusHasReaded -- msgSerialNum = " + str);
            return updateChatMsgStatus(str, RKCloudChatBaseMessage.MSG_STATUS.READED, false);
        }
        return 0L;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public long updateMsgsReadedInChat(String str) {
        if (!isBaseSDKInit()) {
            return 0L;
        }
        if (TextUtils.isEmpty(str)) {
            RKCloudLog.m121570w(TAG, "updateMsgsReadedInChat--param is error.");
            return 0L;
        }
        String str2 = TAG;
        RKCloudLog.m121568i(str2, "updateMsgsReadedInChat -- chatId = " + str);
        String lowerCase = str.toLowerCase(Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUpdateMsgsReadedInChat = this.mChatDao.updateMsgsReadedInChat(lowerCase);
        RKCloudLog.m121565d(str2, String.format("updateMsgsReadedInChat--time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return jUpdateMsgsReadedInChat;
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void modifyGroupDescription(final String str, final String str2, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "modifyGroupDescription--begin");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && rKCloudChatRequestCallBack != null) {
            if (!RKCloud.isSDKInitSuccess()) {
                rKCloudChatRequestCallBack.onFailed(4, null);
                return;
            }
            RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str2);
            if (rKCloudChatBaseChatQueryChatBaseInfo != null && (rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
                if (((GroupChat) rKCloudChatBaseChatQueryChatBaseInfo).getGroupDescription().equals(str)) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                    RKCloudLog.m121570w(str3, "modifyGroupDescription--end, reason:invite auth is not changed.");
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Request request = new Request(ChatHttpType.MODIFY_GROUP_INFO, RKCloud.getAPIHost(), ChatHttpApi.MODIFY_GROUP_INFO_URL);
                HashMap<String, String> map = new HashMap<>();
                request.params = map;
                map.put(C35197k.f132975C, str2);
                request.params.put("descri", str);
                request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.20
                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    public void onThreadResponse(Result result) {
                        int i11;
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "modifyGroupDescription--onThreadResponse--opCode=" + result.getResultCode());
                        if (3004 == result.getResultCode()) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str2);
                            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                            return;
                        }
                        if (result.getResultCode() == 0) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("remark", str);
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(str2, contentValues);
                        }
                        if (result.getResultCode() == 0) {
                            rKCloudChatRequestCallBack.onSuccess(str2);
                        } else {
                            int resultCode = result.getResultCode();
                            if (resultCode != 1) {
                                if (resultCode != 3011) {
                                    if (resultCode != 9999) {
                                        i11 = 1;
                                    } else {
                                        i11 = 3;
                                    }
                                } else {
                                    i11 = RKCloudChatErrorCode.CHAT_GROUP_UNMASTER;
                                }
                            } else {
                                i11 = 2;
                            }
                            rKCloudChatRequestCallBack.onFailed(i11, null);
                        }
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("modifyGroupDescription--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    }

                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    public void onThreadProgress(Progress progress) {
                    }
                };
                RKCloud.chatRequest(request);
                RKCloudLog.m121565d(str3, "modifyGroupDescription--end");
                return;
            }
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "modifyGroupDescription--end, reason:some params are error.");
            return;
        }
        RKCloudLog.m121570w(str3, "modifyGroupDescription--end, reason:some params is null.");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public void modifyGroupName(final String str, final String str2, final RKCloudChatRequestCallBack rKCloudChatRequestCallBack) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "modifyGroupName--begin");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && str.length() <= 100 && rKCloudChatRequestCallBack != null) {
            if (!RKCloud.isSDKInitSuccess()) {
                rKCloudChatRequestCallBack.onFailed(4, null);
                return;
            }
            RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(str2);
            if (rKCloudChatBaseChatQueryChatBaseInfo != null && (rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat)) {
                if (((GroupChat) rKCloudChatBaseChatQueryChatBaseInfo).getGroupName().equals(str)) {
                    rKCloudChatRequestCallBack.onSuccess(null);
                    RKCloudLog.m121570w(str3, "modifyGroupName--end, reason:group name is not changed.");
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Request request = new Request(ChatHttpType.MODIFY_GROUP_INFO, RKCloud.getAPIHost(), ChatHttpApi.MODIFY_GROUP_INFO_URL);
                HashMap<String, String> map = new HashMap<>();
                request.params = map;
                map.put(C35197k.f132975C, str2);
                request.params.put("gname", str);
                request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl.19
                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    public void onThreadResponse(Result result) {
                        int i11;
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, "modifyGroupName--onThreadResponse--opCode=" + result.getResultCode());
                        if (3004 == result.getResultCode()) {
                            RKCloudChatMessageManagerImpl.this.mChatDao.clearChatAllInfos(str2);
                            rKCloudChatRequestCallBack.onFailed(RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST, null);
                            return;
                        }
                        if (result.getResultCode() == 0) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("name", str);
                            RKCloudChatMessageManagerImpl.this.mChatDao.updateChatInfo(str2, contentValues);
                        }
                        if (result.getResultCode() == 0) {
                            rKCloudChatRequestCallBack.onSuccess(str2);
                        } else {
                            int resultCode = result.getResultCode();
                            if (resultCode != 1) {
                                if (resultCode != 3011) {
                                    if (resultCode != 9999) {
                                        i11 = 1;
                                    } else {
                                        i11 = 3;
                                    }
                                } else {
                                    i11 = RKCloudChatErrorCode.CHAT_GROUP_UNMASTER;
                                }
                            } else {
                                i11 = 2;
                            }
                            rKCloudChatRequestCallBack.onFailed(i11, null);
                        }
                        RKCloudLog.m121565d(RKCloudChatMessageManagerImpl.TAG, String.format("modifyGroupName--response time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    }

                    @Override // com.rongkecloud.sdkbase.HttpCallback
                    public void onThreadProgress(Progress progress) {
                    }
                };
                RKCloud.chatRequest(request);
                RKCloudLog.m121565d(str3, "modifyGroupName--end");
                return;
            }
            rKCloudChatRequestCallBack.onFailed(3, null);
            RKCloudLog.m121570w(str3, "modifyGroupName--end, reason:some params are error.");
            return;
        }
        RKCloudLog.m121570w(str3, "modifyGroupName--end, reason:some params is null.");
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryLocalChatMsgs(String str, int i11) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (!TextUtils.isEmpty(str) && i11 > 0) {
            String str2 = TAG;
            RKCloudLog.m121568i(str2, "queryLocalChatMsgs -- chatId = " + str + ", limit = " + i11);
            String lowerCase = str.toLowerCase(Locale.US);
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<RKCloudChatBaseMessage> listQueryMsgsInChat = this.mChatDao.queryMsgsInChat(lowerCase, i11);
            RKCloudLog.m121565d(str2, String.format("queryLocalChatMsgs--limit=%d, time=%dms", Integer.valueOf(i11), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            return updateDowningOrSendingMsg(listQueryMsgsInChat);
        }
        RKCloudLog.m121570w(TAG, "queryLocalChatMsgs--param is error.");
        return new ArrayList();
    }

    @Override // com.rongkecloud.chat.RKCloudChatMessageManager
    public List<RKCloudChatBaseMessage> queryLocalChatMsgs(String str, String str2, long j11) {
        if (!isBaseSDKInit()) {
            return new ArrayList();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && 0 != j11) {
            RKCloudLog.m121568i(TAG, "queryLocalChatMsgs -- chatId = " + str + ", msgId = " + str2 + ", onceCount = " + j11);
            return this.mChatDao.queryLocalChatMsgs(str, str2, j11);
        }
        RKCloudLog.m121570w(TAG, "queryLocalChatMsgs--param is error.");
        return new ArrayList();
    }
}
