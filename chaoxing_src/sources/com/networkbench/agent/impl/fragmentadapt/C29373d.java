package com.networkbench.agent.impl.fragmentadapt;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.util.Logger;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29373d implements InterfaceC29372c {

    /* renamed from: a */
    private static final String f110981a = "NBSAgent.FragmentLifecycleCallbacks";

    /* renamed from: c */
    private static final String f110982c = "temp_start_time";

    /* renamed from: b */
    private final HashMap<Integer, JSONObject> f110983b = new HashMap<>();

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118250a(Object obj) {
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: b */
    public void mo118253b(Object obj) {
    }

    /* renamed from: g */
    private void m118260g(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f110982c, SystemClock.elapsedRealtime());
            String strM118245a = C29370a.m118245a(obj, (Activity) null);
            if (!this.f110983b.containsKey(Integer.valueOf(obj.hashCode()))) {
                Logger.debug(f110981a, "trackFragmentStart curentFragment name is:" + strM118245a);
                if (strM118245a == null) {
                    strM118245a = "";
                }
                ScreenNameManager.setCurrentFragmentName(strM118245a);
            }
            this.f110983b.put(Integer.valueOf(obj.hashCode()), jSONObject);
        } catch (JSONException e11) {
            Logger.error(f110981a, "JSONException", e11);
        } catch (Exception e12) {
            Logger.error(f110981a, "exception", e12);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118251a(Object obj, View view, Bundle bundle) {
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: b */
    public void mo118254b(Object obj, boolean z11) {
        Logger.debug(f110981a, obj.getClass().getName() + " FragmentPageLeaveCallbacks setUserVisibleHint:" + z11);
        if (C29374e.m118261a(obj)) {
            m118260g(obj);
        } else {
            m118259f(obj);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: d */
    public void mo118256d(Object obj) {
        try {
            Logger.debug(f110981a, "FragmentPageLeaveCallbacks onPause:" + obj.getClass().getName());
            if (this.f110983b.containsKey(Integer.valueOf(obj.hashCode()))) {
                m118259f(obj);
            }
        } catch (Exception e11) {
            Logger.error(f110981a, "onPause", e11);
        }
    }

    /* renamed from: a */
    private void m118258a(JSONObject jSONObject) {
    }

    /* renamed from: f */
    private void m118259f(Object obj) {
        try {
            int iHashCode = obj.hashCode();
            if (this.f110983b.containsKey(Integer.valueOf(iHashCode))) {
                JSONObject jSONObject = this.f110983b.get(Integer.valueOf(iHashCode));
                this.f110983b.remove(Integer.valueOf(iHashCode));
                if (jSONObject != null) {
                    m118258a(jSONObject);
                    C29376g.m118274a(obj.getClass().getCanonicalName());
                }
            }
        } catch (Exception e11) {
            Logger.error(f110981a, "trackAppPageLeave", e11);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: c */
    public void mo118255c(Object obj) {
        if (C29374e.m118261a(obj)) {
            Logger.debug(f110981a, "fragment visible");
            m118260g(obj);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118252a(Object obj, boolean z11) {
        Logger.debug(f110981a, obj.getClass().getName() + " FragmentPageLeaveCallbacks onHiddenChanged:" + z11);
        if (C29374e.m118261a(obj)) {
            m118260g(obj);
        } else {
            m118259f(obj);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: e */
    public void mo118257e(Object obj) {
    }
}
