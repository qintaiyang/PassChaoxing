package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GlobalEnvStruct {

    /* renamed from: a */
    private String f97160a;

    /* renamed from: b */
    private String f97161b;

    /* renamed from: i */
    private String f97168i;
    public Context mAppContext;

    /* renamed from: q */
    private ILogEncryptAction f97176q;

    /* renamed from: c */
    private boolean f97162c = true;

    /* renamed from: d */
    private boolean f97163d = false;

    /* renamed from: e */
    private boolean f97164e = true;

    /* renamed from: f */
    private boolean f97165f = false;

    /* renamed from: g */
    private Boolean f97166g = null;

    /* renamed from: h */
    private boolean f97167h = false;

    /* renamed from: j */
    private String f97169j = "";

    /* renamed from: k */
    private String f97170k = "";

    /* renamed from: l */
    private boolean f97171l = false;

    /* renamed from: m */
    private boolean f97172m = false;
    public long configRefreshDelayMills = 5000;

    /* renamed from: n */
    private long f97173n = 10000;

    /* renamed from: o */
    private long f97174o = 10000;

    /* renamed from: p */
    private Map<String, String> f97175p = new HashMap(5);

    /* renamed from: r */
    private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> f97177r = new ConcurrentHashMap<>();

    /* renamed from: s */
    private List<IEfsReporterObserver> f97178s = new ArrayList(5);

    public void addConfigObserver(IEfsReporterObserver iEfsReporterObserver) {
        if (this.f97178s.contains(iEfsReporterObserver)) {
            return;
        }
        this.f97178s.add(iEfsReporterObserver);
    }

    public void addPublicParams(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap map2 = new HashMap(this.f97175p);
        map2.putAll(map);
        this.f97175p = map2;
    }

    public String getAppid() {
        return this.f97160a;
    }

    public List<ValueCallback<Pair<Message, Message>>> getCallback(int i11) {
        return (!this.f97177r.containsKey(Integer.valueOf(i11)) || this.f97177r.get(Integer.valueOf(i11)) == null) ? Collections.EMPTY_LIST : this.f97177r.get(Integer.valueOf(i11));
    }

    public List<IEfsReporterObserver> getEfsReporterObservers() {
        return this.f97178s;
    }

    public String getLogDid() {
        return this.f97170k;
    }

    public ILogEncryptAction getLogEncryptAction() {
        return this.f97176q;
    }

    public long getLogSendDelayMills() {
        return this.f97173n;
    }

    public long getLogSendIntervalMills() {
        return this.f97174o;
    }

    public String getLogUid() {
        return this.f97169j;
    }

    public Map<String, String> getPublicParamMap() {
        Map<String, String> map = this.f97175p;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    public String getSecret() {
        return this.f97161b;
    }

    public String getUid() {
        return this.f97168i;
    }

    public boolean isDebug() {
        return this.f97165f;
    }

    public boolean isEnablePaBackup() {
        return this.f97163d;
    }

    public boolean isEnableSendLog() {
        return this.f97164e;
    }

    public boolean isEnableWaStat() {
        return this.f97162c;
    }

    public boolean isIntl() {
        return this.f97172m;
    }

    public boolean isOpenCodeLog() {
        return this.f97171l;
    }

    public boolean isPrintLogDetail() {
        return this.f97167h;
    }

    public void registerCallback(int i11, ValueCallback<Pair<Message, Message>> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        List<ValueCallback<Pair<Message, Message>>> linkedList = this.f97177r.get(Integer.valueOf(i11));
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.f97177r.putIfAbsent(Integer.valueOf(i11), linkedList);
        }
        linkedList.add(valueCallback);
    }

    public void setAppid(String str) {
        this.f97160a = str;
    }

    public void setDebug(boolean z11) {
        this.f97165f = z11;
    }

    public void setEnablePaBackup(boolean z11) {
        this.f97163d = z11;
    }

    public void setEnableSendLog(boolean z11) {
        this.f97164e = z11;
    }

    public void setEnableWaStat(boolean z11) {
        this.f97162c = z11;
    }

    public void setIsIntl(boolean z11) {
        this.f97172m = z11;
    }

    public void setLogDid(String str) {
        this.f97170k = str;
    }

    public void setLogEncryptAction(ILogEncryptAction iLogEncryptAction) {
        this.f97176q = iLogEncryptAction;
    }

    public void setLogUid(String str) {
        this.f97169j = str;
    }

    public void setOpenCodeLog(boolean z11) {
        this.f97171l = z11;
    }

    public void setPrintLogDetail(boolean z11) {
        this.f97167h = z11;
    }

    public void setSecret(String str) {
        this.f97161b = str;
    }

    public void setUid(String str) {
        this.f97168i = str;
    }
}
