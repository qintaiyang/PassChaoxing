package dj;

import android.content.Context;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.login.C16761i;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.scholarship.document.C25893a;
import cw.InterfaceC32305a;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32601a implements InterfaceC32305a {

    /* renamed from: a */
    public Context f125968a;

    @Override // cw.InterfaceC32305a
    /* renamed from: a */
    public C25893a mo131647a(Object... params) throws UnsupportedEncodingException {
        Object obj;
        if (params != null && params.length == 1 && (obj = params[0]) != null) {
            String strEncode = (String) obj;
            try {
                strEncode = URLEncoder.encode(strEncode, "utf-8");
            } catch (UnsupportedEncodingException unused) {
            }
            return C16761i.m64965a(String.format(C8510b0.f27932m, strEncode));
        }
        C25893a c25893a = new C25893a();
        c25893a.m105748c(0);
        c25893a.m105749d("设置邮箱失败");
        return c25893a;
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: c */
    public boolean mo131649c(Object... params) {
        return false;
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: e */
    public boolean mo131651e(String id2) {
        return false;
    }

    @Override // cw.InterfaceC32305a
    public String getUsername() {
        return "";
    }

    public C32601a(Context context) {
        this.f125968a = context;
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: d */
    public String mo131650d() {
        return AccountManager.m97946E().m97969F().getEmail();
    }

    @Override // cw.InterfaceC32305a
    public String getUid() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: j */
    public int mo131656j() {
        String dxfid = AccountManager.m97946E().m97969F().getDxfid();
        if (!C33960f.m137127c(dxfid)) {
            return Integer.parseInt(dxfid);
        }
        return -1;
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: b */
    public void mo131648b(RssFavoriteInfo favoriteInfo) {
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: g */
    public void mo131653g(RssFavoriteInfo favoriteInfo) {
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: i */
    public void mo131655i(String sid, String name, int type) {
    }

    /* renamed from: k */
    public final void m132539k(String sid, String type, String name) {
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: f */
    public void mo131652f(String sid, String d11, String name, int type) {
    }

    @Override // cw.InterfaceC32305a
    /* renamed from: h */
    public void mo131654h(int schoolId, String dxid, String ssid, String d11) {
    }

    /* renamed from: l */
    public final void m132540l(String sid, String d11, String type, String name) {
    }
}
