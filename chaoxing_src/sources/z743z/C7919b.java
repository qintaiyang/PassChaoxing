package z743z;

import android.os.Environment;
import android.os.MemoryFile;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.AIMIC;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import p347t.C7227a;
import p90.AbstractC6632a;
import z102z.C7874g;
import z743z.C7918a;
import z743z.C7920c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7919b extends AbstractC6632a {

    /* renamed from: v */
    public static C7919b f24733v;

    /* renamed from: w */
    public static final Object f24734w = new Object();

    /* renamed from: e */
    public boolean f24739e;

    /* renamed from: g */
    public final C7920c f24741g;

    /* renamed from: h */
    public final b f24742h;

    /* renamed from: i */
    public int f24743i;

    /* renamed from: j */
    public final a f24744j;

    /* renamed from: k */
    public int f24745k;

    /* renamed from: l */
    public final int f24746l;

    /* renamed from: m */
    public final int f24747m;

    /* renamed from: n */
    public final int f24748n;

    /* renamed from: o */
    public C7918a f24749o;

    /* renamed from: p */
    public final d f24750p;

    /* renamed from: q */
    public int f24751q;

    /* renamed from: r */
    public int f24752r;

    /* renamed from: s */
    public int f24753s;

    /* renamed from: t */
    public int f24754t;

    /* renamed from: u */
    public boolean f24755u;

    /* renamed from: a */
    public final int f24735a = 49152;

    /* renamed from: b */
    public final int f24736b = 491520;

    /* renamed from: c */
    public final int f24737c = 983040;

    /* renamed from: d */
    public final Object f24738d = new Object();

    /* renamed from: f */
    public final byte[] f24740f = new byte[256];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.b$a */
    public static class a implements AIMIC.Listener {

        /* renamed from: a */
        public final HashSet<AbstractC6632a.a> f24756a;

        /* renamed from: b */
        public final HashSet<AbstractC6632a.b> f24757b;

        /* renamed from: c */
        public final Object f24758c;

        /* renamed from: d */
        public final Object f24759d;

        /* renamed from: e */
        public final int f24760e;

        /* renamed from: f */
        public final int f24761f;

        /* renamed from: g */
        public final int f24762g;

        /* renamed from: h */
        public final int f24763h;

        /* renamed from: i */
        public final C7920c f24764i;

        /* renamed from: j */
        public final int f24765j;

        /* renamed from: k */
        public boolean f24766k;

        /* renamed from: l */
        public int f24767l;

        public a() {
            this.f24756a = new HashSet<>();
            this.f24757b = new HashSet<>();
            this.f24758c = new Object();
            this.f24759d = new Object();
            this.f24760e = 32;
            this.f24761f = 4000;
            this.f24762g = 128000;
            this.f24763h = 512;
            this.f24764i = new C7920c(128000L, 512, 0L, false, true);
            this.f24765j = 1;
            this.f24766k = true;
            this.f24767l = 128000;
        }

        /* renamed from: a */
        public void m26214a() {
            HashSet<AbstractC6632a.a> hashSet = this.f24756a;
            if (hashSet != null) {
                hashSet.clear();
            }
            HashSet<AbstractC6632a.b> hashSet2 = this.f24757b;
            if (hashSet2 != null) {
                hashSet2.clear();
            }
        }

        /* renamed from: b */
        public void m26215b(int i9) {
            this.f24767l = i9 * 32;
        }

        /* renamed from: d */
        public void m26217d(AbstractC6632a.a aVar) {
            if (aVar != null) {
                synchronized (this.f24758c) {
                    this.f24756a.add(aVar);
                }
            }
        }

        /* renamed from: e */
        public void m26218e(AbstractC6632a.b bVar) {
            if (bVar != null) {
                synchronized (this.f24759d) {
                    this.f24757b.add(bVar);
                }
            }
        }

        /* renamed from: f */
        public void m26219f(AbstractC6632a.a aVar) {
            if (aVar != null) {
                synchronized (this.f24758c) {
                    this.f24756a.remove(aVar);
                }
            }
        }

        /* renamed from: g */
        public void m26220g(AbstractC6632a.b bVar) {
            if (bVar != null) {
                synchronized (this.f24759d) {
                    this.f24757b.remove(bVar);
                }
            }
        }

        /* renamed from: h */
        public boolean m26221h() {
            HashSet<AbstractC6632a.a> hashSet = this.f24756a;
            if (hashSet != null && !hashSet.isEmpty()) {
                return false;
            }
            HashSet<AbstractC6632a.b> hashSet2 = this.f24757b;
            return hashSet2 == null || hashSet2.isEmpty();
        }

        public void onRecogAudio(byte[] bArr, int i9, int i10, Object obj) {
            try {
                synchronized (this.f24759d) {
                    try {
                        boolean z9 = this.f24766k && this.f24757b.isEmpty();
                        this.f24766k = z9;
                        if (z9) {
                            long jM26246h = this.f24764i.m26246h();
                            if (i9 + jM26246h > this.f24767l) {
                                DebugLog.LogD(jM26246h + " matched max buffering len: " + this.f24767l + ", will be clean");
                                this.f24766k = false;
                                this.f24764i.m26239a();
                            } else {
                                this.f24764i.m26242d(bArr, 0, i9);
                            }
                        } else {
                            Iterator<AbstractC6632a.b> it = this.f24757b.iterator();
                            while (it.hasNext()) {
                                AbstractC6632a.b next = it.next();
                                if (!this.f24764i.m26250l()) {
                                    C7920c c7920c = this.f24764i;
                                    while (true) {
                                        C7920c.b bVarM26252n = c7920c.m26252n();
                                        if (bVarM26252n == null) {
                                            break;
                                        }
                                        next.onRecogAudio((byte[]) bVarM26252n.getKey(), ((Integer) bVarM26252n.getValue()).intValue(), 0, null);
                                        this.f24764i.m26241c(bVarM26252n);
                                        c7920c = this.f24764i;
                                    }
                                    this.f24764i.m26239a();
                                }
                                next.onRecogAudio(bArr, i9, i10, obj);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                DebugLog.LogE(th);
                m26216c(new SpeechError(th, 20999));
            }
        }

        public void onWakeupAudio(byte[] bArr, int i9, int i10, Object obj) {
            try {
                synchronized (this.f24758c) {
                    try {
                        Iterator<AbstractC6632a.a> it = this.f24756a.iterator();
                        while (it.hasNext()) {
                            it.next().onWakeupAudio(bArr, i9, i10, obj);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                m26216c(new SpeechError(th, 20999));
            }
        }

        public void onWakeupMsg(int i9, int i10, int i11, byte[] bArr, int i12, byte[] bArr2, int i13, byte[] bArr3, int i14) {
            try {
                DebugLog.LogS("onWakeupMsg enter");
                boolean z9 = true;
                if (1 == i9) {
                    synchronized (this.f24759d) {
                        if (this.f24767l <= 0) {
                            z9 = false;
                        }
                        this.f24766k = z9;
                    }
                }
                synchronized (this.f24758c) {
                    try {
                        Iterator<AbstractC6632a.a> it = this.f24756a.iterator();
                        while (it.hasNext()) {
                            it.next().onWakeupMsg(i9, i10, i11, bArr, i12, bArr2, i13, bArr3, i14);
                        }
                    } finally {
                    }
                }
                DebugLog.LogS("onWakeupMsg leave");
            } catch (Throwable th) {
                DebugLog.LogE(th);
                m26216c(new SpeechError(th, 20999));
            }
        }

        /* renamed from: c */
        public void m26216c(SpeechError speechError) {
            DebugLog.LogE(speechError);
            synchronized (this.f24758c) {
                try {
                    Iterator<AbstractC6632a.a> it = this.f24756a.iterator();
                    while (it.hasNext()) {
                        it.next().onError(speechError.getErrorCode());
                    }
                } finally {
                }
            }
            synchronized (this.f24759d) {
                try {
                    Iterator<AbstractC6632a.b> it2 = this.f24757b.iterator();
                    while (it2.hasNext()) {
                        it2.next().onError(speechError.getErrorCode());
                    }
                } finally {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.b$b */
    public class b extends Thread {

        /* renamed from: a */
        private final int f24768a;

        /* renamed from: b */
        private final int f24769b;

        /* renamed from: c */
        private final int f24770c;

        /* renamed from: d */
        private final C7920c f24771d;

        /* renamed from: e */
        private int f24772e;

        /* renamed from: f */
        private final HashMap<Integer, Integer> f24773f;

        /* renamed from: g */
        private SpeechError f24774g;

        /* renamed from: h */
        private long f24775h;

        /* renamed from: i */
        private boolean f24776i;

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0052, code lost:
        
            com.iflytek.cloud.msc.util.log.DebugLog.LogD("get a thread group has target priority");
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m26223b(int i9) {
            DebugLog.LogD("update priority enter, target priority: " + i9 + ", current priority: " + getPriority());
            if (i9 != getPriority()) {
                try {
                    LinkedList linkedList = new LinkedList();
                    ThreadGroup threadGroup = getThreadGroup();
                    while (true) {
                        if (threadGroup == null) {
                            break;
                        }
                        DebugLog.LogD("thread group name: " + threadGroup.getName());
                        try {
                            if (i9 <= threadGroup.getMaxPriority()) {
                                break;
                            }
                            threadGroup.checkAccess();
                            linkedList.addFirst(threadGroup);
                            threadGroup = threadGroup.getParent();
                        } catch (Throwable th) {
                            DebugLog.LogE("exception while improve thread group priority");
                            DebugLog.LogE(th);
                        }
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ThreadGroup threadGroup2 = (ThreadGroup) it.next();
                        if (i9 > threadGroup2.getMaxPriority()) {
                            threadGroup2.setMaxPriority(i9);
                        }
                    }
                    setPriority(i9);
                    DebugLog.LogD("set thread priority to target, after that is: " + getPriority());
                } catch (Throwable th2) {
                    DebugLog.LogE("exception while set thread priority");
                    DebugLog.LogE(th2);
                }
            }
            DebugLog.LogD("update priority leave");
        }

        /* renamed from: a */
        public SpeechError m26224a() {
            return this.f24774g;
        }

        /* renamed from: c */
        public void m26226c() {
            this.f24774g = null;
        }

        public b(String str) {
            super(str);
            this.f24768a = 1;
            this.f24769b = 16;
            this.f24770c = 1000;
            this.f24771d = C7919b.this.f24741g;
            this.f24772e = 10;
            HashMap<Integer, Integer> map = new HashMap<>();
            this.f24773f = map;
            this.f24774g = null;
            this.f24775h = System.currentTimeMillis();
            this.f24776i = true;
            map.put(0, 1);
            map.put(1, 5);
            map.put(2, 10);
        }

        /* renamed from: a */
        public void m26225a(int i9) {
            Integer num = this.f24773f.get(Integer.valueOf(i9));
            this.f24772e = num != null ? num.intValue() : this.f24772e;
            DebugLog.LogD("set priority, target aimic priority: " + i9 + ", real target priority: " + this.f24772e);
            m26223b(this.f24772e);
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x006d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x000d A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i9;
            Throwable th;
            int i10;
            int i11;
            UnsatisfiedLinkError e10;
            C7920c.b bVarM26252n;
            int iAIMICAudioWrite;
            DebugLog.LogD("aimic audio writing thread enter");
            m26223b(this.f24772e);
            int i12 = 0;
            while (true) {
                int i13 = 0;
                int iMin = 0;
                while (C7919b.this.m26212y()) {
                    try {
                        bVarM26252n = this.f24771d.m26252n();
                    } catch (UnsatisfiedLinkError e11) {
                        int i14 = i13;
                        i9 = i12;
                        e10 = e11;
                        i10 = iMin;
                        i11 = i14;
                    } catch (Throwable th2) {
                        int i15 = i13;
                        i9 = i12;
                        th = th2;
                        i10 = iMin;
                        i11 = i15;
                    }
                    if (bVarM26252n != null) {
                        i12++;
                        if (30 <= i12) {
                            try {
                                DebugLog.LogD("current buf container size in aimic thread is " + this.f24771d.m26247i());
                                i12 = 0;
                                try {
                                    iAIMICAudioWrite = AIMIC.AIMICAudioWrite(AIMIC.getHandler(), (byte[]) bVarM26252n.getKey(), 0, ((Integer) bVarM26252n.getValue()).intValue());
                                    this.f24771d.m26241c(bVarM26252n);
                                    if (iAIMICAudioWrite == 0) {
                                        DebugLog.LogE("AIMICAudioWrite error: " + iAIMICAudioWrite);
                                        C7919b.this.f24744j.m26216c(new SpeechError(iAIMICAudioWrite));
                                    }
                                } catch (UnsatisfiedLinkError e12) {
                                    i9 = i12;
                                    e10 = e12;
                                    i11 = 0;
                                    i10 = 0;
                                    DebugLog.LogE(e10);
                                    this.f24774g = new SpeechError(20021);
                                    i12 = i9;
                                    i13 = i11;
                                    iMin = i10;
                                } catch (Throwable th3) {
                                    i9 = i12;
                                    th = th3;
                                    i11 = 0;
                                    i10 = 0;
                                    DebugLog.LogE(th);
                                    this.f24774g = new SpeechError(20999);
                                    i12 = i9;
                                    i13 = i11;
                                    iMin = i10;
                                }
                            } catch (UnsatisfiedLinkError e13) {
                                e10 = e13;
                                i10 = iMin;
                                i11 = i13;
                                i9 = 0;
                                DebugLog.LogE(e10);
                                this.f24774g = new SpeechError(20021);
                                i12 = i9;
                                i13 = i11;
                                iMin = i10;
                            } catch (Throwable th4) {
                                th = th4;
                                i10 = iMin;
                                i11 = i13;
                                i9 = 0;
                                DebugLog.LogE(th);
                                this.f24774g = new SpeechError(20999);
                                i12 = i9;
                                i13 = i11;
                                iMin = i10;
                            }
                        } else {
                            iAIMICAudioWrite = AIMIC.AIMICAudioWrite(AIMIC.getHandler(), (byte[]) bVarM26252n.getKey(), 0, ((Integer) bVarM26252n.getValue()).intValue());
                            this.f24771d.m26241c(bVarM26252n);
                            if (iAIMICAudioWrite == 0) {
                            }
                        }
                    } else {
                        m26222b();
                        if (1000 <= i13) {
                            try {
                                synchronized (this) {
                                    try {
                                        if (this.f24771d.m26250l()) {
                                            DebugLog.LogD("aimic audio writing will suspend");
                                            wait();
                                            DebugLog.LogD("aimic audio writing is waked");
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                i13 = 0;
                            } catch (UnsatisfiedLinkError e14) {
                                i9 = i12;
                                e10 = e14;
                                i10 = iMin;
                                i11 = 0;
                                DebugLog.LogE(e10);
                                this.f24774g = new SpeechError(20021);
                                i12 = i9;
                                i13 = i11;
                                iMin = i10;
                            } catch (Throwable th6) {
                                i9 = i12;
                                th = th6;
                                i10 = iMin;
                                i11 = 0;
                                DebugLog.LogE(th);
                                this.f24774g = new SpeechError(20999);
                                i12 = i9;
                                i13 = i11;
                                iMin = i10;
                            }
                        } else {
                            i13++;
                            iMin = Math.min(iMin + 1, 16);
                            Thread.sleep(iMin);
                        }
                    }
                    i12 = i9;
                    i13 = i11;
                    iMin = i10;
                }
                this.f24771d.m26239a();
                DebugLog.LogD("aimic audio writing thread exited");
                return;
            }
        }

        /* renamed from: b */
        private void m26222b() {
            if (1 == C7919b.this.f24743i || 120000 < System.currentTimeMillis() - this.f24775h) {
                return;
            }
            long jM26244f = this.f24771d.m26244f();
            if (49152 < jM26244f && jM26244f + this.f24771d.m26246h() > 491520) {
                boolean z9 = this.f24776i;
                this.f24776i = !z9;
                if (z9) {
                    this.f24771d.m26243e();
                }
            }
            this.f24775h = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.b$d */
    public class d implements C7918a.c {

        /* renamed from: a */
        public int f24778a;

        /* renamed from: b */
        public final int f24779b;

        /* renamed from: c */
        public final int f24780c;

        /* renamed from: d */
        public final int f24781d;

        /* renamed from: e */
        public final C7920c f24782e;

        /* renamed from: f */
        public final C7920c f24783f;

        /* renamed from: g */
        public volatile C7920c f24784g;

        /* renamed from: h */
        public volatile C7920c f24785h;

        /* renamed from: i */
        public final String f24786i;

        /* renamed from: j */
        public Thread f24787j;

        /* renamed from: k */
        public boolean f24788k;

        /* renamed from: l */
        public boolean f24789l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: z743z.b$d$a */
        public class a extends Thread {
            public a(String str) {
                super(str);
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x014b A[Catch: all -> 0x0147, TRY_LEAVE, TryCatch #0 {all -> 0x0147, blocks: (B:65:0x0143, B:69:0x014b), top: B:77:0x0143 }] */
            /* JADX WARN: Removed duplicated region for block: B:74:0x015f  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Throwable th;
                MemoryFile memoryFile;
                RandomAccessFile randomAccessFile;
                SpeechError speechError;
                DebugLog.LogD("alsa data save thread enter");
                try {
                    memoryFile = new MemoryFile(null, 61952000);
                    try {
                        memoryFile.allowPurging(false);
                        int iIntValue = 0;
                        boolean z9 = false;
                        while (d.this.f24789l) {
                            synchronized (d.this.f24785h) {
                                while (!d.this.f24785h.m26250l()) {
                                    try {
                                        C7920c.b bVarM26252n = d.this.f24785h.m26252n();
                                        memoryFile.writeBytes((byte[]) bVarM26252n.getKey(), 0, iIntValue, ((Integer) bVarM26252n.getValue()).intValue());
                                        iIntValue += ((Integer) bVarM26252n.getValue()).intValue();
                                        d.this.f24785h.m26241c(bVarM26252n);
                                    } finally {
                                    }
                                }
                                d.this.f24785h.m26239a();
                            }
                            if (61440000 <= iIntValue) {
                                z9 = true;
                                iIntValue = 0;
                            }
                            synchronized (this) {
                                try {
                                    if (d.this.f24785h.m26250l()) {
                                        wait();
                                    }
                                } finally {
                                }
                            }
                        }
                        synchronized (d.this.f24785h) {
                            while (!d.this.f24785h.m26250l()) {
                                try {
                                    C7920c.b bVarM26252n2 = d.this.f24785h.m26252n();
                                    memoryFile.writeBytes((byte[]) bVarM26252n2.getKey(), 0, iIntValue, ((Integer) bVarM26252n2.getValue()).intValue());
                                    iIntValue += ((Integer) bVarM26252n2.getValue()).intValue();
                                    d.this.f24785h.m26241c(bVarM26252n2);
                                } finally {
                                }
                            }
                            d.this.f24785h.m26239a();
                        }
                        randomAccessFile = new RandomAccessFile(d.this.f24786i, "rw");
                        int i9 = z9 ? 61440000 - iIntValue : 0;
                        if (i9 > 0) {
                            try {
                                if (d.this.m26235e(randomAccessFile, memoryFile, iIntValue, i9)) {
                                    speechError = null;
                                } else {
                                    speechError = new SpeechError(20999);
                                    DebugLog.LogE("save last memory file data failed!");
                                }
                                if (speechError == null && !d.this.m26235e(randomAccessFile, memoryFile, 0, Math.min(61440000, iIntValue))) {
                                    speechError = new SpeechError(20999);
                                    DebugLog.LogE("save current memory file data failed!");
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                DebugLog.LogE(th);
                                DebugLog.LogE("保存文件失败！");
                                speechError = new SpeechError(th, 20999);
                                if (memoryFile != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                d.this.f24787j = null;
                                if (speechError != null) {
                                }
                                DebugLog.LogD("alsa data save thread exit");
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = null;
                        DebugLog.LogE(th);
                        DebugLog.LogE("保存文件失败！");
                        speechError = new SpeechError(th, 20999);
                        if (memoryFile != null) {
                        }
                        if (randomAccessFile != null) {
                        }
                        d.this.f24787j = null;
                        if (speechError != null) {
                        }
                        DebugLog.LogD("alsa data save thread exit");
                    }
                } catch (Throwable th4) {
                    th = th4;
                    memoryFile = null;
                    randomAccessFile = null;
                }
                if (memoryFile != null) {
                    try {
                        memoryFile.close();
                    } catch (Throwable th5) {
                        DebugLog.LogE(th5);
                        DebugLog.LogE("关闭文件异常！");
                    }
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                d.this.f24787j = null;
                if (speechError != null) {
                    C7919b.this.f24744j.m26216c(speechError);
                }
                DebugLog.LogD("alsa data save thread exit");
            }
        }

        public d() {
            this.f24778a = 0;
            this.f24779b = 49152;
            this.f24780c = 512000;
            this.f24781d = 61440000;
            C7920c c7920c = new C7920c(512000L, 49152, 0L, true, false);
            this.f24782e = c7920c;
            C7920c c7920c2 = new C7920c(512000L, 49152, 0L, true, false);
            this.f24783f = c7920c2;
            this.f24784g = c7920c;
            this.f24785h = c7920c2;
            this.f24786i = Environment.getExternalStorageDirectory().getPath() + "/aimic_alsa.pcm";
            this.f24787j = null;
            this.f24788k = false;
            this.f24789l = false;
        }

        /* renamed from: e */
        public final boolean m26235e(RandomAccessFile randomAccessFile, MemoryFile memoryFile, int i9, int i10) {
            try {
                if (randomAccessFile == null || memoryFile == null || i9 < 0 || i10 < 0) {
                    DebugLog.LogE("saveFileFromMemory error: arguments error");
                    return false;
                }
                int i11 = i10 + i9;
                byte[] bArr = new byte[65536];
                while (i11 > i9) {
                    int iMin = Math.min(65536, i11 - i9);
                    if (memoryFile.readBytes(bArr, i9, 0, iMin) != iMin) {
                        DebugLog.LogE("saveFileFromMemory error: read bytes length error!");
                        return false;
                    }
                    i9 += iMin;
                    randomAccessFile.write(bArr, 0, iMin);
                }
                return true;
            } catch (Throwable th) {
                DebugLog.LogE(th);
                return false;
            }
        }

        /* renamed from: i */
        public void m26236i() {
            this.f24789l = false;
            if (m26234d()) {
                m26232b(0, true);
            }
        }

        @Override // z743z.C7918a.c
        /* renamed from: a */
        public void mo26200a(byte[] bArr, int i9) {
            if (m26234d()) {
                m26237j(bArr, i9);
            }
            int iMo21781b = C7919b.this.mo21781b(bArr, 0, i9);
            this.f24778a = iMo21781b;
            if (iMo21781b != 0) {
                C7919b.this.f24744j.m26216c(new SpeechError(this.f24778a));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:5:0x0005, B:16:0x002a, B:11:0x0019, B:13:0x0023, B:15:0x0028, B:14:0x0026), top: B:53:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:5:0x0005, B:16:0x002a, B:11:0x0019, B:13:0x0023, B:15:0x0028, B:14:0x0026), top: B:53:0x0005 }] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m26232b(int i9, boolean z9) {
            C7920c c7920c;
            synchronized (this.f24784g) {
                if (z9) {
                    c7920c = this.f24784g;
                    this.f24784g = !c7920c.equals(this.f24783f) ? this.f24782e : this.f24783f;
                } else {
                    try {
                        if (this.f24784g.m26246h() + i9 >= 512000) {
                            c7920c = this.f24784g;
                            this.f24784g = !c7920c.equals(this.f24783f) ? this.f24782e : this.f24783f;
                        } else {
                            c7920c = null;
                        }
                    } finally {
                    }
                }
            }
            if (c7920c != null) {
                synchronized (this.f24785h) {
                    this.f24785h = c7920c;
                }
                Thread thread = this.f24787j;
                if (thread != null) {
                    synchronized (thread) {
                        try {
                            if (Thread.State.WAITING == this.f24787j.getState()) {
                                this.f24787j.notify();
                            }
                        } finally {
                        }
                    }
                }
                synchronized (this.f24784g) {
                    try {
                        if (0 != this.f24784g.m26246h()) {
                            DebugLog.LogE("Error: buffer is not null when exchanged!");
                            C7919b.this.f24744j.m26216c(new SpeechError(20999));
                        }
                    } finally {
                    }
                }
            }
        }

        /* renamed from: c */
        public void m26233c(boolean z9) {
            this.f24788k = z9;
        }

        /* renamed from: d */
        public final boolean m26234d() {
            return this.f24788k;
        }

        /* renamed from: j */
        public final void m26237j(byte[] bArr, int i9) {
            if (this.f24787j == null) {
                File file = new File(this.f24786i);
                if (file.exists()) {
                    file.delete();
                }
                this.f24782e.m26239a();
                this.f24783f.m26239a();
                this.f24784g = this.f24782e;
                this.f24785h = this.f24783f;
                this.f24789l = true;
                m26238l();
            }
            try {
                m26232b(i9, false);
                synchronized (this.f24784g) {
                    this.f24784g.m26242d(bArr, 0, i9);
                }
            } catch (Throwable th) {
                DebugLog.LogE(th);
                C7919b.this.f24744j.m26216c(new SpeechError(th, 20999));
            }
        }

        /* renamed from: l */
        public final void m26238l() {
            a aVar = new a("AlsaAudioSavingThread");
            this.f24787j = aVar;
            aVar.start();
        }
    }

    /* renamed from: r */
    public final int m26210r(byte[] bArr, int i9, int i10) {
        try {
            this.f24741g.m26242d(bArr, i9, i10);
            synchronized (this.f24742h) {
                try {
                    if (Thread.State.WAITING == this.f24742h.getState()) {
                        this.f24742h.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            SpeechError speechErrorM26224a = this.f24742h.m26224a();
            if (speechErrorM26224a == null) {
                return 0;
            }
            int errorCode = speechErrorM26224a.getErrorCode();
            this.f24742h.m26226c();
            return errorCode;
        } catch (IllegalArgumentException e10) {
            DebugLog.LogE(e10);
            return 27013;
        } catch (NullPointerException e11) {
            DebugLog.LogE(e11);
            return 27006;
        } catch (OutOfMemoryError e12) {
            DebugLog.LogE(e12);
            if (2 != this.f24743i) {
                DebugLog.LogE("write audio too soon, please wait for a second, and try again!");
                return 27014;
            }
            DebugLog.LogE("write audio too soon, current audios  in buffer will be ignored!");
            this.f24741g.m26239a();
            return 0;
        } catch (Throwable th2) {
            DebugLog.LogE("write audio too soon, please wait for a second, and try again!");
            DebugLog.LogE(th2);
            return 20999;
        }
    }

    /* renamed from: m */
    public static String m26202m() {
        String strM25999b;
        synchronized (f24734w) {
            try {
                strM25999b = C7874g.m25999b(AIMIC.AIMICGetVersion());
            } finally {
                return strM25999b;
            }
        }
        return strM25999b;
    }

    /* renamed from: u */
    public static C7919b m26206u(String str) {
        C7919b c7919b;
        DebugLog.LogD("aimic createAIMic enter");
        synchronized (f24734w) {
            try {
                if (f24733v == null) {
                    try {
                        f24733v = new C7919b(str);
                    } catch (UnsatisfiedLinkError e10) {
                        DebugLog.LogE(e10);
                    } catch (SpeechError e11) {
                        DebugLog.LogE(e11);
                    } catch (Throwable th) {
                        DebugLog.LogE(th);
                    }
                }
                c7919b = f24733v;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic createAIMic leave: " + c7919b);
        return c7919b;
    }

    /* renamed from: x */
    public static C7919b m26208x() {
        C7919b c7919b;
        DebugLog.LogD("aimic getAIMic enter");
        synchronized (f24734w) {
            c7919b = f24733v;
        }
        DebugLog.LogD("aimic getAIMic leave: " + c7919b);
        return c7919b;
    }

    /* renamed from: A */
    public final void m26209A() {
        if (this.f24749o != null) {
            DebugLog.LogD("stop audio record");
            this.f24749o.m26199m();
            this.f24750p.m26236i();
            this.f24749o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    @Override // p90.AbstractC6632a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo21780a(String str, String str2) {
        int iAIMICSetParam;
        DebugLog.LogD("aimic  setParameter enter key=" + str + ", value=" + str2);
        try {
        } catch (UnsatisfiedLinkError e10) {
            DebugLog.LogE(e10);
            iAIMICSetParam = 20021;
        } catch (Throwable th) {
            DebugLog.LogE(th);
            iAIMICSetParam = 20999;
        }
        synchronized (this.f24738d) {
            try {
                DebugLog.LogD("aimic  setParameter sync");
                if ("aimic_asr_buffer_time".equalsIgnoreCase(str)) {
                    int i9 = Integer.parseInt(str2);
                    this.f24745k = i9;
                    this.f24744j.m26215b(i9);
                } else if ("alsa_rate".equalsIgnoreCase(str)) {
                    this.f24751q = Integer.parseInt(str2);
                } else if ("alsa_card".equalsIgnoreCase(str)) {
                    this.f24752r = Integer.parseInt(str2);
                } else if ("alsa_per_size".equalsIgnoreCase(str)) {
                    this.f24753s = Integer.parseInt(str2);
                } else if ("alsa_save".equalsIgnoreCase(str)) {
                    this.f24750p.m26233c(m26211w(str2));
                } else {
                    if (!"audio_source".equalsIgnoreCase(str)) {
                        if ("buf_mode".equalsIgnoreCase(str)) {
                            int i10 = Integer.parseInt(str2);
                            this.f24743i = i10;
                            if (i10 != 1) {
                                C7920c c7920c = this.f24741g;
                                c7920c.m26240b(983040 - c7920c.m26248j());
                            } else {
                                C7920c c7920c2 = this.f24741g;
                                c7920c2.m26240b(491520 - c7920c2.m26248j());
                            }
                            if (m26212y()) {
                                DebugLog.LogD("aimic  setParameter Native");
                                iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C7874g.m26002e(str), C7874g.m26002e(str2));
                            } else {
                                iAIMICSetParam = 27008;
                            }
                        } else if ("thread_priority".equalsIgnoreCase(str)) {
                            if (m26212y()) {
                                DebugLog.LogD("aimic  setParameter Native");
                                iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C7874g.m26002e(str), C7874g.m26002e(str2));
                                this.f24742h.m26225a(Integer.parseInt(str2));
                            }
                        } else if (m26212y()) {
                            DebugLog.LogD("aimic  setParameter Native");
                            iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C7874g.m26002e(str), C7874g.m26002e(str2));
                        }
                        DebugLog.LogD("aimic  setParameter leave: " + iAIMICSetParam);
                        return iAIMICSetParam;
                    }
                    this.f24754t = Integer.parseInt(str2);
                }
                iAIMICSetParam = 0;
            } finally {
            }
        }
        DebugLog.LogD("aimic  setParameter leave: " + iAIMICSetParam);
        return iAIMICSetParam;
    }

    @Override // p90.AbstractC6632a
    /* renamed from: b */
    public int mo21781b(byte[] bArr, int i9, int i10) {
        int iM26210r;
        synchronized (this.f24738d) {
            try {
                if (m26212y()) {
                    iM26210r = m26210r(bArr, i9, i10);
                } else {
                    DebugLog.LogE("write audio while not init!");
                    iM26210r = 27008;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iM26210r;
    }

    @Override // p90.AbstractC6632a
    /* renamed from: d */
    public void mo21782d() {
        DebugLog.LogD("aimic destroy enter");
        synchronized (this.f24738d) {
            try {
                this.f24739e = false;
                a aVar = this.f24744j;
                if (aVar != null) {
                    aVar.m26214a();
                }
                C7918a c7918a = this.f24749o;
                if (c7918a != null) {
                    c7918a.m26199m();
                    this.f24749o.m26192d();
                    this.f24749o = null;
                }
            } finally {
            }
        }
        synchronized (this.f24742h) {
            try {
                if (this.f24742h.isAlive()) {
                    this.f24742h.notify();
                }
            } finally {
            }
        }
        synchronized (f24734w) {
            try {
                if (f24733v != null) {
                    try {
                        AIMIC.AIMICDestroy(AIMIC.getHandler());
                    } catch (Throwable th) {
                        DebugLog.LogE(th);
                    }
                    f24733v = null;
                }
            } finally {
            }
        }
        System.gc();
        DebugLog.LogD("aimic destroy leave");
    }

    @Override // p90.AbstractC6632a
    /* renamed from: e */
    public void mo21783e(AbstractC6632a.a aVar) {
        DebugLog.LogD("aimic  registerListener enter: " + aVar);
        synchronized (this.f24738d) {
            this.f24744j.m26217d(aVar);
        }
        DebugLog.LogD("aimic  setParameter leave");
    }

    @Override // p90.AbstractC6632a
    /* renamed from: f */
    public void mo21784f(AbstractC6632a.b bVar) {
        DebugLog.LogD("aimic  registerListener enter: " + bVar);
        synchronized (this.f24738d) {
            this.f24744j.m26218e(bVar);
        }
        DebugLog.LogD("aimic  registerListener leave");
    }

    @Override // p90.AbstractC6632a
    /* renamed from: g */
    public void mo21785g(boolean z9, int i9) {
        C7918a c7918a;
        synchronized (this.f24738d) {
            try {
                DebugLog.setShowLog(z9);
                DebugLog.setLogLevel(DebugLog.z895z.values()[i9]);
                AIMIC.AIMICDebugLog(z9, i9);
                c7918a = this.f24749o;
            } finally {
            }
            if (c7918a != null) {
                c7918a.m26193e(z9 && DebugLog.z895z.b.ordinal() >= i9);
            }
        }
    }

    @Override // p90.AbstractC6632a
    /* renamed from: h */
    public String mo21786h(String str) {
        int iAIMICGetParam;
        String strM25999b;
        DebugLog.LogD("aimic  getParameter enter");
        byte[] bArr = this.f24740f;
        synchronized (this.f24738d) {
            try {
                if (m26212y()) {
                    try {
                        iAIMICGetParam = AIMIC.AIMICGetParam(AIMIC.getHandler(), C7874g.m26002e(str), bArr);
                    } catch (Throwable th) {
                        DebugLog.LogE(th);
                    }
                    if (iAIMICGetParam == 0) {
                        strM25999b = C7874g.m25999b(bArr);
                    } else {
                        DebugLog.LogE("get parameter error: " + iAIMICGetParam);
                        strM25999b = null;
                    }
                } else {
                    strM25999b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic  getParameter leave: " + strM25999b);
        return strM25999b;
    }

    @Override // p90.AbstractC6632a
    /* renamed from: j */
    public void mo21787j(AbstractC6632a.a aVar) {
        DebugLog.LogD("aimic  unregisterListener enter: " + aVar);
        synchronized (this.f24738d) {
            try {
                this.f24744j.m26219f(aVar);
                if (this.f24744j.m26221h()) {
                    mo21791p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("aimic  unregisterListener leave");
    }

    @Override // p90.AbstractC6632a
    /* renamed from: k */
    public void mo21788k(AbstractC6632a.b bVar) {
        DebugLog.LogD("aimic  unregisterListener enter: " + bVar);
        synchronized (this.f24738d) {
            try {
                this.f24744j.m26220g(bVar);
                if (this.f24744j.m26221h()) {
                    mo21791p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("aimic  unregisterListener leave");
    }

    @Override // p90.AbstractC6632a
    /* renamed from: n */
    public int mo21789n() {
        int errorCode;
        DebugLog.LogD("aimic  reset enter");
        synchronized (this.f24738d) {
            try {
                try {
                    try {
                        errorCode = m26212y() ? AIMIC.AIMICResetEng(AIMIC.getHandler()) : 27008;
                    } finally {
                        DebugLog.LogD("aimic  reset leave: " + errorCode);
                        return errorCode;
                    }
                } catch (SpeechError e10) {
                    DebugLog.LogE(e10);
                    errorCode = e10.getErrorCode();
                } catch (UnsatisfiedLinkError e11) {
                    DebugLog.LogE(e11);
                    errorCode = 20021;
                }
            } catch (Throwable th) {
            }
        }
        DebugLog.LogD("aimic  reset leave: " + errorCode);
        return errorCode;
    }

    @Override // p90.AbstractC6632a
    /* renamed from: o */
    public int mo21790o() {
        int iM26213z;
        DebugLog.LogD("aimic  startListening enter");
        synchronized (this.f24738d) {
            try {
                if (!this.f24755u) {
                    DebugLog.LogD("aimic  startListening clear old datas.");
                    this.f24741g.m26239a();
                }
                if (m26212y()) {
                    int i9 = this.f24754t;
                    if (-3 == i9) {
                        iM26213z = m26213z();
                    } else if (-1 != i9) {
                        DebugLog.LogE("startListening failed, invalid audio source: " + this.f24754t);
                        iM26213z = 27012;
                    } else if (this.f24749o != null) {
                        DebugLog.LogE("startListening failed, current internal recorder is not stoped!");
                        iM26213z = 27014;
                    } else {
                        iM26213z = 0;
                    }
                } else {
                    iM26213z = 27008;
                }
                this.f24755u = iM26213z == 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("aimic  startListening leave: " + iM26213z);
        return iM26213z;
    }

    @Override // p90.AbstractC6632a
    /* renamed from: p */
    public void mo21791p() {
        DebugLog.LogD("aimic  stopListening enter");
        synchronized (this.f24738d) {
            try {
                a aVar = this.f24744j;
                if (aVar == null || aVar.m26221h()) {
                    DebugLog.LogD("AIMic Listener is empty, audio recorder will stop recording.");
                    m26209A();
                    this.f24755u = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("aimic  stopListening leave");
    }

    /* renamed from: w */
    public final boolean m26211w(String str) {
        if (str != null) {
            return str.equals(C7227a.f22670j) || str.equals("1");
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m26212y() {
        return this.f24739e;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [z743z.b$c] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public C7919b(String str) throws Throwable {
        int iIndexOf;
        int iAIMICNew = 0;
        this.f24739e = false;
        C7920c c7920c = new C7920c(491520L, 49152, 245760L, false, false);
        this.f24741g = c7920c;
        b bVar = new b("AIMicAudioWritingThread");
        this.f24742h = bVar;
        this.f24743i = 2;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        a aVar = new a();
        this.f24744j = aVar;
        this.f24745k = 4000;
        this.f24746l = 16000;
        this.f24747m = 2;
        this.f24748n = 1536;
        this.f24749o = null;
        this.f24750p = new d();
        this.f24751q = 16000;
        this.f24752r = 2;
        this.f24753s = 1536;
        this.f24754t = -3;
        this.f24755u = false;
        DebugLog.LogD("aimic constructor enter: " + str);
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
        }
        if (!AIMIC.isLoaded()) {
            if (str != null && (iIndexOf = str.indexOf("lib_name")) >= 0 && iIndexOf < str.length()) {
                int iIndexOf2 = str.indexOf(44, iIndexOf);
                iIndexOf2 = iIndexOf2 < 0 ? str.length() : iIndexOf2;
                String strSubstring = str.substring(str.indexOf(61, iIndexOf) + 1, iIndexOf2);
                stringBuffer.delete(iIndexOf, iIndexOf2);
                str2 = strSubstring;
            }
            AIMIC.loadLibrary(str2);
        }
        if (!AIMIC.isValid() && (iAIMICNew = AIMIC.AIMICNew(C7874g.m26002e(stringBuffer.toString()), aVar)) != 0) {
            DebugLog.LogE("AIMICNew return error: " + iAIMICNew);
            AIMIC.AIMICDestroy(AIMIC.getHandler());
        }
        if (iAIMICNew == 0) {
            this.f24739e = true;
            bVar.start();
            int i9 = this.f24743i;
            if (i9 == 0 || 2 == i9) {
                c7920c.m26240b(491520L);
            }
            DebugLog.LogD("aimic constructor leave: " + iAIMICNew);
            return;
        }
        throw new SpeechError(iAIMICNew);
    }

    /* renamed from: l */
    public static int m26201l() {
        try {
            return AIMIC.AIMICGetChannel();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return -1;
        }
    }

    /* renamed from: z */
    public final int m26213z() {
        boolean z9;
        if (m26212y()) {
            C7918a c7918aM26190h = C7918a.m26190h();
            this.f24749o = c7918aM26190h;
            if (c7918aM26190h == null || c7918aM26190h.m26194f() != this.f24752r || this.f24749o.m26197k() != this.f24751q || this.f24749o.m26196j() != this.f24753s) {
                C7918a c7918a = this.f24749o;
                if (c7918a != null) {
                    c7918a.m26199m();
                    this.f24749o.m26192d();
                    this.f24749o = null;
                }
                DebugLog.LogD("create new audio recorder");
                this.f24749o = C7918a.m26188c(this.f24752r, this.f24751q, this.f24753s);
            }
            C7918a c7918a2 = this.f24749o;
            if (c7918a2 != null) {
                if (c7918a2.m26198l() && !this.f24750p.equals(this.f24749o.m26195i())) {
                    DebugLog.LogD("Current record listener is not this, recorder will be stoped.");
                    this.f24749o.m26199m();
                }
                C7918a c7918a3 = this.f24749o;
                if (DebugLog.getShowLog() && DebugLog.z895z.b.ordinal() >= DebugLog.getLogLevel().ordinal()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                c7918a3.m26193e(z9);
                if (!this.f24749o.m26198l()) {
                    DebugLog.LogD("start audio recording.");
                    return this.f24749o.m26191a(this.f24750p);
                }
                DebugLog.LogD("audio recorder is recording.");
                return 0;
            }
            return 27005;
        }
        return 27008;
    }
}
