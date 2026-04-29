package com.landicorp.robert.comm.control;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.landicorp.robert.comm.control.CCommController;
import com.landicorp.robert.comm.link.DecodeThread;
import com.landicorp.robert.comm.link.PlayThread;
import com.landicorp.robert.comm.setting.AudioCommParam;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CCommControllerEx extends CCommController {
    private static final String LOG_FILENAME = "I-CCommControllerEx.txt";
    private HeadsetPlugReceiver mHeadsetReceiver = null;
    private Handler mHeadsetHandler = null;
    private HandlerThread mHeadsetThread = null;
    protected int mPlatformSdkVer = Build.VERSION.SDK_INT;
    private Object mAudioFocus = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class HeadsetPlugReceiver extends BroadcastReceiver {
        public HeadsetPlugReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.HEADSET_PLUG")) {
                if (intent.hasExtra("state") && intent.hasExtra("microphone")) {
                    synchronized (CCommControllerEx.this) {
                        try {
                            if (intent.getIntExtra("state", 0) == 1) {
                                CCommControllerEx cCommControllerEx = CCommControllerEx.this;
                                if (cCommControllerEx.mHaveOpened) {
                                    Handler handler = cCommControllerEx.mListenHandler;
                                    if (handler != null) {
                                        handler.obtainMessage(7).sendToTarget();
                                    }
                                    CCommControllerEx.this.ResumeCommunication(true);
                                }
                                Logger.shareInstance().writeLog(CCommControllerEx.LOG_FILENAME, "device plugged.");
                                return;
                            }
                            CCommControllerEx cCommControllerEx2 = CCommControllerEx.this;
                            if (cCommControllerEx2.mHaveOpened) {
                                if (cCommControllerEx2.mListenHandler != null) {
                                    cCommControllerEx2.mHandoutNotifyQueue.increase(new CCommController.HandoutNotify(3, -1, -1, null));
                                    CCommControllerEx.this.mListenHandler.obtainMessage(6, -10, 0, "No device detected.").sendToTarget();
                                    CCommControllerEx.this.mListenHandler.obtainMessage(8).sendToTarget();
                                }
                                CCommControllerEx.this.flushForSend();
                                CCommControllerEx.this.SuspendCommunication();
                            }
                            Logger.shareInstance().writeLog(CCommControllerEx.LOG_FILENAME, "device unplugged.");
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return;
            }
            if (intent.getAction().equals("android.intent.action.MEDIA_BUTTON")) {
                abortBroadcast();
                Logger.shareInstance().writeLog(CCommControllerEx.LOG_FILENAME, "media button.abortBroadcase.");
            }
        }
    }

    private HeadsetPlugReceiver registerHeadsetPlugReceiver(Context context, Handler handler) {
        try {
            HeadsetPlugReceiver headsetPlugReceiver = new HeadsetPlugReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.intent.action.MEDIA_BUTTON");
            intentFilter.setPriority(Integer.MAX_VALUE);
            context.registerReceiver(headsetPlugReceiver, intentFilter, null, handler);
            return headsetPlugReceiver;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController
    public synchronized int Send(byte b11, byte[] bArr) {
        if (!this.mHaveOpened) {
            return -7;
        }
        if (!requestAudioFocus()) {
            return -9;
        }
        return super.Send(b11, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ResumeCommunication(boolean z11) {
        PlayThread playThread = this.mPlayThread;
        if (playThread != null) {
            if (z11) {
                playThread.Reset();
            }
            this.mPlayThread.SetSoftPower();
            this.mPlayThread.ResumePlay();
        }
        DecodeThread decodeThread = this.mDecodeThread;
        if (decodeThread != null) {
            decodeThread.ResumeDecode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SuspendCommunication() {
        PlayThread playThread = this.mPlayThread;
        if (playThread != null) {
            playThread.SetSoftMute();
            this.mPlayThread.SuspendPlay();
            this.mPlayThread.Reset();
        }
        DecodeThread decodeThread = this.mDecodeThread;
        if (decodeThread != null) {
            decodeThread.SuspendDecode();
            this.mDecodeThread.Reset();
        }
    }

    private void abandonAudioFocus() {
        Object obj;
        if (this.mPlatformSdkVer >= 8 && (obj = this.mAudioFocus) != null) {
            this.mAudioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) obj);
            this.mAudioFocus = null;
        }
    }

    private boolean requestAudioFocus() {
        if (this.mPlatformSdkVer < 8) {
            return true;
        }
        Object obj = this.mAudioFocus;
        if (obj != null) {
            this.mAudioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) obj);
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.landicorp.robert.comm.control.CCommControllerEx.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i11) {
                if (i11 == -3 || i11 == -2 || i11 == -1) {
                    synchronized (CCommControllerEx.this) {
                        try {
                            Logger.shareInstance().writeLog(CCommControllerEx.LOG_FILENAME, "AudioFocus Loss.");
                            CCommControllerEx cCommControllerEx = CCommControllerEx.this;
                            if (cCommControllerEx.mHaveOpened) {
                                Handler handler = cCommControllerEx.mListenHandler;
                                if (handler != null) {
                                    handler.obtainMessage(6, -9, 0, "Can't keep holding the AudioFocus.").sendToTarget();
                                }
                                CCommControllerEx.this.flushForSend();
                                CCommControllerEx.this.SuspendCommunication();
                                AudioManager audioManager = CCommControllerEx.this.mAudioManager;
                                if (audioManager != null) {
                                    audioManager.abandonAudioFocus(this);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        };
        this.mAudioFocus = onAudioFocusChangeListener;
        if (1 != this.mAudioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 1)) {
            return false;
        }
        ResumeCommunication(false);
        return true;
    }

    @Override // com.landicorp.robert.comm.control.CCommController
    public void release() throws InterruptedException {
        HeadsetPlugReceiver headsetPlugReceiver = this.mHeadsetReceiver;
        if (headsetPlugReceiver != null) {
            unresisterHeadsetPlugReceiver(this.mContext, headsetPlugReceiver);
            HandlerThread handlerThread = this.mHeadsetThread;
            if (handlerThread != null) {
                handlerThread.getLooper().quit();
                try {
                    this.mHeadsetThread.join(10000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            this.mHeadsetHandler = null;
            this.mHeadsetThread = null;
            this.mHeadsetReceiver = null;
        }
        abandonAudioFocus();
        super.release();
    }

    private void unresisterHeadsetPlugReceiver(Context context, HeadsetPlugReceiver headsetPlugReceiver) {
        try {
            context.unregisterReceiver(headsetPlugReceiver);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController
    public int init(AudioCommParam audioCommParam, Context context, CCommController.ICommControllerListener iCommControllerListener) throws SecurityException, IllegalArgumentException {
        int iInit = super.init(audioCommParam, context, iCommControllerListener);
        if (iInit == 0) {
            HandlerThread handlerThread = new HandlerThread("Robert.CCommControllerEx.HeadsetThread");
            this.mHeadsetThread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.mHeadsetThread.getLooper());
            this.mHeadsetHandler = handler;
            this.mHeadsetReceiver = registerHeadsetPlugReceiver(context, handler);
        }
        return iInit;
    }
}
