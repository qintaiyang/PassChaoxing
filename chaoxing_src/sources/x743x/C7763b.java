package x743x;

import android.content.Context;
import android.media.AudioTrack;
import android.os.MemoryFile;
import com.baidu.speech.audio.MicrophoneServer;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x743x.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7763b {

    /* renamed from: g */
    public int f23871g;

    /* renamed from: h */
    public ArrayList<a> f23872h;

    /* renamed from: i */
    public Context f23873i;

    /* renamed from: j */
    public int f23874j;

    /* renamed from: k */
    public volatile long f23875k;

    /* renamed from: m */
    public volatile long f23877m;

    /* renamed from: q */
    public String f23881q;

    /* renamed from: u */
    public int f23885u;

    /* renamed from: a */
    public final int f23865a = 2;

    /* renamed from: b */
    public final int f23866b = 1;

    /* renamed from: c */
    public final int f23867c = 16000;

    /* renamed from: d */
    public final int f23868d = 60;

    /* renamed from: e */
    public final int f23869e = 500;

    /* renamed from: f */
    public final int f23870f = MicrophoneServer.S_DATA_LENGTH;

    /* renamed from: l */
    public MemoryFile f23876l = null;

    /* renamed from: n */
    public volatile int f23878n = 0;

    /* renamed from: o */
    public a f23879o = null;

    /* renamed from: p */
    public String f23880p = "";

    /* renamed from: r */
    public byte[] f23882r = null;

    /* renamed from: s */
    public int f23883s = 0;

    /* renamed from: t */
    public int f23884t = 0;

    /* renamed from: v */
    public final float f23886v = 0.95f;

    /* renamed from: w */
    public boolean f23887w = true;

    /* renamed from: x */
    public int f23888x = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.b$a */
    public class a {

        /* renamed from: a */
        public long f23889a;

        /* renamed from: b */
        public long f23890b;

        /* renamed from: c */
        public int f23891c;

        /* renamed from: d */
        public int f23892d;

        public a(long j9, long j10, int i9, int i10) {
            this.f23889a = j9;
            this.f23890b = j10;
            this.f23891c = i9;
            this.f23892d = i10;
        }
    }

    /* renamed from: a */
    public void m25462a() throws IOException {
        this.f23878n = 0;
        this.f23879o = null;
        if (this.f23872h.size() > 0) {
            this.f23879o = this.f23872h.get(0);
        }
    }

    /* renamed from: f */
    public boolean m25467f(int i9) {
        return ((long) i9) <= ((this.f23877m - ((long) this.f23878n)) + ((long) this.f23884t)) - ((long) this.f23883s);
    }

    /* renamed from: b */
    public void m25463b(AudioTrack audioTrack, int i9) throws IOException {
        if (this.f23883s >= this.f23884t) {
            m25470i(i9);
        }
        int i10 = i9 * 2;
        int i11 = this.f23884t;
        int i12 = this.f23883s;
        int i13 = i11 - i12;
        if (i10 <= i13) {
            i13 = i9;
        }
        audioTrack.write(this.f23882r, i12, i13);
        this.f23883s += i13;
        if (m25482u() && m25475n()) {
            m25471j(audioTrack, i9);
        }
    }

    /* renamed from: c */
    public void m25464c(ArrayList<byte[]> arrayList, int i9, int i10, int i11) throws IOException {
        DebugLog.LogI("buffer percent = " + i9 + ", beg=" + i10 + ", end=" + i11);
        a aVar = new a(this.f23877m, this.f23877m, i10, i11);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            m25466e(arrayList.get(i12));
        }
        aVar.f23890b = this.f23877m;
        this.f23875k = i9;
        synchronized (this.f23872h) {
            this.f23872h.add(aVar);
        }
        DebugLog.LogI("allSize = " + this.f23877m + " maxSize=" + this.f23871g);
    }

    /* renamed from: d */
    public void m25465d(boolean z9) {
        this.f23887w = z9;
    }

    /* renamed from: e */
    public final void m25466e(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.f23876l == null) {
            this.f23880p = m25472k();
            MemoryFile memoryFile = new MemoryFile(this.f23880p, this.f23871g);
            this.f23876l = memoryFile;
            memoryFile.allowPurging(false);
        }
        this.f23876l.writeBytes(bArr, 0, (int) this.f23877m, bArr.length);
        this.f23877m += bArr.length;
    }

    /* renamed from: g */
    public boolean m25468g(String str) {
        DebugLog.LogD("save to local: format = " + str + " totalSize = " + this.f23877m + " maxSize=" + this.f23871g);
        if (FileUtil.saveFile(this.f23876l, this.f23877m, this.f23881q)) {
            return FileUtil.formatPcm(str, this.f23881q, m25479r());
        }
        return false;
    }

    /* renamed from: h */
    public void m25469h() {
        DebugLog.LogD("deleteFile");
        try {
            MemoryFile memoryFile = this.f23876l;
            if (memoryFile != null) {
                memoryFile.close();
                this.f23876l = null;
            }
        } catch (Exception e10) {
            DebugLog.LogE(e10);
        }
    }

    /* renamed from: i */
    public final void m25470i(int i9) throws IOException {
        if (this.f23882r == null) {
            this.f23882r = new byte[i9 * 10];
        }
        int length = this.f23882r.length;
        int i10 = (int) (this.f23877m - this.f23878n);
        if (i10 < length) {
            length = i10;
        }
        this.f23876l.readBytes(this.f23882r, this.f23878n, 0, length);
        this.f23878n += length;
        this.f23883s = 0;
        this.f23884t = length;
        DebugLog.LogD("readAudio leave, dataSize=" + length + ", bufLen=" + i10);
    }

    /* renamed from: j */
    public void m25471j(AudioTrack audioTrack, int i9) {
        long j9 = this.f23877m;
        long j10 = this.f23888x;
        if (j9 < j10) {
            int i10 = (int) (j10 - this.f23877m);
            DebugLog.LogI("mBuffer.writeTrack writeTrackBlankBlock size: " + i10);
            audioTrack.write(new byte[i10], 0, i10);
        }
    }

    /* renamed from: k */
    public final String m25472k() {
        return FileUtil.getUserPath(this.f23873i) + System.currentTimeMillis() + "tts.pcm";
    }

    /* renamed from: l */
    public boolean m25473l(int i9) {
        if (this.f23875k > this.f23885u * 0.95f) {
            return true;
        }
        return this.f23877m / 32 >= ((long) i9) && 0 < this.f23877m;
    }

    /* renamed from: m */
    public void m25474m(int i9) {
        this.f23888x = i9;
    }

    /* renamed from: n */
    public boolean m25475n() {
        return this.f23887w;
    }

    /* renamed from: o */
    public int m25476o() {
        MemoryFile memoryFile = this.f23876l;
        if (memoryFile != null) {
            return memoryFile.length();
        }
        return 0;
    }

    /* renamed from: p */
    public a m25477p() {
        if (this.f23879o == null) {
            return null;
        }
        long j9 = this.f23878n - (this.f23884t - this.f23883s);
        a aVar = this.f23879o;
        if (j9 >= aVar.f23889a && j9 <= aVar.f23890b) {
            return aVar;
        }
        synchronized (this.f23872h) {
            try {
                Iterator<a> it = this.f23872h.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    this.f23879o = next;
                    if (j9 >= next.f23889a && j9 <= next.f23890b) {
                        return next;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: q */
    public int m25478q() {
        if (this.f23877m <= 0) {
            return 0;
        }
        return (int) (((this.f23878n - (this.f23884t - this.f23883s)) * this.f23875k) / this.f23877m);
    }

    /* renamed from: r */
    public int m25479r() {
        return this.f23874j;
    }

    /* renamed from: s */
    public long m25480s() {
        return this.f23877m;
    }

    /* renamed from: t */
    public boolean m25481t() {
        return ((long) this.f23885u) == this.f23875k;
    }

    /* renamed from: u */
    public boolean m25482u() {
        return ((long) this.f23885u) == this.f23875k && ((long) this.f23878n) >= this.f23877m && this.f23883s >= this.f23884t;
    }

    /* renamed from: v */
    public boolean m25483v() {
        return ((long) this.f23878n) < this.f23877m || this.f23883s < this.f23884t;
    }

    public C7763b(Context context, int i9, int i10, String str, int i11) {
        this.f23871g = MicrophoneServer.S_DATA_LENGTH;
        this.f23872h = null;
        this.f23873i = null;
        this.f23874j = 16000;
        this.f23875k = 0L;
        this.f23877m = 0L;
        this.f23881q = null;
        this.f23885u = 100;
        this.f23873i = context;
        this.f23875k = 0L;
        this.f23872h = new ArrayList<>();
        this.f23877m = 0L;
        this.f23874j = i9;
        this.f23881q = str;
        this.f23885u = i11;
        this.f23871g = (i9 * 2 * i10) + MicrophoneServer.S_DATA_LENGTH;
        DebugLog.LogD("min audio seconds: " + i10 + ", max audio buf size: " + this.f23871g);
    }

    public void finalize() throws Throwable {
        m25469h();
        super.finalize();
    }
}
