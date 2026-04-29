package p000a;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class z986z extends Dialog {

    /* renamed from: a */
    protected z743z f15a;

    /* renamed from: b */
    private z235z f16b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface z235z {
        /* renamed from: a */
        void mo15a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements z235z {
        public z895z() {
        }

        @Override // a.z986z.z235z
        /* renamed from: a */
        public void mo15a() {
            z986z.this.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        setCanceledOnTouchOutside(true);
        this.f15a.setExitCallBack(this.f16b);
        this.f15a.mo8e();
        super.show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f15a.mo4a();
        super.dismiss();
    }

    public z986z(Context context) {
        super(context);
        this.f15a = null;
        this.f16b = new z895z();
    }

    public boolean destroy() {
        if (isShowing()) {
            return false;
        }
        boolean zMo5b = this.f15a.mo5b();
        this.f15a = null;
        return zMo5b;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(this.f15a);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }
}
