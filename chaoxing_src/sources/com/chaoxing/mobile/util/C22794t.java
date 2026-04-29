package com.chaoxing.mobile.util;

import android.bluetooth.BluetoothAdapter;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.common.receiver.HeadsetReceiver;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22794t {

    /* renamed from: b */
    public static HeadsetReceiver f84211b = null;

    /* renamed from: c */
    public static final int f84212c = 1;

    /* renamed from: e */
    public static AudioDeviceCallback f84214e;

    /* renamed from: a */
    public static Set<c> f84210a = new HashSet();

    /* renamed from: d */
    public static boolean f84213d = false;

    /* renamed from: f */
    public static Handler f84215f = new a(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.t$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C22794t.m91461b();
            }
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.t$c */
    public interface c {
        /* renamed from: a */
        void m91469a();

        /* renamed from: b */
        void m91470b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.t$b */
    public class b extends AudioDeviceCallback {
        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
            super.onAudioDevicesAdded(addedDevices);
            C22794t.m91465f();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
            super.onAudioDevicesRemoved(removedDevices);
            C22794t.m91465f();
        }
    }

    /* renamed from: a */
    public static void m91460a(c listener) {
        if (f84214e == null && Build.VERSION.SDK_INT >= 23) {
            f84214e = new b();
        }
        if (f84211b == null) {
            f84211b = new HeadsetReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            C6759c.m24570a().registerReceiver(f84211b, intentFilter);
            if (f84214e != null && Build.VERSION.SDK_INT >= 23) {
                ((AudioManager) C6759c.m24570a().getSystemService("audio")).registerAudioDeviceCallback(f84214e, null);
            }
        }
        f84210a.add(listener);
    }

    /* renamed from: b */
    public static void m91461b() {
        f84215f.removeMessages(1);
        boolean z11 = f84213d;
        if (m91463d()) {
            m91468i();
            m91466g(true);
        } else if (z11) {
            AudioManager audioManager = (AudioManager) C6759c.m24570a().getSystemService("audio");
            if (audioManager.isSpeakerphoneOn()) {
                audioManager.setSpeakerphoneOn(false);
            }
            audioManager.setMode(3);
            m91466g(false);
        }
    }

    /* renamed from: c */
    public static boolean m91462c() {
        if (Build.VERSION.SDK_INT < 23) {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && 2 == defaultAdapter.getProfileConnectionState(1);
        }
        AudioDeviceInfo[] devices = ((AudioManager) C6759c.m24570a().getSystemService("audio")).getDevices(2);
        if (devices != null) {
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (7 == audioDeviceInfo.getType() || 8 == audioDeviceInfo.getType()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public static void m91465f() {
        f84215f.removeMessages(1);
        f84215f.sendEmptyMessageDelayed(1, 1200L);
    }

    /* renamed from: g */
    public static void m91466g(boolean connected) {
        for (c cVar : f84210a) {
            if (connected) {
                cVar.m91469a();
            } else {
                cVar.m91470b();
            }
        }
    }

    /* renamed from: h */
    public static void m91467h(c listener) {
        f84210a.remove(listener);
        if (!f84210a.isEmpty() || f84211b == null) {
            return;
        }
        C6759c.m24570a().unregisterReceiver(f84211b);
        f84211b = null;
        f84213d = false;
        if (f84214e == null || Build.VERSION.SDK_INT < 23) {
            return;
        }
        ((AudioManager) C6759c.m24570a().getSystemService("audio")).unregisterAudioDeviceCallback(f84214e);
    }

    /* renamed from: d */
    public static boolean m91463d() {
        boolean z11;
        if (!m91462c() && !m91464e()) {
            z11 = false;
        } else {
            z11 = true;
        }
        f84213d = z11;
        return z11;
    }

    /* renamed from: e */
    public static boolean m91464e() {
        AudioManager audioManager = (AudioManager) C6759c.m24570a().getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 23) {
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            if (devices != null) {
                for (AudioDeviceInfo audioDeviceInfo : devices) {
                    if (3 != audioDeviceInfo.getType()) {
                        if (audioDeviceInfo.getProductName() != null && audioDeviceInfo.getProductName().toString().toUpperCase().contains("HEADSET")) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            }
            return false;
        }
        return audioManager.isWiredHeadsetOn();
    }

    /* renamed from: i */
    public static boolean m91468i() {
        AudioManager audioManager = (AudioManager) C6759c.m24570a().getSystemService("audio");
        if (audioManager.isSpeakerphoneOn()) {
            audioManager.setSpeakerphoneOn(false);
        }
        if (m91462c()) {
            if (!audioManager.isBluetoothScoOn()) {
                try {
                    audioManager.setMode(3);
                    audioManager.startBluetoothSco();
                    audioManager.setBluetoothScoOn(true);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } else if (m91464e()) {
            audioManager.setWiredHeadsetOn(true);
        }
        return true;
    }
}
