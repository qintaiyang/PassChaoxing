package com.chaoxing.download.book;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.C6858e;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.chaoxing.libhtmleditor.dao.C7682d;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.router.reader.bean.BookFormat;
import com.fanzhou.C25727R;
import com.fanzhou.upload.book.AlertDialogActivity;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import ie.C33960f;
import p064cb.C3170a;
import p584ft.C33161u;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.book.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C6848b extends C6843b {

    /* renamed from: d */
    public static final int f21448d = 1;

    /* renamed from: e */
    public static final int f21449e = -15;

    /* renamed from: a */
    public Context f21450a;

    /* renamed from: b */
    public InterfaceC6834g f21451b;

    /* renamed from: c */
    public Book f21452c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.book.b$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f21453a;

        public a(final Activity val$currentActivity) {
            this.f21453a = val$currentActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intentM134722K = C33161u.m134722K(true, C6848b.this.f21450a, C6848b.this.f21452c);
            if (intentM134722K != null) {
                this.f21453a.startActivity(intentM134722K);
            }
        }
    }

    /* renamed from: n */
    public final synchronized void m25071n() {
        try {
            int iM25092l = C6857d.m25092l();
            NotificationManager notificationManager = (NotificationManager) this.f21450a.getSystemService("notification");
            if (iM25092l > 0) {
                String string = this.f21450a.getString(C25727R.string.dl_notify_title);
                C6782k.m24730e(this.f21450a.getString(C25727R.string.dl_notify_msg), Integer.valueOf(iM25092l));
                Intent intentM25067q = m25067q(this.f21450a, 1, null, false);
                intentM25067q.setFlags(67108864);
                intentM25067q.setFlags(536870912);
                NotificationCompat.Builder when = new NotificationCompat.Builder(this.f21450a, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setContentTitle(string).setContentText(C7682d.f24890h).setContentIntent(PendingIntent.getActivity(this.f21450a, 0, intentM25067q, 134217728)).setSmallIcon(C25727R.drawable.book_dl_notify).setWhen(0L);
                if (iM25092l < 2) {
                    iM25092l = 0;
                }
                notificationManager.notify(-15, when.setNumber(iM25092l).setOngoing(true).build());
            } else {
                notificationManager.cancel(-15);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: q */
    public static Intent m25067q(Context context, int itemId, Intent data, boolean disableAnim) {
        Intent intent = new Intent(context, (Class<?>) BookShelf.class);
        intent.putExtra("activity", itemId);
        if (data != null) {
            intent.putExtra("activity_data", data);
        }
        intent.putExtra("disable_anim", disableAnim);
        return intent;
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        this.f21451b.updateCompletedFlag(this.f21452c.ssid, 2);
        this.f21452c.completed = 2;
        m25071n();
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        Book book = this.f21452c;
        book.completed = 1;
        this.f21451b.updateCompletedFlag(book.ssid, System.currentTimeMillis());
        m25070m(this.f21452c, false);
        m25071n();
        C3170a.m5386c().m5388b(id2);
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String id2) {
        if (!this.f21451b.isExist(this.f21452c.ssid)) {
            this.f21451b.insert(this.f21452c);
        }
        m25071n();
        m25068k(this.f21452c.hashCode());
    }

    public int hashCode() {
        return this.f21452c.hashCode();
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        if (error instanceof FileAlreadyExistException) {
            mo23739d(id2);
        } else {
            mo23738b(id2);
            m25070m(this.f21452c, true);
        }
    }

    /* renamed from: k */
    public final void m25068k(int id2) {
        ((NotificationManager) this.f21450a.getSystemService("notification")).cancel(id2);
    }

    /* renamed from: l */
    public String m25069l(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + "b";
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + "M";
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + "k";
    }

    /* renamed from: m */
    public final void m25070m(Book book, boolean isError) {
        int i11;
        String strM24730e;
        Intent intentM134722K;
        NotificationManager notificationManager = (NotificationManager) this.f21450a.getSystemService("notification");
        String string = this.f21450a.getString(C25727R.string.dl_notify_title);
        if (isError) {
            i11 = C25727R.drawable.book_dl_error;
            strM24730e = C6782k.m24730e(this.f21450a.getString(C25727R.string.dl_notify_error), book.title);
            intentM134722K = m25067q(this.f21450a, 1, null, false);
        } else {
            i11 = C25727R.drawable.book_dl_complete;
            strM24730e = C6782k.m24730e(this.f21450a.getString(C25727R.string.dl_notify_complete), book.title);
            book.fromType = 0;
            intentM134722K = C33161u.m134722K(true, this.f21450a, book);
        }
        if (intentM134722K != null) {
            notificationManager.notify(book.hashCode(), new NotificationCompat.Builder(this.f21450a, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setSmallIcon(i11).setContentTitle(string).setContentText(strM24730e).setContentIntent(PendingIntent.getActivity(this.f21450a, 0, intentM134722K, 134217728)).setWhen(0L).setOngoing(false).setAutoCancel(true).build());
        }
    }

    /* renamed from: p */
    public final void m25073p() {
        Context context;
        Activity activityM24273k;
        if (this.f21452c == null || (context = this.f21450a) == null || C40040e.m162766t(context, BookShelf.class.getName()) || !C40040e.m162767u(this.f21450a) || !C26117w.m106852d(this.f21452c.getBookExt(), BookFormat.FORMAT_EPUB) || (activityM24273k = C6660m.m24253m().m24273k()) == null || activityM24273k.isFinishing()) {
            return;
        }
        new CustomerDialog(activityM24273k).m24858C(String.format(activityM24273k.getString(C25727R.string.download_book_complete_message), this.f21452c.getTitleWithoutExt())).m24862G(C25727R.string.i_know_download_book, null).m24867L(C25727R.string.read_immediately, new a(activityM24273k)).show();
    }

    public C6848b(Context context, Book book, InterfaceC6834g shelfDao) {
        this.f21450a = context;
        this.f21452c = book;
        this.f21451b = shelfDao;
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        mo23740e(id2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo23744i(final String id2, Context context, long existLength, long totalLength) {
        String str;
        boolean z11;
        if (C3170a.m5386c().m5389d(id2)) {
            return false;
        }
        if (C3170a.f3819d == 3) {
            str = "下载《%s》将耗费您%s流量，是否继续？";
        } else if (C33960f.m137135k(context) && C3170a.f3819d == 1 && totalLength > C28841g.f108546e) {
            str = "正在使用非Wifi环境，将耗费%s流量，是否继续？";
        } else {
            str = "";
            z11 = false;
            if (z11) {
                String str2 = String.format(str, m25069l(totalLength - existLength));
                Intent intent = new Intent(context, (Class<?>) AlertDialogActivity.class);
                intent.setFlags(268435456);
                intent.putExtra("id", id2);
                intent.putExtra("msg", str2);
                if (!Activity.class.isInstance(context)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
            }
            return z11;
        }
        z11 = true;
        if (z11) {
        }
        return z11;
    }

    /* renamed from: o */
    public final void m25072o(String taskId, int status) {
        C6858e c6858eM25090j = C6857d.m25090j(taskId);
        if (c6858eM25090j != null) {
            c6858eM25090j.m25118M(status);
        }
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
    }
}
