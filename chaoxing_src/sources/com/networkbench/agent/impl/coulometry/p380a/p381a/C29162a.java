package com.networkbench.agent.impl.coulometry.p380a.p381a;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.coulometry.InterfaceC29161a;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29162a implements SpanFormat {

    /* renamed from: b */
    private String f110007b;

    /* renamed from: c */
    private int f110008c;

    /* renamed from: d */
    private long f110009d;

    /* renamed from: e */
    private List<C29163b> f110010e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    private List<C29163b> f110011f = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public boolean f110006a = false;

    /* renamed from: a */
    public JsonObject m117083a() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive(this.f110007b));
        jsonObject.add("interval", new JsonPrimitive((Number) Integer.valueOf(this.f110008c / 1000)));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJson());
        jsonObject.add("errs", m117090c());
        return jsonObject;
    }

    /* renamed from: b */
    public synchronized void m117089b() {
        this.f110010e.addAll(this.f110011f);
        this.f110011f.clear();
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        try {
            if (checkData()) {
                return "";
            }
            this.f110006a = true;
            return InterfaceC29161a.f109999e + m117083a().toString() + "\n";
        } finally {
            this.f110006a = false;
        }
    }

    /* renamed from: c */
    public JsonArray m117090c() {
        JsonArray jsonArray = new JsonArray();
        Iterator<C29163b> it = this.f110010e.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().m117098b());
        }
        return jsonArray;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110010e.size() == 0;
    }

    /* renamed from: d */
    public String m117091d() {
        return this.f110007b;
    }

    /* renamed from: e */
    public int m117092e() {
        return this.f110008c;
    }

    /* renamed from: f */
    public long m117093f() {
        return this.f110009d;
    }

    /* renamed from: h */
    public List<C29163b> m117095h() {
        return this.f110010e;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        synchronized (this.f110010e) {
            this.f110010e.clear();
        }
    }

    public C29162a(String str, int i11) {
        this.f110007b = str;
        this.f110008c = i11;
    }

    /* renamed from: a */
    public synchronized void m117087a(EnumC29164c enumC29164c, StackTraceElement[] stackTraceElementArr) {
        if (!C29705p.m119822v().m119868aE().m119996c()) {
            C29245h.m117499z("addErrorInfo  isBatteryErrorEnabled is false");
        } else {
            m117086a(new C29163b(enumC29164c.ordinal(), stackTraceElementArr));
        }
    }

    /* renamed from: a */
    public synchronized void m117086a(C29163b c29163b) {
        if (c29163b == null) {
            C29245h.m117487n("addErrorInfo : " + ((Object) null));
            return;
        }
        if (this.f110006a) {
            this.f110011f.add(c29163b);
        } else {
            this.f110010e.add(c29163b);
        }
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(c29163b.m117098b().toString(), "TingyunSDK_customError");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addErrorInfo debuglog has error :" + th2.getMessage());
        }
    }

    /* renamed from: g */
    public void m117094g() {
    }

    /* renamed from: a */
    public void m117088a(String str) {
        this.f110007b = str;
    }

    /* renamed from: a */
    public void m117084a(int i11) {
        this.f110008c = i11;
    }

    /* renamed from: a */
    public void m117085a(long j11) {
        this.f110009d = j11;
    }
}
