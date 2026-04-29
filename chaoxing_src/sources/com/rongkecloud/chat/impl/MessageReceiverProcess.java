package com.rongkecloud.chat.impl;

import android.content.ContentValues;
import android.text.TextUtils;
import com.rongkecloud.chat.GroupChat;
import com.rongkecloud.chat.ImageMessage;
import com.rongkecloud.chat.RKCloudChatBaseChat;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.SingleChat;
import com.rongkecloud.chat.entity.CMG;
import com.rongkecloud.chat.entity.ChatPushMsg;
import com.rongkecloud.chat.entity.GMG;
import com.rongkecloud.chat.entity.GUP;
import com.rongkecloud.chat.entity.JMG;
import com.rongkecloud.chat.entity.LMG;
import com.rongkecloud.chat.entity.MCS;
import com.rongkecloud.chat.entity.MMS;
import com.rongkecloud.chat.entity.MRD;
import com.rongkecloud.chat.entity.MRV;
import com.rongkecloud.chat.entity.ODR;
import com.rongkecloud.chat.entity.RevokeMessage;
import com.rongkecloud.chat.entity.TRG;
import com.rongkecloud.chat.interfaces.RKCloudChatGroupCallBack;
import com.rongkecloud.chat.interfaces.RKCloudChatReceivedMsgCallBack;
import com.rongkecloud.chat.p437db.table.ChatTableChats;
import com.rongkecloud.chat.p437db.table.ChatTableMsgs;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MessageReceiverProcess implements RKCloud.MessageCallBack {
    private String TAG = getClass().getSimpleName();
    private final ChatDao mChatDao;
    private final RKCloudChatMessageManagerImpl rkCloudChatMessageManager;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0165 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void processReceivedMsgs(List<String> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    RKCloudLog.m121565d(this.TAG, "processReceivedMsgs--begin");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator<String> it = list.iterator();
                    while (true) {
                        boolean zProcessLMG = false;
                        if (!it.hasNext()) {
                            break;
                        }
                        ChatPushMsg chatPushMsgBuild = ChatPushMsg.build(it.next());
                        if (chatPushMsgBuild != null) {
                            String type = chatPushMsgBuild.getType();
                            if (MMS.TYPE.equals(type) || GMG.TYPE.equals(type)) {
                                arrayList.add(chatPushMsgBuild);
                            } else if (JMG.TYPE.equals(type)) {
                                processMoreMsgs(arrayList);
                                arrayList.clear();
                                processJMG((JMG) chatPushMsgBuild);
                            } else {
                                if (LMG.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    zProcessLMG = processLMG((LMG) chatPushMsgBuild);
                                } else if (GUP.TYPE.equals(type)) {
                                    GUP gup = (GUP) chatPushMsgBuild;
                                    if (!RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(gup.groupId)) {
                                        RKCloudChatMessageManagerImpl.mRecordGroupIds.add(gup.groupId);
                                    }
                                } else if (RevokeMessage.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processMSR((RevokeMessage) chatPushMsgBuild);
                                } else if (CMG.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processCMG((CMG) chatPushMsgBuild);
                                } else if (MRV.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processMRV((MRV) chatPushMsgBuild);
                                } else if (MRD.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processMRD((MRD) chatPushMsgBuild);
                                } else if (MCS.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processMCS((MCS) chatPushMsgBuild);
                                } else if (TRG.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processTRG((TRG) chatPushMsgBuild);
                                } else if (ODR.TYPE.equals(type)) {
                                    processMoreMsgs(arrayList);
                                    arrayList.clear();
                                    processODR((ODR) chatPushMsgBuild);
                                }
                                if (!TextUtils.isEmpty(chatPushMsgBuild.chatId) && chatPushMsgBuild.f113874sl > 0 && zProcessLMG) {
                                    if (map.containsKey(chatPushMsgBuild.chatId)) {
                                        map.put(chatPushMsgBuild.chatId, Long.valueOf(chatPushMsgBuild.f113874sl));
                                    } else {
                                        long jLongValue = ((Long) map.get(chatPushMsgBuild.chatId)).longValue();
                                        long j11 = chatPushMsgBuild.f113874sl;
                                        if (jLongValue > j11) {
                                            map.put(chatPushMsgBuild.chatId, Long.valueOf(j11));
                                        }
                                    }
                                }
                            }
                            zProcessLMG = true;
                            if (!TextUtils.isEmpty(chatPushMsgBuild.chatId)) {
                                if (map.containsKey(chatPushMsgBuild.chatId)) {
                                }
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        processMoreMsgs(arrayList);
                    }
                    Iterator<String> it2 = RKCloudChatMessageManagerImpl.mRecordGroupIds.iterator();
                    while (it2.hasNext()) {
                        this.rkCloudChatMessageManager.syncGroupInfo(it2.next());
                    }
                    RKCloudChatMessageManagerImpl.mRecordGroupIds.clear();
                    RKCloudLog.m121565d(this.TAG, String.format("processReceivedMsgs--total time=%dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    RKCloudLog.m121565d(this.TAG, "processReceivedMsgs--end");
                    if (map.size() == 0) {
                        return;
                    }
                    for (String str : map.keySet()) {
                        if (0 == this.mChatDao.getChatSl(str)) {
                            this.mChatDao.updateChatSl(str, ((Long) map.get(str)).longValue());
                        }
                    }
                }
            } finally {
            }
        }
    }

    private void processCMG(CMG cmg) {
        RKCloudLog.m121565d(this.TAG, "processCMG--begin");
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(cmg.groupId);
        if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
            if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime > 0) {
                ContentValues contentValues = new ContentValues();
                if (!TextUtils.isEmpty(cmg.groupName)) {
                    contentValues.put("name", cmg.groupName);
                }
                if (!TextUtils.isEmpty(cmg.groupDescription)) {
                    contentValues.put("remark", cmg.groupDescription);
                }
                int i11 = cmg.remindStatus;
                if (-1 != i11) {
                    contentValues.put(ChatTableChats.REMIND_STATUS, Integer.valueOf(i11 == 0 ? 1 : 0));
                }
                this.mChatDao.updateChatInfo(cmg.groupId, contentValues);
                if (this.rkCloudChatMessageManager.mGroupListener != null) {
                    if (!TextUtils.isEmpty(cmg.groupName)) {
                        this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(cmg.groupId);
                        this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(cmg.groupId, 1);
                    }
                    if (!TextUtils.isEmpty(cmg.groupDescription)) {
                        this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(cmg.groupId);
                        this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(cmg.groupId, 2);
                    }
                }
            }
        } else if (!RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(cmg.groupId)) {
            RKCloudChatMessageManagerImpl.mRecordGroupIds.add(cmg.groupId);
        }
        RKCloudLog.m121565d(this.TAG, "processCMG--end");
    }

    private void processJMG(JMG jmg) {
        RKCloudLog.m121565d(this.TAG, "processJMG--begin");
        RKCloudChatBaseMessage rKCloudChatBaseMessageCreateJoinEventMsg = this.rkCloudChatMessageManager.createJoinEventMsg(jmg.groupId, jmg.inviter, ChatUtils.splitString(jmg.invitees), jmg.time);
        if (rKCloudChatBaseMessageCreateJoinEventMsg != null) {
            rKCloudChatBaseMessageCreateJoinEventMsg.f113878sl = jmg.f113874sl;
            this.mChatDao.addChatMsg(GroupChat.CHAT_TYPE, rKCloudChatBaseMessageCreateJoinEventMsg);
            RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(jmg.groupId);
            if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
                if (System.currentTimeMillis() - rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime >= 600000 && !RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(jmg.groupId)) {
                    RKCloudChatMessageManagerImpl.mRecordGroupIds.add(jmg.groupId);
                }
                if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime > 0) {
                    this.mChatDao.updateGroupUserCount(jmg.groupId, jmg.groupUserCount);
                    this.mChatDao.addGroupUsers(jmg.groupId, ChatUtils.splitString(jmg.invitees));
                    RKCloudChatGroupCallBack rKCloudChatGroupCallBack = this.rkCloudChatMessageManager.mGroupListener;
                    if (rKCloudChatGroupCallBack != null) {
                        rKCloudChatGroupCallBack.onGroupInfoChanged(jmg.groupId);
                        this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(jmg.groupId, 4);
                        this.rkCloudChatMessageManager.mGroupListener.onGroupUsersChanged(jmg.groupId);
                    }
                    RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack = this.rkCloudChatMessageManager.mReceivedMsgListener;
                    if (rKCloudChatReceivedMsgCallBack != null) {
                        rKCloudChatReceivedMsgCallBack.onReceivedMsg(rKCloudChatBaseChatQueryChatBaseInfo, rKCloudChatBaseMessageCreateJoinEventMsg);
                    }
                }
            } else if (!RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(jmg.groupId)) {
                RKCloudChatMessageManagerImpl.mRecordGroupIds.add(jmg.groupId);
            }
        }
        RKCloudLog.m121565d(this.TAG, "processJMG--end");
    }

    private boolean processLMG(LMG lmg) {
        int i11;
        RKCloudChatGroupCallBack rKCloudChatGroupCallBack;
        RKCloudLog.m121565d(this.TAG, "processLMG--begin");
        if ((2 == lmg.leaveType && lmg.leaver.equalsIgnoreCase(RKCloud.getUserName())) || 3 == (i11 = lmg.leaveType)) {
            RKCloudChatMessageManagerImpl.mRecordGroupIds.remove(lmg.groupId);
            long jClearChatAllInfos = this.mChatDao.clearChatAllInfos(lmg.groupId);
            if (jClearChatAllInfos > 0 && (rKCloudChatGroupCallBack = this.rkCloudChatMessageManager.mGroupListener) != null) {
                rKCloudChatGroupCallBack.onGroupRemoved(lmg.groupId, lmg.leaveType);
            }
            RKCloudLog.m121565d(this.TAG, "processLMG--end, reason:kicked from group or group has been dissolved. result=" + jClearChatAllInfos);
            return false;
        }
        if (1 == i11 || 2 == i11) {
            RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(lmg.groupId);
            if (rKCloudChatBaseChatQueryChatBaseInfo == null) {
                RKCloudChatMessageManagerImpl.mRecordGroupIds.remove(lmg.groupId);
                RKCloudLog.m121565d(this.TAG, "processLMG--end, reason:group info is not exist.");
                return false;
            }
            RKCloudChatBaseMessage rKCloudChatBaseMessageCreateLeaveEventMsg = this.rkCloudChatMessageManager.createLeaveEventMsg(lmg.leaveType, lmg.groupId, lmg.leaver, lmg.time);
            if (rKCloudChatBaseMessageCreateLeaveEventMsg != null) {
                rKCloudChatBaseMessageCreateLeaveEventMsg.f113878sl = lmg.f113874sl;
                this.mChatDao.addChatMsg(GroupChat.CHAT_TYPE, rKCloudChatBaseMessageCreateLeaveEventMsg);
                this.mChatDao.updateGroupUserCount(lmg.groupId, lmg.groupUserCount);
                this.mChatDao.deleteGroupUsers(lmg.groupId, lmg.leaver);
                if (System.currentTimeMillis() - rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime >= 600000 && !RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(lmg.groupId)) {
                    RKCloudChatMessageManagerImpl.mRecordGroupIds.add(lmg.groupId);
                }
                RKCloudChatGroupCallBack rKCloudChatGroupCallBack2 = this.rkCloudChatMessageManager.mGroupListener;
                if (rKCloudChatGroupCallBack2 != null) {
                    rKCloudChatGroupCallBack2.onGroupInfoChanged(lmg.groupId);
                    this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(lmg.groupId, 4);
                    this.rkCloudChatMessageManager.mGroupListener.onGroupUsersChanged(lmg.groupId);
                }
                RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack = this.rkCloudChatMessageManager.mReceivedMsgListener;
                if (rKCloudChatReceivedMsgCallBack != null) {
                    rKCloudChatReceivedMsgCallBack.onReceivedMsg(rKCloudChatBaseChatQueryChatBaseInfo, rKCloudChatBaseMessageCreateLeaveEventMsg);
                }
                return true;
            }
        }
        RKCloudLog.m121565d(this.TAG, "processLMG--end");
        return false;
    }

    private void processMCS(MCS mcs) {
        RKCloudLog.m121565d(this.TAG, "processMCS--begin");
        if (this.mChatDao.queryChatMsg(mcs.msgSerialNum) != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(ChatTableMsgs.CUSTOM_RECEIPT, mcs.receiptValue);
            this.mChatDao.updateChatMsg(mcs.msgSerialNum, contentValues);
        }
        RKCloudLog.m121565d(this.TAG, "processMCS--end");
    }

    private void processMRD(MRD mrd) {
        RKCloudLog.m121565d(this.TAG, "processMRD--begin");
        if (this.mChatDao.queryChatMsg(mrd.msgSerialNum) != null) {
            this.rkCloudChatMessageManager.updateChatMsgStatus(mrd.msgSerialNum, RKCloudChatBaseMessage.MSG_STATUS.READED, true);
        }
        RKCloudLog.m121565d(this.TAG, "processMRD--end");
    }

    private void processMRV(MRV mrv) {
        RKCloudLog.m121565d(this.TAG, "processMRV--begin");
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(mrv.msgSerialNum);
        if (rKCloudChatBaseMessageQueryChatMsg != null && rKCloudChatBaseMessageQueryChatMsg.getStatus() != RKCloudChatBaseMessage.MSG_STATUS.READED) {
            this.rkCloudChatMessageManager.updateChatMsgStatus(mrv.msgSerialNum, RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED, true);
        }
        RKCloudLog.m121565d(this.TAG, "processMRV--end");
    }

    private void processMSR(RevokeMessage revokeMessage) {
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = this.mChatDao.queryChatMsg(revokeMessage.getRevokeMsgId());
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            return;
        }
        RKCloudChatBaseMessage.MSG_STATUS msg_status = RKCloudChatBaseMessage.MSG_STATUS.MESSAGE_REVOKE;
        rKCloudChatBaseMessageQueryChatMsg.mStatus = msg_status;
        this.rkCloudChatMessageManager.updateChatMsgStatus(rKCloudChatBaseMessageQueryChatMsg.mMsgSerialNum, msg_status, true);
        this.rkCloudChatMessageManager.updateChatUnReadCount(rKCloudChatBaseMessageQueryChatMsg.getChatId());
        this.rkCloudChatMessageManager.mReceivedMsgListener.onMsgHasChanged(revokeMessage.getRevokeMsgId());
    }

    private void processMoreMsgs(List<ChatPushMsg> list) throws Throwable {
        long j11;
        if (!this.rkCloudChatMessageManager.isBaseSDKInit()) {
            RKCloudLog.m121570w(this.TAG, "processMoreMsgs do nothing , because sdk not init.");
            return;
        }
        if (list == null || list.size() == 0) {
            RKCloudLog.m121570w(this.TAG, "processMoreMsgs do nothing , because data size was 0.");
            return;
        }
        if (1 == list.size()) {
            ChatPushMsg chatPushMsg = list.get(0);
            RKCloudChatBaseMessage rKCloudChatBaseMessageBuildReceivedMMS = MMS.TYPE.equals(chatPushMsg.getType()) ? this.rkCloudChatMessageManager.buildReceivedMMS((MMS) chatPushMsg) : GMG.TYPE.equals(chatPushMsg.getType()) ? this.rkCloudChatMessageManager.buildReceivedGMG((GMG) chatPushMsg) : null;
            if (rKCloudChatBaseMessageBuildReceivedMMS != null) {
                rKCloudChatBaseMessageBuildReceivedMMS.f113878sl = chatPushMsg.f113874sl;
                processSingleMsg(rKCloudChatBaseMessageBuildReceivedMMS);
                return;
            }
            return;
        }
        RKCloudLog.m121565d(this.TAG, "processMoreMsgs--begin, count=" + list.size());
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildReceivedGMG = null;
        for (ChatPushMsg chatPushMsg2 : list) {
            if (MMS.TYPE.equals(chatPushMsg2.getType())) {
                rKCloudChatBaseMessageBuildReceivedGMG = this.rkCloudChatMessageManager.buildReceivedMMS((MMS) chatPushMsg2);
            } else if (GMG.TYPE.equals(chatPushMsg2.getType())) {
                rKCloudChatBaseMessageBuildReceivedGMG = this.rkCloudChatMessageManager.buildReceivedGMG((GMG) chatPushMsg2);
            }
            if (rKCloudChatBaseMessageBuildReceivedGMG != null) {
                if (SingleChat.CHAT_TYPE.equals(rKCloudChatBaseMessageBuildReceivedGMG.mChatType)) {
                    if (!arrayList.contains(rKCloudChatBaseMessageBuildReceivedGMG.mChatId)) {
                        arrayList.add(rKCloudChatBaseMessageBuildReceivedGMG.mChatId);
                    }
                } else if (GroupChat.CHAT_TYPE.equals(rKCloudChatBaseMessageBuildReceivedGMG.mChatType) && !arrayList2.contains(rKCloudChatBaseMessageBuildReceivedGMG.mChatId)) {
                    arrayList2.add(rKCloudChatBaseMessageBuildReceivedGMG.mChatId);
                }
                if (!map.containsKey(rKCloudChatBaseMessageBuildReceivedGMG.mChatId)) {
                    map.put(rKCloudChatBaseMessageBuildReceivedGMG.mChatId, new ArrayList(list.size()));
                }
                ((List) map.get(rKCloudChatBaseMessageBuildReceivedGMG.mChatId)).add(rKCloudChatBaseMessageBuildReceivedGMG);
                if (("IMAGE".equals(rKCloudChatBaseMessageBuildReceivedGMG.getType()) || "VIDEO".equals(rKCloudChatBaseMessageBuildReceivedGMG.getType())) && TextUtils.isEmpty(rKCloudChatBaseMessageBuildReceivedGMG.mThumbPath) && !this.rkCloudChatMessageManager.mDownThumbMsgs.containsKey(rKCloudChatBaseMessageBuildReceivedGMG.mMsgSerialNum)) {
                    arrayList3.add(rKCloudChatBaseMessageBuildReceivedGMG);
                }
            }
        }
        long jBatchAddChatMsgs = this.mChatDao.batchAddChatMsgs(map, arrayList, arrayList2);
        RKCloudLog.m121565d(this.TAG, "processMoreMsgs--realInsertMsgCount=" + jBatchAddChatMsgs);
        long j12 = 0;
        if (jBatchAddChatMsgs <= 0) {
            return;
        }
        Set<String> setKeySet = map.keySet();
        Map<String, RKCloudChatBaseChat> mapQueryChatInfosByChatIds = this.mChatDao.queryChatInfosByChatIds(setKeySet);
        HashMap map2 = new HashMap();
        for (String str : setKeySet) {
            RKCloudChatBaseChat rKCloudChatBaseChat = mapQueryChatInfosByChatIds.get(str);
            if (arrayList2.contains(str)) {
                if (rKCloudChatBaseChat != null) {
                    j11 = j12;
                    if (System.currentTimeMillis() - rKCloudChatBaseChat.mInfoLastSyncTime >= 600000) {
                    }
                } else {
                    j11 = j12;
                }
                if (!RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(rKCloudChatBaseChat.mChatId)) {
                    RKCloudChatMessageManagerImpl.mRecordGroupIds.add(rKCloudChatBaseChat.mChatId);
                }
            } else {
                j11 = j12;
            }
            if (rKCloudChatBaseChat != null && (!GroupChat.CHAT_TYPE.equals(rKCloudChatBaseChat.getChatType()) || rKCloudChatBaseChat.mInfoLastSyncTime > j11)) {
                if (map.get(str) != null && ((List) map.get(str)).size() != 0) {
                    for (int i11 = 0; i11 < ((List) map.get(str)).size(); i11++) {
                        if (((List) map.get(str)).get(i11) instanceof ImageMessage) {
                            try {
                                JSONObject jSONObject = new JSONObject(((RKCloudChatBaseMessage) ((List) map.get(str)).get(i11)).getExtension());
                                if (TextUtils.isEmpty(jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND))) {
                                    ((RKCloudChatBaseMessage) ((List) map.get(str)).get(i11)).mExtension = "";
                                } else {
                                    ((RKCloudChatBaseMessage) ((List) map.get(str)).get(i11)).mExtension = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
                                }
                                ((RKCloudChatBaseMessage) ((List) map.get(str)).get(i11)).mImageWidth = jSONObject.getInt("width");
                                ((RKCloudChatBaseMessage) ((List) map.get(str)).get(i11)).mImageHeight = jSONObject.getInt("height");
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
                map2.put(rKCloudChatBaseChat, (List) map.get(str));
            }
            j12 = j11;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.rkCloudChatMessageManager.realDownMediaMMS((RKCloudChatBaseMessage) it.next(), true, null);
        }
        RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack = this.rkCloudChatMessageManager.mReceivedMsgListener;
        if (rKCloudChatReceivedMsgCallBack != null) {
            rKCloudChatReceivedMsgCallBack.onReceivedMsgs(map2);
        }
        RKCloudLog.m121565d(this.TAG, "processMoreMsgs--end");
    }

    private void processODR(ODR odr) {
        RKCloudLog.m121565d(this.TAG, "processODR--begin");
        if (this.mChatDao.queryChatBaseInfo(odr.chatId) != null) {
            this.rkCloudChatMessageManager.updateMsgsReadedInChat(odr.chatId);
            if (this.rkCloudChatMessageManager.mReceivedMsgListener != null) {
                List<RKCloudChatBaseMessage> listQueryChatMsgs = this.mChatDao.queryChatMsgs(odr.chatId, 0L, 1);
                if (listQueryChatMsgs.size() > 0) {
                    this.rkCloudChatMessageManager.mReceivedMsgListener.onMsgHasChanged(listQueryChatMsgs.get(0).getMsgSerialNum());
                }
            }
        }
        RKCloudLog.m121565d(this.TAG, "processODR--end");
    }

    private void processSingleMsg(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack;
        RKCloudLog.m121565d(this.TAG, "processSingleMsg--begin");
        if (this.mChatDao.addChatMsg(rKCloudChatBaseMessage.mChatType, rKCloudChatBaseMessage) <= 0) {
            return;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = this.mChatDao.queryChatBaseInfo(rKCloudChatBaseMessage.getChatId());
        if (SingleChat.CHAT_TYPE.equals(rKCloudChatBaseMessage.mChatType)) {
            RKCloudChatReceivedMsgCallBack rKCloudChatReceivedMsgCallBack2 = this.rkCloudChatMessageManager.mReceivedMsgListener;
            if (rKCloudChatReceivedMsgCallBack2 != null) {
                rKCloudChatReceivedMsgCallBack2.onReceivedMsg(rKCloudChatBaseChatQueryChatBaseInfo, rKCloudChatBaseMessage);
            }
        } else if (GroupChat.CHAT_TYPE.equals(rKCloudChatBaseMessage.mChatType)) {
            if (rKCloudChatBaseChatQueryChatBaseInfo != null) {
                if (System.currentTimeMillis() - rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime >= 600000 && !RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(rKCloudChatBaseMessage.mChatId)) {
                    RKCloudChatMessageManagerImpl.mRecordGroupIds.add(rKCloudChatBaseMessage.mChatId);
                }
                if (rKCloudChatBaseChatQueryChatBaseInfo.mInfoLastSyncTime > 0 && (rKCloudChatReceivedMsgCallBack = this.rkCloudChatMessageManager.mReceivedMsgListener) != null) {
                    rKCloudChatReceivedMsgCallBack.onReceivedMsg(rKCloudChatBaseChatQueryChatBaseInfo, rKCloudChatBaseMessage);
                }
            } else if (!RKCloudChatMessageManagerImpl.mRecordGroupIds.contains(rKCloudChatBaseMessage.mChatId)) {
                RKCloudChatMessageManagerImpl.mRecordGroupIds.add(rKCloudChatBaseMessage.mChatId);
            }
        }
        if (("IMAGE".equals(rKCloudChatBaseMessage.getType()) || "VIDEO".equals(rKCloudChatBaseMessage.getType())) && TextUtils.isEmpty(rKCloudChatBaseMessage.mThumbPath) && !this.rkCloudChatMessageManager.mDownThumbMsgs.containsKey(rKCloudChatBaseMessage.mMsgSerialNum)) {
            this.rkCloudChatMessageManager.realDownMediaMMS(rKCloudChatBaseMessage, true, null);
        }
        RKCloudLog.m121565d(this.TAG, "processSingleMsg--end");
    }

    private void processTRG(TRG trg) {
        RKCloudLog.m121565d(this.TAG, "processTRG--begin");
        if (this.mChatDao.queryChatBaseInfo(trg.groupId) != null) {
            this.mChatDao.updateGroupCreater(trg.groupId, trg.groupCreater);
            this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(trg.groupId);
            this.rkCloudChatMessageManager.mGroupListener.onGroupInfoChanged(trg.groupId, 3);
        }
        RKCloudLog.m121565d(this.TAG, "processTRG--end");
    }

    @Override // com.rongkecloud.sdkbase.RKCloud.MessageCallBack
    public void onMessageReceive(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        processReceivedMsgs(arrayList2);
    }

    public MessageReceiverProcess(RKCloudChatMessageManagerImpl rKCloudChatMessageManagerImpl, ChatDao chatDao) {
        this.rkCloudChatMessageManager = rKCloudChatMessageManagerImpl;
        this.mChatDao = chatDao;
    }
}
