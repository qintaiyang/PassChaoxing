package com.rongkecloud.p435av.util;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.text.TextUtils;
import com.rongkecloud.p435av.RKCloudAVManager;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AVAudioHelper {
    private static final int DIAL_TONE_LENGTH_MS = 200;
    private static final int DIAL_TONE_RELATIVE_VOLUME_100 = 100;
    private static final int DIAL_TONE_RELATIVE_VOLUME_60 = 60;
    private static final int DIAL_TONE_RELATIVE_VOLUME_80 = 80;
    private static final int DIAL_TONE_STREAM_TYPE = 3;
    private static final String PLAY_HANGUP_PATH = "rkcloud_av_hangup.mp3";
    private static final String PLAY_RINGBACK_PATH = "rkcloud_av_ring.mp3";
    private static final String PLAY_RINGING_PATH = "rkcloud_av_ring.mp3";
    static final int RING_TYPE_HANGUP = 3;
    public static final int RING_TYPE_NEWCALL = 2;
    public static final int RING_TYPE_RINGBACK = 1;
    private static final String TAG = "AVAudioHelper";
    private static AVAudioHelper mInstance;
    private MediaPlayer mMediaPlayer;

    public static AVAudioHelper getInstance() {
        AVAudioHelper aVAudioHelper = mInstance;
        if (aVAudioHelper != null) {
            return aVAudioHelper;
        }
        AVAudioHelper aVAudioHelper2 = new AVAudioHelper();
        mInstance = aVAudioHelper2;
        return aVAudioHelper2;
    }

    private void playHandup() throws IllegalStateException, IOException, IllegalArgumentException {
        RKCloudLog.m121565d(TAG, "----------playHandup--begin----------");
        setModeToNormal();
        this.mMediaPlayer.reset();
        this.mMediaPlayer.setAudioStreamType(2);
        this.mMediaPlayer.setLooping(false);
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = RKCloud.getContext().getResources().getAssets().openFd(PLAY_HANGUP_PATH);
            if (assetFileDescriptorOpenFd != null && assetFileDescriptorOpenFd.getFileDescriptor() != null && assetFileDescriptorOpenFd.getLength() > 0) {
                this.mMediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                this.mMediaPlayer.prepare();
                this.mMediaPlayer.start();
            }
        } catch (IOException e11) {
            RKCloudLog.m121570w(TAG, "playHandup--exception, info=" + e11.getMessage());
        }
        RKCloudLog.m121565d(TAG, "----------playHandup--end----------");
    }

    private void playRingBack() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        RKCloudLog.m121565d(TAG, "----------playRingBack--begin----------");
        setModeToNormal();
        this.mMediaPlayer.reset();
        this.mMediaPlayer.setAudioStreamType(2);
        this.mMediaPlayer.setLooping(true);
        boolean z11 = false;
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        try {
            String outCallRing = RKCloudAVManager.getInstance().getOutCallRing();
            if (!TextUtils.isEmpty(outCallRing) && (assetFileDescriptorOpenFd = RKCloud.getContext().getResources().getAssets().openFd(outCallRing)) != null && assetFileDescriptorOpenFd.getFileDescriptor() != null) {
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z11 = true;
                }
            }
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "playRingBack--1--exception, info=" + e11.getMessage());
        }
        if (!z11) {
            try {
                assetFileDescriptorOpenFd = RKCloud.getContext().getResources().getAssets().openFd("rkcloud_av_ring.mp3");
                if (assetFileDescriptorOpenFd != null && assetFileDescriptorOpenFd.getFileDescriptor() != null) {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    }
                }
            } catch (Exception e12) {
                RKCloudLog.m121570w(TAG, "playRingBack--2--exception, info=" + e12.getMessage());
            }
        }
        try {
            if (z11) {
                this.mMediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            } else {
                this.mMediaPlayer.setDataSource(RKCloud.getContext(), RingtoneManager.getDefaultUri(1));
            }
            this.mMediaPlayer.prepare();
            this.mMediaPlayer.start();
        } catch (Exception e13) {
            RKCloudLog.m121570w(TAG, "playRingBack--3--exception, info=" + e13.getMessage());
        }
        RKCloudLog.m121565d(TAG, "----------playRingBack--end----------");
    }

    private void playRinging() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        RKCloudLog.m121565d(TAG, "----------playRinging--begin----------");
        setModeToNormal();
        this.mMediaPlayer.reset();
        this.mMediaPlayer.setAudioStreamType(2);
        this.mMediaPlayer.setLooping(true);
        boolean z11 = false;
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        try {
            String inCallRing = RKCloudAVManager.getInstance().getInCallRing();
            if (!TextUtils.isEmpty(inCallRing) && (assetFileDescriptorOpenFd = RKCloud.getContext().getResources().getAssets().openFd(inCallRing)) != null && assetFileDescriptorOpenFd.getFileDescriptor() != null) {
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z11 = true;
                }
            }
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "playRinging--1--exception, info=" + e11.getMessage());
        }
        if (!z11) {
            try {
                assetFileDescriptorOpenFd = RKCloud.getContext().getResources().getAssets().openFd("rkcloud_av_ring.mp3");
                if (assetFileDescriptorOpenFd != null && assetFileDescriptorOpenFd.getFileDescriptor() != null) {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    }
                }
            } catch (Exception e12) {
                RKCloudLog.m121570w(TAG, "playRinging--2--exception, info=" + e12.getMessage());
            }
        }
        try {
            if (z11) {
                this.mMediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            } else {
                this.mMediaPlayer.setDataSource(RKCloud.getContext(), RingtoneManager.getDefaultUri(1));
            }
            this.mMediaPlayer.prepare();
            this.mMediaPlayer.start();
        } catch (Exception e13) {
            RKCloudLog.m121570w(TAG, "playRinging--3--exception, info=" + e13.getMessage());
        }
        RKCloudLog.m121565d(TAG, "----------playRinging--end----------");
    }

    private void stopSystemMusicPlayer() {
        Intent intent = new Intent("com.android.music.musicservicecommand");
        intent.putExtra("command", "stop");
        RKCloud.getContext().sendBroadcast(intent);
    }

    public void stopAudioPlayer() {
        String str = TAG;
        RKCloudLog.m121565d(str, "----------stopAudioPlayer--begin----------");
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            try {
                RKCloudLog.m121565d(str, "----------stopAudioPlayer--realy 1----------");
                this.mMediaPlayer.stop();
                RKCloudLog.m121565d(str, "----------stopAudioPlayer--realy 2----------");
            } catch (Exception e11) {
                RKCloudLog.m121565d(TAG, "stopAudioPlayer--exception info:" + e11.getMessage());
            }
        }
        RKCloudLog.m121565d(TAG, "----------stopAudioPlayer--end----------");
    }

    private AVAudioHelper() {
        this.mMediaPlayer = null;
        this.mMediaPlayer = new MediaPlayer();
    }

    private void setModeToNormal() {
        ((AudioManager) RKCloud.getContext().getSystemService("audio")).setMode(0);
    }

    public void startRingTone(int i11) {
        stopSystemMusicPlayer();
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                playHandup();
                return;
            }
            playRinging();
            return;
        }
        playRingBack();
    }
}
