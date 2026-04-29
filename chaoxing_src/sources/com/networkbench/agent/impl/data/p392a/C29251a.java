package com.networkbench.agent.impl.data.p392a;

import android.view.View;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.floatbtnmanager.C29369q;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29251a implements Serializable {

    /* renamed from: a */
    private static final String f110364a = "NBSAgent.ActionFeatures";

    /* renamed from: b */
    private static final long f110365b = 7620435178023L;

    /* renamed from: c */
    private static final String f110366c = "-1";

    /* renamed from: d */
    private String f110367d = "";

    /* renamed from: e */
    private String f110368e = "-1";

    /* renamed from: f */
    private String f110369f = "-1";

    /* renamed from: g */
    private String f110370g = "";

    /* renamed from: h */
    private String f110371h = "";

    /* renamed from: i */
    private String f110372i = "";

    /* renamed from: j */
    private String f110373j = "";

    /* renamed from: k */
    private String f110374k = "";

    /* renamed from: a */
    private void m117544a(View view) {
        if (view != null) {
            this.f110367d = C29682ag.m119639d(view);
            this.f110369f = C29369q.m118237d(view);
            if (NBSActionInstrumentation.getColumn(view) != null) {
                this.f110368e = NBSActionInstrumentation.getColumn(view);
            }
            if (view.getTag(C29104R.string.view_attached_content) != null) {
                this.f110373j = view.getTag(C29104R.string.view_attached_content).toString();
            }
            if (view.getTag(C29104R.string.view_attached_id) != null) {
                this.f110372i = view.getTag(C29104R.string.view_attached_id).toString();
            }
            this.f110370g = C29682ag.m119616b(view);
            String strM119630c = C29682ag.m119630c(view);
            this.f110371h = strM119630c;
            this.f110374k = C29252b.f110375a.m117552b(strM119630c);
        }
    }

    /* renamed from: b */
    public String m117547b() {
        String str = this.f110367d;
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public String m117548c() {
        return this.f110369f;
    }

    /* renamed from: d */
    public boolean m117549d() {
        return (C29713x.m120074c(this.f110369f) || this.f110369f.equals("-1")) ? false : true;
    }

    public C29251a(View view) {
        m117544a(view);
    }

    /* renamed from: a */
    public String m117546a(boolean z11, boolean z12) {
        JsonObject jsonObject = new JsonObject();
        if (z11 && !C29713x.m120074c(this.f110367d)) {
            jsonObject.add("text", new JsonPrimitive(C29713x.m120068a(this.f110367d, 128)));
        }
        if (z12 && m117549d()) {
            jsonObject.add("position", new JsonPrimitive(this.f110369f));
        }
        jsonObject.add("path", new JsonPrimitive(this.f110370g));
        jsonObject.add("sn", new JsonPrimitive(this.f110371h));
        if (!C29713x.m120074c(this.f110372i)) {
            jsonObject.add("id", new JsonPrimitive(this.f110372i));
        }
        if (!C29713x.m120074c(this.f110373j)) {
            jsonObject.add("name", new JsonPrimitive(this.f110373j));
        }
        if (!C29713x.m120074c(this.f110374k)) {
            jsonObject.add("pn", new JsonPrimitive(this.f110374k));
        }
        return jsonObject.toString();
    }

    /* renamed from: a */
    public String m117545a() {
        return m117546a(true, true);
    }
}
