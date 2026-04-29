package io.agora.rtc2.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.voiceengine.WebRtcAudioRecord;
import io.agora.base.internal.voiceengine.WebRtcAudioTrack;
import io.agora.rtc2.Constants;
import java.lang.ref.WeakReference;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioRoutingController {
    public static final int AUDIO_DEVICE_EVENT_FALLBACK_TO_A2DP = 4;
    private static final int BLUETOOTH_SCO_TIMEOUT_MS = 3000;
    private static final int BT_SCO_STATE_CONNECTED = 1;
    private static final int BT_SCO_STATE_CONNECTING = 0;
    private static final int BT_SCO_STATE_DISCONNECTED = 3;
    private static final int BT_SCO_STATE_DISCONNECTING = 2;
    public static final int CMD_FORCE_TO_A2DP = 16;
    public static final int CMD_FORCE_TO_SPEAKER = 11;
    public static final int CMD_MUTE_VIDEO_ALL = 14;
    public static final int CMD_MUTE_VIDEO_LOCAL = 12;
    public static final int CMD_MUTE_VIDEO_REMOTES = 13;
    public static final int CMD_SET_DEFAULT_ROUTING = 10;
    public static final int CMD_START_BT_SCO = 15;
    public static final int DEVICE_EVT_BT_OFF = 0;
    public static final int DEVICE_EVT_BT_RECONNECT = 1;
    public static final int DEVICE_OUTPUT_OUT_IP = 8388608;
    public static final int DEVICE_OUT_AUX_DIGITAL = 1024;
    public static final int DEVICE_OUT_BLUETOOTH_A2DP = 128;
    public static final int DEVICE_OUT_BLUETOOTH_A2DP_HEADPHONES = 256;
    public static final int DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER = 512;
    public static final int DEVICE_OUT_EARPIECE = 1;
    public static final int DEVICE_OUT_SPEAKER = 2;
    public static final int DEVICE_OUT_USB_DEVICE = 16384;
    public static final int DEVICE_OUT_USB_HEADSET = 67108864;
    public static final int DEVICE_OUT_WIRED_HEADPHONE = 8;
    public static final int DEVICE_OUT_WIRED_HEADSET = 4;
    private static final int ERROR = 4;
    private static final int EVT_BT_HEADSET = 2;
    private static final int EVT_BT_HEADSET_A2DP = 24;
    private static final int EVT_BT_HEADSET_RECONNECT = 23;
    private static final int EVT_BT_SCO = 3;
    public static final int EVT_CHANNEL_PROFILE = 20;
    public static final int EVT_ENGINE_ROLE_CHANGED = 21;
    private static final int EVT_HDMI = 6;
    private static final int EVT_HEADSET = 1;
    public static final int EVT_PHONE_STATE_CHANGED = 22;
    private static final int EVT_USB = 4;
    private static final int EVT_USB_HEADSET = 5;
    private static final int MAX_SCO_CONNECT_ATTEMPS = 2;
    public static final int OFF = 0;

    /* renamed from: ON */
    public static final int f129536ON = 1;
    private static final SparseIntArray ROUTE_TYPE_TO_EVT;
    public static final int SDK_INT_FOR_DEVICE_INVENTORY = 23;
    private static final int START = 1;
    private static final int STOP = 2;
    private static final String TAG = "AudioRoute";
    private static final int UNINIT = 0;
    public static final int UNSET = -1;

    @Nullable
    private static AudioDeviceChangedSpecialMonitor deviceSpecialMonitor;
    private static boolean mockBlueToothEnable;
    private static AudioManager mockedAudioManager;
    private static MockedBroadcaseter mockedBroadcaster;
    private AudioDeviceInventory mAudioDeviceInventory;
    private final WeakReference<Context> mContext;
    private EventHandler mEventHandler;
    private long mNativeHandle;
    private int mScoConnectionAttemps;
    private ControllerState mState;
    private int mVersionInUsed;
    private boolean mIsWiredHeadsetPlugged = false;
    private int mHeadsetType = -1;
    private boolean mIsBTHeadsetPlugged = false;
    private int mCurrentRouting = -1;
    private int mDefaultRouting = 3;
    private int mForcedRouting = -1;
    private int mDefaultSystemRouting = -1;
    private int mChannelProfile = -1;
    private boolean mVideoDisabled = true;
    private boolean mMuteLocal = false;
    private boolean mMuteRemotes = false;
    private int mEngineRole = -1;
    private boolean mPhoneInCall = false;
    private int mSpeakerCommVolume = -1;
    private boolean mForceUseA2dp = true;
    private int mBtScoState = 3;
    private boolean mIsBTScoStarted = false;
    private int dynamic_timeout = 3000;
    private ControllerStopState mStopState = null;
    private ControllerStartState mStartState = null;
    private ControllerErrorState mErrorState = null;
    private final Runnable bluetoothTimeoutRunnable = new Runnable() { // from class: io.agora.rtc2.internal.AudioRoutingController.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AudioRoutingController.this.bluetoothTimeout();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };
    private final Runnable bluetoothA2dpTimeoutRunnable = new Runnable() { // from class: io.agora.rtc2.internal.AudioRoutingController.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (!AudioRoutingController.this.mAudioDeviceInventory.isDeviceAvaliable(5) && AudioRoutingController.this.mAudioDeviceInventory.isDeviceAvaliable(10)) {
                    Logging.m137360i(AudioRoutingController.TAG, "detect a2dp only routing");
                    AudioRoutingController.this.mIsA2dpOnlyDevice = true;
                    AudioRoutingController.this.doSetAudioOutputRouting(10);
                    AudioRoutingController.this.nativeAudioRoutingCallbackEvent(4);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    @Nullable
    private ControllerAudioDeviceChangeCallback ctrlAudioDeviceCb = null;
    private boolean mDisposed = false;
    private boolean mIsA2dpOnlyDevice = false;
    AudioManagerScoStateReceiver mScoStateReceiver = null;

    public interface AudioDeviceChangedCallback {
        void onAudioDeviceChanged(boolean connect, int route);

        void onAudioDeviceEvent(int evt);
    }

    public class AudioDeviceChangedCallbackImpl implements AudioDeviceChangedCallback {
        private WeakReference<AudioRoutingController> mAudioRoutingController;

        public AudioDeviceChangedCallbackImpl(AudioRoutingController arc) {
            this.mAudioRoutingController = new WeakReference<>(arc);
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceChangedCallback
        public void onAudioDeviceEvent(int evt) {
            AudioRoutingController audioRoutingController = this.mAudioRoutingController.get();
            if (audioRoutingController == null) {
                Logging.m137360i(AudioRoutingController.TAG, "not handle route event for death obj!");
            } else if (evt == 0) {
                audioRoutingController.cancelTimer();
            } else if (evt == 1) {
                audioRoutingController.sendEvent(23, 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [io.agora.rtc2.internal.AudioRoutingController] */
        /* JADX WARN: Type inference failed for: r5v1, types: [int] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.StringBuilder] */
        @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceChangedCallback
        public void onAudioDeviceChanged(boolean z11, int i11) {
            int i12 = AudioRoutingController.ROUTE_TYPE_TO_EVT.get(i11);
            AudioRoutingController audioRoutingController = this.mAudioRoutingController.get();
            if (audioRoutingController == 0) {
                Logging.m137360i(AudioRoutingController.TAG, "not handle route event for death obj!");
                return;
            }
            if (i12 == 0) {
                Logging.m137360i(AudioRoutingController.TAG, "not handle this route " + i11 + " yet!");
                return;
            }
            if (i11 == 10) {
                if (z11) {
                    AudioRoutingController.this.startA2dpTimer();
                    return;
                } else {
                    AudioRoutingController.this.cancelA2dpTimer();
                    audioRoutingController.sendEvent(i12, 0);
                    return;
                }
            }
            ?? r52 = z11;
            if (i11 != 5) {
                if (z11) {
                    r52 = i11;
                } else {
                    r52 = -1;
                }
            }
            audioRoutingController.sendEvent(i12, r52);
            Logging.m137360i(AudioRoutingController.TAG, "route event: " + AudioRoutingController.this.evtAsString(i12) + " arg: " + r52);
        }
    }

    public interface AudioDeviceChangedSpecialMonitor {
        void AudioDeviceChangeCallback(boolean isRecorder, AudioDeviceInfo audioDevice);

        String GetUSBDevicePID(int mic_or_spk);

        String GetUSBDeviceVID(int mic_or_spk);

        int GetUSBRouteType();
    }

    public interface AudioDeviceInventory {
        void dispose();

        void initialize();

        boolean isDeviceAvaliable(int route);

        void setAudioDeviceChangeCallback(AudioDeviceChangedCallback cb2);
    }

    public class AudioManagerScoStateReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private AudioManagerScoStateReceiver() {
            this.isRegistered = false;
        }

        public boolean getRegistered() {
            return this.isRegistered;
        }

        public void setRegistered(boolean isReg) {
            this.isRegistered = isReg;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -99);
                Logging.m137360i(AudioRoutingController.TAG, "BT ACTION_SCO_AUDIO_STATE_UPDATED prev " + intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -99) + "," + intExtra);
                if (intExtra != 0) {
                    if (intExtra != 1) {
                        Logging.m137360i(AudioRoutingController.TAG, "Bluetooth SCO device unknown event, state=" + intExtra);
                        return;
                    }
                    Logging.m137360i(AudioRoutingController.TAG, "Bluetooth SCO state connected");
                    AudioRoutingController.this.sendEvent(3, 1);
                    return;
                }
                Logging.m137360i(AudioRoutingController.TAG, "Bluetooth SCO state disconnected");
                AudioRoutingController.this.sendEvent(3, 0);
            }
        }
    }

    public class ControllerAudioDeviceChangeCallback implements WebRtcAudioRecord.AudioRecordRouteCallback, WebRtcAudioTrack.AudioTrackRouteCallback {
        private ControllerAudioDeviceChangeCallback() {
        }

        @Override // io.agora.base.internal.voiceengine.WebRtcAudioRecord.AudioRecordRouteCallback
        public void onAudioRecordRouteNotify(int i11, AudioDeviceInfo audioRecord) {
            Logging.m137360i(AudioRoutingController.TAG, "[ADM] Enter ControllerAudioDeviceChangeCallback.onAudioRecordRouteNotify");
            if (AudioRoutingController.deviceSpecialMonitor != null) {
                AudioRoutingController.deviceSpecialMonitor.AudioDeviceChangeCallback(true, audioRecord);
                AudioRoutingController.this.nativeAudioDeviceStateChanged(Integer.toString(audioRecord.getId()), audioRecord.getProductName().toString(), 1, 1);
            }
        }

        @Override // io.agora.base.internal.voiceengine.WebRtcAudioTrack.AudioTrackRouteCallback
        public void onAudioTrackRouteNotify(int i11, AudioDeviceInfo audioTrack) {
            Logging.m137360i(AudioRoutingController.TAG, "[ADM] Enter ControllerAudioDeviceChangeCallback.onAudioTrackRouteNotify");
            if (AudioRoutingController.deviceSpecialMonitor != null) {
                AudioRoutingController.deviceSpecialMonitor.AudioDeviceChangeCallback(false, audioTrack);
                AudioRoutingController.this.sendEvent(4, AudioRoutingController.deviceSpecialMonitor.GetUSBRouteType());
            }
        }
    }

    public abstract class ControllerBaseState implements ControllerState {
        private ControllerBaseState() {
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 0;
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void onEvent(int event, int info) throws InterruptedException {
            if (event == 1) {
                int iHandleHeadsetEventStatus = AudioRoutingController.this.handleHeadsetEventStatus(info);
                if (iHandleHeadsetEventStatus == -1) {
                    return;
                }
                AudioRoutingController.this.notifyAudioRoutingChanged(iHandleHeadsetEventStatus);
                return;
            }
            if (event == 2) {
                AudioRoutingController.this.notifyAudioRoutingChanged(AudioRoutingController.this.handleBluetoothHeadsetEvent(info));
                return;
            }
            if (event == 4 || event == 5 || event == 6) {
                if (info != 6 && info != 7) {
                    info = AudioRoutingController.this.queryCurrentAudioRouting();
                }
                AudioRoutingController.this.notifyAudioRoutingChanged(info);
                return;
            }
            if (event == 10) {
                AudioRoutingController.this.mDefaultRouting = info;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("User set default routing to:");
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                sb2.append(audioRoutingController.getAudioRouteDesc(audioRoutingController.mDefaultRouting));
                Logging.m137360i(AudioRoutingController.TAG, sb2.toString());
                return;
            }
            if (event == 16) {
                boolean z11 = AudioRoutingController.this.mForceUseA2dp;
                AudioRoutingController.this.mForceUseA2dp = info == 1;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("bluetooth protocol to: ");
                sb3.append(AudioRoutingController.this.mForceUseA2dp ? "a2dp" : "hfp");
                Logging.m137362w(AudioRoutingController.TAG, sb3.toString());
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                audioRoutingController2.updateBluetoothSco(audioRoutingController2.mCurrentRouting);
                if (AudioRoutingController.this.mForceUseA2dp == z11 || AudioRoutingController.this.mCurrentRouting != 5) {
                    return;
                }
                AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                audioRoutingController3.notifyAudioRoutingChanged(audioRoutingController3.mCurrentRouting);
                return;
            }
            switch (event) {
                case 12:
                    AudioRoutingController.this.mMuteLocal = info > 0;
                    break;
                case 13:
                    AudioRoutingController.this.mMuteRemotes = info > 0;
                    break;
                case 14:
                    AudioRoutingController.this.mVideoDisabled = info > 0;
                    break;
                default:
                    switch (event) {
                        case 20:
                            AudioRoutingController.this.mChannelProfile = info;
                            break;
                        case 21:
                            AudioRoutingController.this.mEngineRole = info;
                            break;
                        case 22:
                            AudioRoutingController.this.mPhoneInCall = info > 0;
                            break;
                    }
            }
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void reset() {
            AudioRoutingController.this.resetAudioRouting();
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void setState(int state) {
            if (state == getState()) {
                Logging.m137360i(AudioRoutingController.TAG, "setState: state not changed!");
            } else {
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                audioRoutingController.mState = audioRoutingController.changeState(state);
            }
        }
    }

    public class ControllerErrorState extends ControllerBaseState {
        private ControllerErrorState() {
            super();
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 4;
        }
    }

    public class ControllerStartState extends ControllerBaseState {
        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 1;
        }

        public ControllerStartState() {
            super();
            resetImpl();
            Logging.m137360i(AudioRoutingController.TAG, "Monitor start: default routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mDefaultRouting) + ", current routing: " + AudioRoutingController.this.getAudioRouteDesc(AudioRoutingController.this.mCurrentRouting));
        }

        private void resetImpl() {
            if (AudioRoutingController.this.mDefaultRouting == -1) {
                if (AudioRoutingController.this.mChannelProfile == 1) {
                    AudioRoutingController.this.mDefaultRouting = 3;
                } else {
                    AudioRoutingController.this.mDefaultRouting = 1;
                }
            }
            AudioRoutingController.this.mCurrentRouting = -1;
            AudioRoutingController.this.mForcedRouting = -1;
            if (!AudioRoutingController.mockBlueToothEnable && AudioRoutingController.mockedBroadcaster == null) {
                int currSystemRouting = AudioRoutingController.this.getCurrSystemRouting();
                AudioRoutingController.this.mDefaultSystemRouting = currSystemRouting != -1 ? currSystemRouting : 3;
            }
            AudioRoutingController.this.resetAudioRouting();
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void onEvent(int event, int info) throws InterruptedException {
            Logging.m137354d(AudioRoutingController.TAG, "StartState: onEvent: " + AudioRoutingController.this.evtAsString(event) + ", info: " + info);
            AudioManager audioManager = AudioRoutingController.this.getAudioManager();
            if (event == 10) {
                AudioRoutingController.this.mDefaultRouting = info;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("User set default routing to:");
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                sb2.append(audioRoutingController.getAudioRouteDesc(audioRoutingController.mDefaultRouting));
                Logging.m137360i(AudioRoutingController.TAG, sb2.toString());
                return;
            }
            if (event == 11) {
                if (AudioRoutingController.this.mCurrentRouting == 2 || AudioRoutingController.this.mCurrentRouting == 0 || AudioRoutingController.this.mCurrentRouting == 5) {
                    Logging.m137360i(AudioRoutingController.TAG, "StartState: not proceed with force speaker event for BT/HS");
                    return;
                }
                AudioRoutingController.this.mForcedRouting = info == 1 ? 3 : 1;
                if (AudioRoutingController.this.mPhoneInCall) {
                    return;
                }
                AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
                if (info == 1) {
                    audioRoutingController2.doSetAudioOutputRouting(3);
                    return;
                } else {
                    audioRoutingController2.resetAudioRouting();
                    return;
                }
            }
            switch (event) {
                case 1:
                    if (info >= 0) {
                        AudioRoutingController.this.mHeadsetType = info;
                        AudioRoutingController.this.mIsWiredHeadsetPlugged = true;
                        AudioRoutingController.this.mDefaultSystemRouting = info;
                    } else if (audioManager == null || !audioManager.isWiredHeadsetOn()) {
                        AudioRoutingController.this.mHeadsetType = info;
                        AudioRoutingController.this.mIsWiredHeadsetPlugged = false;
                        AudioRoutingController audioRoutingController3 = AudioRoutingController.this;
                        audioRoutingController3.mDefaultSystemRouting = audioRoutingController3.queryCurrentAudioRouting();
                    }
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        if (AudioRoutingController.this.mIsWiredHeadsetPlugged && AudioRoutingController.this.mCurrentRouting != info) {
                            AudioRoutingController.this.doSetAudioOutputRouting(info);
                            break;
                        } else {
                            AudioRoutingController.this.resetAudioRouting();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (info != 0 || AudioRoutingController.this.mIsBTHeadsetPlugged) {
                        AudioRoutingController.this.mIsBTHeadsetPlugged = info == 1;
                        AudioRoutingController audioRoutingController4 = AudioRoutingController.this;
                        audioRoutingController4.mDefaultSystemRouting = audioRoutingController4.mIsBTHeadsetPlugged ? 5 : AudioRoutingController.this.queryCurrentAudioRouting();
                        if (!AudioRoutingController.this.mPhoneInCall) {
                            if (!AudioRoutingController.this.mIsBTHeadsetPlugged) {
                                AudioRoutingController.this.resetAudioRouting();
                                break;
                            } else {
                                AudioRoutingController.this.doSetAudioOutputRouting(5);
                                break;
                            }
                        }
                    }
                    break;
                case 3:
                    if (AudioRoutingController.mockBlueToothEnable && audioManager != null) {
                        audioManager.setBluetoothScoOn(false);
                    }
                    AudioRoutingController.this.mBtScoState = info == 1 ? 1 : 2;
                    if (!AudioRoutingController.this.mPhoneInCall) {
                        if (info != 1) {
                            if (info == 0 && AudioRoutingController.this.mCurrentRouting == 5) {
                                Logging.m137362w(AudioRoutingController.TAG, "StartState: sco is disconnect but current route still bt");
                                break;
                            }
                        } else {
                            AudioRoutingController.this.mScoConnectionAttemps = 0;
                            break;
                        }
                    }
                    break;
                case 4:
                case 5:
                case 6:
                    if (info != 6 && info != 7) {
                        AudioRoutingController.this.resetAudioRouting();
                        break;
                    } else {
                        AudioRoutingController.this.doSetAudioOutputRouting(info);
                        break;
                    }
                    break;
                default:
                    switch (event) {
                        case 21:
                            AudioRoutingController.this.mEngineRole = info;
                            AudioRoutingController audioRoutingController5 = AudioRoutingController.this;
                            audioRoutingController5.updateBluetoothSco(audioRoutingController5.mCurrentRouting);
                            break;
                        case 22:
                            Logging.m137360i(AudioRoutingController.TAG, "phone state changed: " + info);
                            AudioRoutingController.this.mPhoneInCall = info > 0;
                            AudioRoutingController audioRoutingController6 = AudioRoutingController.this;
                            if (info != 0) {
                                audioRoutingController6.mCurrentRouting = -1;
                                break;
                            } else {
                                audioRoutingController6.resetAudioRouting();
                                break;
                            }
                        case 23:
                            Logging.m137360i(AudioRoutingController.TAG, "try reconnect bt: ");
                            if (AudioRoutingController.this.mCurrentRouting == 5) {
                                AudioRoutingController audioRoutingController7 = AudioRoutingController.this;
                                audioRoutingController7.doSetAudioOutputRouting(audioRoutingController7.mCurrentRouting);
                                break;
                            }
                            break;
                        case 24:
                            if (info == 0) {
                                Logging.m137360i(AudioRoutingController.TAG, "a2dp device detach, mIsA2dpOnlyDevice " + AudioRoutingController.this.mIsA2dpOnlyDevice + ", mCurrentRouting " + AudioRoutingController.this.mCurrentRouting);
                                if (AudioRoutingController.this.mIsA2dpOnlyDevice) {
                                    AudioRoutingController.this.resetAudioRouting();
                                    AudioRoutingController.this.mIsA2dpOnlyDevice = false;
                                    break;
                                }
                            } else {
                                Logging.m137362w(AudioRoutingController.TAG, "not handle a2dp connect");
                                break;
                            }
                            break;
                        default:
                            super.onEvent(event, info);
                            break;
                    }
            }
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void reset() {
            resetImpl();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Monitor reset: default routing: ");
            AudioRoutingController audioRoutingController = AudioRoutingController.this;
            sb2.append(audioRoutingController.getAudioRouteDesc(audioRoutingController.mDefaultRouting));
            sb2.append(", current routing: ");
            AudioRoutingController audioRoutingController2 = AudioRoutingController.this;
            sb2.append(audioRoutingController2.getAudioRouteDesc(audioRoutingController2.mCurrentRouting));
            Logging.m137360i(AudioRoutingController.TAG, sb2.toString());
        }
    }

    public interface ControllerState {
        int getState();

        void onEvent(int event, int info);

        void reset();

        void setState(int state);
    }

    public class ControllerStopState extends ControllerBaseState {
        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public int getState() {
            return 2;
        }

        public ControllerStopState() {
            super();
            Logging.m137360i(AudioRoutingController.TAG, "Monitor stopped");
            resetImpl();
        }

        private void resetImpl() {
            AudioRoutingController.this.cancelTimer();
            AudioManager audioManager = AudioRoutingController.this.getAudioManager();
            if (AudioRoutingController.this.mIsBTScoStarted || (audioManager != null && audioManager.isBluetoothScoOn())) {
                AudioRoutingController.this.mIsBTScoStarted = false;
                AudioRoutingController.this.stopBtSco();
            }
            AudioRoutingController.this.cancelA2dpTimer();
            AudioRoutingController.this.mCurrentRouting = -1;
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void onEvent(int evt, int info) {
            Logging.m137354d(AudioRoutingController.TAG, "StopState: onEvent: " + AudioRoutingController.this.evtAsString(evt) + ", info: " + info);
            try {
                AudioManager audioManager = AudioRoutingController.this.getAudioManager();
                if (evt != 11) {
                    super.onEvent(evt, info);
                    return;
                }
                audioManager.setSpeakerphoneOn(info == 1);
                AudioRoutingController.this.mCurrentRouting = info == 1 ? 3 : -1;
                AudioRoutingController audioRoutingController = AudioRoutingController.this;
                audioRoutingController.notifyAudioRoutingChanged(audioRoutingController.queryCurrentAudioRouting());
            } catch (Exception e11) {
                Logging.m137358e(AudioRoutingController.TAG, "onEvent: Exception ", e11);
            }
        }

        @Override // io.agora.rtc2.internal.AudioRoutingController.ControllerBaseState, io.agora.rtc2.internal.AudioRoutingController.ControllerState
        public void reset() {
            Logging.m137360i(AudioRoutingController.TAG, "Monitor stop state, reset");
            resetImpl();
        }
    }

    @NBSInstrumented
    public class EventHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AudioRoutingController.this.mState != null) {
                AudioRoutingController.this.mState.onEvent(msg.what, msg.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public interface MockedBroadcaseter {
        void registerReceiver(BroadcastReceiver receiver, IntentFilter filter);

        void unRegisterReceiver(BroadcastReceiver receiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimer() {
        this.mScoConnectionAttemps = 0;
        Logging.m137354d(TAG, "cancel bluetooth timer");
        this.mEventHandler.removeCallbacks(this.bluetoothTimeoutRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ControllerState changeState(int state) {
        if (state == 2) {
            ControllerStopState controllerStopState = this.mStopState;
            if (controllerStopState == null) {
                this.mStopState = new ControllerStopState();
            } else {
                controllerStopState.reset();
            }
            return this.mStopState;
        }
        if (state == 1) {
            ControllerStartState controllerStartState = this.mStartState;
            if (controllerStartState == null) {
                this.mStartState = new ControllerStartState();
            } else {
                controllerStartState.reset();
            }
            return this.mStartState;
        }
        ControllerErrorState controllerErrorState = this.mErrorState;
        if (controllerErrorState == null) {
            this.mErrorState = new ControllerErrorState();
        } else {
            controllerErrorState.reset();
        }
        return this.mErrorState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String evtAsString(int evt) {
        if (evt == 1) {
            return "EVT_HEADSET";
        }
        if (evt == 2) {
            return "EVT_BT_HEADSET";
        }
        if (evt == 3) {
            return "EVT_BT_SCO";
        }
        if (evt == 4) {
            return "EVT_USB";
        }
        if (evt == 10) {
            return "CMD_SET_DEFAULT_ROUTING";
        }
        if (evt == 11) {
            return "CMD_FORCE_TO_SPEAKER";
        }
        if (evt == 14) {
            return "CMD_MUTE_VIDEO_REMOTES";
        }
        if (evt == 16) {
            return "CMD_FORCE_TO_A2DP";
        }
        if (evt == 20) {
            return "EVT_CHANNEL_PROFILE";
        }
        if (evt == 22) {
            return "EVT_PHONE_STATE_CHANGED";
        }
        return "evt " + evt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeAudioDeviceStateChanged(String devId, String devName, int devType, int devState);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeAudioRoutingCallbackEvent(int cbEvt);

    private native void nativeAudioRoutingChanged(int routing);

    private native void nativeAudioRoutingError(int errCode);

    public int handleBluetoothHeadsetEvent(int info) {
        boolean z11 = info == 1;
        this.mIsBTHeadsetPlugged = z11;
        int iQueryCurrentAudioRouting = z11 ? 5 : queryCurrentAudioRouting();
        if (mockBlueToothEnable) {
            this.mDefaultSystemRouting = iQueryCurrentAudioRouting;
        }
        return iQueryCurrentAudioRouting;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ROUTE_TYPE_TO_EVT = sparseIntArray;
        sparseIntArray.put(0, 1);
        sparseIntArray.put(2, 1);
        sparseIntArray.put(5, 2);
        sparseIntArray.put(10, 24);
        sparseIntArray.put(6, 4);
        sparseIntArray.put(7, 6);
    }

    private String btStateAsString(int state) {
        if (state == 0) {
            return "SCO_CONNECTING";
        }
        if (state == 1) {
            return "SCO_CONNECTED";
        }
        if (state == 2) {
            return "SCO_DISCONNECTING";
        }
        if (state == 3) {
            return "SCO_DISCONNECTED";
        }
        return "Unknown " + state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelA2dpTimer() {
        this.mEventHandler.removeCallbacks(this.bluetoothA2dpTimeoutRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doSetAudioOutputRouting(int routing) {
        Logging.m137360i(TAG, "set audio output routing from " + getAudioRouteDesc(this.mCurrentRouting) + " to " + getAudioRouteDesc(routing));
        try {
            AudioManager audioManager = getAudioManager();
            if (audioManager != null) {
                audioManager.setSpeakerphoneOn(routing == 3);
            }
            if (queryCurrentAudioRouting() != routing) {
                int iQueryCurrentAudioRouting = queryCurrentAudioRouting();
                Logging.m137360i(TAG, "different audio routing from target " + routing + ", actual routing: " + iQueryCurrentAudioRouting + "[" + getAudioRouteDesc(iQueryCurrentAudioRouting) + "]");
            }
            updateBluetoothSco(routing);
        } catch (Exception e11) {
            Logging.m137358e(TAG, "set audio output routing failed:", e11);
        }
        if (routing == this.mCurrentRouting) {
            Logging.m137360i(TAG, "audio routing not changed, ignore: " + routing);
            return 0;
        }
        this.mCurrentRouting = routing;
        notifyAudioRoutingChanged(routing);
        Logging.m137360i(TAG, "audio routing changed to " + getAudioRouteDesc(this.mCurrentRouting));
        return 0;
    }

    private void doStartBTSco(AudioManager am2) throws InterruptedException {
        try {
            int mode = am2.getMode();
            Logging.m137360i(TAG, "doStartBTSco " + Build.VERSION.SDK_INT + " sco on: " + am2.isBluetoothScoOn() + " " + mode + "[" + modeAsString(mode) + "]");
            if (am2.isBluetoothScoOn()) {
                am2.stopBluetoothSco();
                Thread.sleep(600L);
                Logging.m137360i(TAG, "doStartBTSco in sco already on, try stop old connect firstly!");
            }
            am2.startBluetoothSco();
        } catch (Exception e11) {
            Logging.m137358e(TAG, "doStartBTSco fail ", e11);
        }
        Logging.m137354d(TAG, "doStartBTSco done sco on: " + am2.isBluetoothScoOn() + " " + am2.getMode() + "[" + modeAsString(am2.getMode()) + "]");
    }

    private void doStopBTSco(AudioManager am2) {
        Logging.m137360i(TAG, "doStopBTSco " + Build.VERSION.SDK_INT + " sco on: " + am2.isBluetoothScoOn());
        try {
            am2.stopBluetoothSco();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AudioManager getAudioManager() {
        AudioManager audioManager = mockedAudioManager;
        if (audioManager != null) {
            return audioManager;
        }
        Context context = this.mContext.get();
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getCurrSystemRouting() {
        Exception e11;
        int iIntValue;
        try {
        } catch (Exception e12) {
            e = e12;
        }
        try {
            try {
                iIntValue = ((Integer) AudioManager.class.getMethod("getDevicesForStream", Integer.TYPE).invoke(getAudioManager(), 3)).intValue();
            } catch (Exception e13) {
                e = e13;
                e11 = e;
                iIntValue = 0;
                Logging.m137358e(TAG, "Error while getDevicesForStream! ", e11);
                if (iIntValue != 2) {
                }
            }
        } catch (Exception e14) {
            e11 = e14;
            iIntValue = 0;
            Logging.m137358e(TAG, "Error while getDevicesForStream! ", e11);
            if (iIntValue != 2) {
            }
        }
        try {
            Logging.m137360i(TAG, "System playout device: " + iIntValue);
        } catch (Exception e15) {
            e11 = e15;
            Logging.m137358e(TAG, "Error while getDevicesForStream! ", e11);
            if (iIntValue != 2) {
            }
        }
        if (iIntValue != 2) {
            return 3;
        }
        if (iIntValue == 4) {
            return 0;
        }
        if (iIntValue == 8) {
            return 2;
        }
        if (iIntValue == 128 || iIntValue == 256 || iIntValue == 512) {
            return 5;
        }
        if (iIntValue != 1024) {
            return (iIntValue == 16384 || iIntValue == 67108864 || (8388608 & iIntValue) != 0) ? 6 : -1;
        }
        return 7;
    }

    private int getPriorityRouting() {
        boolean z11 = !this.mAudioDeviceInventory.isDeviceAvaliable(5) && this.mAudioDeviceInventory.isDeviceAvaliable(10);
        boolean z12 = this.mIsBTHeadsetPlugged;
        if (z12 && this.mIsWiredHeadsetPlugged) {
            return this.mDefaultSystemRouting;
        }
        if (z12) {
            return 5;
        }
        if (z11) {
            return 10;
        }
        if (this.mIsWiredHeadsetPlugged) {
            return this.mHeadsetType;
        }
        int i11 = this.mForcedRouting;
        if (i11 != -1) {
            return i11;
        }
        AudioDeviceChangedSpecialMonitor audioDeviceChangedSpecialMonitor = deviceSpecialMonitor;
        return (audioDeviceChangedSpecialMonitor == null || audioDeviceChangedSpecialMonitor.GetUSBRouteType() == -1) ? this.mAudioDeviceInventory.isDeviceAvaliable(6) ? 6 : -1 : deviceSpecialMonitor.GetUSBRouteType();
    }

    private boolean isAudioOnly() {
        if (this.mVideoDisabled) {
            return true;
        }
        return this.mMuteLocal && this.mMuteRemotes;
    }

    private String modeAsString(int mode) {
        if (mode == 0) {
            return "MODE_NORMAL";
        }
        if (mode == 1) {
            return "MODE_RINGTONE";
        }
        if (mode == 2) {
            return "MODE_IN_CALL";
        }
        if (mode == 3) {
            return "MODE_IN_COMMUNICATION";
        }
        return "Unknown " + mode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAudioRoutingChanged(final int routing) {
        Logging.m137360i(TAG, "Enter notifyAudioRoutingChanged: " + routing);
        if (this.mDisposed) {
            Logging.m137362w(TAG, "notifyAudioRoutingChanged returned cause of disposed");
            return;
        }
        if (routing == 5) {
            AudioManager audioManager = getAudioManager();
            if (this.mForceUseA2dp && audioManager != null && audioManager.isBluetoothA2dpOn() && mockedBroadcaster == null) {
                routing = 10;
            }
        }
        nativeAudioRoutingChanged(routing);
    }

    public static void setAudioDeviceChangedSpecialMonitor(AudioDeviceChangedSpecialMonitor specialMonitor) {
        Logging.m137360i(TAG, "setAudioDeviceChangedSpecialMonitor");
        deviceSpecialMonitor = specialMonitor;
    }

    @VisibleForTesting
    public static void setMockBlueToothEnable(boolean mockBlueToothEnable2) {
        mockBlueToothEnable = mockBlueToothEnable2;
    }

    @VisibleForTesting
    public static void setMockedAudioManager(AudioManager mockedAudioManager2) {
        mockedAudioManager = mockedAudioManager2;
    }

    @VisibleForTesting
    public static void setMockedBroadcaster(MockedBroadcaseter mockedBroadcaster2) {
        mockedBroadcaster = mockedBroadcaster2;
        AudioDeviceInventoryLowerThanM.setMockedBroadcaster(mockedBroadcaster2);
    }

    private void setupHotPlugDeviceInitValue() {
        int i11 = this.mIsBTHeadsetPlugged ? 5 : this.mIsWiredHeadsetPlugged ? this.mHeadsetType : this.mAudioDeviceInventory.isDeviceAvaliable(6) ? 6 : -1;
        if (i11 != -1) {
            notifyAudioRoutingChanged(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startA2dpTimer() {
        this.mEventHandler.postDelayed(this.bluetoothA2dpTimeoutRunnable, 3000L);
    }

    private void startTimer() {
        this.dynamic_timeout += this.mScoConnectionAttemps * 3000;
        Logging.m137362w(TAG, "start bluetooth timer " + this.dynamic_timeout);
        this.mEventHandler.postDelayed(this.bluetoothTimeoutRunnable, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int updateBluetoothSco(int targetRouting) throws InterruptedException {
        if (this.mPhoneInCall) {
            Logging.m137354d(TAG, "not process updateBluetoothSco in call");
            return 0;
        }
        Logging.m137354d(TAG, "updateBluetoothSco sco started: " + this.mIsBTScoStarted + ", audio route target: " + targetRouting + "[" + getAudioRouteDesc(targetRouting) + "] current: " + this.mCurrentRouting + "[" + getAudioRouteDesc(this.mCurrentRouting) + "], engine role: " + this.mEngineRole);
        if (targetRouting == 5) {
            if (!this.mForceUseA2dp) {
                Logging.m137362w(TAG, "enable hfp");
                this.mIsBTScoStarted = true;
                startTimer();
                startBtSco();
            } else if (this.mIsBTScoStarted) {
                Logging.m137362w(TAG, "enable a2dp");
                this.mIsBTScoStarted = false;
                cancelTimer();
                stopBtSco();
            }
        } else if (this.mCurrentRouting == 5 && this.mIsBTScoStarted) {
            this.mIsBTScoStarted = false;
            cancelTimer();
            stopBtSco();
        }
        return 0;
    }

    @CalledByNative
    public boolean checkVersion(int version) {
        int i11 = this.mVersionInUsed;
        boolean z11 = true;
        if ((i11 == 0 && version == 1 && Build.VERSION.SDK_INT >= 23) || (i11 == 1 && version == 0)) {
            this.mVersionInUsed = version;
        } else {
            z11 = false;
        }
        if (z11) {
            dispose();
            initialize();
        }
        return z11;
    }

    @CalledByNative
    public void dispose() {
        if (this.mDisposed) {
            return;
        }
        this.mDisposed = true;
        this.mNativeHandle = 0L;
        AudioDeviceInventory audioDeviceInventory = this.mAudioDeviceInventory;
        if (audioDeviceInventory != null) {
            audioDeviceInventory.dispose();
        }
        AudioManagerScoStateReceiver audioManagerScoStateReceiver = this.mScoStateReceiver;
        if (audioManagerScoStateReceiver != null && audioManagerScoStateReceiver.getRegistered()) {
            MockedBroadcaseter mockedBroadcaseter = mockedBroadcaster;
            if (mockedBroadcaseter != null) {
                mockedBroadcaseter.unRegisterReceiver(this.mScoStateReceiver);
            }
            Context context = this.mContext.get();
            if (context != null) {
                context.unregisterReceiver(this.mScoStateReceiver);
            }
            this.mScoStateReceiver.setRegistered(false);
        }
        this.mEventHandler.getLooper().quit();
        Logging.m137354d(TAG, "dispose");
    }

    @CalledByNative
    public String getCurrentUsbAudioDevicePID(int mic_or_spk) {
        AudioDeviceChangedSpecialMonitor audioDeviceChangedSpecialMonitor = deviceSpecialMonitor;
        String strGetUSBDevicePID = audioDeviceChangedSpecialMonitor != null ? audioDeviceChangedSpecialMonitor.GetUSBDevicePID(mic_or_spk) : null;
        Logging.m137354d(TAG, String.format("getPIDFromNative: mic_or_spk=%d, pid=%s", Integer.valueOf(mic_or_spk), strGetUSBDevicePID == null ? "null" : strGetUSBDevicePID));
        return strGetUSBDevicePID;
    }

    @CalledByNative
    public String getCurrentUsbAudioDeviceVID(int mic_or_spk) {
        AudioDeviceChangedSpecialMonitor audioDeviceChangedSpecialMonitor = deviceSpecialMonitor;
        String strGetUSBDeviceVID = audioDeviceChangedSpecialMonitor != null ? audioDeviceChangedSpecialMonitor.GetUSBDeviceVID(mic_or_spk) : null;
        Logging.m137354d(TAG, String.format("getVIDFromNative: mic_or_spk=%d, vid=%s", Integer.valueOf(mic_or_spk), strGetUSBDeviceVID == null ? "null" : strGetUSBDeviceVID));
        return strGetUSBDeviceVID;
    }

    @CalledByNative
    public long getNativeHandle() {
        return this.mNativeHandle;
    }

    @CalledByNative
    public int initialize() {
        String str;
        Logging.m137360i(TAG, "initialize +");
        Context context = this.mContext.get();
        if (context == null) {
            str = "context has been GCed";
        } else {
            AudioManager audioManager = getAudioManager();
            if (audioManager != null) {
                ControllerAudioDeviceChangeCallback controllerAudioDeviceChangeCallback = new ControllerAudioDeviceChangeCallback();
                this.ctrlAudioDeviceCb = controllerAudioDeviceChangeCallback;
                WebRtcAudioRecord.setRecordRouteCallback(controllerAudioDeviceChangeCallback);
                WebRtcAudioTrack.setTrackRouteCallback(this.ctrlAudioDeviceCb);
                HandlerThread handlerThread = new HandlerThread(TAG);
                handlerThread.start();
                this.mEventHandler = new EventHandler(handlerThread.getLooper());
                this.mAudioDeviceInventory = (this.mVersionInUsed != 1 || Build.VERSION.SDK_INT < 23) ? new AudioDeviceInventoryLowerThanM(context) : new AudioDeviceInventoryMorHigher(context);
                this.mAudioDeviceInventory.setAudioDeviceChangeCallback(new AudioDeviceChangedCallbackImpl(this));
                this.mAudioDeviceInventory.initialize();
                if (mockedBroadcaster != null) {
                    boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
                    this.mIsWiredHeadsetPlugged = zIsWiredHeadsetOn;
                    this.mHeadsetType = zIsWiredHeadsetOn ? 0 : -1;
                }
                if (this.mAudioDeviceInventory.isDeviceAvaliable(0)) {
                    this.mIsWiredHeadsetPlugged = true;
                    this.mHeadsetType = 0;
                } else if (this.mAudioDeviceInventory.isDeviceAvaliable(2)) {
                    this.mIsWiredHeadsetPlugged = true;
                    this.mHeadsetType = 2;
                }
                Logging.m137360i(TAG, "Headset setup: Plugged = " + this.mIsWiredHeadsetPlugged + " mHeadsetType " + this.mHeadsetType);
                this.mIsBTHeadsetPlugged = this.mAudioDeviceInventory.isDeviceAvaliable(5);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("BT Headset setup: Plugged = ");
                sb2.append(this.mIsBTHeadsetPlugged);
                Logging.m137360i(TAG, sb2.toString());
                this.mBtScoState = audioManager.isBluetoothScoOn() ? 1 : 3;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("initial Bluetooth SCO state ");
                sb3.append(this.mBtScoState == 1 ? " enable " : " disable");
                Logging.m137360i(TAG, sb3.toString());
                this.mScoStateReceiver = new AudioManagerScoStateReceiver();
                IntentFilter intentFilter = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                context.registerReceiver(this.mScoStateReceiver, intentFilter);
                MockedBroadcaseter mockedBroadcaseter = mockedBroadcaster;
                if (mockedBroadcaseter != null) {
                    mockedBroadcaseter.registerReceiver(this.mScoStateReceiver, intentFilter);
                }
                this.mScoStateReceiver.setRegistered(true);
                this.mDisposed = false;
                this.mState = changeState(2);
                setupHotPlugDeviceInitValue();
                Logging.m137360i(TAG, "initialize -");
                return 0;
            }
            str = "invalid context: can't get AudioManager";
        }
        Logging.m137357e(TAG, str);
        return -1;
    }

    @CalledByNative
    public void sendEvent(int event, int arg) {
        Logging.m137354d(TAG, "sendEvent: [" + event + "], extra arg: " + arg + "... " + this.mEventHandler);
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            this.mEventHandler.sendMessage(eventHandler.obtainMessage(event, arg, 0));
        }
    }

    @CalledByNative
    public int startMonitoring() {
        Logging.m137354d(TAG, "startMonitoring()");
        this.mEventHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.AudioRoutingController.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AudioRoutingController.this.mState.setState(1);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        if (this.mIsBTHeadsetPlugged) {
            return 5;
        }
        if (this.mIsWiredHeadsetPlugged) {
            return this.mHeadsetType;
        }
        if (this.mAudioDeviceInventory.isDeviceAvaliable(6)) {
            return 6;
        }
        if (this.mAudioDeviceInventory.isDeviceAvaliable(10)) {
            return 10;
        }
        return this.mDefaultRouting;
    }

    @CalledByNative
    public void stopMonitoring() {
        Logging.m137354d(TAG, "stopMonitoring()");
        this.mEventHandler.post(new Runnable() { // from class: io.agora.rtc2.internal.AudioRoutingController.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AudioRoutingController.this.mState.setState(2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @CalledByNative
    public AudioRoutingController(Context context, long handle) {
        this.mContext = new WeakReference<>(context);
        this.mNativeHandle = handle;
        if (Build.VERSION.SDK_INT >= 23) {
            this.mVersionInUsed = 1;
        } else {
            this.mVersionInUsed = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bluetoothTimeout() throws InterruptedException {
        boolean zIsBluetoothScoOn;
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            zIsBluetoothScoOn = audioManager.isBluetoothScoOn();
        } else {
            zIsBluetoothScoOn = false;
        }
        if (this.mScoConnectionAttemps < 2) {
            Logging.m137362w(TAG, "attemps trying, bt sco started: " + this.mIsBTScoStarted + " sco connected: " + zIsBluetoothScoOn + " " + this.mScoConnectionAttemps + " times " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "]");
            if (!zIsBluetoothScoOn) {
                startTimer();
                this.mScoConnectionAttemps++;
                stopBtSco();
                audioManager.stopBluetoothSco();
                doStartBTSco(audioManager);
                return;
            }
            Logging.m137354d(TAG, "soc connected");
            cancelTimer();
            return;
        }
        Logging.m137357e(TAG, "start bluetooth sco timeout, actual routing: " + queryCurrentAudioRouting());
        cancelTimer();
        nativeAudioRoutingError(Constants.ERR_AUDIO_BT_SCO_FAILED);
        checkFallbackA2dpIfNeed();
    }

    private void checkFallbackA2dpIfNeed() {
        AudioManager audioManager = getAudioManager();
        if (audioManager != null && audioManager.isBluetoothA2dpOn()) {
            nativeAudioRoutingCallbackEvent(4);
            return;
        }
        Logging.m137360i(TAG, "could not use a2dp also..");
        this.mIsBTHeadsetPlugged = false;
        resetAudioRouting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAudioRouteDesc(int route) {
        switch (route) {
            case -1:
                return "Default";
            case 0:
                return "Headset";
            case 1:
                return "Earpiece";
            case 2:
                return "HeadsetOnly";
            case 3:
                return "Speakerphone";
            case 4:
                return "Loudspeaker";
            case 5:
                return "HeadsetBluetooth";
            case 6:
                return "USBDevice";
            case 7:
            case 9:
            default:
                return "Unknown";
            case 8:
                return "USB_HEADSET";
            case 10:
                return "HeadsetBluetoothA2dp";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAudioRouting() {
        int priorityRouting = getPriorityRouting();
        this.mIsA2dpOnlyDevice = false;
        if (priorityRouting == -1) {
            priorityRouting = this.mDefaultRouting;
            int currSystemRouting = getCurrSystemRouting();
            if (currSystemRouting == 7 || currSystemRouting == 6) {
                priorityRouting = currSystemRouting;
            }
        } else if (priorityRouting == 10) {
            this.mIsA2dpOnlyDevice = true;
            nativeAudioRoutingCallbackEvent(4);
        }
        Logging.m137360i(TAG, "reset audio routing, default routing: " + getAudioRouteDesc(this.mDefaultRouting) + ", current routing: " + getAudioRouteDesc(this.mCurrentRouting) + ", target routing: " + getAudioRouteDesc(priorityRouting) + ", actual system routing: " + getAudioRouteDesc(queryCurrentAudioRouting()));
        if (this.mCurrentRouting == priorityRouting && queryCurrentAudioRouting() == this.mCurrentRouting) {
            return;
        }
        doSetAudioOutputRouting(priorityRouting);
    }

    private void startBtSco() throws InterruptedException {
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            int mode = audioManager.getMode();
            Logging.m137360i(TAG, "try to opening bt sco " + this.mScoConnectionAttemps + " " + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
            this.mBtScoState = 0;
            doStartBTSco(audioManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopBtSco() {
        int i11;
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            int mode = audioManager.getMode();
            Logging.m137360i(TAG, "try to stopping bt sco " + mode + "[" + modeAsString(mode) + "] " + this.mBtScoState + "[" + btStateAsString(this.mBtScoState) + "] sco on: " + audioManager.isBluetoothScoOn());
            if (!audioManager.isBluetoothScoOn()) {
                i11 = 3;
            } else {
                i11 = 2;
            }
            this.mBtScoState = i11;
            doStopBTSco(audioManager);
        }
    }

    public int handleHeadsetEventStatus(int info) {
        boolean z11;
        AudioManager audioManager = getAudioManager();
        if (audioManager != null && audioManager.isWiredHeadsetOn() && this.mIsWiredHeadsetPlugged && info < 0) {
            Logging.m137360i(TAG, "not handle extra headset event, as headset still connect");
            return -1;
        }
        this.mHeadsetType = info;
        if (info >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mIsWiredHeadsetPlugged = z11;
        if (!z11) {
            info = queryCurrentAudioRouting();
        }
        if (mockedBroadcaster != null) {
            this.mDefaultSystemRouting = info;
        }
        return info;
    }

    @CalledByNative
    public int queryCurrentAudioRouting() {
        AudioManager audioManager = getAudioManager();
        try {
            if (audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            if (!audioManager.isBluetoothScoOn() && !audioManager.isBluetoothA2dpOn()) {
                if (audioManager.isWiredHeadsetOn()) {
                    return 0;
                }
                int currSystemRouting = getCurrSystemRouting();
                if (currSystemRouting != 7 && currSystemRouting != 6) {
                    int mode = audioManager.getMode();
                    if (mode != 3 && mode != 2) {
                        return 3;
                    }
                    return 1;
                }
                return currSystemRouting;
            }
            return 5;
        } catch (Exception e11) {
            Logging.m137358e(TAG, "fatal error @queryCurrentAudioRouting", e11);
            return -1;
        }
    }
}
