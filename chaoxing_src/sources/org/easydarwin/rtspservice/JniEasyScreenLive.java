package org.easydarwin.rtspservice;

import android.content.Context;
import android.util.SparseArray;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C13476g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JniEasyScreenLive {
    private static final String TAG = "JniEasyScreenLive";
    private static final SparseArray<IPCameraCallBack> sCallbacks = new SparseArray<>();
    private static int sKey;
    private int[] channalIdArr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    private int mCtx;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AudioCodec {
        public static final int EASY_SDK_AUDIO_CODEC_AAC = 86018;
        public static final int EASY_SDK_AUDIO_CODEC_G711A = 65543;
        public static final int EASY_SDK_AUDIO_CODEC_G711U = 65542;
        public static final int EASY_SDK_AUDIO_CODEC_G726 = 69643;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AuthType {
        public static final int AUTHENTICATION_TYPE_BASIC = 0;
        public static final int AUTHENTICATION_TYPE_DIGEST = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChannelState {
        public static final int EASY_IPCAMERA_STATE_ERROR = -1;
        public static final int EASY_IPCAMERA_STATE_REQUEST_MEDIA_INFO = 1;
        public static final int EASY_IPCAMERA_STATE_REQUEST_PLAY_STREAM = 2;
        public static final int EASY_IPCAMERA_STATE_REQUEST_STOP_STREAM = 3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EasyErrorCode {
        public static final int EASY_SDK_ACTIVE_FAIL = -1000;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FrameFlag {
        public static final int EASY_SDK_AUDIO_FRAME_FLAG = 2;
        public static final int EASY_SDK_VIDEO_FRAME_FLAG = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IPCameraCallBack {
        void onIPCameraCallBack(int channelId, int channelState, byte[] mediaInfo, int userPtr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class VideoCodec {
        public static final int EASY_SDK_VIDEO_CODEC_H264 = 28;
        public static final int EASY_SDK_VIDEO_CODEC_H265 = 1211250229;
        public static final int EASY_SDK_VIDEO_CODEC_MJPEG = 8;
        public static final int EASY_SDK_VIDEO_CODEC_MPEG4 = 13;
    }

    private int getNotUsed() {
        int i11 = 0;
        while (true) {
            int[] iArr = this.channalIdArr;
            if (i11 >= iArr.length) {
                return 100;
            }
            if (sCallbacks.get(iArr[i11]) == null) {
                return this.channalIdArr[i11];
            }
            i11++;
        }
    }

    public int active(Context context) {
        int iActive = active(C13476g.f46369k, context);
        if (iActive != 0) {
            C6335d.m22919d().mo22907e(TAG, "active libEasyIPCamera failed!!! return : " + iActive);
        }
        return iActive;
    }

    public native int active(String key, Context context);

    public int pushFrame(int channelId, int avFrameFlag, long timestamp, byte[] pBuffer) {
        return pushFrame(channelId, avFrameFlag, timestamp, pBuffer, 0, pBuffer.length);
    }

    public native int pushFrame(int channelId, int avFrameFlag, long timestamp, byte[] pBuffer, int offset, int length);

    public native int resetChannel(int channelId);

    public native int shutdown();

    public native int startup(int listenport, int authType, String realm, String username, String password, int userptr, int channelid, byte[] channelinfo, int enableMulticast, String MulticastIp, int MulticastPort, int ttl, int enableArq, int enableFec, int fecGroudSize, int fecParam);

    static {
        System.loadLibrary("jni_easyscreenlive");
    }

    public int registerCallback(IPCameraCallBack cb2) {
        int i11;
        SparseArray<IPCameraCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            int notUsed = getNotUsed();
            sKey = notUsed;
            sparseArray.put(notUsed, cb2);
            i11 = sKey;
        }
        return i11;
    }

    public void unrigisterCallback(IPCameraCallBack cb2) {
        SparseArray<IPCameraCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            try {
                int iIndexOfValue = sparseArray.indexOfValue(cb2);
                if (iIndexOfValue != -1) {
                    sparseArray.removeAt(iIndexOfValue);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void onIPCameraCallBack(int channelId, int channelState, byte[] mediaInfo, int userPtr) {
        C6335d.m22919d().mo22905d(TAG, "kim onIPCameraCallBack channelId=" + channelId + ", channelState=" + channelState);
        SparseArray<IPCameraCallBack> sparseArray = sCallbacks;
        synchronized (sparseArray) {
            try {
                IPCameraCallBack iPCameraCallBack = sparseArray.get(channelId);
                if (iPCameraCallBack != null) {
                    iPCameraCallBack.onIPCameraCallBack(channelId, channelState, mediaInfo, userPtr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
