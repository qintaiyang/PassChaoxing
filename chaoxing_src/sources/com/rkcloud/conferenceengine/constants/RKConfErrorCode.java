package com.rkcloud.conferenceengine.constants;

import com.baidu.speech.utils.AsrError;
import com.chaoxing.mobile.exam.live.C12202c;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import io.agora.rtc2.internal.RtcEngineEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKConfErrorCode {
    private int code;
    private String description;
    public static final RKConfErrorCode SUCCESS = new RKConfErrorCode(0, "操作成功。");
    public static final RKConfErrorCode FAILURE_NO_REASON = new RKConfErrorCode(1, "操作失败。");
    public static final RKConfErrorCode NO_NETWORK = new RKConfErrorCode(2, "当前无网络。");
    public static final RKConfErrorCode PARAMS_ERROR = new RKConfErrorCode(3, "参数错误。");
    public static final RKConfErrorCode NOT_IMPLEMENTED = new RKConfErrorCode(4, "接口功能暂未实现，暂不支持。");
    public static final RKConfErrorCode PARSE_RESULT_FAILED = new RKConfErrorCode(5, "解析请求的响应结果失败。");
    public static final RKConfErrorCode REQUEST_IN_PROGRESS = new RKConfErrorCode(6, "请求正在进行中。");
    public static final RKConfErrorCode FORBID_OPERATION_YOURSELF = new RKConfErrorCode(7, "禁止自己操作自己。");
    public static final RKConfErrorCode DATA_CHANNEL_NOT_CREATED = new RKConfErrorCode(200, "数据通道未创建");
    public static final RKConfErrorCode TOPIC_NOT_EXIST = new RKConfErrorCode(201, "主题不存在");
    public static final RKConfErrorCode CLIENTKEY_AUTH_FAILED = new RKConfErrorCode(1001, "Client Key认证失败。");
    public static final RKConfErrorCode SESSION_UNVALID = new RKConfErrorCode(1002, "无效session。");
    public static final RKConfErrorCode SDK_HAS_INIT = new RKConfErrorCode(1003, "SDK已经初始化。");
    public static final RKConfErrorCode SDK_NOT_INIT = new RKConfErrorCode(1004, "SDK还未初始化。");
    public static final RKConfErrorCode ROOM_NOT_EXIST = new RKConfErrorCode(1101, "会议室不存在。");
    public static final RKConfErrorCode JOIN_ROOM_FAILED = new RKConfErrorCode(1102, "加入会议室失败。");
    public static final RKConfErrorCode MEETING_UNSTARTED = new RKConfErrorCode(RtcEngineEvent.EvtType.EVT_TRANSPORT_SERVER_INSTANCE, "会议未开始。");
    public static final RKConfErrorCode MEETING_ONGOING_HASEXIST = new RKConfErrorCode(RtcEngineEvent.EvtType.EVT_MEDIA_ENGINE_EVENT, "已经存在正在进行中的会议。");
    public static final RKConfErrorCode MEDIA_TRANSPORT_CONNECT_FAILED = new RKConfErrorCode(RtcEngineEvent.EvtType.EVT_AUDIO_DEVICE_STATE_CHANGED, "network anomaly");
    public static final RKConfErrorCode USER_NOT_EXIST = new RKConfErrorCode(1201, "用户不存在。");
    public static final RKConfErrorCode UN_MEETING_USER = new RKConfErrorCode(1202, "非会议成员。");
    public static final RKConfErrorCode KICKEDUSER_CANNOT_JOIN = new RKConfErrorCode(1203, "被踢成员无法加入会议室。");
    public static final RKConfErrorCode AUDIO_UNMUTE_FAILED = new RKConfErrorCode(AsrError.ERROR_NETWORK_NOT_GRANTED, "解除静音失败。");
    public static final RKConfErrorCode AUDIO_MUTE_FAILED = new RKConfErrorCode(AsrError.ERROR_NETWORK_FAIL_AGENT_READ_UP, "静音失败。");
    public static final RKConfErrorCode AUDIO_UNPUBLISH_FORBID_OPERATION = new RKConfErrorCode(AsrError.ERROR_NETWORK_FAIL_AGENT_CONNECT_DOWN, "被操作者未发布音频时禁止该操作。");
    public static final RKConfErrorCode AUDIO_UNPUBLISH_FAILED_HAS_ONGOING_CALL = new RKConfErrorCode(AsrError.ERROR_NETWORK_FAIL_AGENT_READ_DOWN, "当前处于取消订阅全部音频模式，发布音频失败。");
    public static final RKConfErrorCode AUDIO_RECORD_EXCEPTION = new RKConfErrorCode(AsrError.ERROR_NETWORK_FAIL_AGENT_DATA_DOWN, "采集音频异常");
    public static final RKConfErrorCode AUDIO_TRACK_EXCEPTION = new RKConfErrorCode(AsrError.ERROR_NETWORK_FAIL_AGENT_CONNECT_UP, "播放音频异常");
    public static final RKConfErrorCode AUDIO_DEVICE_SWITCH_EXCEPTION = new RKConfErrorCode(2107, "音频设备切换异常");
    public static final RKConfErrorCode CAMERA_OPEN_FAILED = new RKConfErrorCode(2201, "开启视频失败。");
    public static final RKConfErrorCode CAMERA_CLOSE_FAILED = new RKConfErrorCode(2202, "关闭视频失败。");
    public static final RKConfErrorCode CAMERA_CHANGE_FAILED = new RKConfErrorCode(C12202c.f41999j, "切换摄像头失败。");
    public static final RKConfErrorCode CAMERA_UNPUBLISH_FORBID_OPERATION = new RKConfErrorCode(2204, "被操作者未发布视频时禁止该操作。");
    public static final RKConfErrorCode CAMERA_IN_USE = new RKConfErrorCode(2205, "相机被占用。");
    public static final RKConfErrorCode SHARE_START_FAILED = new RKConfErrorCode(PushConstants.DOWN_LOAD_LARGE_ICON_SUCCESS, "开启屏幕共享失败。");
    public static final RKConfErrorCode SHARE_CLOSE_FAILED = new RKConfErrorCode(2302, "关闭屏幕共享失败。");
    public static final RKConfErrorCode SHARE_IN_USE = new RKConfErrorCode(2303, "屏幕共享被占用。");
    public static final RKConfErrorCode AUDIO_SUBSCRIBE_OPEN_FAILED = new RKConfErrorCode(AsrError.ERROR_AUDIO_VAD_NO_SPEECH, "订阅音频流失败。");
    public static final RKConfErrorCode AUDIO_SUBSCRIBE_CANCEL_FAILED = new RKConfErrorCode(AsrError.ERROR_AUDIO_VAD_SPEAK_TOO_SHORT, "取消订阅音频流失败。");
    public static final RKConfErrorCode AUDIO_SUBSCRIBE_FORBID_YOURSELF = new RKConfErrorCode(3103, "禁止自己订阅自己的音频流。");
    public static final RKConfErrorCode CAMERA_SUBSCRIBE_OPEN_FAILED = new RKConfErrorCode(3201, "订阅视频流失败。");
    public static final RKConfErrorCode CAMERA_SUBSCRIBE_CANCEL_FAILED = new RKConfErrorCode(3202, "取消订阅视频流失败。");
    public static final RKConfErrorCode CAMERA_SUBSCRIBE_FORBID_YOURSELF = new RKConfErrorCode(3203, "禁止自己订阅自己的视频流。");
    public static final RKConfErrorCode SWITCH_VIDEO_STREAM_TYPE = new RKConfErrorCode(3204, "切换大小流失败。");
    public static final RKConfErrorCode SHARE_SUBSCRIBE_OPEN_FAILED = new RKConfErrorCode(3301, "订阅屏幕共享流失败。");
    public static final RKConfErrorCode SHARE_SUBSCRIBE_CANCEL_FAILED = new RKConfErrorCode(3302, "取消订阅屏幕共享流失败。");
    public static final RKConfErrorCode SHARE_SUBSCRIBE_FORBID_YOURSELF = new RKConfErrorCode(3303, "禁止自己订阅自己的桌面共享流。");

    public int getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }

    public boolean isSame(RKConfErrorCode rKConfErrorCode) {
        return rKConfErrorCode != null && rKConfErrorCode.getCode() == this.code;
    }

    public RKConfErrorCode modifyDescription(String str) {
        return new RKConfErrorCode(this.code, str);
    }

    public void setCode(int i11) {
        this.code = i11;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public String toString() {
        return String.format("RKConfErrorCode{code=%d, description=%s}", Integer.valueOf(this.code), this.description);
    }

    public RKConfErrorCode(int i11, String str) {
        this.code = i11;
        this.description = str;
    }
}
