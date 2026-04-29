package com.networkbench.agent.impl.coulometry.p383b;

import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.coulometry.p380a.p381a.EnumC29164c;
import com.networkbench.agent.impl.p391d.C29245h;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29183j {

    /* renamed from: a */
    public static final long f110100a = 600000;

    /* renamed from: c */
    C29162a f110102c;

    /* renamed from: d */
    EnumC29164c f110103d;

    /* renamed from: e */
    private int f110104e;

    /* renamed from: b */
    protected AtomicBoolean f110101b = new AtomicBoolean(false);

    /* renamed from: f */
    private TreeSet<C29181h> f110105f = new TreeSet<>(new Comparator<C29181h>() { // from class: com.networkbench.agent.impl.coulometry.b.j.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C29181h c29181h, C29181h c29181h2) {
            if (c29181h.m117186a() != c29181h2.m117186a()) {
                return Long.compare(c29181h.m117186a(), c29181h2.m117186a());
            }
            return Long.compare(c29181h.m117188b(), c29181h2.m117188b());
        }
    });

    /* renamed from: a */
    public synchronized void m117196a(C29181h c29181h) {
        try {
            if (this.f110101b.get()) {
                if (c29181h.m117188b() - this.f110105f.first().m117188b() < 600000) {
                    C29245h.m117499z("addTask  已经触发异常,不再计算数据, type:" + this.f110103d);
                    return;
                }
                C29245h.m117499z("addTask  超出了滑动窗口,需要清空数据, type:" + this.f110103d);
                if (c29181h.m117186a() < this.f110105f.last().m117188b()) {
                    c29181h.m117187a(this.f110105f.last().m117188b());
                }
                m117195a();
            }
            C29245h.m117499z("addTask:" + c29181h.toString());
            this.f110105f.add(c29181h);
            m117194a(c29181h.m117188b());
            long jM117197b = m117197b();
            if (jM117197b < this.f110104e || this.f110101b.get()) {
                C29245h.m117499z("这次异常是否发送过了 :" + this.f110101b.get());
                C29245h.m117499z("addTask  totalTime:" + jM117197b + "---  thresholdCount:" + this.f110104e);
            } else {
                C29245h.m117499z("占用时间计数的滑动窗口totalTime 已经达到阈值....." + this.f110104e);
                this.f110102c.m117087a(this.f110103d, c29181h.m117190c());
                this.f110101b.set(true);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public synchronized void m117198b(C29181h c29181h) {
        this.f110105f.remove(c29181h);
    }

    public C29183j(int i11, C29162a c29162a, EnumC29164c enumC29164c) {
        this.f110104e = i11;
        this.f110102c = c29162a;
        this.f110103d = enumC29164c;
    }

    /* renamed from: b */
    public long m117197b() {
        long j11 = 0;
        if (this.f110105f.isEmpty()) {
            return 0L;
        }
        long jM117186a = this.f110105f.first().m117186a();
        long jM117188b = this.f110105f.first().m117188b();
        Iterator<C29181h> it = this.f110105f.iterator();
        while (it.hasNext()) {
            C29181h next = it.next();
            if (next.m117186a() > jM117188b) {
                j11 += jM117188b - jM117186a;
                jM117186a = next.m117186a();
                jM117188b = next.m117188b();
            } else {
                jM117188b = Math.max(jM117188b, next.m117188b());
            }
        }
        return j11 + (jM117188b - jM117186a);
    }

    /* renamed from: a */
    public void m117195a() {
        this.f110105f.clear();
        this.f110101b.set(false);
    }

    /* renamed from: a */
    private void m117194a(long j11) {
        while (!this.f110105f.isEmpty() && j11 - this.f110105f.first().m117188b() > 600000) {
            this.f110105f.pollFirst();
        }
    }
}
