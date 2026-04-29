package cn.fly.tools;

import cn.fly.commons.C3320ac;
import cn.fly.tools.p087c.C3464a;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class MDP implements PublicMemberKeeper {

    /* renamed from: a */
    private static Object f5487a = new Object();

    public static Object get(String str, ArrayList<Object> arrayList) {
        return get(str, arrayList, false, 0);
    }

    /* renamed from: a */
    private static Object m7279a(String str, BlockingQueue blockingQueue) throws InterruptedException {
        return blockingQueue.poll(("gia".equals(str) || "gal".equals(str) || "gsl".equals(str) || "giafce".equals(str)) ? 30000 : "glctn".equals(str) ? 60000 : 3000, TimeUnit.MILLISECONDS);
    }

    public static Object get(String str, ArrayList<Object> arrayList, int i11) {
        return get(str, arrayList, false, i11);
    }

    public static Object get(String str, ArrayList<Object> arrayList, boolean z11) {
        return get(str, arrayList, z11, 0);
    }

    public static Object get(final String str, final ArrayList<Object> arrayList, boolean z11, int i11) {
        Object objPoll;
        if (z11) {
            return C3464a.m7913a(str, arrayList);
        }
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        C3320ac.f4789c.execute(new AbstractRunnableC3524i() { // from class: cn.fly.tools.MDP.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                Object objM7913a = C3464a.m7913a(str, arrayList);
                if (objM7913a == null) {
                    objM7913a = MDP.f5487a;
                }
                linkedBlockingQueue.offer(objM7913a);
            }
        });
        try {
            if (i11 <= 0) {
                objPoll = m7279a(str, linkedBlockingQueue);
            } else {
                objPoll = linkedBlockingQueue.poll(i11, TimeUnit.MILLISECONDS);
            }
            if (objPoll == f5487a) {
                return null;
            }
            return objPoll;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }
}
