package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.book.BookDownloadProvider;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.downloadspecial.bean.SpecialForChapterItem;
import com.chaoxing.mobile.downloadspecial.p228ui.ChapterDownloadActivity;
import com.chaoxing.mobile.util.C22781m0;
import com.chaoxing.mobile.webapp.C22888d;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.text.NumberFormat;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p064cb.C3170a;
import p064cb.C3173d;
import p516dh.C32591b;
import p584ft.C33162v;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DOWNLOAD_SUBJECT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23000m extends AbstractC22898a {

    /* renamed from: q */
    public static final int f84891q = 1;

    /* renamed from: r */
    public static final int f84892r = 2;

    /* renamed from: s */
    public static final int f84893s = 0;

    /* renamed from: t */
    public static final int f84894t = 1;

    /* renamed from: u */
    public static final int f84895u = 2;

    /* renamed from: v */
    public static final int f84896v = 10485760;

    /* renamed from: w */
    public static final int f84897w = 43982;

    /* renamed from: x */
    public static final int f84898x = 255;

    /* renamed from: k */
    public final Context f84899k;

    /* renamed from: l */
    public final BookDownloadProvider f84900l;

    /* renamed from: m */
    public int f84901m;

    /* renamed from: n */
    public String f84902n;

    /* renamed from: o */
    public f f84903o;

    /* renamed from: p */
    public InterfaceC6834g f84904p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23000m.this.m92318d0(true);
            C23000m.this.m92314X();
            C23000m.this.m92317c0();
            C6518a.m23606k(C23000m.this.f84530a, C23000m.this.f84530a.getString(C8207R.string.downloadres_addtodownloadcneterforchapter)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23000m.this.m92318d0(false);
            C23000m.this.m92314X();
            C23000m.this.m92317c0();
            C6518a.m23606k(C23000m.this.f84530a, C23000m.this.f84530a.getString(C8207R.string.downloadres_addtodownloadcneterforchapter)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$e */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m$f */
    public class f extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private f() {
        }

        public /* synthetic */ f(C23000m c23000m, a aVar) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            try {
                String str = (String) msg.obj;
                String strOptString = new JSONObject(C23000m.this.f84902n).optString("key");
                if (C26117w.m106852d(str, C23000m.this.m92312V(strOptString))) {
                    C23000m c23000m = C23000m.this;
                    c23000m.m92313W(c23000m.m92311U(strOptString));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: Y */
    private void m92307Y(long fileSize) {
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v == null || !interfaceC23363v.isAdded()) {
            return;
        }
        String strM92306T = m92306T(fileSize);
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C("当前专题包大小为" + strM92306T + ",由于手机存储空间不足导致无法下载，请前去清理!");
        customerDialog.m24869N(this.f84530a.getString(C8207R.string.dialog_btn_add_group_cancel), new e()).show();
    }

    /* renamed from: Q */
    public final void m92308Q(JSONObject dataObject) throws JSONException {
        String strM92312V = m92312V(dataObject.optString("key"));
        if (C26117w.m106867s(strM92312V)) {
            m92313W(0);
        } else {
            m92313W(m92311U(strM92312V));
        }
    }

    /* renamed from: R */
    public final void m92309R(JSONObject dataObject) {
        long jOptLong = dataObject.optLong("packageSize");
        if (m92305P(jOptLong)) {
            return;
        }
        if (jOptLong > C3173d.f3844a) {
            m92319e0();
            return;
        }
        if (C33960f.m137142r(this.f84530a)) {
            m92316b0(jOptLong);
            return;
        }
        if (!C33960f.m137136l(this.f84530a)) {
            Activity activity = this.f84530a;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
        } else {
            if (jOptLong >= C28841g.f108546e) {
                m92315a0(jOptLong);
                return;
            }
            m92318d0(true);
            m92314X();
            m92317c0();
            Activity activity2 = this.f84530a;
            C6518a.m23606k(activity2, activity2.getString(C8207R.string.downloadres_addtodownloadcneterforchapter)).m23623s();
        }
    }

    /* renamed from: S */
    public final void m92310S(JSONObject dataObject) throws JSONException {
        int iM92311U = m92311U(m92312V(dataObject.getString("key")));
        if (iM92311U == 1) {
            m92309R(dataObject);
        } else {
            if (iM92311U != 2) {
                return;
            }
            m92317c0();
        }
    }

    /* renamed from: U */
    public final int m92311U(String subjectId) {
        Book bookM162768v = C40040e.m162768v(this.f84902n);
        if (bookM162768v == null) {
            return 1;
        }
        List<SpecialForChapterItem> listM132523k = C32591b.m132518l(this.f84899k).m132523k(subjectId);
        if (listM132523k == null || listM132523k.isEmpty() || listM132523k.get(0) == null || listM132523k.get(0).getStatus() != 1) {
            return (this.f84904p.isExist(bookM162768v.ssid) && this.f84904p.get(bookM162768v.ssid, SqliteShelfDao.BOOK_INFO_MAPPER).book_source != 13) ? 2 : 1;
        }
        return 2;
    }

    /* renamed from: V */
    public final String m92312V(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: W */
    public final void m92313W(int status) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f84901m);
        jSONObject.put("status", status);
        m91916q(jSONObject.toString());
    }

    /* renamed from: X */
    public void m92314X() {
        C6518a.m23606k(this.f84530a, C6759c.m24571b(C8207R.string.downloadres_addtodownloadcneter)).m23623s();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Activity activity = this.f84530a;
        if (activity == null || activity.isFinishing() || requestCode != 43982 || data == null || resultCode != -1 || !data.getBooleanExtra("result", false)) {
            return;
        }
        try {
            m92313W(2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public final void m92315a0(final long fileSize) {
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v == null || !interfaceC23363v.isAdded()) {
            return;
        }
        DialogC12073b dialogC12073b = new DialogC12073b(this.f84530a);
        dialogC12073b.m46576p(String.format(this.f84899k.getString(C8207R.string.comment_no_wifi_message), m92306T(fileSize))).m46566A(C6759c.m24571b(C8207R.string.comment_continue), new b()).m46582v(C6759c.m24571b(C8207R.string.downloadres_no), new a());
        dialogC12073b.show();
    }

    /* renamed from: b0 */
    public final void m92316b0(long packageSize) {
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v == null || !interfaceC23363v.isAdded()) {
            return;
        }
        DialogC12073b dialogC12073b = new DialogC12073b(this.f84530a);
        dialogC12073b.setTitle("提示");
        dialogC12073b.m46576p("专题包大小为" + m92306T(packageSize) + ",允许下载?");
        dialogC12073b.m46566A(C6759c.m24571b(C8207R.string.downloadres_download), new c());
        dialogC12073b.m46582v(C6759c.m24571b(C8207R.string.downloadres_no), new d()).show();
    }

    /* renamed from: c0 */
    public void m92317c0() {
        Intent intent = new Intent(this.f84530a, (Class<?>) BookShelf.class);
        intent.putExtra("title", C6759c.m24571b(C8207R.string.downloadcenter_bookmark));
        this.f84530a.startActivity(intent);
    }

    /* renamed from: d0 */
    public final void m92318d0(boolean isAllowDownloadOnNoWifi) {
        try {
            Book bookM162768v = C40040e.m162768v(this.f84902n);
            if (bookM162768v == null) {
                return;
            }
            bookM162768v.book_source = 12;
            if (isAllowDownloadOnNoWifi) {
                C3170a.m5386c().m5387a(bookM162768v.ssid);
            }
            this.f84900l.m25044i(bookM162768v, this.f84904p);
            this.f84900l.m25056u(m91909j(), String.valueOf(bookM162768v.ssid), bookM162768v.cover, C33162v.m134756v(m91909j(), bookM162768v));
            m92313W(2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e0 */
    public final void m92319e0() {
        Intent intent = new Intent(this.f84530a, (Class<?>) ChapterDownloadActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("value", this.f84902n);
        intent.putExtras(bundle);
        this.f84530a.startActivityForResult(intent, f84897w);
    }

    @Subscribe
    public void refreshMessage(C22888d event) {
        Activity activity = this.f84530a;
        if (activity == null || activity.isFinishing() || event == null || C26117w.m106867s(event.f84514a)) {
            return;
        }
        this.f84903o.removeMessages(255);
        Message messageObtain = Message.obtain();
        messageObtain.what = 255;
        messageObtain.obj = event.f84514a;
        this.f84903o.sendMessageDelayed(messageObtain, 300L);
    }

    public C23000m(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84903o = new f(this, null);
        this.f84899k = activity.getApplicationContext();
        EventBus.getDefault().register(this);
        this.f84904p = new C6619i(m91909j());
        BookDownloadProvider bookDownloadProvider = new BookDownloadProvider();
        this.f84900l = bookDownloadProvider;
        bookDownloadProvider.m25063c(m91909j());
    }

    /* renamed from: P */
    private boolean m92305P(long fileSize) {
        long jM91389b = C22781m0.m91389b(m91909j());
        if (jM91389b != -1 && fileSize != -1 && fileSize > jM91389b) {
            m92307Y(fileSize);
            return true;
        }
        return false;
    }

    /* renamed from: T */
    private String m92306T(long fileSize) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        double d11 = (fileSize / 1024.0d) / 1024.0d;
        if (d11 >= 1024.0d) {
            return numberFormat.format(d11 / 1024.0d) + "G ";
        }
        return numberFormat.format(d11) + "M ";
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            try {
                m92313W(0);
                return;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f84901m = jSONObject.optInt("type");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m92313W(0);
                return;
            }
            this.f84902n = jSONObjectOptJSONObject.toString();
            int i11 = this.f84901m;
            if (i11 == 1) {
                m92308Q(jSONObjectOptJSONObject);
            } else if (i11 == 2) {
                m92310S(jSONObjectOptJSONObject);
            }
        } catch (Exception e12) {
            try {
                m92313W(0);
            } catch (JSONException e13) {
                e13.printStackTrace();
            }
            e12.printStackTrace();
        }
    }
}
