package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.course.C23005o0;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ga.C33328b;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;
import p808ob.C38126c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_FLOAT_BALL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23005o0 extends AbstractC22898a {

    /* renamed from: k */
    public int f84914k;

    /* renamed from: l */
    public int f84915l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.o0$a */
    public class a implements InterfaceC33958d {
        public a() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (C23005o0.this.f84914k == 1) {
                if (C33328b.m135101a(C23005o0.this.f84530a)) {
                    C38126c.m156937e().m156940g(C23005o0.this.f84530a, C23005o0.this.f84535f.getUrl(), C23005o0.this.f84914k, C23005o0.this.f84915l);
                } else {
                    new AlertDialog.Builder(C23005o0.this.f84530a).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.course.n0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            C23005o0.a aVar = this.f84913a;
                            C23005o0.this.f84530a.startActivity(C33328b.m135102b(C23005o0.this.f84530a));
                        }
                    }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C33968n.m137221b(new a());
    }

    public C23005o0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: O */
    private void m92331O(String value) {
        try {
            if (C26117w.m106867s(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            this.f84914k = jSONObject.optInt("showBall");
            this.f84915l = jSONObject.optInt("ballType");
            C38126c.m156937e().m156938d();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92331O(value);
    }
}
