package org.easydarwin.easyscreenlive.screen_live;

import android.content.Context;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.document.SpeechInfo;
import org.easydarwin.easyscreenlive.screen_live.base.EasyAudioStreamCallback;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoStreamCallback;
import org.easydarwin.easyscreenlive.screen_live.p829hw.CodecManager;
import org.easydarwin.easyscreenlive.screen_live.utils.EasyMediaInfoHelper;
import org.easydarwin.easyscreenlive.screen_live.utils.Util;
import org.easydarwin.rtspservice.JniEasyScreenLive;
import org.greenrobot.eventbus.EventBus;
import p656ii.C33976c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ScreenLiveManager implements JniEasyScreenLive.IPCameraCallBack, EasyVideoStreamCallback, EasyAudioStreamCallback {
    private static final String TAG = "ScreenLiveManager";
    public static AudioStream audioStream;
    private static int pushServiceStatus;
    EasyVideoSource easyVideoSource;
    private JniEasyScreenLive jniEasyScreenLive;
    public Context mContext;
    private int windowWidth = 1280;
    private int windowHeight = 720;
    private int mFrameRate = 20;
    private String MIME_TYPE = "video/avc";
    private int mChannelId = 1;
    boolean isEnablePushAudio = true;
    EasyVideoStreamCallback easyVideoStreamCallback = this;
    EasyAudioStreamCallback easyAudioStreamCallback = this;

    public static int getPushServiceStatus() {
        return pushServiceStatus;
    }

    private void startPush() {
        AudioStream audioStream2;
        EasyVideoSource easyVideoSource = this.easyVideoSource;
        if (easyVideoSource != null && easyVideoSource.startStream() != 0) {
            C6335d.m22919d().mo22907e(TAG, "easyScreenCap.startMediaCodec fail");
        }
        if (EasyScreenLiveAPI.liveRtspConfig.enableAudio != 1 || (audioStream2 = audioStream) == null) {
            return;
        }
        audioStream2.startRecord();
        audioStream.startPush();
    }

    private int startRtspServer() {
        if (this.jniEasyScreenLive != null) {
            return -1;
        }
        JniEasyScreenLive jniEasyScreenLive = new JniEasyScreenLive();
        this.jniEasyScreenLive = jniEasyScreenLive;
        this.mChannelId = jniEasyScreenLive.registerCallback(this);
        this.jniEasyScreenLive.active(this.mContext);
        JniEasyScreenLive jniEasyScreenLive2 = this.jniEasyScreenLive;
        LiveRtspConfig liveRtspConfig = EasyScreenLiveAPI.liveRtspConfig;
        int i11 = liveRtspConfig.port;
        int i12 = this.mChannelId;
        byte[] bytes = liveRtspConfig.strName.getBytes();
        LiveRtspConfig liveRtspConfig2 = EasyScreenLiveAPI.liveRtspConfig;
        int iStartup = jniEasyScreenLive2.startup(i11, 0, "", "", "", 0, i12, bytes, liveRtspConfig2.enableMulticast, liveRtspConfig2.multicastIP, liveRtspConfig2.multicastPort, liveRtspConfig2.multicastTTL, liveRtspConfig2.enableArq, liveRtspConfig2.enableFec, liveRtspConfig2.fecGroudSize, liveRtspConfig2.fecParam);
        if (iStartup == 0) {
            EasyScreenLiveAPI.liveRtspConfig.isRunning = true;
            return iStartup;
        }
        if (iStartup == -1000) {
            this.jniEasyScreenLive.shutdown();
            this.jniEasyScreenLive = null;
            return iStartup;
        }
        EasyScreenLiveAPI.liveRtspConfig.port++;
        this.jniEasyScreenLive.shutdown();
        this.jniEasyScreenLive = null;
        return iStartup;
    }

    private void stopPush() {
        AudioStream audioStream2;
        EasyVideoSource easyVideoSource = this.easyVideoSource;
        if (easyVideoSource != null) {
            easyVideoSource.stopStream();
        }
        if (EasyScreenLiveAPI.liveRtspConfig.enableAudio != 1 || (audioStream2 = audioStream) == null) {
            return;
        }
        audioStream2.stopPush();
        audioStream.stop();
    }

    private void stopRtspServer() {
        JniEasyScreenLive jniEasyScreenLive = this.jniEasyScreenLive;
        if (jniEasyScreenLive != null) {
            EasyScreenLiveAPI.liveRtspConfig.isRunning = false;
            jniEasyScreenLive.resetChannel(this.mChannelId);
            this.jniEasyScreenLive.shutdown();
            this.jniEasyScreenLive.unrigisterCallback(this);
            this.jniEasyScreenLive = null;
        }
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyAudioStreamCallback
    public void audioDataBack(long timestamp, byte[] pBuffer, int offset, int length) {
        if (this.isEnablePushAudio) {
            this.jniEasyScreenLive.pushFrame(this.mChannelId, 2, timestamp, pBuffer, offset, length);
        }
    }

    public int checkEncoder() {
        int iIsSupportH264OrH265 = CodecManager.isSupportH264OrH265(true, this.MIME_TYPE, this.windowWidth, this.windowHeight);
        if (iIsSupportH264OrH265 == -1) {
            handlePushFail(this.MIME_TYPE + "不支持硬件编码器");
            return -1;
        }
        if (iIsSupportH264OrH265 != -2) {
            return 0;
        }
        handlePushFail(this.MIME_TYPE + "硬件编码器不支持 " + this.windowWidth + " * " + this.windowHeight + " 分辨率");
        if (CodecManager.isSupportH264OrH265(true, this.MIME_TYPE, 1280, 720) == -2) {
            handlePushFail(this.MIME_TYPE + "硬件编码器不支持 " + this.windowWidth + " * " + this.windowHeight + "和 1280*720 分辨率");
        } else {
            handlePushFail(this.MIME_TYPE + "硬件编码器不支持 " + this.windowWidth + " * " + this.windowHeight + " 分辨率修改为 1280*720 分辨率");
        }
        return -1;
    }

    @Override // org.easydarwin.rtspservice.JniEasyScreenLive.IPCameraCallBack
    public void onIPCameraCallBack(int channelId, int channelState, byte[] mediaInfo, int userPtr) {
        if (channelId != this.mChannelId) {
            return;
        }
        if (channelState == -1) {
            C6335d.m22919d().mo22909i(TAG, "Screen Record EASY_IPCAMERA_STATE_ERROR");
            return;
        }
        if (channelState != 1) {
            if (channelState == 2) {
                C6335d.m22919d().mo22909i(TAG, "Screen Record EASY_IPCAMERA_STATE_REQUEST_PLAY_STREAM");
                startPush();
                return;
            } else {
                if (channelState != 3) {
                    return;
                }
                C6335d.m22919d().mo22909i(TAG, "Screen Record EASY_IPCAMERA_STATE_REQUEST_STOP_STREAM");
                stopPush();
                return;
            }
        }
        C6335d.m22919d().mo22909i(TAG, "Screen Record EASY_IPCAMERA_STATE_REQUEST_MEDIA_INFO");
        EasyMediaInfoHelper easyMediaInfoHelper = new EasyMediaInfoHelper();
        if (EasyScreenLiveAPI.liveRtspConfig.enableAudio == 1) {
            if (audioStream == null) {
                audioStream = new AudioStream(this.easyAudioStreamCallback);
            }
            easyMediaInfoHelper.setAACMediaInfo(audioStream.getSamplingRate(), audioStream.getChannelNum(), audioStream.getBitsPerSample());
        }
        if (this.MIME_TYPE.equals("video/hevc")) {
            easyMediaInfoHelper.setH265MediaInfo(this.mContext, this.windowWidth, this.windowHeight, this.mFrameRate);
        } else {
            easyMediaInfoHelper.setH264MediaInfo(this.mContext, this.windowWidth, this.windowHeight, this.mFrameRate);
        }
        easyMediaInfoHelper.fillMediaInfo(mediaInfo);
    }

    public int onScreenLiveCmd(Message msg) {
        int i11 = msg.what;
        if (i11 == 0) {
            EasyVideoSource easyVideoSource = this.easyVideoSource;
            if (easyVideoSource != null) {
                easyVideoSource.uninit();
                this.easyVideoSource = null;
            }
            stopRtspServer();
            pushServiceStatus = 0;
            handleStopPush();
        } else if (i11 == 1 || i11 == 2 || i11 == 3) {
            if (i11 == 1) {
                int[] iArr = {1280, 720};
                Util.getScreenresolution(this.mContext.getApplicationContext(), iArr);
                Util.adapterResolution(1280, 720, iArr);
                C6335d.m22919d().mo22907e(TAG, SpeechInfo.WORD + iArr[0] + " " + iArr[1]);
                this.windowWidth = iArr[0];
                this.windowHeight = iArr[1];
            }
            if (checkEncoder() >= 0) {
                int iStartRtspServer = startRtspServer();
                if (iStartRtspServer != 0) {
                    handlePushFail(iStartRtspServer + "");
                } else {
                    Object obj = msg.obj;
                    SurfaceView surfaceView = obj != null ? (SurfaceView) obj : null;
                    int i12 = msg.what;
                    if (i12 == 2) {
                        this.easyVideoSource = new EasyCameraCap(this.mContext, surfaceView, 0);
                    } else if (i12 == 3) {
                        this.easyVideoSource = new EasyCameraCap(this.mContext, surfaceView, 1);
                    } else if (i12 == 1) {
                        this.easyVideoSource = new EasyScreenCap(this.mContext);
                    }
                    int iInit = this.easyVideoSource.init(this.MIME_TYPE, this.windowWidth, this.windowHeight, this.mFrameRate, EasyScreenLiveAPI.liveRtspConfig.bitRate, this.easyVideoStreamCallback);
                    if (iInit < 0) {
                        C6335d.m22919d().mo22907e(TAG, "init easyCamreaCap fail");
                        this.easyVideoSource.uninit();
                        this.easyVideoSource = null;
                        handlePushFail(iInit + "");
                    } else {
                        pushServiceStatus = msg.what;
                        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("屏幕推流成功");
                        sb2.append(EasyScreenLiveAPI.liveRtspConfig.enableMulticast == 1 ? "(组播方式) " : "（单播方式）");
                        sb2.append("\nURL:");
                        sb2.append(EasyScreenLiveAPI.liveRtspConfig.URL);
                        abstractC6346oM22919d.mo22907e(TAG, sb2.toString());
                        handlePushSuccess(EasyScreenLiveAPI.liveRtspConfig.URL);
                    }
                }
            }
        } else if (i11 != 5) {
            if (i11 == 6) {
                this.isEnablePushAudio = false;
            } else if (i11 == 7) {
            }
            onScreenRotate();
        } else {
            this.isEnablePushAudio = true;
        }
        return 0;
    }

    public void onScreenRotate() {
        Context applicationContext = this.mContext.getApplicationContext();
        new DisplayMetrics();
        int rotation = ((WindowManager) applicationContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0 || rotation == 2) {
            LiveRtspConfig liveRtspConfig = EasyScreenLiveAPI.liveRtspConfig;
            if (liveRtspConfig.pushdev == 0) {
                liveRtspConfig.pushdev = 1;
                stopPush();
                startPush();
            }
        } else {
            LiveRtspConfig liveRtspConfig2 = EasyScreenLiveAPI.liveRtspConfig;
            if (liveRtspConfig2.pushdev == 1) {
                liveRtspConfig2.pushdev = 0;
                stopPush();
                startPush();
            }
        }
        C6335d.m22919d().mo22907e(TAG, "rotate: " + rotation);
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoStreamCallback
    public void videoDataBack(long timestamp, byte[] pBuffer, int offset, int length) {
        JniEasyScreenLive jniEasyScreenLive = this.jniEasyScreenLive;
        if (jniEasyScreenLive == null || pBuffer == null) {
            return;
        }
        jniEasyScreenLive.pushFrame(this.mChannelId, 1, timestamp, pBuffer, offset, length);
    }

    public ScreenLiveManager(Context context) {
        this.mContext = context;
    }

    private void handlePushFail(String failMsg) {
        EventBus.getDefault().post(new C33976c(2, "", failMsg));
    }

    private void handlePushSuccess(String pushUrl) {
        EventBus.getDefault().post(new C33976c(0, pushUrl, ""));
    }

    private void handleStopPush() {
        EventBus.getDefault().post(new C33976c(1, "", ""));
    }

    public void destory() {
        stopPush();
        stopRtspServer();
    }
}
