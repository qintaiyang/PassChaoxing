package com.networkbench.agent.impl.coulometry.p383b;

import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.coulometry.p380a.p381a.EnumC29164c;
import com.networkbench.agent.impl.p391d.C29245h;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29182i {

    /* renamed from: a */
    C29162a f110094a;

    /* renamed from: b */
    EnumC29164c f110095b;

    /* renamed from: c */
    StackTraceElement[] f110096c;

    /* renamed from: d */
    private int f110097d;

    /* renamed from: e */
    private Queue<Long> f110098e = new LinkedList();

    /* renamed from: f */
    private AtomicBoolean f110099f = new AtomicBoolean(false);

    /* renamed from: a */
    public synchronized void m117192a(StackTraceElement[] stackTraceElementArr) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f110099f.get()) {
                if (this.f110098e.isEmpty() || jCurrentTimeMillis - this.f110098e.peek().longValue() <= 600000) {
                    C29245h.m117499z("addTask  已经触发异常,不再计算数据, type:" + this.f110095b);
                    return;
                }
                C29245h.m117499z("addTask  超出了滑动窗口,需要清空数据, type:" + this.f110095b);
                m117193b();
            }
            this.f110096c = stackTraceElementArr;
            this.f110098e.add(Long.valueOf(jCurrentTimeMillis));
            while (!this.f110098e.isEmpty() && jCurrentTimeMillis - this.f110098e.peek().longValue() > 600000) {
                this.f110098e.poll();
            }
            if (this.f110098e.size() < this.f110097d || this.f110099f.getAndSet(true)) {
                C29245h.m117499z("这次异常是否发送过了 :" + this.f110099f.get());
                C29245h.m117499z("addTask   slidingWindow.size() : " + this.f110098e.size());
            } else {
                C29245h.m117499z("次数计算的滑动窗口count 计数已经达到阈值....." + this.f110098e.size());
                this.f110094a.m117087a(this.f110095b, this.f110096c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public void m117193b() {
        this.f110098e.clear();
        this.f110099f.set(false);
    }

    public C29182i(int i11, C29162a c29162a, EnumC29164c enumC29164c) {
        this.f110097d = 10;
        this.f110097d = i11;
        this.f110094a = c29162a;
        this.f110095b = enumC29164c;
        C29245h.m117499z("TrackerCount threshold:" + i11);
    }

    /* renamed from: a */
    public synchronized int m117191a() {
        return this.f110098e.size();
    }
}
