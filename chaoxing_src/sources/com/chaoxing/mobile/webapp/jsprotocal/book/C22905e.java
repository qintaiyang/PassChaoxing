package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import bh.C2974a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.entity.DownloadFileInfo;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import org.json.JSONObject;
import p012ab.C0120c;
import p064cb.C3170a;
import p584ft.C33162v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86100D)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22905e extends AbstractC22902b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$value;

        public a(final String val$value) {
            this.val$value = val$value;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22905e.this.execute(this.val$value);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.e$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.e$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f84559a;

        /* renamed from: b */
        public final /* synthetic */ JSONObject f84560b;

        public c(final String val$jsonString, final JSONObject val$jsonObject) {
            this.f84559a = val$jsonString;
            this.f84560b = val$jsonObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
            C22905e.this.m91941Q(this.f84559a, this.f84560b, true);
        }
    }

    /* renamed from: O */
    public final void m91940O(String jsonString, JSONObject jsonObject) throws Exception {
        DownloadFileInfo downloadFileInfoM602d;
        if (C33960f.m137142r(this.f84530a)) {
            m91941Q(jsonString, jsonObject, false);
            return;
        }
        if (!C33960f.m137136l(this.f84530a)) {
            Activity activity = this.f84530a;
            C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
            return;
        }
        long jOptLong = jsonObject.optLong("fileSize", -1L);
        Book bookM93677h = C23367z.m93677h(jsonString);
        long existLen = (bookM93677h == null || (downloadFileInfoM602d = C0120c.m598f(this.f84530a).m602d(bookM93677h.ssid)) == null) ? jOptLong : jOptLong - downloadFileInfoM602d.getExistLen();
        if (jOptLong == -1) {
            m91944T(jsonString, jsonObject, this.f84530a.getString(C8207R.string.comment_no_wifi_message_without_size));
        } else if (existLen < C28841g.f108546e) {
            m91941Q(jsonString, jsonObject, true);
        } else {
            m91944T(jsonString, jsonObject, String.format(this.f84530a.getString(C8207R.string.comment_no_wifi_message), C2974a.m4387b(existLen)));
        }
    }

    /* renamed from: S */
    public final void m91943S(String ssid, int pauseStatus) {
        long existLen;
        long totalLen;
        try {
            DownloadFileInfo downloadFileInfoM602d = C0120c.m598f(this.f84530a).m602d(ssid);
            Book book = this.f84544l.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
            if (downloadFileInfoM602d != null) {
                existLen = downloadFileInfoM602d.getExistLen();
                totalLen = downloadFileInfoM602d.getTotalLen();
            } else {
                existLen = 0;
                totalLen = 0;
            }
            if (pauseStatus != 2) {
                pauseStatus = -1;
                if (book != null) {
                    if (book.completed == 1) {
                        pauseStatus = 3;
                    } else if (C6857d.m25095o(ssid)) {
                        pauseStatus = 0;
                    } else if (C6857d.m25096p(ssid)) {
                        pauseStatus = 1;
                    } else if (book.completed == 2) {
                        pauseStatus = 2;
                    }
                }
            }
            int i11 = totalLen != 0 ? (int) ((existLen / (totalLen * 1.0f)) * 100.0f) : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("taskStatus", pauseStatus);
            jSONObject.put("progress", i11);
            jSONObject.put("uniquelD", ssid);
            m91917r(WebAppWebViewer.f86100D, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T */
    public final void m91944T(String jsonString, JSONObject jsonObject, String msg) {
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v == null || !interfaceC23363v.isAdded()) {
            return;
        }
        DialogC12073b dialogC12073b = new DialogC12073b(this.f84530a);
        dialogC12073b.m46576p(msg).m46566A(C6759c.m24571b(C8207R.string.comment_continue), new c(jsonString, jsonObject)).m46582v(C6759c.m24571b(C8207R.string.downloadres_no), new b());
        dialogC12073b.show();
    }

    public C22905e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: P */
    private void m91939P(String value) throws NoSuchAlgorithmException {
        Book bookM93677h = C23367z.m93677h(value);
        if (bookM93677h != null && !TextUtils.isEmpty(bookM93677h.ssid)) {
            m91943S(bookM93677h.ssid, 0);
        }
    }

    /* renamed from: Q */
    public void m91941Q(String jsonString, JSONObject jsonObject, boolean allowDownloadInNoWifi) throws NoSuchAlgorithmException, NumberFormatException, UnsupportedEncodingException {
        Book bookM93677h = C23367z.m93677h(jsonString);
        if (bookM93677h != null && bookM93677h.getBookType() >= 0) {
            if (!TextUtils.isEmpty(bookM93677h.bookProtocol) && bookM93677h.bookProtocol.startsWith("book://")) {
                String strM91927G = AbstractC22902b.m91927G(bookM93677h.bookProtocol);
                bookM93677h.bookProtocol = strM91927G;
                m91930J(strM91927G, 0, 0, -1, 0L);
                return;
            }
            String str = bookM93677h.bookProtocol;
            bookM93677h.pdzUrl = str;
            if (!TextUtils.isEmpty(str)) {
                if (allowDownloadInNoWifi) {
                    C3170a.m5386c().m5387a(bookM93677h.ssid);
                }
                this.f84547o.m25048m(bookM93677h, this.f84544l, null);
                this.f84547o.m25056u(m91909j(), String.valueOf(bookM93677h.ssid), bookM93677h.cover, C33162v.m134752r(m91909j(), bookM93677h).getAbsolutePath());
                m91943S(bookM93677h.ssid, 0);
                if (jsonObject.optInt("shelfTip", 1) == 1) {
                    String strOptString = jsonObject.optString("tipMessage");
                    if (C26117w.m106865q(strOptString)) {
                        C6518a.m23605j(m91910k().getContext(), C25727R.string.already_add_to_bookshelf).m23623s();
                    } else {
                        m91933M(strOptString);
                    }
                }
            }
        }
    }

    /* renamed from: R */
    public final void m91942R(String value) throws NoSuchAlgorithmException {
        Book bookM93677h = C23367z.m93677h(value);
        if (bookM93677h != null && !TextUtils.isEmpty(bookM93677h.ssid)) {
            this.f84547o.m25054s(bookM93677h.ssid);
            this.f84544l.updateCompletedFlag(bookM93677h.ssid, 2);
            bookM93677h.completed = 2;
            m91943S(bookM93677h.ssid, 2);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        if (System.currentTimeMillis() - this.f84548p < 100) {
            this.f84549q.postDelayed(new a(value), 100L);
            return;
        }
        try {
            if (!C26117w.m106865q(value)) {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("downStatus", 0);
                if (iOptInt == 0) {
                    if (jSONObject.optInt("noWifiDownTip") == 0) {
                        m91941Q(value, jSONObject, false);
                        return;
                    } else {
                        m91940O(value, jSONObject);
                        return;
                    }
                }
                if (iOptInt == 1) {
                    m91942R(value);
                } else if (iOptInt == 2) {
                    m91939P(value);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
