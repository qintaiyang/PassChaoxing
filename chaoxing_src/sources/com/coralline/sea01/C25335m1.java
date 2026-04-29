package com.coralline.sea01;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.coralline.sea01.C25351s;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25335m1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96430a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96430a == null || interfaceC25349r0 == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f96430a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string == null || string.length() == 0) {
                    throw new C25355t0("OAID query failed");
                }
                ((C25351s.b.a) interfaceC25349r0).m103626a(string);
                cursorQuery.close();
            } finally {
            }
        } catch (Exception e11) {
            ((C25351s.b.a) interfaceC25349r0).m103625a(e11);
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return C25358u0.m103656a("persist.sys.identifierid.supported", "0").equals("1");
    }

    public C25335m1(Context context) {
        this.f96430a = context;
    }
}
