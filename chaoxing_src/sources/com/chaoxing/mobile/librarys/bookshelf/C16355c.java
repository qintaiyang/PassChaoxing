package com.chaoxing.mobile.librarys.bookshelf;

import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8510b0;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import p1123yi.C41640a;
import p1126yl.C41654j;
import p899qv.C39328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.librarys.bookshelf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16355c extends MyAsyncTask<String, Void, String> {

    /* renamed from: h */
    public InterfaceC26057a f58414h;

    /* renamed from: i */
    public C41640a f58415i;

    /* renamed from: A */
    public void m63157A(InterfaceC26057a taskListener) {
        this.f58414h = taskListener;
    }

    /* renamed from: v */
    public C41640a m63159v() {
        return this.f58415i;
    }

    /* renamed from: w */
    public String m63160w(String downUrl) throws UnsupportedEncodingException {
        String strEncode;
        int iLastIndexOf = downUrl.lastIndexOf("coverurl=");
        if (iLastIndexOf == -1) {
            return downUrl;
        }
        int length = downUrl.length();
        int i11 = iLastIndexOf + 9;
        String strSubstring = downUrl.substring(0, i11);
        String strSubstring2 = downUrl.substring(i11, length);
        StringBuffer stringBuffer = new StringBuffer(strSubstring);
        try {
            strEncode = URLEncoder.encode(strSubstring2, "gb2312");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        stringBuffer.append(strEncode);
        return stringBuffer.toString();
    }

    /* renamed from: x */
    public InterfaceC26057a m63161x() {
        return this.f58414h;
    }

    /* renamed from: z */
    public void m63163z(C41640a bookDownloadAssistDao) {
        this.f58415i = bookDownloadAssistDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo886e(String[] params) throws UnsupportedEncodingException {
        NBSRunnableInstrumentation.preRunMethod(this);
        String strM63158u = m63158u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return strM63158u;
    }

    /* renamed from: u */
    public String m63158u(String... params) throws UnsupportedEncodingException {
        C41640a c41640a;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        if (str != null && !str.equals("") && (c41640a = this.f58415i) != null) {
            C16353a c16353aM168623j = c41640a.m168623j(str);
            if (c16353aM168623j == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String str2 = String.format(C8510b0.f27939p0, c16353aM168623j.m63146b(), c16353aM168623j.m63145a(), c16353aM168623j.m63148d());
            ArrayList arrayList = new ArrayList();
            String strM168700d = C41654j.m168700d(str2, arrayList);
            if (arrayList.size() > 0) {
                BookDetailUrlInfo bookDetailUrlInfo = (BookDetailUrlInfo) arrayList.get(0);
                if (bookDetailUrlInfo != null) {
                    String epuburl = bookDetailUrlInfo.getEpuburl();
                    if (!C6782k.m24737l(epuburl)) {
                        if (epuburl.startsWith(C39328b.f143050b)) {
                            String strM63160w = m63160w(epuburl.replace(C39328b.f143050b, ""));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return strM63160w;
                        }
                    } else {
                        String downurl = bookDetailUrlInfo.getDownurl();
                        if (!C6782k.m24737l(downurl) && downurl.startsWith(C39328b.f143049a)) {
                            String strM63160w2 = m63160w(downurl.replace(C39328b.f143049a, ""));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return strM63160w2;
                        }
                    }
                }
            } else if (strM168700d != null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM168700d;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(String result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f58414h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f58414h = null;
    }
}
