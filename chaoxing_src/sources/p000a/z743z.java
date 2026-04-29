package p000a;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.iflytek.cloud.msc.util.log.DebugLog;
import p000a.z986z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class z743z extends LinearLayout {

    /* renamed from: a */
    private z986z.z235z f0a;

    /* renamed from: b */
    protected boolean f1b;

    /* renamed from: c */
    protected boolean f2c;

    /* renamed from: a */
    public void mo4a() {
    }

    /* renamed from: a */
    public static boolean m3a(ViewGroup viewGroup) {
        try {
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                childAt.setOnClickListener(null);
                childAt.setBackgroundDrawable(null);
            }
            viewGroup.removeAllViews();
            viewGroup.setOnClickListener(null);
            viewGroup.setBackgroundDrawable(null);
            return true;
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return false;
        }
    }

    /* renamed from: c */
    public void m6c() {
        z986z.z235z z235zVar = this.f0a;
        if (z235zVar != null) {
            z235zVar.mo15a();
        }
    }

    /* renamed from: d */
    public void m7d() {
        Intent intent = new Intent();
        intent.setAction("android.settings.SETTINGS");
        intent.addFlags(268435456);
        getContext().startActivity(intent);
    }

    public void setExitCallBack(z986z.z235z z235zVar) {
        this.f0a = z235zVar;
    }

    public z743z(Context context) {
        super(context);
        this.f0a = null;
        this.f1b = true;
        this.f2c = true;
    }

    /* renamed from: b */
    public boolean mo5b() {
        try {
            m3a(this);
            return true;
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return false;
        }
    }

    /* renamed from: e */
    public void mo8e() {
    }
}
