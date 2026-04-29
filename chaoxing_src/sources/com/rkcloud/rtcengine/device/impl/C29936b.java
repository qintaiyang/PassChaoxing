package com.rkcloud.rtcengine.device.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioAttributes;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.camera.video.internal.C0913h;
import androidx.core.content.ContextCompat;
import b10.C2851f;
import com.chaoxing.android.media.audioplayer.C6422v;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.config.Name;
import com.rkcloud.rtcengine.device.impl.C29936b;
import e10.C32685a;
import e10.C32694j;
import e10.InterfaceC32688d;
import e10.InterfaceC32691g;
import h10.C33520r;
import i10.C33793q;
import i10.C33794r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36680l0;
import l00.C37291c;
import p10.C38866j;
import p774n2.C37850f;
import r00.AbstractC39374d;
import s00.AbstractC39962a;
import u00.C40409a;
import y00.C41508b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.impl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29936b implements InterfaceC32691g {

    /* renamed from: t */
    public static final a f113643t = new a(null);

    /* renamed from: a */
    public Context f113644a;

    /* renamed from: b */
    public final ConcurrentHashMap f113645b = new ConcurrentHashMap();

    /* renamed from: c */
    public final AtomicInteger f113646c = new AtomicInteger(0);

    /* renamed from: d */
    public AudioSpeakModel f113647d;

    /* renamed from: e */
    public AudioSpeakModel f113648e;

    /* renamed from: f */
    public volatile boolean f113649f;

    /* renamed from: g */
    public volatile boolean f113650g;

    /* renamed from: h */
    public volatile boolean f113651h;

    /* renamed from: i */
    public Handler f113652i;

    /* renamed from: j */
    public AudioDeviceCallback f113653j;

    /* renamed from: k */
    public boolean f113654k;

    /* renamed from: l */
    public int f113655l;

    /* renamed from: m */
    public ExecutorService f113656m;

    /* renamed from: n */
    public e f113657n;

    /* renamed from: o */
    public AudioManager.AudioRecordingCallback f113658o;

    /* renamed from: p */
    public AudioManager.AudioPlaybackCallback f113659p;

    /* renamed from: q */
    public AudioManager.OnCommunicationDeviceChangedListener f113660q;

    /* renamed from: r */
    public AudioFocusRequest f113661r;

    /* renamed from: s */
    public final g f113662s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f113663a;

        /* renamed from: b */
        public final int f113664b;

        /* renamed from: c */
        public final int f113665c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f113663a == bVar.f113663a && this.f113664b == bVar.f113664b && this.f113665c == bVar.f113665c;
        }

        /* renamed from: a */
        public final int m121306a() {
            return this.f113664b;
        }

        /* renamed from: b */
        public final int m121307b() {
            return this.f113665c;
        }

        /* renamed from: c */
        public final int m121308c() {
            return this.f113663a;
        }

        public int hashCode() {
            return (((this.f113663a * 31) + this.f113664b) * 31) + this.f113665c;
        }

        public String toString() {
            return "ScreenInfo(width=" + this.f113663a + ", height=" + this.f113664b + ", rotation=" + this.f113665c + ")";
        }

        public b(int i11, int i12, int i13) {
            this.f113663a = i11;
            this.f113664b = i12;
            this.f113665c = i13;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$d */
    public static final class d extends AudioDeviceCallback {
        public d() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
            C35645f0.m144276p(addedDevices, "addedDevices");
            super.onAudioDevicesAdded(addedDevices);
            AudioSpeakModel audioSpeakModelMo121289a = C29936b.this.mo121289a();
            for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
                int id2 = audioDeviceInfo.getId();
                String strM136776b = C33793q.f129164a.m136776b(audioDeviceInfo.getType());
                String string = audioDeviceInfo.getProductName().toString();
                String address = Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : "";
                C35645f0.m144273m(address);
                C29936b.this.m121303v("onAudioDevicesAdded: id = " + id2 + " type = " + strM136776b + " name = " + string);
                C33794r.f129166a.m136798j().put(Integer.valueOf(id2), audioDeviceInfo);
                if (AbstractC39374d.m160155i(audioDeviceInfo)) {
                    C29936b.this.m121303v("onAudioDevicesAdded TYPE_WIRED_HEADSET " + strM136776b + C37850f.f139769d);
                    audioSpeakModelMo121289a = AudioSpeakModel.HEADSET;
                    C40409a.f147332a.m164260i(string);
                }
                if (AbstractC39374d.m160151e(audioDeviceInfo)) {
                    C29936b.this.m121303v("onAudioDevicesAdded BLUETOOTH address " + address);
                    C29936b.this.f113654k = true;
                    audioSpeakModelMo121289a = AudioSpeakModel.BLUETOOTH;
                    C40409a.f147332a.m164260i(string);
                }
                if (audioSpeakModelMo121289a != C29936b.this.mo121289a()) {
                    C29936b.this.mo121294d(audioSpeakModelMo121289a);
                }
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
            C35645f0.m144276p(removedDevices, "removedDevices");
            AudioSpeakModel audioSpeakModelMo121289a = C29936b.this.mo121289a();
            for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                int id2 = audioDeviceInfo.getId();
                String strM136776b = C33793q.f129164a.m136776b(audioDeviceInfo.getType());
                String string = audioDeviceInfo.getProductName().toString();
                String address = Build.VERSION.SDK_INT >= 28 ? audioDeviceInfo.getAddress() : "";
                C35645f0.m144273m(address);
                C33794r.f129166a.m136798j().remove(Integer.valueOf(id2));
                C29936b.this.m121303v("onAudioDevicesRemoved: id = " + id2 + " type = " + strM136776b + " name = " + string);
                if (AbstractC39374d.m160155i(audioDeviceInfo)) {
                    C29936b.this.m121303v("onAudioDevicesRemoved TYPE_WIRED_HEADSET");
                    if (C29936b.this.f113654k) {
                        C29936b.this.m121303v("onAudioDevicesRemoved TYPE_WIRED_HEADSET , BLUETOOTH  connected , so setAudioSpeakModel  BLUETOOTH");
                        audioSpeakModelMo121289a = AudioSpeakModel.BLUETOOTH;
                    } else {
                        audioSpeakModelMo121289a = AudioSpeakModel.PHONE;
                    }
                }
                if (AbstractC39374d.m160151e(audioDeviceInfo)) {
                    C29936b.this.m121303v("onAudioDevicesRemoved BLUETOOTH " + strM136776b + " address " + address);
                    C29936b.this.f113654k = false;
                    C29936b.this.f113650g = false;
                    if (AbstractC39374d.m160158l(C29936b.this.f113644a)) {
                        C29936b.this.m121303v("onAudioDevicesRemoved TYPE_BLUETOOTH , TYPE_WIRED_HEADSET  connected , so setAudioSpeakModel  HEADSET");
                        audioSpeakModelMo121289a = AudioSpeakModel.HEADSET;
                    } else {
                        audioSpeakModelMo121289a = AudioSpeakModel.PHONE;
                    }
                }
                if (C29936b.this.mo121289a() != audioSpeakModelMo121289a) {
                    C29936b.this.mo121294d(audioSpeakModelMo121289a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$e */
    public static final class e implements DisplayManager.DisplayListener {

        /* renamed from: a */
        public final long f113668a = 500;

        public e() {
        }

        /* renamed from: a */
        public final void m121310a(int i11) {
            DisplayManager displayManager;
            WindowManager windowManager;
            if (Build.VERSION.SDK_INT >= 30) {
                Context context = C29936b.this.f113644a;
                if (context == null || (windowManager = (WindowManager) ContextCompat.getSystemService(context, WindowManager.class)) == null) {
                    return;
                }
                C29936b.this.m121302o(windowManager);
                return;
            }
            Context context2 = C29936b.this.f113644a;
            if (context2 == null || (displayManager = (DisplayManager) ContextCompat.getSystemService(context2, DisplayManager.class)) == null) {
                return;
            }
            C29936b c29936b = C29936b.this;
            if (C2851f.f2827a.m3118a(Name.GET_SCREEN_SIZE_FORM_LOG)) {
                c29936b.m121301m(displayManager, i11, this.f113668a);
            } else {
                c29936b.m121300l(displayManager, i11);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(final int i11) {
            Handler handler;
            if (i11 == 0 && (handler = C29936b.this.f113652i) != null) {
                handler.postDelayed(new Runnable() { // from class: h10.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        C29936b.e.m121309b(this.f128303a, i11);
                    }
                }, 100L);
            }
        }

        /* renamed from: b */
        public static final void m121309b(e eVar, int i11) {
            eVar.m121310a(i11);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$f */
    public static final class f extends AudioManager.AudioPlaybackCallback {
        public f() {
        }

        @Override // android.media.AudioManager.AudioPlaybackCallback
        public void onPlaybackConfigChanged(List list) {
            AudioAttributes audioAttributes;
            String strM121297h;
            AudioDeviceInfo audioDeviceInfo;
            super.onPlaybackConfigChanged(list);
            if (list != null) {
                C29936b c29936b = C29936b.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AudioPlaybackConfiguration audioPlaybackConfigurationM135693a = C33520r.m135693a(it.next());
                    String string = null;
                    if (Build.VERSION.SDK_INT >= 31) {
                        if (audioPlaybackConfigurationM135693a != null && (audioDeviceInfo = audioPlaybackConfigurationM135693a.getAudioDeviceInfo()) != null) {
                            strM121297h = c29936b.m121297h(audioDeviceInfo);
                        } else {
                            strM121297h = null;
                        }
                        c29936b.m121282J("AudioPlaybackCallback audioDevice : id = " + strM121297h + " ");
                    }
                    if (audioPlaybackConfigurationM135693a != null && (audioAttributes = audioPlaybackConfigurationM135693a.getAudioAttributes()) != null) {
                        string = audioAttributes.toString();
                    }
                    c29936b.m121282J("AudioPlaybackCallback audioAttributes : id = " + string + " ");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$g */
    public static final class g extends BroadcastReceiver {

        /* renamed from: a */
        public final int f113671a;

        /* renamed from: c */
        public final int f113673c;

        /* renamed from: b */
        public final int f113672b = 1;

        /* renamed from: d */
        public final int f113674d = 1;

        public g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C35645f0.m144276p(context, "context");
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -2128145023:
                        if (!action.equals("android.intent.action.SCREEN_OFF")) {
                            return;
                        }
                        break;
                    case -1692127708:
                        if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                            int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                            C29936b c29936b = C29936b.this;
                            c29936b.m121303v("onReceive: " + action + " state = " + c29936b.m121283L(intExtra));
                            C29936b.this.m121298j(context, intExtra);
                            return;
                        }
                        return;
                    case -1676458352:
                        if (action.equals("android.intent.action.HEADSET_PLUG")) {
                            int intExtra2 = intent.getIntExtra("state", this.f113671a);
                            int intExtra3 = intent.getIntExtra("microphone", this.f113673c);
                            String stringExtra = intent.getStringExtra("name");
                            String action2 = intent.getAction();
                            String str = intExtra2 == this.f113671a ? "unplugged" : "plugged";
                            String str2 = intExtra3 == this.f113674d ? "mic" : "no mic";
                            C37291c.m153262d("RkDeviceHandlerImpl", "WiredHeadsetReceiver.onReceivea=" + action2 + ", s=" + str + ", m=" + str2 + ", n=" + stringExtra + ", sb=" + isInitialStickyBroadcast());
                            C29936b.this.m121281I(intExtra2 == this.f113672b ? AudioSpeakModel.HEADSET : AudioSpeakModel.PHONE);
                            C29936b c29936b2 = C29936b.this;
                            c29936b2.m121278F(c29936b2.mo121289a());
                            return;
                        }
                        return;
                    case -1454123155:
                        if (!action.equals("android.intent.action.SCREEN_ON")) {
                            return;
                        }
                        break;
                    case -1435586571:
                        if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                            int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
                            C29936b.this.m121303v("onReceive:  " + action + "  state = " + intExtra4);
                            if (intExtra4 == 10) {
                                C29936b.this.m121281I(AudioSpeakModel.PHONE);
                                C29936b c29936b3 = C29936b.this;
                                c29936b3.m121278F(c29936b3.mo121289a());
                                return;
                            } else {
                                if (intExtra4 != 12) {
                                    return;
                                }
                                C29936b.this.m121281I(AudioSpeakModel.BLUETOOTH);
                                C29936b c29936b4 = C29936b.this;
                                c29936b4.m121278F(c29936b4.mo121289a());
                                return;
                            }
                        }
                        return;
                    case 545516589:
                        if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra5 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                            C29936b.this.m121303v("onReceive:  " + action + "  state = " + intExtra5);
                            if (intExtra5 == 0) {
                                C29936b.this.m121281I(AudioSpeakModel.PHONE);
                                C29936b c29936b5 = C29936b.this;
                                c29936b5.m121278F(c29936b5.mo121289a());
                                return;
                            } else {
                                if (intExtra5 != 2) {
                                    return;
                                }
                                C29936b.this.m121281I(AudioSpeakModel.BLUETOOTH);
                                C29936b c29936b6 = C29936b.this;
                                c29936b6.m121278F(c29936b6.mo121289a());
                                return;
                            }
                        }
                        return;
                    case 823795052:
                        if (!action.equals("android.intent.action.USER_PRESENT")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                C29936b.this.m121303v("onReceive:  " + action);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$h */
    public static final class h extends AudioManager.AudioRecordingCallback {
        public h() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List list) {
            String strM121297h;
            Integer numValueOf;
            AudioDeviceInfo audioDevice;
            super.onRecordingConfigChanged(list);
            if (list != null) {
                C29936b c29936b = C29936b.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AudioRecordingConfiguration audioRecordingConfigurationM1504a = C0913h.m1504a(it.next());
                    Integer numValueOf2 = null;
                    if (audioRecordingConfigurationM1504a != null && (audioDevice = audioRecordingConfigurationM1504a.getAudioDevice()) != null) {
                        strM121297h = c29936b.m121297h(audioDevice);
                    } else {
                        strM121297h = null;
                    }
                    c29936b.m121282J("AudioRecordingCallback audioDevice : id = " + strM121297h + " ");
                    if (audioRecordingConfigurationM1504a != null) {
                        numValueOf = Integer.valueOf(audioRecordingConfigurationM1504a.getClientAudioSource());
                    } else {
                        numValueOf = null;
                    }
                    c29936b.m121282J("AudioRecordingCallback clientAudioSource : id = " + numValueOf + " ");
                    if (Build.VERSION.SDK_INT >= 29) {
                        if (audioRecordingConfigurationM1504a != null) {
                            numValueOf2 = Integer.valueOf(audioRecordingConfigurationM1504a.getAudioSource());
                        }
                        c29936b.m121282J("AudioRecordingCallback audioSource : id = " + numValueOf2 + " ");
                    }
                }
            }
        }
    }

    /* renamed from: L */
    public final String m121283L(int i11) {
        return i11 != -1 ? i11 != 0 ? i11 != 1 ? i11 != 2 ? "SCO_AUDIO_STATE_ERROR" : "SCO_AUDIO_STATE_CONNECTING" : "SCO_AUDIO_STATE_CONNECTED" : "SCO_AUDIO_STATE_DISCONNECTED" : "SCO_AUDIO_STATE_ERROR";
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: a */
    public AudioSpeakModel mo121289a() {
        return this.f113647d;
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: c */
    public void mo121293c(int i11) {
        this.f113649f = i11 != 0;
        m121303v("callStateChanged: state = " + m121296g(i11) + ",inTelephonyCall = " + this.f113649f + ", currentSpeakModel = " + mo121289a().name() + ",userSpeakModel = " + this.f113648e.name());
        if (this.f113649f) {
            if (this.f113654k) {
                m121282J("callStateChanged internalSetAudioSpeakModel PHONE");
                m121278F(AudioSpeakModel.PHONE);
                return;
            }
            return;
        }
        if (this.f113648e == AudioSpeakModel.BLUETOOTH) {
            m121303v("callStateChanged send CONNECT_SOC_START ");
            Handler handler = this.f113652i;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(1, 1200L);
            }
        }
    }

    /* renamed from: y */
    public final int m121304y(int i11) {
        if (i11 == 1) {
            return 90;
        }
        if (i11 != 2) {
            return i11 != 3 ? 0 : 270;
        }
        return 180;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.impl.b$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113666a;

        static {
            int[] iArr = new int[AudioSpeakModel.values().length];
            try {
                iArr[AudioSpeakModel.SPEAKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioSpeakModel.PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioSpeakModel.BLUETOOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioSpeakModel.HEADSET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f113666a = iArr;
        }
    }

    /* renamed from: B */
    public static final void m121262B(C29936b c29936b, AudioDeviceInfo audioDeviceInfo) {
        c29936b.m121282J("OnCommunicationDeviceChanged audioDevice : id = " + (audioDeviceInfo != null ? c29936b.m121297h(audioDeviceInfo) : null) + " ");
    }

    /* renamed from: p */
    public static final void m121269p(C29936b c29936b, int i11) {
        c29936b.m121282J("onAudioFocusChange focusChange :  " + i11 + " ");
    }

    /* renamed from: w */
    public static final boolean m121275w(C29936b c29936b, Message it) {
        C35645f0.m144276p(it, "it");
        if (it.what == 1) {
            c29936b.m121303v("CONNECT_SOC_START :  setAudioSpeakModel hasBlueAudioDevice:" + c29936b.f113654k + " ,inTelephonyCall:" + c29936b.f113649f);
            if (!c29936b.f113654k || c29936b.f113649f) {
                c29936b.m121282J("CONNECT_SOC_START :  hasBleAudioDevice ==false or  inTelephonyCall");
            } else {
                c29936b.m121278F(AudioSpeakModel.BLUETOOTH);
            }
        }
        return true;
    }

    /* renamed from: E */
    public final void m121277E(String str) {
        C37291c.m153262d("RkDeviceHandlerImpl", str);
    }

    /* renamed from: F */
    public final boolean m121278F(AudioSpeakModel audioSpeakModel) {
        m121303v("internalSetAudioSpeakModel start " + audioSpeakModel);
        int i11 = c.f113666a[audioSpeakModel.ordinal()];
        boolean z11 = true;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!AbstractC39374d.m160158l(this.f113644a)) {
                        m121282J("internalSetAudioSpeakModel--headset fail, set to PHONE");
                        audioSpeakModel = AudioSpeakModel.PHONE;
                        z11 = false;
                    }
                } else if (!this.f113654k) {
                    m121282J("internalSetAudioSpeakModel--bluetooth fail, set to PHONE");
                    Context context = this.f113644a;
                    if (context != null) {
                        m121299k(context, AudioSpeakModel.PHONE);
                    }
                    audioSpeakModel = AudioSpeakModel.PHONE;
                    z11 = false;
                } else {
                    if (this.f113650g) {
                        m121282J("internalSetAudioSpeakModel bluetooth socConnected, don't need set again");
                        return true;
                    }
                    Context context2 = this.f113644a;
                    if (context2 != null) {
                        m121299k(context2, AudioSpeakModel.BLUETOOTH);
                    }
                }
            } else if (AbstractC39374d.m160158l(this.f113644a)) {
                m121282J("internalSetAudioSpeakModel--PHONE fail, HEADSET connected");
                audioSpeakModel = AudioSpeakModel.HEADSET;
                z11 = false;
            }
        }
        Context context3 = this.f113644a;
        if (context3 != null) {
            m121299k(context3, audioSpeakModel);
        }
        m121303v("setAudioSpeakModel " + (z11 ? "success" : "fail"));
        if (audioSpeakModel != AudioSpeakModel.BLUETOOTH) {
            m121281I(audioSpeakModel);
            synchronized (this.f113645b) {
                try {
                    Iterator it = this.f113645b.entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC32688d) ((Map.Entry) it.next()).getKey()).mo132906d(audioSpeakModel);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        m121303v("setAudioSpeakModel end, currentSpeakModel=" + audioSpeakModel);
        return z11;
    }

    /* renamed from: G */
    public final AudioFocusRequest m121279G() {
        if (this.f113661r == null) {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(2).setContentType(1).build();
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: h10.n
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i11) {
                    C29936b.m121269p(this.f128301a, i11);
                }
            };
            AudioFocusRequest.Builder willPauseWhenDucked = C6422v.m23315a(1).setAudioAttributes(audioAttributesBuild).setAcceptsDelayedFocusGain(true).setWillPauseWhenDucked(true);
            Handler handler = this.f113652i;
            C35645f0.m144273m(handler);
            this.f113661r = willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        }
        AudioFocusRequest audioFocusRequest = this.f113661r;
        C35645f0.m144273m(audioFocusRequest);
        return audioFocusRequest;
    }

    /* renamed from: H */
    public final String m121280H(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "ORIENTATION_UNDEFINED" : "ORIENTATION_SQUARE" : "ORIENTATION_LANDSCAPE" : "ORIENTATION_PORTRAIT" : "ORIENTATION_UNDEFINED";
    }

    /* renamed from: I */
    public void m121281I(AudioSpeakModel audioSpeakModel) {
        C35645f0.m144276p(audioSpeakModel, "<set-?>");
        this.f113647d = audioSpeakModel;
    }

    /* renamed from: J */
    public final void m121282J(String str) {
        C37291c.m153268j("RkDeviceHandlerImpl", str);
    }

    /* renamed from: M */
    public final void m121284M() {
        PackageManager packageManager;
        m121303v("init: ");
        C41508b.m167918d().m167919a(this.f113644a).m167923f();
        IntentFilter intentFilter = new IntentFilter();
        Context context = this.f113644a;
        if (context != null && (packageManager = context.getPackageManager()) != null && packageManager.hasSystemFeature("android.hardware.bluetooth")) {
            m121282J("init: hasSystemFeature FEATURE_BLUETOOTH  = true");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        }
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (!this.f113651h) {
            if (Build.VERSION.SDK_INT >= 23) {
                Context context2 = this.f113644a;
                if (context2 != null) {
                    context2.registerReceiver(this.f113662s, intentFilter);
                }
            } else {
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
                Context context3 = this.f113644a;
                if (context3 != null) {
                    context3.registerReceiver(this.f113662s, intentFilter);
                }
            }
            this.f113651h = true;
        }
        Context context4 = this.f113644a;
        DisplayManager displayManager = context4 != null ? (DisplayManager) ContextCompat.getSystemService(context4, DisplayManager.class) : null;
        Handler handler = new Handler(Looper.getMainLooper());
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.f113657n, handler);
        }
        Context context5 = this.f113644a;
        AudioManager audioManager = context5 != null ? (AudioManager) ContextCompat.getSystemService(context5, AudioManager.class) : null;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            C33794r.f129166a.m136798j().clear();
            if (audioManager != null) {
                audioManager.registerAudioDeviceCallback(m121305z(), handler);
            }
        }
        if (i11 >= 24 && audioManager != null) {
            audioManager.registerAudioRecordingCallback(m121287P(), null);
        }
        if (i11 >= 26) {
            if (audioManager != null) {
                audioManager.registerAudioPlaybackCallback(m121286O(), null);
            }
            if (audioManager != null) {
                audioManager.requestAudioFocus(m121279G());
            }
        }
        if (i11 >= 31) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            this.f113656m = executorServiceNewSingleThreadExecutor;
            if (executorServiceNewSingleThreadExecutor == null || audioManager == null) {
                return;
            }
            audioManager.addOnCommunicationDeviceChangedListener(executorServiceNewSingleThreadExecutor, m121285N());
        }
    }

    /* renamed from: N */
    public final AudioManager.OnCommunicationDeviceChangedListener m121285N() {
        if (this.f113660q == null) {
            this.f113660q = new AudioManager.OnCommunicationDeviceChangedListener() { // from class: h10.o
                @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
                public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
                    C29936b.m121262B(this.f128302a, audioDeviceInfo);
                }
            };
        }
        AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = this.f113660q;
        C35645f0.m144273m(onCommunicationDeviceChangedListener);
        return onCommunicationDeviceChangedListener;
    }

    /* renamed from: O */
    public final AudioManager.AudioPlaybackCallback m121286O() {
        if (this.f113659p == null) {
            this.f113659p = new f();
        }
        AudioManager.AudioPlaybackCallback audioPlaybackCallback = this.f113659p;
        C35645f0.m144273m(audioPlaybackCallback);
        return audioPlaybackCallback;
    }

    /* renamed from: P */
    public final AudioManager.AudioRecordingCallback m121287P() {
        if (this.f113658o == null) {
            this.f113658o = new h();
        }
        AudioManager.AudioRecordingCallback audioRecordingCallback = this.f113658o;
        C35645f0.m144273m(audioRecordingCallback);
        return audioRecordingCallback;
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: a */
    public void mo121291a(InterfaceC32688d callback) {
        C35645f0.m144276p(callback, "callback");
        synchronized (this.f113645b) {
            this.f113646c.incrementAndGet();
            this.f113645b.put(callback, Integer.valueOf(callback.hashCode()));
            callback.mo132906d(mo121289a());
            m121303v("join end : num = " + this.f113646c.get());
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: b */
    public void mo121292b(InterfaceC32688d callback) {
        C35645f0.m144276p(callback, "callback");
        if (!this.f113645b.keySet().contains(callback)) {
            m121282J("leave already");
            return;
        }
        synchronized (this.f113645b) {
            this.f113646c.decrementAndGet();
            m121303v("remove: num = " + this.f113646c.get());
        }
    }

    @Override // e10.InterfaceC32691g
    public void destroy() {
        m121303v("destroy: ");
        m121288Q();
        C32694j.f126211a.m132945b();
        C38866j.f141708a.m158689t();
    }

    /* renamed from: g */
    public final String m121296g(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? "CALL_STATE_UNKNOWN" : "CALL_STATE_OFFHOOK" : "CALL_STATE_RINGING" : "CALL_STATE_IDLE";
    }

    @Override // e10.InterfaceC32691g
    public List getAudioRoutes() {
        PackageManager packageManager;
        ArrayList arrayList = new ArrayList();
        Context context = this.f113644a;
        if (context != null && (packageManager = context.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.audio.output")) {
            m121282J("getAudioDevices--execute, NO FEATURE_AUDIO_OUTPUT");
            return arrayList;
        }
        arrayList.add(AudioSpeakModel.PHONE);
        arrayList.add(AudioSpeakModel.SPEAKER);
        if (this.f113654k) {
            arrayList.add(AudioSpeakModel.BLUETOOTH);
        }
        if (AbstractC39374d.m160158l(this.f113644a)) {
            arrayList.add(AudioSpeakModel.HEADSET);
        }
        m121303v("getAudioDevices--execute , list = " + arrayList);
        return arrayList;
    }

    /* renamed from: j */
    public final void m121298j(Context context, int i11) {
        C35645f0.m144276p(context, "context");
        AudioManager audioManager = (AudioManager) ContextCompat.getSystemService(context, AudioManager.class);
        Boolean boolValueOf = audioManager != null ? Boolean.valueOf(audioManager.isBluetoothScoOn()) : null;
        m121303v("socAudioStateUpdate isBluetoothScoOn = " + boolValueOf + " , " + m121283L(i11));
        if (!this.f113654k) {
            m121282J("socAudioStateUpdate--soc: isConnectBluetoothHeadset == false ");
            return;
        }
        if (i11 != 0) {
            if (i11 != 1) {
                return;
            }
            this.f113650g = true;
            this.f113655l = 0;
            m121281I(AudioSpeakModel.BLUETOOTH);
            m121303v("socAudioStateUpdate , onAudioRouteChanged =" + mo121289a());
            synchronized (this.f113645b) {
                try {
                    Iterator it = this.f113645b.entrySet().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC32688d) ((Map.Entry) it.next()).getKey()).mo132906d(AudioSpeakModel.BLUETOOTH);
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C33793q.f129164a.m136778d(context);
                return;
            }
            return;
        }
        this.f113650g = false;
        if (this.f113655l > 3) {
            Handler handler = this.f113652i;
            if (handler != null) {
                handler.removeMessages(1);
            }
            m121282J("socAudioStateUpdate  SCO_AUDIO_STATE_DISCONNECTED = " + this.f113655l + " ,report to app");
            synchronized (this.f113645b) {
                try {
                    Iterator it2 = this.f113645b.entrySet().iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC32688d) ((Map.Entry) it2.next()).getKey()).mo132905a();
                    }
                    C35487h2 c35487h22 = C35487h2.f133515a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        }
        if (this.f113648e != AudioSpeakModel.BLUETOOTH) {
            m121303v("socAudioStateUpdate:  user set to " + mo121289a());
            return;
        }
        if (this.f113649f) {
            m121278F(AudioSpeakModel.PHONE);
            m121303v("socAudioStateUpdate DISCONNECTED , inTelephonyCall");
            return;
        }
        this.f113655l++;
        m121303v("socAudioStateUpdate:  sendEmptyMessageDelayed CONNECT_SOC_START DELAY =1200");
        Handler handler2 = this.f113652i;
        if (handler2 != null) {
            handler2.sendEmptyMessageDelayed(1, 1200L);
        }
    }

    /* renamed from: k */
    public final void m121299k(Context context, AudioSpeakModel audio) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(audio, "audio");
        C33793q.f129164a.m136779e(context, audio);
        C40409a.f147332a.m164259d(audio.name());
    }

    /* renamed from: o */
    public final void m121302o(WindowManager windowManager) {
        if (C2851f.f2827a.m3118a(Name.MAXIMUM_WINDOW_METRICS)) {
            WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
            C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: changeFromWindowMetrics maximumWindowMetrics " + maximumWindowMetrics.getBounds().width() + "x" + maximumWindowMetrics.getBounds().height());
            C32685a.m132894e().mo132908a(maximumWindowMetrics.getBounds().width(), maximumWindowMetrics.getBounds().height(), 0);
            return;
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: changeFromWindowMetrics  currentWindowMetrics  " + currentWindowMetrics.getBounds().width() + "x" + currentWindowMetrics.getBounds().height());
        C32685a.m132894e().mo132908a(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height(), 0);
    }

    /* renamed from: v */
    public final void m121303v(String str) {
        C37291c.m153262d("RkDeviceHandlerImpl", str);
    }

    /* renamed from: z */
    public final AudioDeviceCallback m121305z() {
        if (this.f113653j == null) {
            this.f113653j = new d();
        }
        AudioDeviceCallback audioDeviceCallback = this.f113653j;
        C35645f0.m144273m(audioDeviceCallback);
        return audioDeviceCallback;
    }

    public C29936b() {
        AudioSpeakModel DEFAULT_SPEAKMODEL = AbstractC39962a.f145750a;
        C35645f0.m144275o(DEFAULT_SPEAKMODEL, "DEFAULT_SPEAKMODEL");
        this.f113647d = DEFAULT_SPEAKMODEL;
        C35645f0.m144275o(DEFAULT_SPEAKMODEL, "DEFAULT_SPEAKMODEL");
        this.f113648e = DEFAULT_SPEAKMODEL;
        this.f113657n = new e();
        this.f113662s = new g();
    }

    /* renamed from: n */
    public static final void m121268n(DisplayManager displayManager, int i11, C29936b c29936b) {
        int i12;
        Resources resources;
        Configuration configuration;
        Display display = displayManager.getDisplay(i11);
        C35645f0.m144275o(display, "getDisplay(...)");
        Point point = new Point();
        C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: delay display = " + display);
        display.getRealSize(point);
        Context context = c29936b.f113644a;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            i12 = configuration.orientation;
        } else {
            i12 = -1;
        }
        C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: delay  " + point.x + " x " + point.y + " rotation = " + c29936b.m121304y(display.getRotation()) + " orientation = " + c29936b.m121280H(i12));
        C32685a.m132894e().mo132908a(point.x, point.y, i12);
    }

    /* renamed from: Q */
    public final void m121288Q() {
        DisplayManager displayManager;
        AudioManager audioManager;
        m121303v("unInit: ");
        try {
            C41508b.m167918d().m167920b();
        } catch (Exception e11) {
            m121277E("unInit: " + e11);
        }
        if (this.f113651h) {
            Context context = this.f113644a;
            if (context != null) {
                context.unregisterReceiver(this.f113662s);
            }
            this.f113651h = false;
        }
        this.f113650g = false;
        this.f113655l = 0;
        Context context2 = this.f113644a;
        if (context2 != null) {
            displayManager = (DisplayManager) ContextCompat.getSystemService(context2, DisplayManager.class);
        } else {
            displayManager = null;
        }
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.f113657n);
        }
        Context context3 = this.f113644a;
        if (context3 != null) {
            audioManager = (AudioManager) ContextCompat.getSystemService(context3, AudioManager.class);
        } else {
            audioManager = null;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23 && audioManager != null) {
            audioManager.unregisterAudioDeviceCallback(m121305z());
        }
        if (i11 >= 24 && audioManager != null) {
            audioManager.unregisterAudioRecordingCallback(m121287P());
        }
        if (i11 >= 26) {
            if (audioManager != null) {
                audioManager.unregisterAudioPlaybackCallback(m121286O());
            }
            AudioFocusRequest audioFocusRequest = this.f113661r;
            if (audioFocusRequest != null && audioManager != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        }
        if (i11 >= 31) {
            if (audioManager != null) {
                audioManager.removeOnCommunicationDeviceChangedListener(m121285N());
            }
            ExecutorService executorService = this.f113656m;
            if (executorService != null) {
                executorService.shutdown();
            }
            this.f113656m = null;
        }
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: d */
    public boolean mo121294d(AudioSpeakModel speakModel) {
        C35645f0.m144276p(speakModel, "speakModel");
        this.f113648e = speakModel;
        m121303v("setAudioSpeakModel start " + speakModel);
        return m121278F(speakModel);
    }

    /* renamed from: f */
    public final b m121295f(Display display) {
        String string = display.toString();
        C35645f0.m144275o(string, "toString(...)");
        List listM150215o5 = C36680l0.m150215o5(C36680l0.m150164b6(C36680l0.m150142U5(C36680l0.m150118M5(string, "real", null, 2, null), ",", null, 2, null)).toString(), new String[]{"x"}, false, 0, 6, null);
        if (listM150215o5.size() == 2) {
            return new b(Integer.parseInt(C36680l0.m150164b6((String) listM150215o5.get(0)).toString()), Integer.parseInt(C36680l0.m150164b6((String) listM150215o5.get(1)).toString()), display.getRotation());
        }
        return new b(0, 0, display.getRotation());
    }

    /* renamed from: h */
    public final String m121297h(AudioDeviceInfo audioDeviceInfo) {
        return "id = " + audioDeviceInfo.getId() + " type = " + C33793q.f129164a.m136776b(audioDeviceInfo.getType()) + " name = " + ((Object) audioDeviceInfo.getProductName());
    }

    /* renamed from: l */
    public final void m121300l(DisplayManager displayManager, int i11) {
        int i12;
        Resources resources;
        Configuration configuration;
        Display display = displayManager.getDisplay(i11);
        C35645f0.m144275o(display, "getDisplay(...)");
        C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: changeFromApi display = " + display);
        Point point = new Point();
        display.getRealSize(point);
        Context context = this.f113644a;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            i12 = configuration.orientation;
        } else {
            i12 = -1;
        }
        C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged:  changeFromApi " + point.x + " x " + point.y + " rotation = " + m121304y(display.getRotation()) + " orientation = " + m121280H(i12));
        C32685a.m132894e().mo132908a(point.x, point.y, i12);
    }

    /* renamed from: m */
    public final void m121301m(final DisplayManager displayManager, final int i11, long j11) {
        Display display = displayManager.getDisplay(i11);
        C35645f0.m144275o(display, "getDisplay(...)");
        b bVarM121295f = m121295f(display);
        if (bVarM121295f.m121308c() != 0) {
            C37291c.m153262d("RkDeviceHandlerImpl", "onDisplayChanged: changeFromLog  " + bVarM121295f);
            C32685a.m132894e().mo132908a(bVarM121295f.m121308c(), bVarM121295f.m121306a(), bVarM121295f.m121307b());
            return;
        }
        Handler handler = this.f113652i;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: h10.m
                @Override // java.lang.Runnable
                public final void run() {
                    C29936b.m121268n(displayManager, i11, this);
                }
            }, j11);
        }
    }

    @Override // e10.InterfaceC32691g
    /* renamed from: a */
    public void mo121290a(Context context, String crashDir) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(crashDir, "crashDir");
        this.f113644a = context;
        m121303v("create: ");
        C32694j.f126211a.m132944a();
        C38866j.f141708a.m158688n();
        Looper mainLooper = Looper.getMainLooper();
        this.f113652i = mainLooper != null ? new Handler(mainLooper, new Handler.Callback() { // from class: h10.l
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C29936b.m121275w(this.f128297a, message);
            }
        }) : null;
        m121284M();
    }
}
