package u20;

import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.toofifi.mobile.utils.C30685a;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40130a;
import t20.C40132c;
import t20.C40138i;
import t20.C40140k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40430j {

    /* renamed from: a */
    public static BlockingQueue<C40132c> f147616a = new ArrayBlockingQueue(1024);

    /* renamed from: b */
    public static BlockingQueue<C40140k> f147617b = new ArrayBlockingQueue(40);

    /* renamed from: c */
    public static BlockingQueue<C40138i> f147618c;

    /* renamed from: d */
    public static BlockingQueue<C40130a> f147619d;

    /* renamed from: e */
    public static int f147620e;

    /* renamed from: f */
    public static int f147621f;

    /* renamed from: g */
    public static int f147622g;

    /* renamed from: h */
    public static int f147623h;

    /* renamed from: i */
    public static Lock f147624i;

    /* renamed from: j */
    public static Lock f147625j;

    /* renamed from: k */
    public static Lock f147626k;

    /* renamed from: l */
    public static Lock f147627l;

    /* renamed from: m */
    public static int f147628m;

    /* renamed from: n */
    public static int f147629n;

    /* renamed from: d */
    public static C40140k m164341d() {
        C30685a.m124451u(2);
        f147625j.lock();
        C40140k c40140kPoll = f147617b.poll();
        if (c40140kPoll == null && f147621f < 40) {
            c40140kPoll = new C40140k(1024000);
            f147621f++;
        }
        if (c40140kPoll != null) {
            StringBuilder sb2 = c40140kPoll.f146320a;
            sb2.delete(0, sb2.length());
            c40140kPoll.f146321b = 0;
            c40140kPoll.f146325f = 0;
            c40140kPoll.f146326g = 0;
            c40140kPoll.f146327h = 0L;
        }
        f147625j.unlock();
        return c40140kPoll;
    }

    static {
        new ArrayBlockingQueue(1064);
        new ArrayBlockingQueue(40);
        f147618c = new ArrayBlockingQueue(64);
        new ArrayBlockingQueue(20);
        f147619d = new ArrayBlockingQueue(200);
        f147620e = 0;
        f147621f = 0;
        f147622g = 0;
        f147623h = 0;
        f147624i = new ReentrantLock();
        f147625j = new ReentrantLock();
        new ReentrantLock();
        new ReentrantLock();
        f147626k = new ReentrantLock();
        new ReentrantLock();
        f147627l = new ReentrantLock();
        f147628m = 0;
        f147629n = 0;
    }

    /* renamed from: a */
    public static C40130a m164338a() {
        f147627l.lock();
        C40130a c40130aPoll = f147619d.poll();
        if (c40130aPoll == null) {
            if (f147623h < 200) {
                c40130aPoll = new C40130a(BmLocated.HALF_RIGHT_BOTTOM);
                f147623h++;
            } else {
                Log.e("ObjectManager", "allocateAudioDataInfoObj() failed, audio_data_info_allocated_count=" + f147623h + ",MAX_COUNT_AUDIO_DATA_INFO=200");
            }
        }
        if (c40130aPoll != null) {
            c40130aPoll.f146238a.clear();
            c40130aPoll.f146239b = 0;
            c40130aPoll.f146240c = 0L;
        }
        f147627l.unlock();
        return c40130aPoll;
    }

    /* renamed from: b */
    public static C40132c m164339b() {
        f147624i.lock();
        C40132c c40132cPoll = f147616a.poll();
        if (c40132cPoll == null) {
            if (f147620e < 1024) {
                c40132cPoll = new C40132c();
                f147620e++;
            } else {
                Log.e("ObjectManager", "allocateCmdInfoObj failed because cmdInfo_allocated_count > CMDINFO_QUEUE_MAX =1024");
            }
        }
        if (c40132cPoll != null) {
            c40132cPoll.f146249a = (short) 0;
            c40132cPoll.f146250b = (short) 0;
            c40132cPoll.f146251c = 0;
            c40132cPoll.f146257i = 0;
            c40132cPoll.f146256h = 13;
            StringBuilder sb2 = c40132cPoll.f146253e;
            sb2.delete(0, sb2.length());
            c40132cPoll.f146252d = 0;
            c40132cPoll.f146254f = (byte) 0;
            c40132cPoll.f146260l = 0;
            c40132cPoll.f146261m = 0;
            c40132cPoll.f146258j = 0;
        }
        f147628m++;
        f147624i.unlock();
        if (f147628m > 10000) {
            f147628m = 0;
        }
        return c40132cPoll;
    }

    /* renamed from: c */
    public static C40138i m164340c() {
        f147626k.lock();
        C40138i c40138iPoll = f147618c.poll();
        if (c40138iPoll == null && f147622g < 64) {
            c40138iPoll = new C40138i();
            f147622g++;
        }
        if (c40138iPoll != null) {
            c40138iPoll.f146312a = 0.0f;
            c40138iPoll.f146313b = 0.0f;
            c40138iPoll.f146314c = 3;
        }
        f147626k.unlock();
        return c40138iPoll;
    }

    /* renamed from: e */
    public static void m164342e(C40130a c40130a) {
        f147627l.lock();
        if (!f147619d.offer(c40130a)) {
            Log.e("ObjectManager", "freeAudioDataInfoQueueObj error");
        }
        f147627l.unlock();
    }

    /* renamed from: f */
    public static void m164343f(C40132c c40132c) {
        f147624i.lock();
        if (c40132c != null && !f147616a.offer(c40132c)) {
            Log.e("ObjectManager", "freeCmdInfoQueueObj error");
        }
        int i11 = f147629n + 1;
        f147629n = i11;
        if (i11 > 10000) {
            f147629n = 0;
        }
        f147624i.unlock();
    }

    /* renamed from: g */
    public static void m164344g(C40138i c40138i) {
        f147626k.lock();
        if (c40138i != null && !f147618c.offer(c40138i)) {
            Log.e("ObjectManager", "freeMouseTouchQueueObj error");
        }
        f147626k.unlock();
    }

    /* renamed from: h */
    public static void m164345h(C40140k c40140k) {
        f147625j.lock();
        String strM124451u = C30685a.m124451u(2);
        if (c40140k != null && !f147617b.offer(c40140k)) {
            Log.e("ObjectManager", "who=" + strM124451u + " called freePicDataInfoQueueObj error picDataInfoQueue.size = " + f147617b.size());
        }
        f147625j.unlock();
    }
}
