package com.landicorp.robert.comm.api;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.util.Log;
import android.view.KeyEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MediaButtonReceiver extends BroadcastReceiver {
    private static String DEBUG_TAG = "MediaButtonReceiver";
    private static MediaButtonReceiver mediaButtonReceiver;
    private OnMediaButtonPressListener listener;
    private AudioManager mAudioManager;
    private Context mContext;
    private ComponentName mMediaButtonCN = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMediaButtonPressListener {
        void onMediaButtonPressed(KeyEvent keyEvent);
    }

    public static final MediaButtonReceiver getInstance(Context context) {
        if (mediaButtonReceiver == null) {
            mediaButtonReceiver = new MediaButtonReceiver(context);
        }
        return mediaButtonReceiver;
    }

    public void registerListener(OnMediaButtonPressListener onMediaButtonPressListener) {
        ComponentName componentName = new ComponentName(this.mContext.getPackageName(), getClass().getName());
        this.mMediaButtonCN = componentName;
        this.mAudioManager.registerMediaButtonEventReceiver(componentName);
        this.listener = onMediaButtonPressListener;
    }

    public void unregisterListener() {
        this.mAudioManager.unregisterMediaButtonEventReceiver(this.mMediaButtonCN);
        this.mMediaButtonCN = null;
        this.listener = null;
    }

    private MediaButtonReceiver(Context context) {
        this.mAudioManager = null;
        this.mContext = context;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        Log.i(DEBUG_TAG, "Action ---->" + action + "  KeyEvent----->" + keyEvent.toString());
        if ("android.intent.action.MEDIA_BUTTON".equals(action)) {
            int keyCode = keyEvent.getKeyCode();
            keyEvent.getAction();
            keyEvent.getEventTime();
            StringBuilder sb2 = new StringBuilder();
            if (87 == keyCode) {
                sb2.append("KEYCODE_MEDIA_NEXT");
            }
            if (85 == keyCode) {
                sb2.append("KEYCODE_MEDIA_PLAY_PAUSE");
            }
            if (79 == keyCode) {
                sb2.append("KEYCODE_HEADSETHOOK");
            }
            if (88 == keyCode) {
                sb2.append("KEYCODE_MEDIA_PREVIOUS");
            }
            if (86 == keyCode) {
                sb2.append("KEYCODE_MEDIA_STOP");
            }
            Log.i(DEBUG_TAG, sb2.toString());
        }
    }
}
