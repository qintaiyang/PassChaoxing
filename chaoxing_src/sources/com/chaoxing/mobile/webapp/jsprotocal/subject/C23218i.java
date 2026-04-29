package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadState;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.p228ui.DownloadCenterChapterFragment;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "ZHUANTI_TURN_PAGE")
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23218i extends AbstractC22898a {

    /* renamed from: l */
    public static final int f85661l = 1;

    /* renamed from: m */
    public static final int f85662m = 0;

    /* renamed from: n */
    public static final String f85663n = "/course_detail.html";

    /* renamed from: o */
    public static final String f85664o = "/chapters/";

    /* renamed from: p */
    public static boolean f85665p;

    /* renamed from: k */
    public C12049g f85666k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.i$a */
    public class a implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f85667a;

        /* renamed from: b */
        public final /* synthetic */ String f85668b;

        /* renamed from: c */
        public final /* synthetic */ String f85669c;

        /* renamed from: d */
        public final /* synthetic */ String f85670d;

        public a(final CustomerDialog val$dialog, final String val$name, final String val$appName, final String val$path) {
            this.f85667a = val$dialog;
            this.f85668b = val$name;
            this.f85669c = val$appName;
            this.f85670d = val$path;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) throws Throwable {
            C23218i c23218i = C23218i.this;
            c23218i.m93098K(c23218i.m91909j(), this.f85668b);
            C23218i.this.m93095M(new File(C12046d.m46427b(C23218i.this.m91909j()).createDirectory(this.f85668b).getDirectory(), DownloadCenterChapterFragment.f41660y).getAbsolutePath(), this.f85669c);
            this.f85667a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            C23218i.this.m93096N(this.f85670d, this.f85668b, this.f85669c);
            this.f85667a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            this.f85667a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.i$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f85672a;

        /* renamed from: b */
        public final /* synthetic */ String f85673b;

        /* renamed from: c */
        public final /* synthetic */ String f85674c;

        public b(final String val$path, final String val$name, final String val$appName) {
            this.f85672a = val$path;
            this.f85673b = val$name;
            this.f85674c = val$appName;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23218i.this.m93097O(this.f85672a, this.f85673b, this.f85674c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m93094L(String newName, String name, String filename) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(C12046d.m46427b(m91909j()).createDirectory(filename).getDirectory(), name);
            if (file.exists()) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(C12046d.m46427b(m91909j()).createDirectory(filename).createDirectory("images").getDirectory(), newName)));
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = bufferedInputStream2.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i11);
                            bufferedOutputStream.flush();
                        }
                        file.delete();
                        bufferedInputStream = bufferedInputStream2;
                    } catch (IOException e11) {
                        e = e11;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream == null) {
                                return;
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream != null) {
                                throw th;
                            }
                            try {
                                bufferedOutputStream.close();
                                throw th;
                            } catch (IOException e14) {
                                e14.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream != null) {
                        }
                    }
                } catch (IOException e15) {
                    e = e15;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } else {
                bufferedOutputStream = null;
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            if (bufferedOutputStream == null) {
                return;
            }
        } catch (IOException e17) {
            e = e17;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m93095M(String filePath, String name) {
        this.f84533d.loadUrl("file://" + filePath);
        InterfaceC23363v interfaceC23363v = this.f84537h;
        if (interfaceC23363v != null) {
            interfaceC23363v.mo93549d4(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m93096N(final String path, final String name, final String appName) {
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24858C("专题解压失败，请重新点击进行解压！");
        customerDialog.m24869N(C7649b.f24733I, new b(path, name, appName)).m24864I(EditorForHtmlFragment.f41743O1, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m93097O(final String path, final String name, final String appName) {
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new a(customerDialog, name, appName, path));
        File file = new File(path);
        if (file.exists()) {
            c22803x0.m91569i(file, C12046d.m46427b(m91909j()).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
        }
    }

    /* renamed from: K */
    public final void m93098K(Context context, String path) throws Throwable {
        File[] fileArrListFiles;
        File file = new File(C12046d.m46427b(context).getDirectory(), path);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.contains("images\\")) {
                m93094L(name.substring(7), name, path);
                return;
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws UnsupportedEncodingException {
        String string = this.f84530a.getString(C8207R.string.downloadres_chapterDownload_notKnow);
        String strDecode = null;
        try {
            JSONObject jSONObject = new JSONObject(value);
            jSONObject.getInt("type");
            strDecode = URLDecoder.decode(jSONObject.getString("url"), "utf-8");
            string = jSONObject.getString("title");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        if (strDecode != null) {
            if (!f85665p) {
                m93095M(new File(C12046d.m46429d(m91909j()).getDirectory(), strDecode).getAbsolutePath(), string);
                return;
            }
            int iIndexOf = strDecode.indexOf("/chapters/") + 10;
            String strSubstring = strDecode.substring(iIndexOf, strDecode.indexOf("/course_detail.html"));
            C12049g c12049gM46431n = C12049g.m46431n(this.f84530a);
            this.f85666k = c12049gM46431n;
            DownloadTask downloadTaskM46450u = c12049gM46431n.m46450u(strSubstring);
            if (new File(new File(C12046d.m46427b(m91909j()).getDirectory(), strDecode.substring(iIndexOf)).getAbsolutePath()).exists()) {
                m93095M(new File(C12046d.m46427b(m91909j()).createDirectory(strSubstring).getDirectory(), DownloadCenterChapterFragment.f41660y).getAbsolutePath(), string);
                return;
            }
            if (downloadTaskM46450u == null) {
                Activity activity = this.f84530a;
                C6518a.m23606k(activity, activity.getString(C8207R.string.downloadres_chapterDownload_thetasknotexit)).m23623s();
                return;
            }
            if (downloadTaskM46450u.getDownloadState() != DownloadState.FINISHED) {
                Activity activity2 = this.f84530a;
                C6518a.m23606k(activity2, activity2.getString(C8207R.string.downloadres_chapterDownload_thetaskisexist)).m23623s();
                return;
            }
            String str = downloadTaskM46450u.getFilePath() + downloadTaskM46450u.getFileName();
            if (new File(str).exists()) {
                m93097O(str, strSubstring, string);
            }
        }
    }

    public C23218i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
