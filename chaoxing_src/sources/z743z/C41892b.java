package z743z;

import android.os.Environment;
import android.os.MemoryFile;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.AIMIC;
import com.nostra13.universalimageloader.utils.IoUtils;
import com.panoramagl.enumerations.PLCameraParameterType;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import p90.AbstractC38963a;
import p951t.C40111a;
import z102z.C41834g;
import z743z.C41891a;
import z743z.C41893c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41892b extends AbstractC38963a {

    /* renamed from: v */
    public static C41892b f152025v;

    /* renamed from: w */
    public static final Object f152026w = new Object();

    /* renamed from: e */
    public boolean f152031e;

    /* renamed from: g */
    public final C41893c f152033g;

    /* renamed from: h */
    public final b f152034h;

    /* renamed from: i */
    public int f152035i;

    /* renamed from: j */
    public final a f152036j;

    /* renamed from: k */
    public int f152037k;

    /* renamed from: l */
    public final int f152038l;

    /* renamed from: m */
    public final int f152039m;

    /* renamed from: n */
    public final int f152040n;

    /* renamed from: o */
    public C41891a f152041o;

    /* renamed from: p */
    public final d f152042p;

    /* renamed from: q */
    public int f152043q;

    /* renamed from: r */
    public int f152044r;

    /* renamed from: s */
    public int f152045s;

    /* renamed from: t */
    public int f152046t;

    /* renamed from: u */
    public boolean f152047u;

    /* renamed from: a */
    public final int f152027a = 49152;

    /* renamed from: b */
    public final int f152028b = 491520;

    /* renamed from: c */
    public final int f152029c = 983040;

    /* renamed from: d */
    public final Object f152030d = new Object();

    /* renamed from: f */
    public final byte[] f152032f = new byte[256];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.b$a */
    public static class a implements AIMIC.Listener {

        /* renamed from: a */
        public final HashSet<AbstractC38963a.a> f152048a;

        /* renamed from: b */
        public final HashSet<AbstractC38963a.b> f152049b;

        /* renamed from: c */
        public final Object f152050c;

        /* renamed from: d */
        public final Object f152051d;

        /* renamed from: e */
        public final int f152052e;

        /* renamed from: f */
        public final int f152053f;

        /* renamed from: g */
        public final int f152054g;

        /* renamed from: h */
        public final int f152055h;

        /* renamed from: i */
        public final C41893c f152056i;

        /* renamed from: j */
        public final int f152057j;

        /* renamed from: k */
        public boolean f152058k;

        /* renamed from: l */
        public int f152059l;

        public a() {
            this.f152048a = new HashSet<>();
            this.f152049b = new HashSet<>();
            this.f152050c = new Object();
            this.f152051d = new Object();
            this.f152052e = 32;
            this.f152053f = 4000;
            this.f152054g = 128000;
            this.f152055h = 512;
            this.f152056i = new C41893c(128000L, 512, 0L, false, true);
            this.f152057j = 1;
            this.f152058k = true;
            this.f152059l = 128000;
        }

        /* renamed from: a */
        public void m169377a() {
            HashSet<AbstractC38963a.a> hashSet = this.f152048a;
            if (hashSet != null) {
                hashSet.clear();
            }
            HashSet<AbstractC38963a.b> hashSet2 = this.f152049b;
            if (hashSet2 != null) {
                hashSet2.clear();
            }
        }

        /* renamed from: b */
        public void m169378b(int i11) {
            this.f152059l = i11 * 32;
        }

        /* renamed from: d */
        public void m169380d(AbstractC38963a.a aVar) {
            if (aVar != null) {
                synchronized (this.f152050c) {
                    this.f152048a.add(aVar);
                }
            }
        }

        /* renamed from: e */
        public void m169381e(AbstractC38963a.b bVar) {
            if (bVar != null) {
                synchronized (this.f152051d) {
                    this.f152049b.add(bVar);
                }
            }
        }

        /* renamed from: f */
        public void m169382f(AbstractC38963a.a aVar) {
            if (aVar != null) {
                synchronized (this.f152050c) {
                    this.f152048a.remove(aVar);
                }
            }
        }

        /* renamed from: g */
        public void m169383g(AbstractC38963a.b bVar) {
            if (bVar != null) {
                synchronized (this.f152051d) {
                    this.f152049b.remove(bVar);
                }
            }
        }

        /* renamed from: h */
        public boolean m169384h() {
            HashSet<AbstractC38963a.a> hashSet = this.f152048a;
            if (hashSet != null && !hashSet.isEmpty()) {
                return false;
            }
            HashSet<AbstractC38963a.b> hashSet2 = this.f152049b;
            return hashSet2 == null || hashSet2.isEmpty();
        }

        @Override // com.iflytek.msc.AIMIC.Listener
        public void onRecogAudio(byte[] bArr, int i11, int i12, Object obj) {
            try {
                synchronized (this.f152051d) {
                    try {
                        boolean z11 = this.f152058k && this.f152049b.isEmpty();
                        this.f152058k = z11;
                        if (z11) {
                            long jM169409h = this.f152056i.m169409h();
                            if (i11 + jM169409h > this.f152059l) {
                                DebugLog.LogD(jM169409h + " matched max buffering len: " + this.f152059l + ", will be clean");
                                this.f152058k = false;
                                this.f152056i.m169402a();
                            } else {
                                this.f152056i.m169405d(bArr, 0, i11);
                            }
                        } else {
                            Iterator<AbstractC38963a.b> it = this.f152049b.iterator();
                            while (it.hasNext()) {
                                AbstractC38963a.b next = it.next();
                                if (!this.f152056i.m169413l()) {
                                    C41893c c41893c = this.f152056i;
                                    while (true) {
                                        C41893c.b bVarM169415n = c41893c.m169415n();
                                        if (bVarM169415n == null) {
                                            break;
                                        }
                                        next.onRecogAudio((byte[]) bVarM169415n.getKey(), ((Integer) bVarM169415n.getValue()).intValue(), 0, null);
                                        this.f152056i.m169404c(bVarM169415n);
                                        c41893c = this.f152056i;
                                    }
                                    this.f152056i.m169402a();
                                }
                                next.onRecogAudio(bArr, i11, i12, obj);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
                m169379c(new SpeechError(th2, ErrorCode.ERROR_UNKNOWN));
            }
        }

        @Override // com.iflytek.msc.AIMIC.Listener
        public void onWakeupAudio(byte[] bArr, int i11, int i12, Object obj) {
            try {
                synchronized (this.f152050c) {
                    try {
                        Iterator<AbstractC38963a.a> it = this.f152048a.iterator();
                        while (it.hasNext()) {
                            it.next().onWakeupAudio(bArr, i11, i12, obj);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                m169379c(new SpeechError(th2, ErrorCode.ERROR_UNKNOWN));
            }
        }

        @Override // com.iflytek.msc.AIMIC.Listener
        public void onWakeupMsg(int i11, int i12, int i13, byte[] bArr, int i14, byte[] bArr2, int i15, byte[] bArr3, int i16) {
            try {
                DebugLog.LogS("onWakeupMsg enter");
                boolean z11 = true;
                if (1 == i11) {
                    synchronized (this.f152051d) {
                        if (this.f152059l <= 0) {
                            z11 = false;
                        }
                        this.f152058k = z11;
                    }
                }
                synchronized (this.f152050c) {
                    try {
                        Iterator<AbstractC38963a.a> it = this.f152048a.iterator();
                        while (it.hasNext()) {
                            it.next().onWakeupMsg(i11, i12, i13, bArr, i14, bArr2, i15, bArr3, i16);
                        }
                    } finally {
                    }
                }
                DebugLog.LogS("onWakeupMsg leave");
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
                m169379c(new SpeechError(th2, ErrorCode.ERROR_UNKNOWN));
            }
        }

        /* renamed from: c */
        public void m169379c(SpeechError speechError) {
            DebugLog.LogE(speechError);
            synchronized (this.f152050c) {
                try {
                    Iterator<AbstractC38963a.a> it = this.f152048a.iterator();
                    while (it.hasNext()) {
                        it.next().onError(speechError.getErrorCode());
                    }
                } finally {
                }
            }
            synchronized (this.f152051d) {
                try {
                    Iterator<AbstractC38963a.b> it2 = this.f152049b.iterator();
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
        private final int f152060a;

        /* renamed from: b */
        private final int f152061b;

        /* renamed from: c */
        private final int f152062c;

        /* renamed from: d */
        private final C41893c f152063d;

        /* renamed from: e */
        private int f152064e;

        /* renamed from: f */
        private final HashMap<Integer, Integer> f152065f;

        /* renamed from: g */
        private SpeechError f152066g;

        /* renamed from: h */
        private long f152067h;

        /* renamed from: i */
        private boolean f152068i;

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0052, code lost:
        
            com.iflytek.cloud.msc.util.log.DebugLog.LogD("get a thread group has target priority");
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m169386b(int i11) {
            DebugLog.LogD("update priority enter, target priority: " + i11 + ", current priority: " + getPriority());
            if (i11 != getPriority()) {
                try {
                    LinkedList linkedList = new LinkedList();
                    ThreadGroup threadGroup = getThreadGroup();
                    while (true) {
                        if (threadGroup == null) {
                            break;
                        }
                        DebugLog.LogD("thread group name: " + threadGroup.getName());
                        try {
                            if (i11 <= threadGroup.getMaxPriority()) {
                                break;
                            }
                            threadGroup.checkAccess();
                            linkedList.addFirst(threadGroup);
                            threadGroup = threadGroup.getParent();
                        } catch (Throwable th2) {
                            DebugLog.LogE("exception while improve thread group priority");
                            DebugLog.LogE(th2);
                        }
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ThreadGroup threadGroup2 = (ThreadGroup) it.next();
                        if (i11 > threadGroup2.getMaxPriority()) {
                            threadGroup2.setMaxPriority(i11);
                        }
                    }
                    setPriority(i11);
                    DebugLog.LogD("set thread priority to target, after that is: " + getPriority());
                } catch (Throwable th3) {
                    DebugLog.LogE("exception while set thread priority");
                    DebugLog.LogE(th3);
                }
            }
            DebugLog.LogD("update priority leave");
        }

        /* renamed from: a */
        public SpeechError m169387a() {
            return this.f152066g;
        }

        /* renamed from: c */
        public void m169389c() {
            this.f152066g = null;
        }

        public b(String str) {
            super(str);
            this.f152060a = 1;
            this.f152061b = 16;
            this.f152062c = 1000;
            this.f152063d = C41892b.this.f152033g;
            this.f152064e = 10;
            HashMap<Integer, Integer> map = new HashMap<>();
            this.f152065f = map;
            this.f152066g = null;
            this.f152067h = System.currentTimeMillis();
            this.f152068i = true;
            map.put(0, 1);
            map.put(1, 5);
            map.put(2, 10);
        }

        /* renamed from: a */
        public void m169388a(int i11) {
            Integer num = this.f152065f.get(Integer.valueOf(i11));
            this.f152064e = num != null ? num.intValue() : this.f152064e;
            DebugLog.LogD("set priority, target aimic priority: " + i11 + ", real target priority: " + this.f152064e);
            m169386b(this.f152064e);
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x006d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x000d A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i11;
            Throwable th2;
            int i12;
            int i13;
            UnsatisfiedLinkError e11;
            C41893c.b bVarM169415n;
            int iAIMICAudioWrite;
            DebugLog.LogD("aimic audio writing thread enter");
            m169386b(this.f152064e);
            int i14 = 0;
            while (true) {
                int i15 = 0;
                int iMin = 0;
                while (C41892b.this.m169375y()) {
                    try {
                        bVarM169415n = this.f152063d.m169415n();
                    } catch (UnsatisfiedLinkError e12) {
                        int i16 = i15;
                        i11 = i14;
                        e11 = e12;
                        i12 = iMin;
                        i13 = i16;
                    } catch (Throwable th3) {
                        int i17 = i15;
                        i11 = i14;
                        th2 = th3;
                        i12 = iMin;
                        i13 = i17;
                    }
                    if (bVarM169415n != null) {
                        i14++;
                        if (30 <= i14) {
                            try {
                                DebugLog.LogD("current buf container size in aimic thread is " + this.f152063d.m169410i());
                                i14 = 0;
                                try {
                                    iAIMICAudioWrite = AIMIC.AIMICAudioWrite(AIMIC.getHandler(), (byte[]) bVarM169415n.getKey(), 0, ((Integer) bVarM169415n.getValue()).intValue());
                                    this.f152063d.m169404c(bVarM169415n);
                                    if (iAIMICAudioWrite == 0) {
                                        DebugLog.LogE("AIMICAudioWrite error: " + iAIMICAudioWrite);
                                        C41892b.this.f152036j.m169379c(new SpeechError(iAIMICAudioWrite));
                                    }
                                } catch (UnsatisfiedLinkError e13) {
                                    i11 = i14;
                                    e11 = e13;
                                    i13 = 0;
                                    i12 = 0;
                                    DebugLog.LogE(e11);
                                    this.f152066g = new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
                                    i14 = i11;
                                    i15 = i13;
                                    iMin = i12;
                                } catch (Throwable th4) {
                                    i11 = i14;
                                    th2 = th4;
                                    i13 = 0;
                                    i12 = 0;
                                    DebugLog.LogE(th2);
                                    this.f152066g = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                                    i14 = i11;
                                    i15 = i13;
                                    iMin = i12;
                                }
                            } catch (UnsatisfiedLinkError e14) {
                                e11 = e14;
                                i12 = iMin;
                                i13 = i15;
                                i11 = 0;
                                DebugLog.LogE(e11);
                                this.f152066g = new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
                                i14 = i11;
                                i15 = i13;
                                iMin = i12;
                            } catch (Throwable th5) {
                                th2 = th5;
                                i12 = iMin;
                                i13 = i15;
                                i11 = 0;
                                DebugLog.LogE(th2);
                                this.f152066g = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                                i14 = i11;
                                i15 = i13;
                                iMin = i12;
                            }
                        } else {
                            iAIMICAudioWrite = AIMIC.AIMICAudioWrite(AIMIC.getHandler(), (byte[]) bVarM169415n.getKey(), 0, ((Integer) bVarM169415n.getValue()).intValue());
                            this.f152063d.m169404c(bVarM169415n);
                            if (iAIMICAudioWrite == 0) {
                            }
                        }
                    } else {
                        m169385b();
                        if (1000 <= i15) {
                            try {
                                synchronized (this) {
                                    try {
                                        if (this.f152063d.m169413l()) {
                                            DebugLog.LogD("aimic audio writing will suspend");
                                            wait();
                                            DebugLog.LogD("aimic audio writing is waked");
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                                i15 = 0;
                            } catch (UnsatisfiedLinkError e15) {
                                i11 = i14;
                                e11 = e15;
                                i12 = iMin;
                                i13 = 0;
                                DebugLog.LogE(e11);
                                this.f152066g = new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
                                i14 = i11;
                                i15 = i13;
                                iMin = i12;
                            } catch (Throwable th7) {
                                i11 = i14;
                                th2 = th7;
                                i12 = iMin;
                                i13 = 0;
                                DebugLog.LogE(th2);
                                this.f152066g = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                                i14 = i11;
                                i15 = i13;
                                iMin = i12;
                            }
                        } else {
                            i15++;
                            iMin = Math.min(iMin + 1, 16);
                            Thread.sleep(iMin);
                        }
                    }
                    i14 = i11;
                    i15 = i13;
                    iMin = i12;
                }
                this.f152063d.m169402a();
                DebugLog.LogD("aimic audio writing thread exited");
                return;
            }
        }

        /* renamed from: b */
        private void m169385b() {
            if (1 == C41892b.this.f152035i || 120000 < System.currentTimeMillis() - this.f152067h) {
                return;
            }
            long jM169407f = this.f152063d.m169407f();
            if (49152 < jM169407f && jM169407f + this.f152063d.m169409h() > 491520) {
                boolean z11 = this.f152068i;
                this.f152068i = !z11;
                if (z11) {
                    this.f152063d.m169406e();
                }
            }
            this.f152067h = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.b$d */
    public class d implements C41891a.c {

        /* renamed from: a */
        public int f152070a;

        /* renamed from: b */
        public final int f152071b;

        /* renamed from: c */
        public final int f152072c;

        /* renamed from: d */
        public final int f152073d;

        /* renamed from: e */
        public final C41893c f152074e;

        /* renamed from: f */
        public final C41893c f152075f;

        /* renamed from: g */
        public volatile C41893c f152076g;

        /* renamed from: h */
        public volatile C41893c f152077h;

        /* renamed from: i */
        public final String f152078i;

        /* renamed from: j */
        public Thread f152079j;

        /* renamed from: k */
        public boolean f152080k;

        /* renamed from: l */
        public boolean f152081l;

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
                Throwable th2;
                MemoryFile memoryFile;
                RandomAccessFile randomAccessFile;
                SpeechError speechError;
                DebugLog.LogD("alsa data save thread enter");
                try {
                    memoryFile = new MemoryFile(null, 61952000);
                    try {
                        memoryFile.allowPurging(false);
                        int iIntValue = 0;
                        boolean z11 = false;
                        while (d.this.f152081l) {
                            synchronized (d.this.f152077h) {
                                while (!d.this.f152077h.m169413l()) {
                                    try {
                                        C41893c.b bVarM169415n = d.this.f152077h.m169415n();
                                        memoryFile.writeBytes((byte[]) bVarM169415n.getKey(), 0, iIntValue, ((Integer) bVarM169415n.getValue()).intValue());
                                        iIntValue += ((Integer) bVarM169415n.getValue()).intValue();
                                        d.this.f152077h.m169404c(bVarM169415n);
                                    } finally {
                                    }
                                }
                                d.this.f152077h.m169402a();
                            }
                            if (61440000 <= iIntValue) {
                                z11 = true;
                                iIntValue = 0;
                            }
                            synchronized (this) {
                                try {
                                    if (d.this.f152077h.m169413l()) {
                                        wait();
                                    }
                                } finally {
                                }
                            }
                        }
                        synchronized (d.this.f152077h) {
                            while (!d.this.f152077h.m169413l()) {
                                try {
                                    C41893c.b bVarM169415n2 = d.this.f152077h.m169415n();
                                    memoryFile.writeBytes((byte[]) bVarM169415n2.getKey(), 0, iIntValue, ((Integer) bVarM169415n2.getValue()).intValue());
                                    iIntValue += ((Integer) bVarM169415n2.getValue()).intValue();
                                    d.this.f152077h.m169404c(bVarM169415n2);
                                } finally {
                                }
                            }
                            d.this.f152077h.m169402a();
                        }
                        randomAccessFile = new RandomAccessFile(d.this.f152078i, "rw");
                        int i11 = z11 ? 61440000 - iIntValue : 0;
                        if (i11 > 0) {
                            try {
                                if (d.this.m169398e(randomAccessFile, memoryFile, iIntValue, i11)) {
                                    speechError = null;
                                } else {
                                    speechError = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                                    DebugLog.LogE("save last memory file data failed!");
                                }
                                if (speechError == null && !d.this.m169398e(randomAccessFile, memoryFile, 0, Math.min(61440000, iIntValue))) {
                                    speechError = new SpeechError(ErrorCode.ERROR_UNKNOWN);
                                    DebugLog.LogE("save current memory file data failed!");
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                DebugLog.LogE(th2);
                                DebugLog.LogE("保存文件失败！");
                                speechError = new SpeechError(th2, ErrorCode.ERROR_UNKNOWN);
                                if (memoryFile != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                d.this.f152079j = null;
                                if (speechError != null) {
                                }
                                DebugLog.LogD("alsa data save thread exit");
                            }
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        randomAccessFile = null;
                        DebugLog.LogE(th2);
                        DebugLog.LogE("保存文件失败！");
                        speechError = new SpeechError(th2, ErrorCode.ERROR_UNKNOWN);
                        if (memoryFile != null) {
                        }
                        if (randomAccessFile != null) {
                        }
                        d.this.f152079j = null;
                        if (speechError != null) {
                        }
                        DebugLog.LogD("alsa data save thread exit");
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    memoryFile = null;
                    randomAccessFile = null;
                }
                if (memoryFile != null) {
                    try {
                        memoryFile.close();
                    } catch (Throwable th6) {
                        DebugLog.LogE(th6);
                        DebugLog.LogE("关闭文件异常！");
                    }
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                d.this.f152079j = null;
                if (speechError != null) {
                    C41892b.this.f152036j.m169379c(speechError);
                }
                DebugLog.LogD("alsa data save thread exit");
            }
        }

        public d() {
            this.f152070a = 0;
            this.f152071b = 49152;
            this.f152072c = IoUtils.DEFAULT_IMAGE_TOTAL_SIZE;
            this.f152073d = 61440000;
            C41893c c41893c = new C41893c(512000L, 49152, 0L, true, false);
            this.f152074e = c41893c;
            C41893c c41893c2 = new C41893c(512000L, 49152, 0L, true, false);
            this.f152075f = c41893c2;
            this.f152076g = c41893c;
            this.f152077h = c41893c2;
            this.f152078i = Environment.getExternalStorageDirectory().getPath() + "/aimic_alsa.pcm";
            this.f152079j = null;
            this.f152080k = false;
            this.f152081l = false;
        }

        /* renamed from: e */
        public final boolean m169398e(RandomAccessFile randomAccessFile, MemoryFile memoryFile, int i11, int i12) {
            try {
                if (randomAccessFile == null || memoryFile == null || i11 < 0 || i12 < 0) {
                    DebugLog.LogE("saveFileFromMemory error: arguments error");
                    return false;
                }
                int i13 = i12 + i11;
                byte[] bArr = new byte[65536];
                while (i13 > i11) {
                    int iMin = Math.min(65536, i13 - i11);
                    if (memoryFile.readBytes(bArr, i11, 0, iMin) != iMin) {
                        DebugLog.LogE("saveFileFromMemory error: read bytes length error!");
                        return false;
                    }
                    i11 += iMin;
                    randomAccessFile.write(bArr, 0, iMin);
                }
                return true;
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
                return false;
            }
        }

        /* renamed from: i */
        public void m169399i() {
            this.f152081l = false;
            if (m169397d()) {
                m169395b(0, true);
            }
        }

        @Override // z743z.C41891a.c
        /* renamed from: a */
        public void mo169363a(byte[] bArr, int i11) {
            if (m169397d()) {
                m169400j(bArr, i11);
            }
            int iMo158931b = C41892b.this.mo158931b(bArr, 0, i11);
            this.f152070a = iMo158931b;
            if (iMo158931b != 0) {
                C41892b.this.f152036j.m169379c(new SpeechError(this.f152070a));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:5:0x0005, B:16:0x002a, B:11:0x0019, B:13:0x0023, B:15:0x0028, B:14:0x0026), top: B:53:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:5:0x0005, B:16:0x002a, B:11:0x0019, B:13:0x0023, B:15:0x0028, B:14:0x0026), top: B:53:0x0005 }] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m169395b(int i11, boolean z11) {
            C41893c c41893c;
            synchronized (this.f152076g) {
                if (z11) {
                    c41893c = this.f152076g;
                    this.f152076g = !c41893c.equals(this.f152075f) ? this.f152074e : this.f152075f;
                } else {
                    try {
                        if (this.f152076g.m169409h() + i11 >= 512000) {
                            c41893c = this.f152076g;
                            this.f152076g = !c41893c.equals(this.f152075f) ? this.f152074e : this.f152075f;
                        } else {
                            c41893c = null;
                        }
                    } finally {
                    }
                }
            }
            if (c41893c != null) {
                synchronized (this.f152077h) {
                    this.f152077h = c41893c;
                }
                Thread thread = this.f152079j;
                if (thread != null) {
                    synchronized (thread) {
                        try {
                            if (Thread.State.WAITING == this.f152079j.getState()) {
                                this.f152079j.notify();
                            }
                        } finally {
                        }
                    }
                }
                synchronized (this.f152076g) {
                    try {
                        if (0 != this.f152076g.m169409h()) {
                            DebugLog.LogE("Error: buffer is not null when exchanged!");
                            C41892b.this.f152036j.m169379c(new SpeechError(ErrorCode.ERROR_UNKNOWN));
                        }
                    } finally {
                    }
                }
            }
        }

        /* renamed from: c */
        public void m169396c(boolean z11) {
            this.f152080k = z11;
        }

        /* renamed from: d */
        public final boolean m169397d() {
            return this.f152080k;
        }

        /* renamed from: j */
        public final void m169400j(byte[] bArr, int i11) {
            if (this.f152079j == null) {
                File file = new File(this.f152078i);
                if (file.exists()) {
                    file.delete();
                }
                this.f152074e.m169402a();
                this.f152075f.m169402a();
                this.f152076g = this.f152074e;
                this.f152077h = this.f152075f;
                this.f152081l = true;
                m169401l();
            }
            try {
                m169395b(i11, false);
                synchronized (this.f152076g) {
                    this.f152076g.m169405d(bArr, 0, i11);
                }
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
                C41892b.this.f152036j.m169379c(new SpeechError(th2, ErrorCode.ERROR_UNKNOWN));
            }
        }

        /* renamed from: l */
        public final void m169401l() {
            a aVar = new a("AlsaAudioSavingThread");
            this.f152079j = aVar;
            aVar.start();
        }
    }

    /* renamed from: r */
    public final int m169373r(byte[] bArr, int i11, int i12) {
        try {
            this.f152033g.m169405d(bArr, i11, i12);
            synchronized (this.f152034h) {
                try {
                    if (Thread.State.WAITING == this.f152034h.getState()) {
                        this.f152034h.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            SpeechError speechErrorM169387a = this.f152034h.m169387a();
            if (speechErrorM169387a == null) {
                return 0;
            }
            int errorCode = speechErrorM169387a.getErrorCode();
            this.f152034h.m169389c();
            return errorCode;
        } catch (IllegalArgumentException e11) {
            DebugLog.LogE(e11);
            return 27013;
        } catch (NullPointerException e12) {
            DebugLog.LogE(e12);
            return ErrorCode.ERROR_AIMIC_NULL_HANDLE;
        } catch (OutOfMemoryError e13) {
            DebugLog.LogE(e13);
            if (2 != this.f152035i) {
                DebugLog.LogE("write audio too soon, please wait for a second, and try again!");
                return 27014;
            }
            DebugLog.LogE("write audio too soon, current audios  in buffer will be ignored!");
            this.f152033g.m169402a();
            return 0;
        } catch (Throwable th3) {
            DebugLog.LogE("write audio too soon, please wait for a second, and try again!");
            DebugLog.LogE(th3);
            return ErrorCode.ERROR_UNKNOWN;
        }
    }

    /* renamed from: m */
    public static String m169365m() {
        String strM169187b;
        synchronized (f152026w) {
            try {
                strM169187b = C41834g.m169187b(AIMIC.AIMICGetVersion());
            } finally {
                return strM169187b;
            }
        }
        return strM169187b;
    }

    /* renamed from: u */
    public static C41892b m169369u(String str) {
        C41892b c41892b;
        DebugLog.LogD("aimic createAIMic enter");
        synchronized (f152026w) {
            try {
                if (f152025v == null) {
                    try {
                        f152025v = new C41892b(str);
                    } catch (SpeechError e11) {
                        DebugLog.LogE(e11);
                    } catch (UnsatisfiedLinkError e12) {
                        DebugLog.LogE(e12);
                    } catch (Throwable th2) {
                        DebugLog.LogE(th2);
                    }
                }
                c41892b = f152025v;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("aimic createAIMic leave: " + c41892b);
        return c41892b;
    }

    /* renamed from: x */
    public static C41892b m169371x() {
        C41892b c41892b;
        DebugLog.LogD("aimic getAIMic enter");
        synchronized (f152026w) {
            c41892b = f152025v;
        }
        DebugLog.LogD("aimic getAIMic leave: " + c41892b);
        return c41892b;
    }

    /* renamed from: A */
    public final void m169372A() {
        if (this.f152041o != null) {
            DebugLog.LogD("stop audio record");
            this.f152041o.m169362m();
            this.f152042p.m169399i();
            this.f152041o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    @Override // p90.AbstractC38963a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo158930a(String str, String str2) {
        int iAIMICSetParam;
        DebugLog.LogD("aimic  setParameter enter key=" + str + ", value=" + str2);
        try {
        } catch (UnsatisfiedLinkError e11) {
            DebugLog.LogE(e11);
            iAIMICSetParam = ErrorCode.ERROR_UNSATISFIED_LINK;
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            iAIMICSetParam = ErrorCode.ERROR_UNKNOWN;
        }
        synchronized (this.f152030d) {
            try {
                DebugLog.LogD("aimic  setParameter sync");
                if ("aimic_asr_buffer_time".equalsIgnoreCase(str)) {
                    int i11 = Integer.parseInt(str2);
                    this.f152037k = i11;
                    this.f152036j.m169378b(i11);
                } else if ("alsa_rate".equalsIgnoreCase(str)) {
                    this.f152043q = Integer.parseInt(str2);
                } else if ("alsa_card".equalsIgnoreCase(str)) {
                    this.f152044r = Integer.parseInt(str2);
                } else if ("alsa_per_size".equalsIgnoreCase(str)) {
                    this.f152045s = Integer.parseInt(str2);
                } else if ("alsa_save".equalsIgnoreCase(str)) {
                    this.f152042p.m169396c(m169374w(str2));
                } else {
                    if (!SpeechConstant.AUDIO_SOURCE.equalsIgnoreCase(str)) {
                        if ("buf_mode".equalsIgnoreCase(str)) {
                            int i12 = Integer.parseInt(str2);
                            this.f152035i = i12;
                            if (i12 != 1) {
                                C41893c c41893c = this.f152033g;
                                c41893c.m169403b(983040 - c41893c.m169411j());
                            } else {
                                C41893c c41893c2 = this.f152033g;
                                c41893c2.m169403b(491520 - c41893c2.m169411j());
                            }
                            if (m169375y()) {
                                DebugLog.LogD("aimic  setParameter Native");
                                iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C41834g.m169190e(str), C41834g.m169190e(str2));
                            } else {
                                iAIMICSetParam = ErrorCode.ERROR_AIMIC_NOT_INIT;
                            }
                        } else if ("thread_priority".equalsIgnoreCase(str)) {
                            if (m169375y()) {
                                DebugLog.LogD("aimic  setParameter Native");
                                iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C41834g.m169190e(str), C41834g.m169190e(str2));
                                this.f152034h.m169388a(Integer.parseInt(str2));
                            }
                        } else if (m169375y()) {
                            DebugLog.LogD("aimic  setParameter Native");
                            iAIMICSetParam = AIMIC.AIMICSetParam(AIMIC.getHandler(), C41834g.m169190e(str), C41834g.m169190e(str2));
                        }
                        DebugLog.LogD("aimic  setParameter leave: " + iAIMICSetParam);
                        return iAIMICSetParam;
                    }
                    this.f152046t = Integer.parseInt(str2);
                }
                iAIMICSetParam = 0;
            } finally {
            }
        }
        DebugLog.LogD("aimic  setParameter leave: " + iAIMICSetParam);
        return iAIMICSetParam;
    }

    @Override // p90.AbstractC38963a
    /* renamed from: b */
    public int mo158931b(byte[] bArr, int i11, int i12) {
        int iM169373r;
        synchronized (this.f152030d) {
            try {
                if (m169375y()) {
                    iM169373r = m169373r(bArr, i11, i12);
                } else {
                    DebugLog.LogE("write audio while not init!");
                    iM169373r = ErrorCode.ERROR_AIMIC_NOT_INIT;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM169373r;
    }

    @Override // p90.AbstractC38963a
    /* renamed from: d */
    public void mo158932d() {
        DebugLog.LogD("aimic destroy enter");
        synchronized (this.f152030d) {
            try {
                this.f152031e = false;
                a aVar = this.f152036j;
                if (aVar != null) {
                    aVar.m169377a();
                }
                C41891a c41891a = this.f152041o;
                if (c41891a != null) {
                    c41891a.m169362m();
                    this.f152041o.m169355d();
                    this.f152041o = null;
                }
            } finally {
            }
        }
        synchronized (this.f152034h) {
            try {
                if (this.f152034h.isAlive()) {
                    this.f152034h.notify();
                }
            } finally {
            }
        }
        synchronized (f152026w) {
            try {
                if (f152025v != null) {
                    try {
                        AIMIC.AIMICDestroy(AIMIC.getHandler());
                    } catch (Throwable th2) {
                        DebugLog.LogE(th2);
                    }
                    f152025v = null;
                }
            } finally {
            }
        }
        System.gc();
        DebugLog.LogD("aimic destroy leave");
    }

    @Override // p90.AbstractC38963a
    /* renamed from: e */
    public void mo158933e(AbstractC38963a.a aVar) {
        DebugLog.LogD("aimic  registerListener enter: " + aVar);
        synchronized (this.f152030d) {
            this.f152036j.m169380d(aVar);
        }
        DebugLog.LogD("aimic  setParameter leave");
    }

    @Override // p90.AbstractC38963a
    /* renamed from: f */
    public void mo158934f(AbstractC38963a.b bVar) {
        DebugLog.LogD("aimic  registerListener enter: " + bVar);
        synchronized (this.f152030d) {
            this.f152036j.m169381e(bVar);
        }
        DebugLog.LogD("aimic  registerListener leave");
    }

    @Override // p90.AbstractC38963a
    /* renamed from: g */
    public void mo158935g(boolean z11, int i11) {
        C41891a c41891a;
        synchronized (this.f152030d) {
            try {
                DebugLog.setShowLog(z11);
                DebugLog.setLogLevel(DebugLog.z895z.values()[i11]);
                AIMIC.AIMICDebugLog(z11, i11);
                c41891a = this.f152041o;
            } finally {
            }
            if (c41891a != null) {
                c41891a.m169356e(z11 && DebugLog.z895z.detail.ordinal() >= i11);
            }
        }
    }

    @Override // p90.AbstractC38963a
    /* renamed from: h */
    public String mo158936h(String str) {
        int iAIMICGetParam;
        String strM169187b;
        DebugLog.LogD("aimic  getParameter enter");
        byte[] bArr = this.f152032f;
        synchronized (this.f152030d) {
            try {
                if (m169375y()) {
                    try {
                        iAIMICGetParam = AIMIC.AIMICGetParam(AIMIC.getHandler(), C41834g.m169190e(str), bArr);
                    } catch (Throwable th2) {
                        DebugLog.LogE(th2);
                    }
                    if (iAIMICGetParam == 0) {
                        strM169187b = C41834g.m169187b(bArr);
                    } else {
                        DebugLog.LogE("get parameter error: " + iAIMICGetParam);
                        strM169187b = null;
                    }
                } else {
                    strM169187b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("aimic  getParameter leave: " + strM169187b);
        return strM169187b;
    }

    @Override // p90.AbstractC38963a
    /* renamed from: j */
    public void mo158937j(AbstractC38963a.a aVar) {
        DebugLog.LogD("aimic  unregisterListener enter: " + aVar);
        synchronized (this.f152030d) {
            try {
                this.f152036j.m169382f(aVar);
                if (this.f152036j.m169384h()) {
                    mo158941p();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic  unregisterListener leave");
    }

    @Override // p90.AbstractC38963a
    /* renamed from: k */
    public void mo158938k(AbstractC38963a.b bVar) {
        DebugLog.LogD("aimic  unregisterListener enter: " + bVar);
        synchronized (this.f152030d) {
            try {
                this.f152036j.m169383g(bVar);
                if (this.f152036j.m169384h()) {
                    mo158941p();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic  unregisterListener leave");
    }

    @Override // p90.AbstractC38963a
    /* renamed from: n */
    public int mo158939n() {
        int errorCode;
        DebugLog.LogD("aimic  reset enter");
        synchronized (this.f152030d) {
            try {
                try {
                    try {
                        errorCode = m169375y() ? AIMIC.AIMICResetEng(AIMIC.getHandler()) : ErrorCode.ERROR_AIMIC_NOT_INIT;
                    } finally {
                        DebugLog.LogD("aimic  reset leave: " + errorCode);
                        return errorCode;
                    }
                } catch (SpeechError e11) {
                    DebugLog.LogE(e11);
                    errorCode = e11.getErrorCode();
                } catch (UnsatisfiedLinkError e12) {
                    DebugLog.LogE(e12);
                    errorCode = ErrorCode.ERROR_UNSATISFIED_LINK;
                }
            } catch (Throwable th2) {
            }
        }
        DebugLog.LogD("aimic  reset leave: " + errorCode);
        return errorCode;
    }

    @Override // p90.AbstractC38963a
    /* renamed from: o */
    public int mo158940o() {
        int iM169376z;
        DebugLog.LogD("aimic  startListening enter");
        synchronized (this.f152030d) {
            try {
                if (!this.f152047u) {
                    DebugLog.LogD("aimic  startListening clear old datas.");
                    this.f152033g.m169402a();
                }
                if (m169375y()) {
                    int i11 = this.f152046t;
                    if (-3 == i11) {
                        iM169376z = m169376z();
                    } else if (-1 != i11) {
                        DebugLog.LogE("startListening failed, invalid audio source: " + this.f152046t);
                        iM169376z = 27012;
                    } else if (this.f152041o != null) {
                        DebugLog.LogE("startListening failed, current internal recorder is not stoped!");
                        iM169376z = 27014;
                    } else {
                        iM169376z = 0;
                    }
                } else {
                    iM169376z = ErrorCode.ERROR_AIMIC_NOT_INIT;
                }
                this.f152047u = iM169376z == 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic  startListening leave: " + iM169376z);
        return iM169376z;
    }

    @Override // p90.AbstractC38963a
    /* renamed from: p */
    public void mo158941p() {
        DebugLog.LogD("aimic  stopListening enter");
        synchronized (this.f152030d) {
            try {
                a aVar = this.f152036j;
                if (aVar == null || aVar.m169384h()) {
                    DebugLog.LogD("AIMic Listener is empty, audio recorder will stop recording.");
                    m169372A();
                    this.f152047u = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("aimic  stopListening leave");
    }

    /* renamed from: w */
    public final boolean m169374w(String str) {
        if (str != null) {
            return str.equals(C40111a.f146200j) || str.equals("1");
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m169375y() {
        return this.f152031e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [z743z.b$c] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public C41892b(String str) throws Throwable {
        int iIndexOf;
        int iAIMICNew = 0;
        this.f152031e = false;
        C41893c c41893c = new C41893c(491520L, 49152, 245760L, false, false);
        this.f152033g = c41893c;
        b bVar = new b("AIMicAudioWritingThread");
        this.f152034h = bVar;
        this.f152035i = 2;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        a aVar = new a();
        this.f152036j = aVar;
        this.f152037k = 4000;
        this.f152038l = 16000;
        this.f152039m = 2;
        this.f152040n = PLCameraParameterType.PLCameraParameterTypeFovRange;
        this.f152041o = null;
        this.f152042p = new d();
        this.f152043q = 16000;
        this.f152044r = 2;
        this.f152045s = PLCameraParameterType.PLCameraParameterTypeFovRange;
        this.f152046t = -3;
        this.f152047u = false;
        DebugLog.LogD("aimic constructor enter: " + str);
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
        }
        if (!AIMIC.isLoaded()) {
            if (str != null && (iIndexOf = str.indexOf(SpeechConstant.LIB_NAME)) >= 0 && iIndexOf < str.length()) {
                int iIndexOf2 = str.indexOf(44, iIndexOf);
                iIndexOf2 = iIndexOf2 < 0 ? str.length() : iIndexOf2;
                String strSubstring = str.substring(str.indexOf(61, iIndexOf) + 1, iIndexOf2);
                stringBuffer.delete(iIndexOf, iIndexOf2);
                str2 = strSubstring;
            }
            AIMIC.loadLibrary(str2);
        }
        if (!AIMIC.isValid() && (iAIMICNew = AIMIC.AIMICNew(C41834g.m169190e(stringBuffer.toString()), aVar)) != 0) {
            DebugLog.LogE("AIMICNew return error: " + iAIMICNew);
            AIMIC.AIMICDestroy(AIMIC.getHandler());
        }
        if (iAIMICNew == 0) {
            this.f152031e = true;
            bVar.start();
            int i11 = this.f152035i;
            if (i11 == 0 || 2 == i11) {
                c41893c.m169403b(491520L);
            }
            DebugLog.LogD("aimic constructor leave: " + iAIMICNew);
            return;
        }
        throw new SpeechError(iAIMICNew);
    }

    /* renamed from: l */
    public static int m169364l() {
        try {
            return AIMIC.AIMICGetChannel();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return -1;
        }
    }

    /* renamed from: z */
    public final int m169376z() {
        boolean z11;
        if (m169375y()) {
            C41891a c41891aM169353h = C41891a.m169353h();
            this.f152041o = c41891aM169353h;
            if (c41891aM169353h == null || c41891aM169353h.m169357f() != this.f152044r || this.f152041o.m169360k() != this.f152043q || this.f152041o.m169359j() != this.f152045s) {
                C41891a c41891a = this.f152041o;
                if (c41891a != null) {
                    c41891a.m169362m();
                    this.f152041o.m169355d();
                    this.f152041o = null;
                }
                DebugLog.LogD("create new audio recorder");
                this.f152041o = C41891a.m169351c(this.f152044r, this.f152043q, this.f152045s);
            }
            C41891a c41891a2 = this.f152041o;
            if (c41891a2 != null) {
                if (c41891a2.m169361l() && !this.f152042p.equals(this.f152041o.m169358i())) {
                    DebugLog.LogD("Current record listener is not this, recorder will be stoped.");
                    this.f152041o.m169362m();
                }
                C41891a c41891a3 = this.f152041o;
                if (DebugLog.getShowLog() && DebugLog.z895z.detail.ordinal() >= DebugLog.getLogLevel().ordinal()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c41891a3.m169356e(z11);
                if (!this.f152041o.m169361l()) {
                    DebugLog.LogD("start audio recording.");
                    return this.f152041o.m169354a(this.f152042p);
                }
                DebugLog.LogD("audio recorder is recording.");
                return 0;
            }
            return ErrorCode.ERROR_AIMIC_CREATE_HANDLE;
        }
        return ErrorCode.ERROR_AIMIC_NOT_INIT;
    }
}
