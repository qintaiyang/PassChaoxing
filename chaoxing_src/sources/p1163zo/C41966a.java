package p1163zo;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41966a implements SoundPool.OnLoadCompleteListener {

    /* renamed from: e */
    public static C41966a f152465e = new C41966a();

    /* renamed from: a */
    public int f152466a;

    /* renamed from: b */
    public int f152467b;

    /* renamed from: c */
    public AudioManager f152468c;

    /* renamed from: d */
    public SoundPool f152469d;

    /* renamed from: b */
    public static C41966a m169945b() {
        return f152465e;
    }

    /* renamed from: a */
    public final void m169946a() {
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(16).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();
        this.f152469d = soundPoolBuild;
        soundPoolBuild.setOnLoadCompleteListener(this);
    }

    /* renamed from: c */
    public boolean m169947c() {
        int ringerMode = this.f152468c.getRingerMode();
        return ringerMode == 0 || ringerMode == 1;
    }

    /* renamed from: d */
    public final void m169948d() {
        this.f152466a = this.f152469d.load(C6759c.m24570a(), C8207R.raw.call_ding, 1);
        this.f152467b = this.f152469d.load(C6759c.m24570a(), C8207R.raw.receive_message, 1);
    }

    /* renamed from: e */
    public void m169949e() {
        this.f152469d.play(this.f152466a, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public C41966a() {
        m169946a();
        this.f152468c = (AudioManager) C6759c.m24570a().getSystemService("audio");
        m169948d();
    }

    /* renamed from: f */
    public void m169950f() {
        if (m169947c()) {
            return;
        }
        this.f152469d.play(this.f152467b, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(SoundPool soundPool, int sampleId, int status) {
    }
}
