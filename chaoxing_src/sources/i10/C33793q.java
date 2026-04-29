package i10;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import androidx.camera.video.internal.C0913h;
import b10.C2851f;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.config.Name;
import h10.C33520r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import l00.C37291c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i10.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33793q {

    /* renamed from: a */
    public static final C33793q f129164a = new C33793q();

    /* renamed from: l */
    public final void m136786l(String str, AudioManager audioManager) {
        int[] iArr = {0, 3, 2, 4, 5, 1};
        C37291c.m153262d(str, "Audio State: ");
        boolean zIsVolumeFixed = audioManager.isVolumeFixed();
        C37291c.m153262d(str, "  fixed volume=" + zIsVolumeFixed);
        if (zIsVolumeFixed) {
            return;
        }
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  " + m136788n(i12) + ": ");
            sb2.append("volume=");
            sb2.append(audioManager.getStreamVolume(i12));
            sb2.append(", max=");
            sb2.append(audioManager.getStreamMaxVolume(i12));
            m136780f(audioManager, i12, sb2);
            String string = sb2.toString();
            C35645f0.m144275o(string, "toString(...)");
            C37291c.m153262d(str, string);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i10.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129165a;

        static {
            int[] iArr = new int[AudioSpeakModel.values().length];
            try {
                iArr[AudioSpeakModel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AudioSpeakModel.HEADSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioSpeakModel.SPEAKER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioSpeakModel.BLUETOOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f129165a = iArr;
        }
    }

    /* renamed from: b */
    public final String m136776b(int i11) {
        switch (i11) {
        }
        return "TYPE_UNKNOWN";
    }

    /* renamed from: d */
    public final void m136778d(Context context) {
        AudioDeviceInfo audioDevice;
        AudioDeviceInfo audioDeviceInfo;
        C35645f0.m144276p(context, "context");
        Object systemService = context.getSystemService("audio");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        C37291c.m153262d("AudioUtil", "activeAudioDevice: isBluetoothScoOn = " + audioManager.isBluetoothScoOn());
        List activePlaybackConfigurations = audioManager.getActivePlaybackConfigurations();
        C35645f0.m144275o(activePlaybackConfigurations, "getActivePlaybackConfigurations(...)");
        Iterator it = activePlaybackConfigurations.iterator();
        while (it.hasNext()) {
            AudioPlaybackConfiguration audioPlaybackConfigurationM135693a = C33520r.m135693a(it.next());
            if (audioPlaybackConfigurationM135693a != null && (audioDeviceInfo = audioPlaybackConfigurationM135693a.getAudioDeviceInfo()) != null) {
                C37291c.m153262d("AudioUtil", "activeAudioDevice: playback device :  " + f129164a.m136777c(audioDeviceInfo));
            }
        }
        List activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
        C35645f0.m144275o(activeRecordingConfigurations, "getActiveRecordingConfigurations(...)");
        Iterator it2 = activeRecordingConfigurations.iterator();
        while (it2.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfigurationM1504a = C0913h.m1504a(it2.next());
            if (audioRecordingConfigurationM1504a != null && (audioDevice = audioRecordingConfigurationM1504a.getAudioDevice()) != null) {
                C37291c.m153262d("AudioUtil", "activeAudioDevice: record device : " + f129164a.m136777c(audioDevice));
            }
        }
    }

    /* renamed from: e */
    public final void m136779e(Context context, AudioSpeakModel audio) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(audio, "audio");
        C37291c.m153262d("AudioUtil", "setAudioSpeakModel--enter, audio: " + audio);
        Object systemService = context.getSystemService("audio");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        int i11 = C2851f.f2827a.m3118a(Name.MODE_IN_CALL) ? 2 : 3;
        try {
            int i12 = a.f129165a[audio.ordinal()];
            if (i12 == 1 || i12 == 2) {
                if (audioManager.isBluetoothScoOn()) {
                    audioManager.setBluetoothScoOn(false);
                    audioManager.stopBluetoothSco();
                }
                audioManager.setSpeakerphoneOn(false);
                audioManager.setMode(i11);
                return;
            }
            if (i12 == 3) {
                if (audioManager.isBluetoothScoOn()) {
                    audioManager.setSpeakerphoneOn(false);
                    audioManager.stopBluetoothSco();
                }
                audioManager.setSpeakerphoneOn(true);
                audioManager.setMode(i11);
                return;
            }
            if (i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            audioManager.startBluetoothSco();
            audioManager.setSpeakerphoneOn(false);
            audioManager.setBluetoothScoOn(true);
            audioManager.setMode(i11);
        } catch (Exception e11) {
            C37291c.m153266h("AudioUtil", "setAudioSpeakModel: error : ", e11);
        }
    }

    /* renamed from: f */
    public final void m136780f(AudioManager audioManager, int i11, StringBuilder sb2) {
        if (Build.VERSION.SDK_INT >= 23) {
            sb2.append(", muted=");
            sb2.append(audioManager.isStreamMute(i11));
        }
    }

    /* renamed from: g */
    public final void m136781g(String str) {
        C37291c.m153262d(str, "Android SDK: " + Build.VERSION.SDK_INT + ", Release: " + Build.VERSION.RELEASE + ", Brand: " + Build.BRAND + ", Device: " + Build.DEVICE + ", Id: " + Build.ID + ", Hardware: " + Build.HARDWARE + ", Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", Product: " + Build.PRODUCT);
    }

    /* renamed from: i */
    public final void m136783i(String str, AudioManager audioManager) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        AudioDeviceInfo[] devices = audioManager.getDevices(3);
        C35645f0.m144273m(devices);
        if (devices.length == 0) {
            return;
        }
        C37291c.m153262d(str, "Audio Devices: ");
        Iterator itM144289a = C35648h.m144289a(devices);
        while (itM144289a.hasNext()) {
            Object next = itM144289a.next();
            C35645f0.m144275o(next, "next(...)");
            AudioDeviceInfo audioDeviceInfoM136753a = C33777i.m136753a(next);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  ");
            sb2.append(m136776b(audioDeviceInfoM136753a.getType()));
            sb2.append(audioDeviceInfoM136753a.isSource() ? "(in): " : "(out): ");
            int[] channelCounts = audioDeviceInfoM136753a.getChannelCounts();
            C35645f0.m144275o(channelCounts, "getChannelCounts(...)");
            if (channelCounts.length != 0) {
                sb2.append("channels=");
                String string = Arrays.toString(audioDeviceInfoM136753a.getChannelCounts());
                C35645f0.m144275o(string, "toString(...)");
                sb2.append(string);
                sb2.append(", ");
            }
            int[] encodings = audioDeviceInfoM136753a.getEncodings();
            C35645f0.m144275o(encodings, "getEncodings(...)");
            if (encodings.length != 0) {
                sb2.append("encodings=");
                String string2 = Arrays.toString(audioDeviceInfoM136753a.getEncodings());
                C35645f0.m144275o(string2, "toString(...)");
                sb2.append(string2);
                sb2.append(", ");
            }
            int[] sampleRates = audioDeviceInfoM136753a.getSampleRates();
            C35645f0.m144275o(sampleRates, "getSampleRates(...)");
            if (sampleRates.length != 0) {
                sb2.append("sample rates=");
                String string3 = Arrays.toString(audioDeviceInfoM136753a.getSampleRates());
                C35645f0.m144275o(string3, "toString(...)");
                sb2.append(string3);
                sb2.append(", ");
            }
            sb2.append("id=");
            sb2.append(audioDeviceInfoM136753a.getId());
            String string4 = sb2.toString();
            C35645f0.m144275o(string4, "toString(...)");
            C37291c.m153262d(str, string4);
        }
    }

    /* renamed from: j */
    public final String m136784j(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "MODE_INVALID" : "MODE_IN_COMMUNICATION" : "MODE_IN_CALL" : "MODE_RINGTONE" : "MODE_NORMAL";
    }

    /* renamed from: n */
    public final String m136788n(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "STREAM_INVALID" : "STREAM_NOTIFICATION" : "STREAM_ALARM" : "STREAM_MUSIC" : "STREAM_RING" : "STREAM_SYSTEM" : "STREAM_VOICE_CALL";
    }

    /* renamed from: a */
    public final String m136775a() {
        return Thread.currentThread().getName() + "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
    }

    /* renamed from: c */
    public final String m136777c(AudioDeviceInfo audioDeviceInfo) {
        return "AudioDeviceInfo { id = " + audioDeviceInfo.getId() + " , type = " + m136776b(audioDeviceInfo.getType()) + " , name = " + ((Object) audioDeviceInfo.getProductName()) + " }";
    }

    /* renamed from: h */
    public final void m136782h(String tag, Context context, AudioManager audioManager) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(audioManager, "audioManager");
        m136781g(tag);
        m136785k(tag, context, audioManager);
        m136786l(tag, audioManager);
        m136783i(tag, audioManager);
    }

    /* renamed from: k */
    public final void m136785k(String str, Context context, AudioManager audioManager) {
        C37291c.m153262d(str, "Audio State: audio mode: " + m136784j(audioManager.getMode()) + ", has mic: " + m136787m(context) + ", mic muted: " + audioManager.isMicrophoneMute() + ", music active: " + audioManager.isMusicActive() + ", speakerphone: " + audioManager.isSpeakerphoneOn() + ", BT SCO: " + audioManager.isBluetoothScoOn());
    }

    /* renamed from: m */
    public final boolean m136787m(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.microphone");
    }
}
