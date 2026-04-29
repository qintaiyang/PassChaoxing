package com.umeng.message.proguard;

import android.text.TextUtils;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31252u implements Externalizable {
    private static final long serialVersionUID = -1;

    /* renamed from: a */
    public UMessage f120253a;

    /* renamed from: b */
    public long f120254b = System.currentTimeMillis();

    /* renamed from: c */
    public int f120255c;

    /* renamed from: a */
    public final boolean m126829a(int i11) {
        if (!C31087f.f119887e.f119891d.f120049i) {
            UPLog.m126627i("Pop", "config null");
            return false;
        }
        int i12 = this.f120255c;
        if (i12 == 2 && i11 <= 0) {
            UPLog.m126627i("Pop", "importance matched");
            return true;
        }
        if (i12 == 1) {
            UPLog.m126627i("Pop", "force matched");
            return true;
        }
        if (i12 != 3 || !C31265v1.f120288h.f120290b) {
            return false;
        }
        UPLog.m126627i("Pop", "foreground matched");
        return true;
    }

    public final boolean equals(Object obj) {
        UMessage uMessage;
        UMessage uMessage2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C31252u)) {
            return false;
        }
        C31252u c31252u = (C31252u) obj;
        if (hashCode() != c31252u.hashCode() || (uMessage = this.f120253a) == null || (uMessage2 = c31252u.f120253a) == null) {
            return false;
        }
        if (uMessage == uMessage2) {
            return true;
        }
        return TextUtils.equals(uMessage.getRaw().toString(), c31252u.f120253a.getRaw().toString());
    }

    public final int hashCode() {
        UMessage uMessage = this.f120253a;
        return uMessage == null ? super.hashCode() : uMessage.getRaw() == null ? super.hashCode() : this.f120253a.getRaw().hashCode();
    }

    public final String toString() {
        UMessage uMessage = this.f120253a;
        return uMessage == null ? "" : uMessage.getMsgId();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeLong(this.f120254b);
        objectOutput.writeObject(this.f120253a.getRaw().toString());
        objectOutput.writeObject(null);
    }

    public C31252u(UMessage uMessage) {
        this.f120253a = uMessage;
        JSONObject jSONObjectOptJSONObject = this.f120253a.getRaw().optJSONObject(C30777bt.f117964aN);
        if (jSONObjectOptJSONObject != null) {
            this.f120255c = jSONObjectOptJSONObject.optInt("ia");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        this.f120254b = objectInput.readLong();
        try {
            UMessage uMessage = new UMessage(new JSONObject((String) objectInput.readObject()));
            this.f120253a = uMessage;
            JSONObject jSONObjectOptJSONObject = uMessage.getRaw().optJSONObject(C30777bt.f117964aN);
            if (jSONObjectOptJSONObject != null) {
                this.f120255c = jSONObjectOptJSONObject.optInt("ia");
            }
        } catch (Exception e11) {
            throw new IOException(e11);
        }
    }

    /* renamed from: a */
    public final boolean m126828a() {
        long j11 = C31087f.f119887e.f119891d.f120045e;
        if (j11 <= 0) {
            return false;
        }
        boolean z11 = System.currentTimeMillis() - this.f120254b <= j11;
        if (!z11) {
            UPLog.m126627i("Pop", "msg time invalid", this.f120253a.getMsgId(), "received", new SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(this.f120254b)), "valid", Long.valueOf((j11 / 1000) / 60));
        }
        return z11;
    }
}
