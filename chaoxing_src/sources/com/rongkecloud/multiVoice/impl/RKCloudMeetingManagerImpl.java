package com.rongkecloud.multiVoice.impl;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.hardware.Camera;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.chaoxing.mobile.forward.C13436b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.constants.RKConfServerErrorCode;
import com.rongke.jni.RongKeJNI;
import com.rongkecloud.foundation.common.util.LooperExecutor;
import com.rongkecloud.multiVoice.RKCloudMeetingInfo;
import com.rongkecloud.multiVoice.RKCloudMeetingInvitedInfoBean;
import com.rongkecloud.multiVoice.RKCloudMeetingManager;
import com.rongkecloud.multiVoice.RKCloudMeetingMuteType;
import com.rongkecloud.multiVoice.RKCloudMeetingRole;
import com.rongkecloud.multiVoice.RKCloudMeetingType;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import com.rongkecloud.multiVoice.RKCloudVMRslType;
import com.rongkecloud.multiVoice.RKMeetingCameraDevice;
import com.rongkecloud.multiVoice.RKVMVideoQuality;
import com.rongkecloud.multiVoice.dao.MeetingDao;
import com.rongkecloud.multiVoice.dao.MeetingUserColumns;
import com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack;
import com.rongkecloud.multiVoice.util.MeetingAudioUtils;
import com.rongkecloud.multiVoice.util.Util;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.SurfaceViewRenderer;
import p921rh.C39569b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudMeetingManagerImpl extends RKCloudMeetingManager implements RongKeJNI.StatusListener, RKCloud.MessageCallBack {
    private static final int MSG_WHAT_EVENT_CALL_STATE = 1;
    private static final int MSG_WHAT_EVENT_MEETING_STATE = 5;
    private static final int MSG_WHAT_EVENT_USER_STATE = 2;
    private static final int MSG_WHAT_RK_GET_MEETING_INFO = 3;
    private static final int MSG_WHAT_RK_PARSE_MEETING_RESULT = 4;
    private static final String TAG = "RKCloudMeetingManagerImpl";
    private static final int TASK_DIAL_TIME_OUT = 15;
    private static int mCaptureHeight;
    private static int mCaptureWidth;
    private static RKCloudMeetingManagerImpl mInstance;
    private Request getRoomRequest;
    private LooperExecutor looperExecutor;
    private AudioManager mAudioManager;
    private String mCallId;
    private RKCloudMeetingStateCallBack mCallStateCallBack;
    private DialTimer mDialTimer;
    private RongKeJNI mEngine;
    private MeetingDao mMeetingDao;
    private String mMeetingId;
    private String mPreFix;
    private SurfaceViewRenderer mRemoteSurfaceView;
    private String mRoomId;
    private String mRs;
    private int mTcpPort;
    private int meetingType;
    private String uiRoomId;
    private int mCallNo = -1;
    private int mRegid = -1;
    private int mCameraId = -1;
    private int mOrientation = 1;
    private int mHangupReason = 0;
    private RKCloudMeetingRole roleType = RKCloudMeetingRole.RKMEETING_ROLE_GUEST;
    private RKCloudMeetingInfoImpl mCurrentMeetingInfo = new RKCloudMeetingInfoImpl();
    private Handler mHandler = new Handler(RKCloud.getContext().getMainLooper(), new Handler.Callback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) throws Throwable {
            int i11 = message.what;
            int i12 = 1;
            if (i11 != 1) {
                int i13 = 6;
                if (i11 == 2) {
                    HashMap map = (HashMap) message.obj;
                    String str = (String) map.get(C41199a.f149530c);
                    int i14 = Integer.parseInt((String) map.get("state"));
                    switch (i14) {
                        case 1:
                            break;
                        case 2:
                            i12 = 2;
                            break;
                        case 3:
                            i12 = 3;
                            break;
                        case 4:
                            i12 = 4;
                            break;
                        case 5:
                            i12 = 7;
                            break;
                        case 6:
                            i12 = 6;
                            break;
                        case 7:
                            i12 = 9;
                            break;
                        default:
                            switch (i14) {
                                case 13:
                                    i12 = 13;
                                    break;
                                case 14:
                                    i12 = 14;
                                    break;
                                case 15:
                                    i12 = 15;
                                    break;
                                case 16:
                                    i12 = 16;
                                    break;
                                case 17:
                                    i12 = 17;
                                    break;
                                case 18:
                                    i12 = 18;
                                    break;
                                case 19:
                                    i12 = 19;
                                    break;
                                default:
                                    i12 = 0;
                                    break;
                            }
                    }
                    RKCloudMeetingManagerImpl.this.processUserChanged(str, i12);
                } else if (i11 == 3) {
                    if (RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.callState != 0) {
                        RKCloudMeetingManagerImpl.this.syncMeetingInfo();
                    }
                } else if (i11 == 4) {
                    RKCloudMeetingManagerImpl.this.parseMeetingInfos((String) message.obj);
                } else if (i11 == 5) {
                    int i15 = Integer.parseInt((String) ((HashMap) message.obj).get("state"));
                    if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                        switch (i15) {
                            case 8:
                                i13 = 2;
                                break;
                            case 9:
                                RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.currentMeetingAudioState = true;
                                i13 = 3;
                                break;
                            case 10:
                                RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.currentMeetingAudioState = false;
                                i13 = 4;
                                break;
                            case 11:
                                RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.currentMeetingVideoState = true;
                                i13 = 5;
                                break;
                            case 12:
                                RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.currentMeetingVideoState = false;
                                break;
                            default:
                                i13 = 0;
                                break;
                        }
                        RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfStateChangeCallBack(i13);
                    }
                }
            } else if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                RKCloudMeetingManagerImpl.this.mCallStateCallBack.onCallStateCallback(message.arg1, message.arg2);
            }
            return false;
        }
    });

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class DialTimer {
        private Timer timer = null;

        public DialTimer() {
        }

        public void stop() {
            this.timer.cancel();
            RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "stop---dialtimer cancle");
        }

        public void start() {
            RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "start---dialtimer schedule begin");
            Timer timer = new Timer();
            this.timer = timer;
            timer.schedule(new TimerTask() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.DialTimer.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    RKCloudLog.m121568i(RKCloudMeetingManagerImpl.TAG, "start---dialtimer schedule run");
                    RKCloudMeetingManagerImpl.this.mHangupReason = 4003;
                    RKCloudMeetingManagerImpl.this.mEngine.hangup(RKCloudMeetingManagerImpl.this.mCallNo);
                    RKCloudMeetingManagerImpl rKCloudMeetingManagerImpl = RKCloudMeetingManagerImpl.this;
                    rKCloudMeetingManagerImpl.sendCallStateMessage(4, rKCloudMeetingManagerImpl.mHangupReason);
                    RKCloudMeetingManagerImpl.this.switchToIdle();
                }
            }, 15000L);
            RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "start---dialtimer schedule end");
        }
    }

    private void hold(final boolean z11) {
        if (-1 == this.mCallNo) {
            return;
        }
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (-1 != RKCloudMeetingManagerImpl.this.mCallNo) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, String.format("hold--callno=%s, holdstatus=%s", Integer.valueOf(RKCloudMeetingManagerImpl.this.mCallNo), Boolean.valueOf(z11)));
                    RKCloudMeetingManagerImpl.this.mEngine.hold(RKCloudMeetingManagerImpl.this.mCallNo, z11 ? 1 : 0);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processUserChanged(String str, int i11) {
        switch (i11) {
            case 1:
                RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl = new RKCloudMeetingUserBeanImpl();
                rKCloudMeetingUserBeanImpl.account = str;
                rKCloudMeetingUserBeanImpl.memberState = 1;
                rKCloudMeetingUserBeanImpl.audioState = 2;
                rKCloudMeetingUserBeanImpl.videoState = 2;
                rKCloudMeetingUserBeanImpl.role = 2;
                rKCloudMeetingUserBeanImpl.shareState = 0;
                this.mMeetingDao.addUser(rKCloudMeetingUserBeanImpl);
                break;
            case 2:
            case 9:
                this.mMeetingDao.delUser(str);
                break;
            case 3:
            case 4:
                ContentValues contentValues = new ContentValues();
                contentValues.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(4 != i11 ? 2 : 1));
                this.mMeetingDao.updateUser(str, contentValues);
                break;
            case 5:
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put(MeetingUserColumns.AUDIO_STATE, (Integer) 3);
                this.mMeetingDao.updateUser(str, contentValues2);
                break;
            case 6:
            case 7:
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(7 != i11 ? 2 : 1));
                this.mMeetingDao.updateUser(str, contentValues3);
                break;
            case 8:
                ContentValues contentValues4 = new ContentValues();
                contentValues4.put(MeetingUserColumns.VIDEO_STATE, (Integer) 3);
                this.mMeetingDao.updateUser(str, contentValues4);
                break;
            case 13:
            case 14:
                ContentValues contentValues5 = new ContentValues();
                contentValues5.put("role", Integer.valueOf(13 != i11 ? 2 : 1));
                this.mMeetingDao.updateUser(str, contentValues5);
                break;
            case 15:
            case 16:
                ContentValues contentValues6 = new ContentValues();
                contentValues6.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(15 == i11 ? 1 : 0));
                this.mMeetingDao.updateUser(str, contentValues6);
                this.mCurrentMeetingInfo.currentMeetingShareState = 15 == i11;
                break;
            case 17:
            case 18:
                ContentValues contentValues7 = new ContentValues();
                contentValues7.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(17 != i11 ? 2 : 3));
                this.mMeetingDao.updateUser(str, contentValues7);
                break;
            case 19:
                RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl2 = new RKCloudMeetingUserBeanImpl();
                rKCloudMeetingUserBeanImpl2.account = str;
                rKCloudMeetingUserBeanImpl2.memberState = 1;
                rKCloudMeetingUserBeanImpl2.audioState = 4;
                rKCloudMeetingUserBeanImpl2.videoState = 2;
                rKCloudMeetingUserBeanImpl2.role = 2;
                rKCloudMeetingUserBeanImpl2.shareState = 0;
                this.mMeetingDao.addUser(rKCloudMeetingUserBeanImpl2);
                break;
        }
        RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack = this.mCallStateCallBack;
        if (rKCloudMeetingStateCallBack != null) {
            rKCloudMeetingStateCallBack.onConfMemberStateChangeCallBack(str, i11);
        }
    }

    private void setAudioMode(boolean z11) {
        if (!z11) {
            this.mAudioManager.setMode(0);
            this.mAudioManager.setSpeakerphoneOn(false);
            return;
        }
        this.mAudioManager.setSpeakerphoneOn(false);
        int audioMode = MeetingAudioUtils.getAudioMode();
        if (this.mAudioManager.getMode() != audioMode) {
            this.mAudioManager.setMode(audioMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchToIdle() {
        this.mHangupReason = 1;
        this.mCallNo = -1;
        this.mRs = null;
        this.mRoomId = null;
        this.mMeetingId = null;
        this.mPreFix = null;
        this.mMeetingDao.clearAllDatas();
        this.mCurrentMeetingInfo.clear();
        DialTimer dialTimer = this.mDialTimer;
        if (dialTimer != null) {
            dialTimer.stop();
            this.mDialTimer = null;
        }
        setAudioMode(false);
        this.mHandler.removeMessages(3);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl$14 */
    public static /* synthetic */ class C3005814 {
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$multiVoice$RKCloudMeetingMuteType;
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$multiVoice$RKVMVideoQuality;

        static {
            int[] iArr = new int[RKVMVideoQuality.values().length];
            $SwitchMap$com$rongkecloud$multiVoice$RKVMVideoQuality = iArr;
            try {
                iArr[RKVMVideoQuality.VIDEO_QUALITY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$rongkecloud$multiVoice$RKVMVideoQuality[RKVMVideoQuality.VIDEO_QUALITY_MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$rongkecloud$multiVoice$RKVMVideoQuality[RKVMVideoQuality.VIDEO_QUALITY_HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RKCloudMeetingMuteType.values().length];
            $SwitchMap$com$rongkecloud$multiVoice$RKCloudMeetingMuteType = iArr2;
            try {
                iArr2[RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$rongkecloud$multiVoice$RKCloudMeetingMuteType[RKCloudMeetingMuteType.MEETING_MUTE_TYPE_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$rongkecloud$multiVoice$RKCloudMeetingMuteType[RKCloudMeetingMuteType.MEETING_MUTE_TYPE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void cancelHttpRequest() {
        Request request = this.getRoomRequest;
        if (request != null) {
            request.cancelRequest();
            this.getRoomRequest = null;
        }
    }

    public static synchronized RKCloudMeetingManagerImpl getInnerInstance() {
        try {
            if (mInstance == null) {
                mInstance = new RKCloudMeetingManagerImpl();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public static synchronized RKCloudMeetingManager getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new RKCloudMeetingManagerImpl();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    private void getRoom(String str, RKCloudMeetingType rKCloudMeetingType, RKCloudVMRslType rKCloudVMRslType) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------getRoom--begin----------");
        this.uiRoomId = str;
        this.meetingType = rKCloudMeetingType.getMeetingType();
        Request request = new Request(MeetingHttpRequestType.MULTI_VOICE_GET_ROOM, RKCloud.getAPIHost(), MeetingHttpRequestUrl.GET_ROOM_URL);
        this.getRoomRequest = request;
        request.params = new HashMap<>();
        this.getRoomRequest.params.put("room", str);
        this.getRoomRequest.params.put(C13436b.f46171h, RKCloud.getUserName());
        this.getRoomRequest.params.put("type", String.valueOf(rKCloudMeetingType.getMeetingType()));
        if (rKCloudMeetingType == RKCloudMeetingType.MEETING_TYPE_VIDEO) {
            this.getRoomRequest.params.put("rsltype", String.valueOf(rKCloudVMRslType.getRslType()));
        }
        this.getRoomRequest.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.3
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                String pwd;
                if (result.getResultCode() == 0) {
                    new JSONObject();
                    try {
                        JSONObject jSONObject = new JSONObject(result.getJsonResult());
                        RKCloudMeetingManagerImpl.this.mRs = jSONObject.getString("rs");
                        RKCloudMeetingManagerImpl.this.mPreFix = jSONObject.getString("prefix");
                        RKCloudMeetingManagerImpl.this.mMeetingId = jSONObject.getString("room");
                        RKCloudMeetingManagerImpl.this.mRoomId = RKCloudMeetingManagerImpl.this.mPreFix + RKCloudMeetingManagerImpl.this.mMeetingId;
                        if (RKCloudMeetingManagerImpl.this.roleType == RKCloudMeetingRole.RKMEETING_ROLE_GUEST) {
                            RKCloudMeetingManagerImpl.this.mRoomId = RKCloudMeetingManagerImpl.this.mRoomId + "_00";
                        } else {
                            RKCloudMeetingManagerImpl.this.mRoomId = RKCloudMeetingManagerImpl.this.mRoomId + "_01";
                        }
                        RKCloudMeetingManagerImpl.this.mTcpPort = jSONObject.optInt("tcp", 3046);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    RKCloudLog.m121570w(RKCloudMeetingManagerImpl.TAG, "roomInfo : " + result.getJsonResult());
                    RKCloudMeetingManagerImpl.this.mEngine.rkcall_media_rtcp(false);
                    RKCloudMeetingManagerImpl.this.mEngine.setcallerid(RKCloud.getUserName(), RKCloud.getUserName());
                    RKCloudMeetingManagerImpl rKCloudMeetingManagerImpl = RKCloudMeetingManagerImpl.this;
                    rKCloudMeetingManagerImpl.mDialTimer = rKCloudMeetingManagerImpl.new DialTimer();
                    RKCloudMeetingManagerImpl.this.mDialTimer.start();
                    RKCloudMeetingManagerImpl rKCloudMeetingManagerImpl2 = RKCloudMeetingManagerImpl.this;
                    RongKeJNI rongKeJNI = rKCloudMeetingManagerImpl2.mEngine;
                    String str3 = RKCloudMeetingManagerImpl.this.mCallId;
                    String userName = RKCloud.getUserName();
                    if (RKCloud.getPwd() == null) {
                        pwd = "12345";
                    } else {
                        pwd = RKCloud.getPwd();
                    }
                    rKCloudMeetingManagerImpl2.mRegid = rongKeJNI.register(str3, userName, pwd, RKCloudMeetingManagerImpl.this.mRs + Constants.COLON_SEPARATOR + RKCloudMeetingManagerImpl.this.mTcpPort);
                    return;
                }
                if (result.getResultCode() == 4008) {
                    RKCloudLog.m121570w(RKCloudMeetingManagerImpl.TAG, "dial--get room error, errorcode:" + result.getResultCode());
                    RKCloudMeetingManagerImpl.this.sendCallStateMessage(4, 4006);
                    RKCloudMeetingManagerImpl.this.switchToIdle();
                    return;
                }
                RKCloudLog.m121570w(RKCloudMeetingManagerImpl.TAG, "dial--get room error, errorcode:" + result.getResultCode());
                RKCloudMeetingManagerImpl.this.sendCallStateMessage(4, 1);
                RKCloudMeetingManagerImpl.this.switchToIdle();
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(this.getRoomRequest);
        RKCloudLog.m121565d(str2, "----------getRoom--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133 A[Catch: Exception -> 0x00f1, TryCatch #1 {Exception -> 0x00f1, blocks: (B:34:0x00d4, B:36:0x00ec, B:40:0x00f7, B:42:0x00ff, B:44:0x0105, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:52:0x0122, B:53:0x012d, B:55:0x0133, B:65:0x0146, B:66:0x0149, B:68:0x014d, B:70:0x0153, B:71:0x0159, B:72:0x015c, B:74:0x0162, B:76:0x0168, B:77:0x016c, B:79:0x0173, B:80:0x0179, B:82:0x017f, B:84:0x0185, B:85:0x0189, B:87:0x0190, B:88:0x0197, B:95:0x01ad), top: B:115:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153 A[Catch: Exception -> 0x00f1, TryCatch #1 {Exception -> 0x00f1, blocks: (B:34:0x00d4, B:36:0x00ec, B:40:0x00f7, B:42:0x00ff, B:44:0x0105, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:52:0x0122, B:53:0x012d, B:55:0x0133, B:65:0x0146, B:66:0x0149, B:68:0x014d, B:70:0x0153, B:71:0x0159, B:72:0x015c, B:74:0x0162, B:76:0x0168, B:77:0x016c, B:79:0x0173, B:80:0x0179, B:82:0x017f, B:84:0x0185, B:85:0x0189, B:87:0x0190, B:88:0x0197, B:95:0x01ad), top: B:115:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162 A[Catch: Exception -> 0x00f1, TryCatch #1 {Exception -> 0x00f1, blocks: (B:34:0x00d4, B:36:0x00ec, B:40:0x00f7, B:42:0x00ff, B:44:0x0105, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:52:0x0122, B:53:0x012d, B:55:0x0133, B:65:0x0146, B:66:0x0149, B:68:0x014d, B:70:0x0153, B:71:0x0159, B:72:0x015c, B:74:0x0162, B:76:0x0168, B:77:0x016c, B:79:0x0173, B:80:0x0179, B:82:0x017f, B:84:0x0185, B:85:0x0189, B:87:0x0190, B:88:0x0197, B:95:0x01ad), top: B:115:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017f A[Catch: Exception -> 0x00f1, TryCatch #1 {Exception -> 0x00f1, blocks: (B:34:0x00d4, B:36:0x00ec, B:40:0x00f7, B:42:0x00ff, B:44:0x0105, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:52:0x0122, B:53:0x012d, B:55:0x0133, B:65:0x0146, B:66:0x0149, B:68:0x014d, B:70:0x0153, B:71:0x0159, B:72:0x015c, B:74:0x0162, B:76:0x0168, B:77:0x016c, B:79:0x0173, B:80:0x0179, B:82:0x017f, B:84:0x0185, B:85:0x0189, B:87:0x0190, B:88:0x0197, B:95:0x01ad), top: B:115:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ad A[Catch: Exception -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f1, blocks: (B:34:0x00d4, B:36:0x00ec, B:40:0x00f7, B:42:0x00ff, B:44:0x0105, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:52:0x0122, B:53:0x012d, B:55:0x0133, B:65:0x0146, B:66:0x0149, B:68:0x014d, B:70:0x0153, B:71:0x0159, B:72:0x015c, B:74:0x0162, B:76:0x0168, B:77:0x016c, B:79:0x0173, B:80:0x0179, B:82:0x017f, B:84:0x0185, B:85:0x0189, B:87:0x0190, B:88:0x0197, B:95:0x01ad), top: B:115:0x00d4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parseMeetingInfos(String str) throws Throwable {
        boolean z11;
        ArrayList arrayList;
        RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack;
        int i11;
        int i12;
        String str2;
        String str3;
        RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack2;
        String str4 = "role";
        String str5 = "ste";
        RKCloudLog.m121565d(TAG, "----------parseMeetingInfos--begin----------");
        try {
            JSONObject jSONObject = new JSONObject(str);
            Message messageObtainMessage = this.mHandler.obtainMessage();
            if (jSONObject.has("cnfmute")) {
                if (jSONObject.getString("cnfmute").equals("1")) {
                    HashMap map = new HashMap();
                    map.put("state", "9");
                    messageObtainMessage.what = 5;
                    messageObtainMessage.obj = map;
                    this.mHandler.sendMessage(messageObtainMessage);
                } else {
                    this.mCurrentMeetingInfo.currentMeetingAudioState = false;
                }
            }
            if (jSONObject.has("cnfvmute")) {
                if (jSONObject.getString("cnfvmute").equals("1")) {
                    HashMap map2 = new HashMap();
                    map2.put("state", "11");
                    messageObtainMessage.what = 5;
                    messageObtainMessage.obj = map2;
                    this.mHandler.sendMessage(messageObtainMessage);
                } else {
                    this.mCurrentMeetingInfo.currentMeetingVideoState = false;
                }
            }
            if (jSONObject.has("cnfshare")) {
                if (jSONObject.getString("cnfshare").equals("1")) {
                    this.mCurrentMeetingInfo.currentMeetingShareState = true;
                } else {
                    this.mCurrentMeetingInfo.currentMeetingVideoState = false;
                }
            }
            JSONArray jSONArray = new JSONArray(jSONObject.has("mbs") ? jSONObject.getString("mbs") : "");
            int length = jSONArray.length();
            if (length > 0) {
                ArrayList arrayList2 = new ArrayList(length);
                int i13 = 0;
                boolean z12 = false;
                while (i13 < length) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(jSONArray.getJSONObject(i13).toString());
                        RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl = new RKCloudMeetingUserBeanImpl();
                        rKCloudMeetingUserBeanImpl.account = jSONObject2.has("un") ? jSONObject2.getString("un") : "";
                        rKCloudMeetingUserBeanImpl.memberState = jSONObject2.has(str5) ? jSONObject2.getInt(str5) : 0;
                        if (jSONObject2.has(str4)) {
                            if (jSONObject2.getInt(str4) == 0) {
                                rKCloudMeetingUserBeanImpl.role = 2;
                            } else {
                                rKCloudMeetingUserBeanImpl.role = 1;
                                RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack3 = this.mCallStateCallBack;
                                if (rKCloudMeetingStateCallBack3 != null) {
                                    str2 = str4;
                                    str3 = str5;
                                    rKCloudMeetingStateCallBack3.onConfMemberStateChangeCallBack(rKCloudMeetingUserBeanImpl.account, 13);
                                }
                                if (jSONObject2.has("mute")) {
                                }
                                if (jSONObject2.has("vmute")) {
                                }
                                if (jSONObject2.has("share")) {
                                }
                                if (rKCloudMeetingUserBeanImpl.account.equalsIgnoreCase(RKCloud.getUserName())) {
                                }
                                i13++;
                                str4 = str2;
                                str5 = str3;
                            }
                            str2 = str4;
                            str3 = str5;
                            if (jSONObject2.has("mute")) {
                            }
                            if (jSONObject2.has("vmute")) {
                            }
                            if (jSONObject2.has("share")) {
                            }
                            if (rKCloudMeetingUserBeanImpl.account.equalsIgnoreCase(RKCloud.getUserName())) {
                            }
                            i13++;
                            str4 = str2;
                            str5 = str3;
                        } else {
                            str2 = str4;
                            str3 = str5;
                            if (jSONObject2.has("mute")) {
                                int i14 = jSONObject2.getInt("mute");
                                if (i14 != 0) {
                                    int i15 = 1;
                                    if (i14 == 1) {
                                        rKCloudMeetingUserBeanImpl.audioState = i15;
                                        rKCloudMeetingStateCallBack2 = this.mCallStateCallBack;
                                        if (rKCloudMeetingStateCallBack2 != null) {
                                            rKCloudMeetingStateCallBack2.onConfMemberStateChangeCallBack(rKCloudMeetingUserBeanImpl.account, 4);
                                        }
                                    } else if (i14 == 2) {
                                        i15 = 1;
                                        rKCloudMeetingUserBeanImpl.audioState = i15;
                                        rKCloudMeetingStateCallBack2 = this.mCallStateCallBack;
                                        if (rKCloudMeetingStateCallBack2 != null) {
                                        }
                                    } else if (i14 == 3) {
                                        rKCloudMeetingUserBeanImpl.audioState = 3;
                                    } else if (i14 == 4) {
                                        rKCloudMeetingUserBeanImpl.audioState = 4;
                                    }
                                } else {
                                    rKCloudMeetingUserBeanImpl.audioState = 2;
                                }
                            }
                            if (jSONObject2.has("vmute")) {
                                if (jSONObject2.getInt("vmute") == 0) {
                                    rKCloudMeetingUserBeanImpl.videoState = 2;
                                } else {
                                    rKCloudMeetingUserBeanImpl.videoState = 1;
                                    RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack4 = this.mCallStateCallBack;
                                    if (rKCloudMeetingStateCallBack4 != null) {
                                        rKCloudMeetingStateCallBack4.onConfMemberStateChangeCallBack(rKCloudMeetingUserBeanImpl.account, 7);
                                    }
                                }
                            }
                            if (jSONObject2.has("share")) {
                                if (jSONObject2.getInt("share") == 0) {
                                    rKCloudMeetingUserBeanImpl.shareState = 0;
                                } else {
                                    rKCloudMeetingUserBeanImpl.shareState = 1;
                                    RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack5 = this.mCallStateCallBack;
                                    if (rKCloudMeetingStateCallBack5 != null) {
                                        rKCloudMeetingStateCallBack5.onConfMemberStateChangeCallBack(rKCloudMeetingUserBeanImpl.account, 15);
                                    }
                                }
                            }
                            if (rKCloudMeetingUserBeanImpl.account.equalsIgnoreCase(RKCloud.getUserName())) {
                                try {
                                    arrayList2.add(0, rKCloudMeetingUserBeanImpl);
                                    z12 = true;
                                } catch (Exception e11) {
                                    e = e11;
                                    arrayList = arrayList2;
                                    z11 = true;
                                    RKCloudLog.m121570w(TAG, "parseMeetingInfos--exception info=" + e.getMessage());
                                    if (arrayList == null) {
                                    }
                                    if (!z11) {
                                    }
                                    this.mMeetingDao.syncAllUserInfos(arrayList);
                                    rKCloudMeetingStateCallBack = this.mCallStateCallBack;
                                    if (rKCloudMeetingStateCallBack != null) {
                                    }
                                    RKCloudLog.m121565d(TAG, "----------parseMeetingInfos--end----------");
                                }
                            } else {
                                arrayList2.add(rKCloudMeetingUserBeanImpl);
                            }
                            i13++;
                            str4 = str2;
                            str5 = str3;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        arrayList = arrayList2;
                        z11 = z12;
                    }
                }
                arrayList = arrayList2;
                z11 = z12;
            } else {
                z11 = false;
                arrayList = null;
            }
        } catch (Exception e13) {
            e = e13;
            z11 = false;
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!z11) {
            RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl2 = new RKCloudMeetingUserBeanImpl();
            rKCloudMeetingUserBeanImpl2.account = RKCloud.getUserName();
            if (this.roleType == RKCloudMeetingRole.RKMEETING_ROLE_GUEST) {
                i12 = 2;
                rKCloudMeetingUserBeanImpl2.role = 2;
                i11 = 1;
            } else {
                i11 = 1;
                i12 = 2;
                rKCloudMeetingUserBeanImpl2.role = 1;
            }
            rKCloudMeetingUserBeanImpl2.memberState = i11;
            rKCloudMeetingUserBeanImpl2.audioState = i12;
            rKCloudMeetingUserBeanImpl2.videoState = i12;
            rKCloudMeetingUserBeanImpl2.shareState = 0;
            arrayList.add(0, rKCloudMeetingUserBeanImpl2);
        }
        this.mMeetingDao.syncAllUserInfos(arrayList);
        rKCloudMeetingStateCallBack = this.mCallStateCallBack;
        if (rKCloudMeetingStateCallBack != null) {
            rKCloudMeetingStateCallBack.onConfStateSYNCallBack();
        }
        RKCloudLog.m121565d(TAG, "----------parseMeetingInfos--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void procesStateEvent(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------procesStateEvent--begin----------");
        if (this.mCurrentMeetingInfo.callState == 0) {
            RKCloudLog.m121565d(str2, "procesStateEvent--current call status has idle.");
            return;
        }
        RKCloudLog.m121565d(str2, "procesStateEvent--eventcontent=" + str);
        try {
            JSONObject jSONObject = new JSONObject(str.replace("[", "^").replace("]", "*"));
            int i11 = jSONObject.getInt("activity");
            this.mCallNo = jSONObject.getInt("callNo");
            if (i11 == 0) {
                cancelHttpRequest();
                this.mCurrentMeetingInfo.callState = 4;
                sendCallStateMessage(4, this.mHangupReason);
                switchToIdle();
            } else if (i11 == 4) {
                DialTimer dialTimer = this.mDialTimer;
                if (dialTimer != null) {
                    dialTimer.stop();
                    this.mDialTimer = null;
                }
                setAudioMode(true);
                this.mHangupReason = 0;
                this.mCurrentMeetingInfo.callState = 3;
                sendCallStateMessage(3, 4000);
                this.mHandler.sendEmptyMessageDelayed(3, 500L);
            }
            if (this.mCurrentMeetingInfo.callState == 4) {
                switchToIdle();
            }
        } catch (Exception e11) {
            RKCloudLog.m121568i(TAG, "procesStateEvent--exception info=" + e11.getMessage());
            sendCallStateMessage(4, 1);
            switchToIdle();
        }
        RKCloudLog.m121565d(TAG, "----------procesStateEvent--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processConfEvent(String str) throws NumberFormatException {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------processConfEvent--begin----------");
        if (this.mCurrentMeetingInfo.callState == 0) {
            RKCloudLog.m121565d(str2, "processConfEvent--current call status has idle.");
            return;
        }
        RKCloudLog.m121565d(str2, "processConfEvent--content:" + str);
        try {
            String string = new JSONObject(str).getString(C39569b.a.f143600m);
            if (string.startsWith("CNF")) {
                String[] strArrSplit = string.split(" ");
                if (this.mCallStateCallBack != null) {
                    int i11 = Integer.parseInt(strArrSplit[5]);
                    Message messageObtainMessage = this.mHandler.obtainMessage();
                    switch (i11) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            HashMap map = new HashMap();
                            map.put(C41199a.f149530c, strArrSplit[4]);
                            map.put("state", strArrSplit[5]);
                            messageObtainMessage.what = 2;
                            messageObtainMessage.obj = map;
                            break;
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            HashMap map2 = new HashMap();
                            map2.put("state", strArrSplit[5]);
                            messageObtainMessage.what = 5;
                            messageObtainMessage.obj = map2;
                            break;
                    }
                    this.mHandler.sendMessage(messageObtainMessage);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        RKCloudLog.m121565d(TAG, "----------processConfEvent--end----------");
    }

    private void processLogEvent(String str) {
        RKCloudLog.m121568i(TAG, "IAX LOG: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRecievedMsgs(List<String> list) {
        RKCloudMeetingInvitedInfoBean json;
        RKCloudLog.m121565d(TAG, "----------processRecievedMsgs--begin----------");
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            String str = list.get(i11);
            try {
                if ("INV".equals(new JSONObject(str).getString("type")) && (json = RKCloudMeetingInvitedInfoBean.parseJson(str)) != null) {
                    arrayList.add(json);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        RKCloudLog.m121565d(TAG, "----------processRecievedMsgs--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRegisterEvent(String str) {
        JSONObject jSONObject;
        int iOptInt;
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------processRegisterEvent--begin----------");
        if (this.mCurrentMeetingInfo.callState == 0) {
            RKCloudLog.m121565d(str2, "procesStateEvent--current call status has idle.");
            return;
        }
        RKCloudLog.m121565d(str2, "processRegisterEvent--eventstring=" + str);
        try {
            jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt("id");
        } catch (Exception e11) {
            RKCloudLog.m121567e(TAG, "register json error." + e11.getMessage(), e11);
        }
        if (iOptInt != this.mRegid) {
            RKCloudLog.m121570w(str2, "recive register event, but register id not equals, recId : " + iOptInt + ", regId : " + this.mRegid);
            return;
        }
        int i11 = jSONObject.getInt("reply");
        boolean z11 = true;
        if (i11 == 0) {
            int i12 = this.mCurrentMeetingInfo.meetingType;
            RKCloudMeetingType rKCloudMeetingType = RKCloudMeetingType.MEETING_TYPE_VIDEO;
            if (i12 == rKCloudMeetingType.getMeetingType()) {
                createVideoView();
                this.mCallStateCallBack.onCallStateCallback(1, 4000);
                setVideoQuality(RKVMVideoQuality.VIDEO_QUALITY_LOW);
            }
            RongKeJNI rongKeJNI = this.mEngine;
            if (this.mCurrentMeetingInfo.meetingType != rKCloudMeetingType.getMeetingType()) {
                z11 = false;
            }
            rongKeJNI.createOffer(z11);
        } else {
            RKCloudLog.m121570w(str2, "register failed.");
            this.mHangupReason = 1;
            this.mEngine.hangup(this.mCallNo);
        }
        RKCloudLog.m121565d(TAG, "----------processRegisterEvent--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realDial(final String str, final String str2, final String str3, final String str4) {
        String str5 = TAG;
        RKCloudLog.m121565d(str5, "----------realDial--begin----------");
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudMeetingManagerImpl rKCloudMeetingManagerImpl = RKCloudMeetingManagerImpl.this;
                rKCloudMeetingManagerImpl.mCallNo = rKCloudMeetingManagerImpl.mEngine.dail(str, str2, str3, RKCloudMeetingManagerImpl.this.mCallId, "/nortp", str4);
                RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, String.format("dial--roomid=%s,rsHost=%s,user=%s,cid=%s, callno=%s", str, str2, str3, "/nortp", Integer.valueOf(RKCloudMeetingManagerImpl.this.mCallNo)));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        RKCloudLog.m121565d(str5, "----------realDial--end----------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCallStateMessage(int i11, int i12) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.arg2 = i12;
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncMeetingInfo() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------syncMeetingInfo--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_VOICE_GET_ROOM_INFO, RKCloud.getAPIHost(), MeetingHttpRequestUrl.GET_MEETINGINFO_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("room", this.uiRoomId);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.4
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                if (result.getResultCode() != 0 || RKCloudMeetingManagerImpl.this.mCurrentMeetingInfo.callState == 0) {
                    return;
                }
                RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "syncMeetingInfo-->" + result.getJsonResult());
                try {
                    JSONObject jSONObject = new JSONObject(result.getJsonResult());
                    if (new JSONObject(jSONObject.getString("result")).isNull("result")) {
                        Message messageObtainMessage = RKCloudMeetingManagerImpl.this.mHandler.obtainMessage();
                        messageObtainMessage.what = 4;
                        messageObtainMessage.obj = jSONObject.getString("result");
                        messageObtainMessage.sendToTarget();
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str, "----------syncMeetingInfo--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public Map<String, RKCloudMeetingUserBean> getAttendeeInfos() {
        if (this.mCurrentMeetingInfo.callState != 0) {
            return this.mMeetingDao.queryAllUserBeans();
        }
        RKCloudLog.m121565d(TAG, "----------getAttendeeInfos--failed--- callState IDLE-------");
        return new HashMap();
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public RKCloudMeetingInfo getMeetingInfo() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------getMeetingInfo--begin----------");
        RKCloudMeetingInfoImpl rKCloudMeetingInfoImpl = this.mCurrentMeetingInfo;
        if (rKCloudMeetingInfoImpl.callState == 0) {
            RKCloudLog.m121565d(str, "getMeetingInfo--- mCurrCallState has idle");
            return null;
        }
        rKCloudMeetingInfoImpl.currentMeetingState = true;
        RKCloudLog.m121565d(str, "----------getMeetingInfo--end----------");
        return rKCloudMeetingInfoImpl;
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public SurfaceViewRenderer getRemoteRenderer() {
        return this.mRemoteSurfaceView;
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public List<RKCloudMeetingUserBean> getTalkingList() throws Throwable {
        if (this.mCurrentMeetingInfo.callState == 0) {
            RKCloudLog.m121565d(TAG, "----------getTalkingList--failed--- callState IDLE-------");
            return new ArrayList();
        }
        List<RKCloudMeetingUserBean> listQueryTalkingUsers = this.mMeetingDao.queryTalkingUsers();
        RKCloudLog.m121565d(TAG, "----------getTalkingList--successful-------" + listQueryTalkingUsers.toString());
        return listQueryTalkingUsers;
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void hangup() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------hangup--begin----------");
        cancelHttpRequest();
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, String.format("hangup--callno=%s", Integer.valueOf(RKCloudMeetingManagerImpl.this.mCallNo)));
                RKCloudMeetingManagerImpl.this.mHangupReason = 0;
                RKCloudMeetingManagerImpl.this.mEngine.hangup(RKCloudMeetingManagerImpl.this.mCallNo);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        RKCloudLog.m121565d(str, "----------hangup--end----------");
    }

    public void init() {
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) RKCloud.getContext().getSystemService("audio");
        }
        this.mMeetingDao = new MeetingDao(RKCloud.getContext());
        LooperExecutor looperExecutor = this.looperExecutor;
        if (looperExecutor != null) {
            looperExecutor.requestStop();
        }
        LooperExecutor looperExecutor2 = new LooperExecutor();
        this.looperExecutor = looperExecutor2;
        looperExecutor2.setName("metting_call_event_dispatcher");
        this.looperExecutor.requestStart();
        this.mCameraId = getDefaultCameraId();
        RKCloud.setMessageCallBack(6, this);
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void kickOut(String str, String str2, boolean z11) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------kickOut--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_MEDIA_KICK_MEMBER, RKCloud.getAPIHost(), MeetingHttpRequestUrl.KICK_MEMBER_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C13436b.f46171h, str2);
        request.params.put("room", str);
        request.params.put("ctluname", RKCloud.getUserName());
        if (z11) {
            request.params.put("kickstate", "1");
        } else {
            request.params.put("kickstate", "0");
        }
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.11
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                int resultCode = result.getResultCode();
                if (resultCode == 0) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "kickOut success-->" + result.getJsonResult());
                    i11 = 0;
                } else if (resultCode != 4002) {
                    if (resultCode != 4007) {
                        RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "kickOut failed-->" + result.getJsonResult());
                        i11 = 1;
                    } else {
                        i11 = 4004;
                    }
                } else {
                    i11 = 4001;
                }
                if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                    RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfControlResultCallBack(5004, i11);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str3, "----------kickOut--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void lookVideo(String str, String str2, boolean z11) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------lookVideo--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_MEDIA_LOOK_MB_VIDEO, RKCloud.getAPIHost(), MeetingHttpRequestUrl.LOOK_MB_VIDEO_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C13436b.f46171h, str2);
        request.params.put("room", str);
        request.params.put("ctluname", RKCloud.getUserName());
        if (z11) {
            request.params.put("lookstate", "1");
        } else {
            request.params.put("lookstate", "0");
        }
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.10
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                int resultCode = result.getResultCode();
                if (resultCode == 0) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "lookVideo success-->" + result.getJsonResult());
                    i11 = 0;
                } else if (resultCode != 4007) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "lookVideo failed-->" + result.getJsonResult());
                    i11 = 1;
                } else {
                    i11 = 4004;
                }
                if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                    RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfControlResultCallBack(5003, i11);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str3, "----------lookVideo--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void meetingClose(String str) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------meetingClose--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_MEDIA_CLOSE_MEETING, RKCloud.getAPIHost(), MeetingHttpRequestUrl.CLOSE_MEETING_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C13436b.f46171h, RKCloud.getUserName());
        request.params.put("room", str);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.8
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                int resultCode = result.getResultCode();
                if (resultCode == 0) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "meetingClose success-->" + result.getJsonResult());
                    i11 = 0;
                } else if (resultCode != 4007) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "meetingClose failed-->" + result.getJsonResult());
                    i11 = 1;
                } else {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "meetingClose failed-->" + result.getJsonResult());
                    i11 = 4004;
                }
                if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                    RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfControlResultCallBack(5000, i11);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str2, "----------meetingClose--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void meetingMute(String str, boolean z11) {
        String str2 = TAG;
        RKCloudLog.m121565d(str2, "----------meetingMute--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_MEDIA_MUTE_MEETING, RKCloud.getAPIHost(), MeetingHttpRequestUrl.MUTE_MEETING_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C13436b.f46171h, RKCloud.getUserName());
        request.params.put("room", str);
        if (z11) {
            request.params.put("mutestate", "1");
        } else {
            request.params.put("mutestate", "0");
        }
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.9
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                int resultCode = result.getResultCode();
                if (resultCode == 0) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "meetingMute success-->" + result.getJsonResult());
                    i11 = 0;
                } else if (resultCode != 4007) {
                    if (resultCode != 4009) {
                        RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "meetingMute failed-->" + result.getJsonResult());
                        i11 = 1;
                    } else {
                        i11 = 4005;
                    }
                } else {
                    i11 = 4004;
                }
                if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                    RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfControlResultCallBack(5001, i11);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str2, "----------meetingMute--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void mute(String str, boolean z11, RKCloudMeetingMuteType rKCloudMeetingMuteType, String str2) {
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "----------mute--begin----------");
        if (TextUtils.isEmpty(this.mMeetingId)) {
            return;
        }
        Request request = new Request(MeetingHttpRequestType.MULTI_MEDIA_MUTE_MB_MEDIA, RKCloud.getAPIHost(), MeetingHttpRequestUrl.MUTE_MB_MEDIA_URL);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put(C13436b.f46171h, str2);
        request.params.put("room", str);
        request.params.put("ctluname", RKCloud.getUserName());
        if (z11) {
            request.params.put("mutestate", "1");
        } else {
            request.params.put("mutestate", "0");
        }
        if (RKCloudMeetingMuteType.MEETING_MUTE_TYPE_AUDIO == rKCloudMeetingMuteType) {
            request.params.put("mediatype", "0");
        } else if (RKCloudMeetingMuteType.MEETING_MUTE_TYPE_VIDEO == rKCloudMeetingMuteType) {
            request.params.put("mediatype", "1");
        }
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.12
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                int resultCode = result.getResultCode();
                if (resultCode == 0) {
                    RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "mute success-->" + result.getJsonResult());
                    i11 = 0;
                } else if (resultCode != 4002) {
                    i11 = 4007;
                    if (resultCode != 4007) {
                        switch (resultCode) {
                            case RKConfServerErrorCode.SERVER_USER_BEKICKED /* 4010 */:
                            case 4012:
                                i11 = 4005;
                                break;
                            case 4011:
                                break;
                            default:
                                RKCloudLog.m121565d(RKCloudMeetingManagerImpl.TAG, "mute failed-->" + result.getJsonResult());
                                i11 = 1;
                                break;
                        }
                    } else {
                        i11 = 4004;
                    }
                } else {
                    i11 = 4001;
                }
                if (RKCloudMeetingManagerImpl.this.mCallStateCallBack != null) {
                    RKCloudMeetingManagerImpl.this.mCallStateCallBack.onConfControlResultCallBack(5002, i11);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
            }
        };
        RKCloud.multiVoiceRequest(request);
        RKCloudLog.m121565d(str3, "----------mute--end----------");
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void muteLocal(boolean z11, RKCloudMeetingMuteType rKCloudMeetingMuteType) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------mute--begin----------");
        RKCloudLog.m121565d(str, String.format("mute--mutestatus:%b muteType %d", Boolean.valueOf(z11), Integer.valueOf(rKCloudMeetingMuteType.getMute())));
        int i11 = C3005814.$SwitchMap$com$rongkecloud$multiVoice$RKCloudMeetingMuteType[rKCloudMeetingMuteType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (-1 == this.mCallNo) {
                return;
            }
            if (rKCloudMeetingMuteType == RKCloudMeetingMuteType.MEETING_MUTE_TYPE_ALL) {
                this.mEngine.mute(z11, 2);
            }
        } else if (i11 == 3) {
            if (-1 == this.mCallNo) {
                return;
            } else {
                this.mEngine.mute(z11, 2);
            }
        }
        RKCloudLog.m121565d(str, "----------mute--end----------");
    }

    @Override // com.rongke.jni.RongKeJNI.StatusListener
    public void onEvent(final int i11, final String str) {
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws NumberFormatException {
                NBSRunnableInstrumentation.preRunMethod(this);
                RKCloudLog.m121568i(RKCloudMeetingManagerImpl.TAG, String.format("onEvent--type=%s, json=%s", Integer.valueOf(i11), str));
                int i12 = i11;
                if (i12 == 0) {
                    RKCloudMeetingManagerImpl.this.processRegisterEvent(str);
                } else if (i12 == 1) {
                    RKCloudMeetingManagerImpl.this.procesStateEvent(str);
                } else if (i12 == 4) {
                    RKCloudMeetingManagerImpl.this.processConfEvent(str);
                } else if (i12 == 100) {
                    RKCloudMeetingManagerImpl rKCloudMeetingManagerImpl = RKCloudMeetingManagerImpl.this;
                    rKCloudMeetingManagerImpl.realDial(rKCloudMeetingManagerImpl.mRoomId, RKCloudMeetingManagerImpl.this.mRs + Constants.COLON_SEPARATOR + RKCloudMeetingManagerImpl.this.mTcpPort, RKCloud.getUserName() + Constants.COLON_SEPARATOR + RKCloud.getPwd(), str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.rongkecloud.sdkbase.RKCloud.MessageCallBack
    public void onMessageReceive(final ArrayList<String> arrayList) {
        this.looperExecutor.execute(new Runnable() { // from class: com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(arrayList);
                    RKCloudMeetingManagerImpl.this.processRecievedMsgs(arrayList3);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public int setCamera(RKMeetingCameraDevice rKMeetingCameraDevice) {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------setCamera--begin----------");
        if (!Util.checkCameraHardware()) {
            RKCloudLog.m121570w(str, "setCamera--has not camera hardware.");
            return this.mCameraId;
        }
        RKCloudLog.m121565d(str, String.format("setCamera--callno=%s,cameraId=%s", Integer.valueOf(this.mCallNo), Integer.valueOf(this.mCameraId)));
        this.mEngine.SetCamera(this.mCallNo, rKMeetingCameraDevice.getCamera(), this.mOrientation);
        RKCloudLog.m121565d(str, "----------setCamera--end----------");
        int camera = rKMeetingCameraDevice.getCamera();
        this.mCameraId = camera;
        return camera;
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void setVideoQuality(RKVMVideoQuality rKVMVideoQuality) {
        int i11 = C3005814.$SwitchMap$com$rongkecloud$multiVoice$RKVMVideoQuality[rKVMVideoQuality.ordinal()];
        if (i11 == 1) {
            this.mEngine.ConfigVideo(0, 352, 288, 15);
        } else if (i11 == 2) {
            this.mEngine.ConfigVideo(0, 640, 480, 15);
        } else {
            if (i11 != 3) {
                return;
            }
            this.mEngine.ConfigVideo(0, 1280, 720, 25);
        }
    }

    public void unInit() {
        LooperExecutor looperExecutor = this.looperExecutor;
        if (looperExecutor != null) {
            looperExecutor.requestStop();
            this.looperExecutor = null;
        }
        switchToIdle();
    }

    private RKCloudMeetingManagerImpl() {
        this.mEngine = null;
        this.mEngine = RongKeJNI.getInstance();
    }

    @SuppressLint({"NewApi"})
    private int getDefaultCameraId() {
        if (Util.checkCameraHardware()) {
            if (Camera.getNumberOfCameras() > 1) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    @Override // com.rongkecloud.multiVoice.RKCloudMeetingManager
    public void dial(String str, RKCloudMeetingRole rKCloudMeetingRole, RKCloudMeetingType rKCloudMeetingType, RKCloudVMRslType rKCloudVMRslType, RKCloudMeetingStateCallBack rKCloudMeetingStateCallBack) {
        int i11;
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && rKCloudMeetingStateCallBack != null) {
            if (!RKCloud.isSDKInitSuccess()) {
                RKCloudLog.m121570w(TAG, "dial--SDK has not been initialized.");
                rKCloudMeetingStateCallBack.onCallStateCallback(4, 4);
                return;
            }
            int currentCallno = this.mEngine.getCurrentCallno();
            if (currentCallno < 0) {
                int i12 = this.mCurrentMeetingInfo.callState;
                if (i12 != 0) {
                    RKCloudLog.m121570w(TAG, String.format("dial-- is idle, but curr call state is %d, so need to reset call infos.", Integer.valueOf(i12)));
                    switchToIdle();
                }
                this.mCurrentMeetingInfo.meetingType = rKCloudMeetingType.getMeetingType();
                this.roleType = rKCloudMeetingRole;
                this.mCallStateCallBack = rKCloudMeetingStateCallBack;
                this.mCallId = Util.createNewCallId();
                this.mCurrentMeetingInfo.callState = 2;
                rKCloudMeetingStateCallBack.onCallStateCallback(2, 4000);
                this.mMeetingDao.clearAllDatas();
                this.mEngine.changeListener(this, RKCloud.getContext());
                getRoom(str, rKCloudMeetingType, rKCloudVMRslType);
                return;
            }
            if (this.mCurrentMeetingInfo.callState != 0) {
                RKCloudLog.m121570w(TAG, String.format("dial--curr time has meeting, callNo=%d, so return.", Integer.valueOf(currentCallno)));
                i11 = 9;
            } else {
                RKCloudLog.m121570w(TAG, String.format("dial--curr time has av call, callNo=%d, so return.", Integer.valueOf(currentCallno)));
                i11 = 8;
            }
            rKCloudMeetingStateCallBack.onCallStateCallback(4, i11);
            return;
        }
        RKCloudLog.m121570w(TAG, "dial--some params is error.");
        if (rKCloudMeetingStateCallBack != null) {
            rKCloudMeetingStateCallBack.onCallStateCallback(4, 3);
        }
    }

    public void createVideoView() {
    }
}
