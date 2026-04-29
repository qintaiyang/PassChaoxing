package com.networkbench.agent.impl.coulometry.p384c.p385a;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g;
import com.networkbench.agent.impl.p391d.C29245h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29187a extends AbstractC29213g {
    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29212f
    /* renamed from: a */
    public AbstractC29186a mo117208a(AbstractC29175b abstractC29175b) {
        return new C29188b(abstractC29175b);
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29212f
    /* renamed from: b */
    public void mo117209b() {
        C29245h.m117499z("AlarmHook onInstall ");
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g
    /* renamed from: c */
    public String mo117210c() {
        return "android.app.IAlarmManager";
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g
    /* renamed from: d */
    public String mo117211d() {
        return NotificationCompat.CATEGORY_ALARM;
    }

    public C29187a(Context context, AbstractC29175b abstractC29175b) {
        super(context, abstractC29175b);
    }
}
