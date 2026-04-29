package p990uj;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40522e {

    /* renamed from: a */
    public static final InterfaceC40522e f147893a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.e$a */
    public static class a implements InterfaceC40522e {
        @Override // p990uj.InterfaceC40522e
        /* renamed from: c */
        public boolean mo63242c() {
            return false;
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: f */
        public int mo63245f(String chatId) {
            return 0;
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: j */
        public boolean mo63249j() {
            return false;
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: i */
        public List<ContactPersonInfo> mo63248i(Context context, String kw2) {
            return new ArrayList();
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: k */
        public ArrayList<ContactPersonInfo> mo63250k(Bundle args) {
            return new ArrayList<>();
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: a */
        public void mo63240a(Context context) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: b */
        public void mo63241b(Context context, Bundle args) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: g */
        public void mo63246g(Context context, List<ContactPersonInfo> listPerson) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: l */
        public void mo63251l(Context context, Bundle args) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: e */
        public void mo63244e(Activity context, Bundle args, int requestCode) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: d */
        public void mo63243d(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        }

        @Override // p990uj.InterfaceC40522e
        /* renamed from: h */
        public void mo63247h(Context context, SelPersonInfo selPersonInfo, String imGroupId, boolean classChat, List<String> selectedMessages, InterfaceC26057a listener) {
        }
    }

    /* renamed from: a */
    void mo63240a(Context context);

    /* renamed from: b */
    void mo63241b(Context context, Bundle args);

    /* renamed from: c */
    boolean mo63242c();

    /* renamed from: d */
    void mo63243d(Activity activity, Fragment fragment, Bundle args, int requestCode);

    /* renamed from: e */
    void mo63244e(Activity context, Bundle args, int requestCode);

    /* renamed from: f */
    int mo63245f(String chatId);

    /* renamed from: g */
    void mo63246g(Context context, List<ContactPersonInfo> listPerson);

    /* renamed from: h */
    void mo63247h(Context context, SelPersonInfo selPersonInfo, String imGroupId, boolean classChat, List<String> selectedMessages, InterfaceC26057a listener);

    /* renamed from: i */
    List<ContactPersonInfo> mo63248i(Context context, String kw2);

    /* renamed from: j */
    boolean mo63249j();

    /* renamed from: k */
    ArrayList<ContactPersonInfo> mo63250k(Bundle args);

    /* renamed from: l */
    void mo63251l(Context context, Bundle args);
}
