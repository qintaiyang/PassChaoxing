package com.networkbench.agent.impl.p403h.p404a;

import android.view.MotionEvent;
import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29388d {

    /* renamed from: e */
    private static final int f111019e = 100;

    /* renamed from: f */
    private static final int f111020f = 300;

    /* renamed from: c */
    public float f111023c;

    /* renamed from: d */
    public float f111024d;

    /* renamed from: g */
    private String f111025g;

    /* renamed from: h */
    private EnumC29385a f111026h;

    /* renamed from: b */
    public boolean f111022b = false;

    /* renamed from: a */
    public Queue<C29392h> f111021a = new ConcurrentLinkedQueue();

    /* renamed from: i */
    private long f111027i = System.currentTimeMillis();

    /* renamed from: a */
    public void m118299a(EnumC29385a enumC29385a) {
        this.f111026h = enumC29385a;
    }

    /* renamed from: b */
    public String m118301b() {
        return this.f111025g;
    }

    /* renamed from: a */
    public long m118297a() {
        return this.f111027i;
    }

    /* renamed from: b */
    public boolean m118302b(C29388d c29388d) {
        float f11 = c29388d.f111023c;
        float f12 = c29388d.f111024d;
        float fAbs = Math.abs(this.f111023c - f11);
        float fAbs2 = Math.abs(this.f111024d - f12);
        return Math.sqrt((double) ((fAbs * fAbs) + (fAbs2 * fAbs2))) > 100.0d;
    }

    /* renamed from: c */
    public EnumC29385a m118303c() {
        return this.f111026h;
    }

    @VisibleForTesting
    /* renamed from: d */
    public int m118304d() {
        return 300;
    }

    public String toString() {
        return "NBSGesture{gestureType=" + this.f111026h + ", gestureHappenedTime=" + this.f111027i + ", motion=[" + this.f111023c + "," + this.f111024d + "]}";
    }

    public C29388d(EnumC29385a enumC29385a, MotionEvent motionEvent, String str) {
        this.f111026h = enumC29385a;
        this.f111023c = motionEvent.getX();
        this.f111024d = motionEvent.getY();
        this.f111025g = str;
    }

    /* renamed from: a */
    public boolean m118300a(C29388d c29388d) {
        return this.f111027i - c29388d.f111027i > ((long) m118304d());
    }

    /* renamed from: a */
    public ArrayList m118298a(Stack<C29388d> stack, int i11) {
        ArrayList arrayList = new ArrayList();
        C29388d c29388dPop = stack.pop();
        m118296a(arrayList, stack.pop(), i11);
        m118296a(arrayList, c29388dPop, i11);
        m118296a(arrayList, this, i11);
        return arrayList;
    }

    /* renamed from: a */
    private void m118296a(ArrayList arrayList, C29388d c29388d, int i11) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119900az())));
        jsonObject.add("x", new JsonPrimitive((Number) Float.valueOf(c29388d.f111023c)));
        jsonObject.add("y", new JsonPrimitive((Number) Float.valueOf(c29388d.f111024d)));
        jsonObject.add("or", new JsonPrimitive((Number) Integer.valueOf(i11)));
        jsonObject.add("page", new JsonPrimitive(c29388d.m118301b()));
        arrayList.add(jsonObject);
    }
}
