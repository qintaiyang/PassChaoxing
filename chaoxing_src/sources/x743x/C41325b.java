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
public class C41325b {

    /* renamed from: g */
    public int f150119g;

    /* renamed from: h */
    public ArrayList<a> f150120h;

    /* renamed from: i */
    public Context f150121i;

    /* renamed from: j */
    public int f150122j;

    /* renamed from: k */
    public volatile long f150123k;

    /* renamed from: m */
    public volatile long f150125m;

    /* renamed from: q */
    public String f150129q;

    /* renamed from: u */
    public int f150133u;

    /* renamed from: a */
    public final int f150113a = 2;

    /* renamed from: b */
    public final int f150114b = 1;

    /* renamed from: c */
    public final int f150115c = 16000;

    /* renamed from: d */
    public final int f150116d = 60;

    /* renamed from: e */
    public final int f150117e = 500;

    /* renamed from: f */
    public final int f150118f = MicrophoneServer.S_DATA_LENGTH;

    /* renamed from: l */
    public MemoryFile f150124l = null;

    /* renamed from: n */
    public volatile int f150126n = 0;

    /* renamed from: o */
    public a f150127o = null;

    /* renamed from: p */
    public String f150128p = "";

    /* renamed from: r */
    public byte[] f150130r = null;

    /* renamed from: s */
    public int f150131s = 0;

    /* renamed from: t */
    public int f150132t = 0;

    /* renamed from: v */
    public final float f150134v = 0.95f;

    /* renamed from: w */
    public boolean f150135w = true;

    /* renamed from: x */
    public int f150136x = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.b$a */
    public class a {

        /* renamed from: a */
        public long f150137a;

        /* renamed from: b */
        public long f150138b;

        /* renamed from: c */
        public int f150139c;

        /* renamed from: d */
        public int f150140d;

        public a(long j11, long j12, int i11, int i12) {
            this.f150137a = j11;
            this.f150138b = j12;
            this.f150139c = i11;
            this.f150140d = i12;
        }
    }

    /* renamed from: a */
    public void m167224a() throws IOException {
        this.f150126n = 0;
        this.f150127o = null;
        if (this.f150120h.size() > 0) {
            this.f150127o = this.f150120h.get(0);
        }
    }

    /* renamed from: f */
    public boolean m167229f(int i11) {
        return ((long) i11) <= ((this.f150125m - ((long) this.f150126n)) + ((long) this.f150132t)) - ((long) this.f150131s);
    }

    /* renamed from: b */
    public void m167225b(AudioTrack audioTrack, int i11) throws IOException {
        if (this.f150131s >= this.f150132t) {
            m167232i(i11);
        }
        int i12 = i11 * 2;
        int i13 = this.f150132t;
        int i14 = this.f150131s;
        int i15 = i13 - i14;
        if (i12 <= i15) {
            i15 = i11;
        }
        audioTrack.write(this.f150130r, i14, i15);
        this.f150131s += i15;
        if (m167244u() && m167237n()) {
            m167233j(audioTrack, i11);
        }
    }

    /* renamed from: c */
    public void m167226c(ArrayList<byte[]> arrayList, int i11, int i12, int i13) throws IOException {
        DebugLog.LogI("buffer percent = " + i11 + ", beg=" + i12 + ", end=" + i13);
        a aVar = new a(this.f150125m, this.f150125m, i12, i13);
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            m167228e(arrayList.get(i14));
        }
        aVar.f150138b = this.f150125m;
        this.f150123k = i11;
        synchronized (this.f150120h) {
            this.f150120h.add(aVar);
        }
        DebugLog.LogI("allSize = " + this.f150125m + " maxSize=" + this.f150119g);
    }

    /* renamed from: d */
    public void m167227d(boolean z11) {
        this.f150135w = z11;
    }

    /* renamed from: e */
    public final void m167228e(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.f150124l == null) {
            this.f150128p = m167234k();
            MemoryFile memoryFile = new MemoryFile(this.f150128p, this.f150119g);
            this.f150124l = memoryFile;
            memoryFile.allowPurging(false);
        }
        this.f150124l.writeBytes(bArr, 0, (int) this.f150125m, bArr.length);
        this.f150125m += bArr.length;
    }

    /* renamed from: g */
    public boolean m167230g(String str) {
        DebugLog.LogD("save to local: format = " + str + " totalSize = " + this.f150125m + " maxSize=" + this.f150119g);
        if (FileUtil.saveFile(this.f150124l, this.f150125m, this.f150129q)) {
            return FileUtil.formatPcm(str, this.f150129q, m167241r());
        }
        return false;
    }

    /* renamed from: h */
    public void m167231h() {
        DebugLog.LogD("deleteFile");
        try {
            MemoryFile memoryFile = this.f150124l;
            if (memoryFile != null) {
                memoryFile.close();
                this.f150124l = null;
            }
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
    }

    /* renamed from: i */
    public final void m167232i(int i11) throws IOException {
        if (this.f150130r == null) {
            this.f150130r = new byte[i11 * 10];
        }
        int length = this.f150130r.length;
        int i12 = (int) (this.f150125m - this.f150126n);
        if (i12 < length) {
            length = i12;
        }
        this.f150124l.readBytes(this.f150130r, this.f150126n, 0, length);
        this.f150126n += length;
        this.f150131s = 0;
        this.f150132t = length;
        DebugLog.LogD("readAudio leave, dataSize=" + length + ", bufLen=" + i12);
    }

    /* renamed from: j */
    public void m167233j(AudioTrack audioTrack, int i11) {
        long j11 = this.f150125m;
        long j12 = this.f150136x;
        if (j11 < j12) {
            int i12 = (int) (j12 - this.f150125m);
            DebugLog.LogI("mBuffer.writeTrack writeTrackBlankBlock size: " + i12);
            audioTrack.write(new byte[i12], 0, i12);
        }
    }

    /* renamed from: k */
    public final String m167234k() {
        return FileUtil.getUserPath(this.f150121i) + System.currentTimeMillis() + "tts.pcm";
    }

    /* renamed from: l */
    public boolean m167235l(int i11) {
        if (this.f150123k > this.f150133u * 0.95f) {
            return true;
        }
        return this.f150125m / 32 >= ((long) i11) && 0 < this.f150125m;
    }

    /* renamed from: m */
    public void m167236m(int i11) {
        this.f150136x = i11;
    }

    /* renamed from: n */
    public boolean m167237n() {
        return this.f150135w;
    }

    /* renamed from: o */
    public int m167238o() {
        MemoryFile memoryFile = this.f150124l;
        if (memoryFile != null) {
            return memoryFile.length();
        }
        return 0;
    }

    /* renamed from: p */
    public a m167239p() {
        if (this.f150127o == null) {
            return null;
        }
        long j11 = this.f150126n - (this.f150132t - this.f150131s);
        a aVar = this.f150127o;
        if (j11 >= aVar.f150137a && j11 <= aVar.f150138b) {
            return aVar;
        }
        synchronized (this.f150120h) {
            try {
                Iterator<a> it = this.f150120h.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    this.f150127o = next;
                    if (j11 >= next.f150137a && j11 <= next.f150138b) {
                        return next;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: q */
    public int m167240q() {
        if (this.f150125m <= 0) {
            return 0;
        }
        return (int) (((this.f150126n - (this.f150132t - this.f150131s)) * this.f150123k) / this.f150125m);
    }

    /* renamed from: r */
    public int m167241r() {
        return this.f150122j;
    }

    /* renamed from: s */
    public long m167242s() {
        return this.f150125m;
    }

    /* renamed from: t */
    public boolean m167243t() {
        return ((long) this.f150133u) == this.f150123k;
    }

    /* renamed from: u */
    public boolean m167244u() {
        return ((long) this.f150133u) == this.f150123k && ((long) this.f150126n) >= this.f150125m && this.f150131s >= this.f150132t;
    }

    /* renamed from: v */
    public boolean m167245v() {
        return ((long) this.f150126n) < this.f150125m || this.f150131s < this.f150132t;
    }

    public C41325b(Context context, int i11, int i12, String str, int i13) {
        this.f150119g = MicrophoneServer.S_DATA_LENGTH;
        this.f150120h = null;
        this.f150121i = null;
        this.f150122j = 16000;
        this.f150123k = 0L;
        this.f150125m = 0L;
        this.f150129q = null;
        this.f150133u = 100;
        this.f150121i = context;
        this.f150123k = 0L;
        this.f150120h = new ArrayList<>();
        this.f150125m = 0L;
        this.f150122j = i11;
        this.f150129q = str;
        this.f150133u = i13;
        this.f150119g = (i11 * 2 * i12) + MicrophoneServer.S_DATA_LENGTH;
        DebugLog.LogD("min audio seconds: " + i12 + ", max audio buf size: " + this.f150119g);
    }

    public void finalize() throws Throwable {
        m167231h();
        super.finalize();
    }
}
