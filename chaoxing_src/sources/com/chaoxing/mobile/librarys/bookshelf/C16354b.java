package com.chaoxing.mobile.librarys.bookshelf;

import ae.C0133a;
import android.R;
import android.accounts.NetworkErrorException;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import at.InterfaceC2801b;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.InterfaceC6659l;
import com.chaoxing.bookshelf.InterfaceC6664q;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.entity.DownloadFileInfo;
import com.chaoxing.download.error.NoMemoryException;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.ContentSearchActivity;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadspecial.p228ui.DownloadCenterChapterActivity;
import com.chaoxing.mobile.feedback.FeedbackMessage;
import com.chaoxing.mobile.group.C16017x;
import com.chaoxing.mobile.group.dao.C14163y;
import com.chaoxing.mobile.group.p230ui.TopicListActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.scan.CaptureISBNLoading;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.upload.FileUploadActivity;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.mobile.webapp.C22888d;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.settings.cache.CacheFile;
import com.chaoxing.study.settings.cache.book.C24860b;
import com.chaoxing.study.settings.cache.book.C24861c;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLoginInfo;
import com.fanzhou.bookstore.p292ui.BookStoreActivity;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26098d;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mm.C37784b;
import nf.C37946c;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1123yi.C41640a;
import p516dh.C32591b;
import p584ft.AbstractC33148h;
import sa.C40040e;
import sv.C40100d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.bookshelf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16354b implements InterfaceC6659l {

    /* renamed from: d */
    public static final String f58405d = InterfaceC6659l.class.getSimpleName();

    /* renamed from: a */
    public b f58406a;

    /* renamed from: b */
    public String f58407b;

    /* renamed from: c */
    public Context f58408c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.bookshelf.b$a */
    public class a implements C22803x0.c {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f58409a;

        /* renamed from: b */
        public final /* synthetic */ Context f58410b;

        /* renamed from: c */
        public final /* synthetic */ Book f58411c;

        /* renamed from: d */
        public final /* synthetic */ File f58412d;

        public a(final CustomerDialog val$dialog, final Context val$context, final Book val$book, final File val$zipFile) {
            this.f58409a = val$dialog;
            this.f58410b = val$context;
            this.f58411c = val$book;
            this.f58412d = val$zipFile;
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        /* renamed from: a */
        public void mo756a(File[] files) {
            C16354b.this.m63154E(this.f58410b, this.f58411c);
            if (this.f58412d.exists()) {
                this.f58412d.delete();
            }
            this.f58409a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onError() {
            this.f58409a.dismiss();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onStart() {
            this.f58409a.show();
        }

        @Override // com.chaoxing.mobile.util.C22803x0.c
        public void onProgress(int progress) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.librarys.bookshelf.b$b */
    public class b implements Runnable {
        private static final long DIALOG_LOCK_TIME = 300000;
        private static final long VALID_ERROR_MAX_TIME = 600000;
        private static final long VALID_ERROR_MIN_TIME = 5000;
        private int errorCount;
        private CustomerDialog feedbackDownloadErrorDlg;
        private long firstErrorTime;
        private long lastShowDlgTime;
        private CustomerDialog noMemoryDlg;
        private CustomerDialog sdcardErrorDlg;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean hasShowDlg = false;

        public b() {
        }

        private boolean isDialogLocking() {
            return this.hasShowDlg && System.currentTimeMillis() - this.lastShowDlgTime < 300000;
        }

        public CustomerDialog createErrorDlg(final Context context, String message) {
            CustomerDialog customerDialog = new CustomerDialog(context);
            customerDialog.m24858C(message).m24867L(C8207R.string.yes, null);
            return customerDialog;
        }

        public boolean isNoMemoryError(Throwable error) {
            if (error instanceof NoMemoryException) {
                return true;
            }
            return (error instanceof IOException) && error.getMessage() != null && error.getMessage().contains("No space left on device");
        }

        public boolean isSdcardError(Throwable error) {
            if (error instanceof FileNotFoundException) {
                return true;
            }
            return (error instanceof IOException) && error.getMessage() != null && error.getMessage().contains("No such file or directory");
        }

        public void onDownloadBookError(Context context, Book book, Throwable error) {
            if (error == null) {
                return;
            }
            if (!(error instanceof NetworkErrorException)) {
                int i11 = this.errorCount + 1;
                this.errorCount = i11;
                if (i11 == 1) {
                    this.firstErrorTime = System.currentTimeMillis();
                } else if (i11 >= 3) {
                    if (isDialogLocking()) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.firstErrorTime;
                    C6335d.m22919d().mo22935D("timeFromFirstError\u3000" + jCurrentTimeMillis);
                    if (jCurrentTimeMillis > 5000 && jCurrentTimeMillis < 600000) {
                        this.errorCount = 0;
                        FeedbackMessage feedbackMessageCreateFeedbackMessage = createFeedbackMessage(context, book, error);
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("message", feedbackMessageCreateFeedbackMessage);
                        showErrorDialog(context, bundle);
                        this.lastShowDlgTime = System.currentTimeMillis();
                        this.hasShowDlg = true;
                    } else if (jCurrentTimeMillis >= 600000) {
                        this.errorCount = 0;
                    }
                }
            }
            if (isNoMemoryError(error)) {
                CustomerDialog customerDialog = this.noMemoryDlg;
                if (customerDialog == null || customerDialog.getOwnerActivity() == null || this.noMemoryDlg.getOwnerActivity().isFinishing()) {
                    this.noMemoryDlg = createErrorDlg(context, context.getString(C25727R.string.no_enough_space_for_book));
                }
                this.noMemoryDlg.show();
                return;
            }
            if (isSdcardError(error)) {
                CustomerDialog customerDialog2 = this.sdcardErrorDlg;
                if (customerDialog2 == null || customerDialog2.getOwnerActivity() == null || this.sdcardErrorDlg.getOwnerActivity().isFinishing()) {
                    this.sdcardErrorDlg = createErrorDlg(context, context.getString(C25727R.string.cannot_create_file_sdcard_error));
                }
                this.sdcardErrorDlg.show();
            }
        }

        private FeedbackMessage createFeedbackMessage(Context context, Book book, Throwable error) {
            String message;
            String str;
            DownloadFileInfo downloadFileInfoM25089i = C6857d.m25089i(context, String.valueOf(book.getSsid()));
            if (downloadFileInfoM25089i != null && downloadFileInfoM25089i.getUrl() != null && (error.getMessage() == null || !error.getMessage().contains("can't reach path server"))) {
                message = error.getClass().getName();
                str = "downloadUrl=" + downloadFileInfoM25089i.getUrl();
            } else {
                message = error.getMessage();
                str = "downloadUrl=" + book.getBookProtocol();
            }
            String str2 = String.format("download book error: title=%s, ssid=%s, schoolId=%s, username=%s, ip=%s, error=%s", book.getTitle(), book.getSsid(), C16354b.this.mo24248v(context), C16354b.this.mo24226C(context), C26098d.m106601c(), message);
            StringWriter stringWriter = new StringWriter();
            error.printStackTrace(new PrintWriter(stringWriter));
            String str3 = str + "&error=" + stringWriter.toString();
            FeedbackMessage feedbackMessage = new FeedbackMessage();
            feedbackMessage.setContent(str2);
            feedbackMessage.setInfo(str3);
            feedbackMessage.setSign(1);
            feedbackMessage.setMediaType(1);
            feedbackMessage.setMessageType(1);
            feedbackMessage.setState(1);
            feedbackMessage.setTime(System.currentTimeMillis());
            feedbackMessage.setOwner(AccountManager.m97946E().m97989P());
            feedbackMessage.setSchoolId(AccountManager.m97946E().m97969F().getFid());
            C6335d.m22919d().mo22935D(feedbackMessage.toString());
            return feedbackMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void showErrorDialog(final Context context, final Bundle extras) {
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: j */
    public void mo24236j(Activity activity, int requestCode) {
        AccountManager.m97946E().m97980K0(AccountManager.m97946E().m97975I(1).getLoginUrl(), 2);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: B */
    public void mo24225B(Context context, String sid, String name, String type) {
        String str = C16017x.f57231h;
        if (C26117w.m106852d(type, "1")) {
            str = C16017x.f57231h;
        } else if (C26117w.m106852d(type, "2")) {
            str = C16017x.f57230g;
        } else if (C26117w.m106852d(type, "3")) {
            str = C16017x.f57232i;
        }
        m63155F(context, sid, name, str);
    }

    /* renamed from: E */
    public final void m63154E(Context context, Book book) {
        String strM162764r = C40040e.m162764r(book.subject);
        if (C26117w.m106867s(strM162764r)) {
            return;
        }
        if (!new File(C12046d.m46429d(context).getDirectory(), strM162764r).exists()) {
            new SqliteShelfDao(context).delete(book.ssid);
            C6518a.m23606k(context, "本地文件夹查找失败!!!").m23623s();
            return;
        }
        String str = "file://" + new File(C12046d.m46429d(context).createDirectory(strM162764r).getDirectory(), "index.html").getAbsolutePath();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(book.getTitle());
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setIsOffline(1);
        webViewerParams.setExtraUrl("https://special.chaoxing.com/mobile/mooc/tocourse/" + strM162764r);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        C23218i.f85665p = false;
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: F */
    public final void m63155F(Context context, String sid, String name, String type) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupInfo4Res", C16017x.m62016a(sid, type, name));
        bundle.putInt("from", 5);
        bundle.putInt("resourceType", 2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bookuid", sid);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        bundle.putString("resourceEntry", jSONObject.toString());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: G */
    public final void m63156G(Context context, Book book, File zipFile) {
        C22803x0 c22803x0 = new C22803x0();
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("专题包正在解压，请耐心等待");
        customerDialog.setCancelable(false);
        c22803x0.m91568e(new a(customerDialog, context, book, zipFile));
        c22803x0.m91569i(zipFile, C12046d.m46429d(context).getDirectory().getAbsolutePath(), "q1w2e3r4", true);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: c */
    public void mo24229c(final Context context, Book book, Throwable error) {
        if (this.f58406a == null) {
            this.f58406a = new b();
        }
        this.f58406a.onDownloadBookError(context, book, error);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: d */
    public void mo24230d(Context context, Book book) {
        if (context == null || book == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DownloadCenterChapterActivity.class);
        Bundle bundle = new Bundle();
        String strM162764r = C40040e.m162764r(book.subject);
        if (C26117w.m106867s(strM162764r)) {
            return;
        }
        bundle.putString(C14163y.f48657h, strM162764r);
        bundle.putInt("cateId", 1);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: f */
    public void mo24232f(Context context, String isbn) {
        Intent intent = new Intent(context, (Class<?>) CaptureISBNLoading.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("CaptureIsbn", isbn);
        if (isbn.contains(BookShelfFragment.f20177o) || isbn.contains(BookShelfFragment.f20178p)) {
            if (context instanceof Activity) {
                ((Activity) context).startActivityForResult(intent, 993);
                return;
            } else {
                context.startActivity(intent);
                return;
            }
        }
        if (C26109o.m106686f(isbn)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            if (!Activity.class.isInstance(context)) {
                intent2.addFlags(268435456);
            }
            intent2.setData(Uri.parse(isbn));
            context.startActivity(intent2);
            return;
        }
        if (!C26109o.m106682b(isbn)) {
            C6518a.m23605j(context, C8207R.string.scan_result_cannot_process).m23623s();
        } else if (!AccountManager.m97946E().m98012c0() && AccountManager.m97946E().m98011b0() && AccountManager.m97946E().m98016g0()) {
            context.startActivity(intent);
        } else {
            this.f58407b = isbn;
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: i */
    public File mo24235i() {
        return C6606a.m24016a(this.f58408c).getDirectory();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: k */
    public void mo24237k(Context context, Book book) throws InterruptedException {
        String strM162764r = C40040e.m162764r(book.subject);
        if (C26117w.m106867s(strM162764r)) {
            return;
        }
        C12049g c12049gM46431n = C12049g.m46431n(context);
        for (DownloadTask downloadTask : c12049gM46431n.m46445p(strM162764r)) {
            if (downloadTask != null) {
                c12049gM46431n.m46448s(downloadTask);
                c12049gM46431n.m46435d(downloadTask);
                c12049gM46431n.m46436e(downloadTask);
                File file = new File(C12046d.m46427b(context).getDirectory(), downloadTask.getId());
                if (file.exists()) {
                    C22784o.m91409i(file);
                }
                C32591b.m132518l(C6759c.m24570a()).m132522j(downloadTask.getEnclosure());
                EventBus.getDefault().post(new C22888d(downloadTask.getEnclosure()));
            }
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: m */
    public void mo24239m(List<Book> books) {
        ArrayList arrayList = new ArrayList();
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            arrayList.add(C24861c.m101648c(this.f58408c, it.next(), null));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC2801b clearExecutor = ((CacheFile) it2.next()).getClearExecutor();
            if (clearExecutor != null) {
                clearExecutor.mo2937a(null);
            }
        }
        new C24860b(this.f58408c).mo2936a();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        String str;
        if (requestCode == 992 && resultCode == -1 && (str = this.f58407b) != null) {
            mo24232f(activity, str);
            this.f58407b = null;
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: p */
    public void mo24242p(Context context, Book book) {
        if (book == null || context == null) {
            return;
        }
        String strM162764r = C40040e.m162764r(book.subject);
        if (C26117w.m106867s(strM162764r)) {
            return;
        }
        File file = new File(C12046d.m46429d(context).getDirectory(), strM162764r);
        File file2 = new File(C12046d.m46428c(context).getDirectory(), book.ssid + ".zip");
        if (file.exists()) {
            m63154E(context, book);
        } else if (file2.exists()) {
            m63156G(context, book, file2);
        } else {
            C6518a.m23606k(context, C6759c.m24571b(C8207R.string.downloadres_chapterDownload_localnofile)).m23623s();
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: r */
    public void mo24244r(Context context, Intent intent, int requestCode) {
        intent.setClass(context, ContentSearchActivity.class);
        intent.putExtra("channel", 7);
        if (requestCode > -1) {
            ((Activity) context).startActivityForResult(intent, requestCode);
        } else {
            context.startActivity(intent);
        }
        ((Activity) context).overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: s */
    public void mo24245s(Context context, Intent intent) {
        intent.setClass(context, FileUploadActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: t */
    public void mo24246t(Context context) {
        Intent intent = new Intent(context, (Class<?>) BookStoreActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: u */
    public void mo24247u(Context context, Book book, C26058b asyncTaskListenerImpl) {
        C16355c c16355c = new C16355c();
        c16355c.m63157A(asyncTaskListenerImpl);
        c16355c.m63163z(C41640a.m168619m(context));
        c16355c.m106456f(String.valueOf(book.getSsid()));
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: w */
    public InterfaceC6664q mo24249w() {
        return new C37946c();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: x */
    public void mo24250x(Context context, Book book) throws InterruptedException {
        String strM162764r = C40040e.m162764r(book.subject);
        if (C26117w.m106867s(strM162764r)) {
            return;
        }
        File file = new File(C12046d.m46428c(context).getDirectory(), book.ssid + ".zip");
        File file2 = new File(C12046d.m46429d(context).getDirectory(), strM162764r);
        if (file.exists()) {
            file.delete();
        }
        C22784o.m91409i(file2);
        C32591b.m132518l(C6759c.m24570a()).m132522j(strM162764r);
        EventBus.getDefault().post(new C22888d(strM162764r));
    }

    public C16354b(Context context) {
        this.f58408c = context.getApplicationContext();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: A */
    public int mo24224A(Context context) {
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getDxfid())) {
            return -1;
        }
        return Integer.parseInt(AccountManager.m97946E().m97969F().getDxfid());
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: C */
    public String mo24226C(Context context) {
        return AccountManager.m97946E().m97969F().getUid();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: a */
    public String mo24227a(Context context) {
        return AccountManager.m97946E().m97969F().getName();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: b */
    public Resource mo24228b(Book book) {
        int book_source = book.getBook_source();
        String extras = book.getExtras();
        if (C33960f.m137127c(extras)) {
            return null;
        }
        if (book_source == 4) {
            Resource resource = new Resource();
            resource.setCataid("100000004");
            resource.setCataName("书架");
            resource.setKey(book_source + "_" + book.ssid);
            resource.setContent(extras);
            return resource;
        }
        if (book_source != 14) {
            return null;
        }
        Resource resource2 = new Resource();
        resource2.setCataid("100000019");
        resource2.setCataName("云盘");
        YunPan yunPan = (YunPan) C0133a.m637b(extras, YunPan.class);
        resource2.setContent(C0133a.m642g(yunPan));
        resource2.setId(yunPan.getId());
        resource2.setKey(yunPan.getId());
        resource2.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource2.setUnitId(AccountManager.m97946E().m97969F().getFid());
        return resource2;
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: e */
    public boolean mo24231e(Context context) {
        return !AccountManager.m97946E().m98012c0();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: g */
    public boolean mo24233g(Context context, int requestCode) {
        if (!AccountManager.m97946E().m98012c0()) {
            return false;
        }
        AccountManager.m97946E().m97988O0();
        return true;
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    public Activity getCurrentActivity() {
        return C8104e.m30969l().m30980n();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: h */
    public void mo24234h(Activity activity, String title, String url) {
        C22674c.m90871b(activity, title, url);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: l */
    public void mo24238l(Context context, String bookProtocol) {
        C6335d.m22919d().mo22909i(f58405d, "" + bookProtocol);
        for (OpdsLoginInfo opdsLoginInfo : C40100d.m163023h(context).m163029f()) {
            if (bookProtocol.contains(opdsLoginInfo.getMainUrl().substring(opdsLoginInfo.getMainUrl().indexOf(C3734b.f7400h)))) {
                AbstractC33148h.f127440k = opdsLoginInfo.getUsername();
                AbstractC33148h.f127441l = opdsLoginInfo.getPassword();
            }
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: n */
    public String mo24240n(Context context) {
        return AccountManager.m97946E().m97969F().getPuid();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: o */
    public void mo24241o(Context context, int schoolId, String dxid, String ssid, String d11) {
        C41640a c41640aM168619m = C41640a.m168619m(context.getApplicationContext());
        C16353a c16353a = new C16353a();
        c16353a.m63150f(dxid);
        c16353a.m63151g(ssid);
        c16353a.m63152h(String.valueOf(schoolId));
        c16353a.m63149e(d11);
        if (!c41640aM168619m.exist(ssid)) {
            c41640aM168619m.m168627o(c16353a);
        }
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: v */
    public String mo24248v(Context context) {
        return AccountManager.m97946E().m97969F().getFid();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: y */
    public int mo24251y() {
        return C37784b.m155440f();
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: z */
    public void mo24252z(Context context, Resource resource) {
        C20740h.m82046l().m82057k(context, resource);
    }

    @Override // com.chaoxing.bookshelf.InterfaceC6659l
    /* renamed from: q */
    public void mo24243q(String ssid) {
    }
}
