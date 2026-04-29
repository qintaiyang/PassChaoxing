package io.agora.rtc2.internal;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import io.agora.rtc2.internal.AudioRoutingController;
import java.util.HashMap;

@RequiresApi(api = 23)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioDeviceInventoryMorHigher implements AudioRoutingController.AudioDeviceInventory {
    private static final HashMap<Integer, Integer> DEVICE_TYPE_TO_ROUTE;
    private static final String TAG = "AudioRoute";
    private AudioManager mAm;
    private AudioRoutingController.AudioDeviceChangedCallback mAudioDeviceChangedCb = null;
    private AudioDeviceCallbackImpl mDevCb;

    public class AudioDeviceCallbackImpl extends AudioDeviceCallback {
        public AudioDeviceCallbackImpl() {
            Logging.m137360i(AudioDeviceInventoryMorHigher.TAG, "AudioDeviceCallbackImpl ctor!");
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] devices) {
            AudioDeviceInventoryMorHigher.this.processDevicesChanged(devices, true);
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] devices) {
            AudioDeviceInventoryMorHigher.this.processDevicesChanged(devices, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processDevicesChanged(AudioDeviceInfo[] devices, boolean connect) {
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            boolean zIsSource = audioDeviceInfo.isSource();
            int type = audioDeviceInfo.getType();
            if (!zIsSource) {
                HashMap<Integer, Integer> map = DEVICE_TYPE_TO_ROUTE;
                if (map.containsKey(Integer.valueOf(audioDeviceInfo.getType()))) {
                    int iIntValue = map.get(Integer.valueOf(type)).intValue();
                    onAudioDeviceChanged(iIntValue, connect);
                    Logging.m137360i(TAG, "process device connect,route: " + iIntValue + " connect: " + connect);
                } else {
                    Logging.m137354d(TAG, "not process device type: " + type + " connect: " + connect);
                }
            }
        }
    }

    static {
        HashMap<Integer, Integer> map = new HashMap<>();
        DEVICE_TYPE_TO_ROUTE = map;
        map.put(1, 1);
        map.put(2, 3);
        map.put(3, 0);
        map.put(4, 2);
        map.put(7, 5);
        map.put(8, 10);
        map.put(11, 6);
        map.put(22, 6);
        map.put(9, 7);
    }

    private void onAudioDeviceChanged(int route, boolean connect) {
        AudioRoutingController.AudioDeviceChangedCallback audioDeviceChangedCallback = this.mAudioDeviceChangedCb;
        if (audioDeviceChangedCallback != null) {
            audioDeviceChangedCallback.onAudioDeviceChanged(connect, route);
        }
    }

    @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceInventory
    public void dispose() {
        this.mAm.unregisterAudioDeviceCallback(this.mDevCb);
    }

    @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceInventory
    public void initialize() {
        AudioDeviceCallbackImpl audioDeviceCallbackImpl = new AudioDeviceCallbackImpl();
        this.mDevCb = audioDeviceCallbackImpl;
        this.mAm.registerAudioDeviceCallback(audioDeviceCallbackImpl, null);
    }

    @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceInventory
    public boolean isDeviceAvaliable(int route) {
        for (AudioDeviceInfo audioDeviceInfo : this.mAm.getDevices(2)) {
            int type = audioDeviceInfo.getType();
            HashMap<Integer, Integer> map = DEVICE_TYPE_TO_ROUTE;
            if (map.containsKey(Integer.valueOf(type)) && map.get(Integer.valueOf(type)).intValue() == route) {
                return true;
            }
        }
        return false;
    }

    @Override // io.agora.rtc2.internal.AudioRoutingController.AudioDeviceInventory
    public void setAudioDeviceChangeCallback(AudioRoutingController.AudioDeviceChangedCallback cb2) {
        this.mAudioDeviceChangedCb = cb2;
    }

    public AudioDeviceInventoryMorHigher(Context ctx) {
        this.mAm = (AudioManager) ctx.getSystemService("audio");
    }
}
