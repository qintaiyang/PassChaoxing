package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bangcle.everisk.core.ActivityC5393c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class RunnableC25346q0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f96465a;

    /* renamed from: b */
    public final /* synthetic */ Context f96466b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f96467c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25346q0(Intent intent, Context context, JSONObject jSONObject) {
        this.f96465a = intent;
        this.f96466b = context;
        this.f96467c = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            intent = this.f96465a;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (intent != null) {
            this.f96466b.startActivity(intent);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        Intent intent2 = new Intent(this.f96466b, (Class<?>) ActivityC5393c.class);
        intent2.setFlags(268435456);
        Bundle bundle = new Bundle();
        bundle.putString("alertActionKey", this.f96467c.toString());
        String string = UUID.randomUUID().toString();
        bundle.putString("alertDialogId", string);
        intent2.putExtras(bundle);
        ActivityC5393c.f15523l.put(string, intent2);
        Objects.toString(this.f96467c);
        ActivityC5393c.f15524m.put(string, this.f96467c);
        this.f96466b.startActivity(intent2);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
