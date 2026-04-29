package com.chaoxing.bookshelf;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.exifinterface.media.ExifInterface;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.bookshelf.InterfaceContextMenuContextMenuInfoC6658k;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.bookshelf.view.RoundProgressBar;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.download.error.FileAlreadyExistException;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import p064cb.C3170a;
import p584ft.C33161u;
import p584ft.C33162v;
import p962ta.C40263a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookView extends FrameLayout implements View.OnLongClickListener, View.OnClickListener, InterfaceC6842a, InterfaceContextMenuContextMenuInfoC6658k.b {

    /* renamed from: C0 */
    public static final int f20183C0 = 8;

    /* renamed from: P0 */
    public static final DecimalFormat f20184P0 = new DecimalFormat("#,##0.00");

    /* renamed from: S */
    public static final int f20185S = 0;

    /* renamed from: T */
    public static final int f20186T = 1;

    /* renamed from: U */
    public static final int f20187U = 2;

    /* renamed from: V */
    public static final int f20188V = 3;

    /* renamed from: W */
    public static final int f20189W = 4;

    /* renamed from: a0 */
    public static final int f20190a0 = 5;

    /* renamed from: b0 */
    public static final int f20191b0 = 6;

    /* renamed from: c0 */
    public static final int f20192c0 = 7;

    /* renamed from: A */
    public final String f20193A;

    /* renamed from: B */
    public long f20194B;

    /* renamed from: C */
    public int f20195C;

    /* renamed from: D */
    public boolean f20196D;

    /* renamed from: E */
    public View f20197E;

    /* renamed from: F */
    public InterfaceContextMenuContextMenuInfoC6658k.c f20198F;

    /* renamed from: G */
    public Status f20199G;

    /* renamed from: H */
    public InterfaceC6547f f20200H;

    /* renamed from: I */
    public ViewDragHelper f20201I;

    /* renamed from: J */
    public ViewDragHelper.Callback f20202J;

    /* renamed from: K */
    public View f20203K;

    /* renamed from: L */
    public View f20204L;

    /* renamed from: M */
    public int f20205M;

    /* renamed from: N */
    public int f20206N;

    /* renamed from: O */
    public int f20207O;

    /* renamed from: P */
    public int f20208P;

    /* renamed from: Q */
    public int f20209Q;

    /* renamed from: R */
    public Handler f20210R;

    /* renamed from: a */
    public InterfaceContextMenuContextMenuInfoC6658k.a f20211a;

    /* renamed from: b */
    public Context f20212b;

    /* renamed from: c */
    public InterfaceC6831d f20213c;

    /* renamed from: d */
    public Book f20214d;

    /* renamed from: e */
    public int f20215e;

    /* renamed from: f */
    public C40263a f20216f;

    /* renamed from: g */
    public RoundProgressBar f20217g;

    /* renamed from: h */
    public ImageView f20218h;

    /* renamed from: i */
    public ImageView f20219i;

    /* renamed from: j */
    public TextView f20220j;

    /* renamed from: k */
    public TextView f20221k;

    /* renamed from: l */
    public View f20222l;

    /* renamed from: m */
    public TextView f20223m;

    /* renamed from: n */
    public TextView f20224n;

    /* renamed from: o */
    public TextView f20225o;

    /* renamed from: p */
    public ImageView f20226p;

    /* renamed from: q */
    public boolean f20227q;

    /* renamed from: r */
    public LayoutInflater f20228r;

    /* renamed from: s */
    public boolean f20229s;

    /* renamed from: t */
    public int f20230t;

    /* renamed from: u */
    public int f20231u;

    /* renamed from: v */
    public ImageView f20232v;

    /* renamed from: w */
    public ImageView f20233w;

    /* renamed from: x */
    public TextView f20234x;

    /* renamed from: y */
    public LinearLayout f20235y;

    /* renamed from: z */
    public LinearLayout f20236z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        Close,
        Open,
        Swiping
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookView$a */
    public class C6542a extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            if (xvel == 0.0f && BookView.this.f20204L.getLeft() < (-BookView.this.f20205M) * 0.5f) {
                BookView.this.m23798Y();
            } else if (xvel < 0.0f) {
                BookView.this.m23798Y();
            } else {
                BookView.this.m23786L();
            }
        }

        public C6542a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            if (child == BookView.this.f20204L) {
                if (left < (-BookView.this.f20205M)) {
                    return -BookView.this.f20205M;
                }
                if (left > 0) {
                    return 0;
                }
            } else if (child == BookView.this.f20203K) {
                if (left < BookView.this.f20206N - BookView.this.f20205M) {
                    return BookView.this.f20206N - BookView.this.f20205M;
                }
                if (left > BookView.this.f20206N) {
                    return BookView.this.f20206N;
                }
            }
            return left;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return BookView.this.f20205M;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top2, int dx2, int dy2) {
            if (changedView == BookView.this.f20204L) {
                BookView.this.f20203K.layout(BookView.this.f20203K.getLeft() + dx2, BookView.this.f20203K.getTop(), BookView.this.f20203K.getRight() + dx2, BookView.this.f20203K.getBottom());
            } else if (changedView == BookView.this.f20203K) {
                BookView.this.f20204L.offsetLeftAndRight(dx2);
            }
            BookView.this.m23790P();
            BookView.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return BookView.this.f20229s;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookView$b */
    public class ViewOnClickListenerC6543b implements View.OnClickListener {
        public ViewOnClickListenerC6543b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookView.this.m23797X(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookView$c */
    public class ViewOnLongClickListenerC6544c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC6544c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (BookView.this.f20198F != null) {
                BookView.this.f20198F.m24223a(BookView.this);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookView$d */
    public class C6545d extends Thread {
        final /* synthetic */ Book val$book;

        public C6545d(final Book val$book) {
            this.val$book = val$book;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                if ((1 << BookView.this.f20230t) > 64) {
                    BookView.this.f20230t = 0;
                }
                BookView.m23758A(BookView.this);
                Thread.sleep(r0 * 500);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            Intent intent = new Intent("com.fanzhou.bookshelf.BookShelf.ResumeDownloadBroadcastReceiver");
            intent.putExtra(RenameBookActivity.f20441j, this.val$book.getSsid());
            LocalBroadcastManager.getInstance(BookView.this.f20212b).sendBroadcast(intent);
            BookView.m23760C(BookView.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.BookView$e */
    public class HandlerC6546e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC6546e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Throwable th2;
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 0:
                    BookView.this.f20235y.setVisibility(0);
                    BookView.this.f20217g.setVisibility(0);
                    BookView.this.getCoverDrawable().m163464j(true);
                    BookView.this.getCoverDrawable().m163466l(false);
                    BookView.this.f20220j.setVisibility(0);
                    break;
                case 1:
                    if (BookView.this.f20214d.completed == 1) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    BookView.this.f20210R.removeMessages(1);
                    BookView.this.f20220j.setVisibility(0);
                    BookView.this.f20234x.setVisibility(0);
                    BookView.this.f20233w.setVisibility(4);
                    BookView.this.f20234x.setText(String.format("%d%%", Integer.valueOf(BookView.this.f20215e)));
                    if (BookView.this.f20215e >= 0) {
                        BookView.this.f20217g.setProgress(BookView.this.f20215e);
                        break;
                    }
                    break;
                case 2:
                    BookView.this.f20214d.completed = 1;
                    if (BookView.this.f20214d.downloadTime > 0) {
                        new SqliteShelfDao(BookView.this.f20212b).updateCompletedFlag(BookView.this.f20214d.ssid, BookView.this.f20214d.downloadTime);
                    } else {
                        new SqliteShelfDao(BookView.this.f20212b).updateCompletedFlag(BookView.this.f20214d.ssid);
                    }
                    BookView bookView = BookView.this;
                    bookView.f20220j.setVisibility(bookView.f20195C);
                    BookView.this.getCoverDrawable().m163464j(false);
                    BookView.this.getCoverDrawable().m163466l(false);
                    BookView.this.f20235y.setVisibility(8);
                    BookView.this.f20217g.setVisibility(8);
                    C6660m.m24253m().m24285x(BookView.this.f20214d.ssid);
                    BookView bookView2 = BookView.this;
                    bookView2.setBookDownloadTime(bookView2.f20214d.downloadTime);
                    break;
                case 3:
                    if (BookView.this.f20214d.completed == 1) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    BookView.this.getCoverDrawable().m163466l(true);
                    BookView.this.getCoverDrawable().m163464j(false);
                    BookView.this.f20234x.setVisibility(4);
                    BookView.this.f20234x.setText(String.format("%d%%", Integer.valueOf(BookView.this.f20215e)));
                    if (BookView.this.f20215e >= 0) {
                        BookView.this.f20217g.setProgress(BookView.this.f20215e);
                    }
                    BookView.this.f20233w.setVisibility(0);
                    break;
                case 4:
                    if (BookView.this.f20214d.completed == 1) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    BookView.this.getCoverDrawable().m163466l(false);
                    BookView.this.getCoverDrawable().m163464j(true);
                    BookView.this.f20233w.setVisibility(4);
                    BookView.this.f20234x.setText(String.format("%d%%", Integer.valueOf(BookView.this.f20215e)));
                    if (BookView.this.f20215e >= 0) {
                        BookView.this.f20217g.setProgress(BookView.this.f20215e);
                    }
                    BookView.this.f20234x.setVisibility(0);
                    break;
                case 6:
                    BookView.this.f20234x.setText("等待下载");
                    break;
                case 7:
                    BookView.this.getCoverDrawable().m163466l(true);
                    BookView.this.getCoverDrawable().m163464j(false);
                    BookView.this.f20234x.setVisibility(0);
                    BookView.this.f20234x.setText("下载出错");
                    BookView.this.f20233w.setVisibility(0);
                    Object obj = msg.obj;
                    if (obj != null && (obj instanceof Throwable)) {
                        th2 = (Throwable) obj;
                    } else {
                        th2 = null;
                    }
                    C6660m.m24253m().m24287z(BookView.this.f20212b, BookView.this.f20214d, th2);
                    break;
                case 8:
                    BookView.this.f20234x.setText(String.format("%d%%", Integer.valueOf(BookView.this.f20215e)));
                    if (BookView.this.f20215e >= 0) {
                        BookView.this.f20217g.setProgress(BookView.this.f20215e);
                        break;
                    }
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.BookView$f */
    public interface InterfaceC6547f {
        /* renamed from: a */
        void m23807a(BookView layout);

        /* renamed from: b */
        void m23808b(BookView layout);

        /* renamed from: c */
        void m23809c(BookView layout);

        /* renamed from: d */
        void m23810d(BookView layout);
    }

    public BookView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20212b = null;
        this.f20215e = 0;
        this.f20227q = false;
        this.f20229s = true;
        this.f20230t = 0;
        this.f20231u = 0;
        this.f20193A = BookView.class.getSimpleName();
        this.f20196D = false;
        this.f20199G = Status.Close;
        this.f20202J = new C6542a();
        this.f20210R = new HandlerC6546e();
        this.f20212b = context;
        this.f20216f = new C40263a(this.f20212b);
        this.f20201I = ViewDragHelper.create(this, this.f20202J);
    }

    /* renamed from: K */
    public void m23785K() {
        this.f20214d = null;
        this.f20215e = 0;
    }

    /* renamed from: L */
    public void m23786L() {
        m23787M(true);
    }

    /* renamed from: M */
    public void m23787M(boolean isSmooth) {
        if (!isSmooth) {
            m23796W(false);
        } else if (this.f20201I.smoothSlideViewTo(this.f20204L, 0, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: O */
    public final Rect m23789O(boolean isOpen) {
        int i11 = isOpen ? -this.f20205M : 0;
        return new Rect(i11, 0, this.f20206N + i11, this.f20207O);
    }

    /* renamed from: Y */
    public void m23798Y() {
        m23799Z(true);
    }

    public void setInEditMode(boolean b11) {
        if (!b11 || m23793T()) {
            getCoverDrawable().m163463i(false);
            this.f20226p.setVisibility(8);
            this.f20233w.setVisibility(0);
        } else {
            getCoverDrawable().m163463i(true);
            this.f20226p.setVisibility(0);
            if (this.f20235y.getVisibility() == 0) {
                this.f20233w.setVisibility(4);
            }
        }
        if (this.f20227q && m23793T()) {
            setVisibility(4);
        } else {
            setVisibility(0);
        }
        if (b11) {
            return;
        }
        setBookSelected(b11);
    }

    /* renamed from: A */
    public static /* synthetic */ int m23758A(BookView bookView) {
        int i11 = bookView.f20230t + 1;
        bookView.f20230t = i11;
        return i11;
    }

    /* renamed from: C */
    public static /* synthetic */ int m23760C(BookView bookView) {
        int i11 = bookView.f20231u;
        bookView.f20231u = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBookDownloadTime(long time) {
        if (time <= 0) {
            this.f20224n.setVisibility(8);
            return;
        }
        this.f20224n.setVisibility(8);
        this.f20224n.setText(new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)));
    }

    /* renamed from: F */
    public void m23780F(final Book book) {
        new C6545d(book).start();
    }

    /* renamed from: G */
    public String m23781G(int btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return f20184P0.format(f11) + strArr[i11];
    }

    /* renamed from: H */
    public final void m23782H(int bookWidth, int bookHeight) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f20218h.getLayoutParams();
        layoutParams.height = bookHeight;
        layoutParams.width = bookWidth;
        this.f20218h.requestLayout();
    }

    /* renamed from: J */
    public void m23784J(Book book, float progress) {
        if (book.ssid.equals(BookShelfFragment.f20179q)) {
            return;
        }
        if (progress >= 0.0f) {
            if (progress == 0.0f) {
                this.f20223m.setText(C25727R.string.not_read);
                return;
            }
            this.f20223m.setText("已读" + ((int) Math.ceil(progress)) + C34306j.f129810a);
            return;
        }
        Book book2 = this.f20213c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
        if (book2 != null) {
            int i11 = book2.startPage;
            int i12 = book2.pageNum;
            if (i11 <= 0) {
                this.f20223m.setText(C25727R.string.not_read);
                return;
            }
            if (i12 <= 0 || i12 < i11) {
                this.f20223m.setText(C25727R.string.not_read);
                return;
            }
            if (i12 == i11) {
                this.f20223m.setText("已读100%");
            }
            double d11 = (i11 / i12) * 100.0d;
            if (d11 < 1.0d) {
                this.f20223m.setText("已读1%");
                return;
            }
            this.f20223m.setText("已读" + new BigDecimal(d11).setScale(0, 4) + C34306j.f129810a);
        }
    }

    /* renamed from: N */
    public final Rect m23788N(Rect rect) {
        int i11 = rect.right;
        return new Rect(i11, 0, this.f20205M + i11, this.f20207O);
    }

    /* renamed from: P */
    public void m23790P() {
        InterfaceC6547f interfaceC6547f;
        Status status = this.f20199G;
        Status statusM23806e0 = m23806e0();
        this.f20199G = statusM23806e0;
        if (status == statusM23806e0 || (interfaceC6547f = this.f20200H) == null) {
            return;
        }
        Status status2 = Status.Open;
        if (statusM23806e0 == status2) {
            interfaceC6547f.m23809c(this);
            return;
        }
        Status status3 = Status.Close;
        if (statusM23806e0 == status3) {
            interfaceC6547f.m23807a(this);
            return;
        }
        if (statusM23806e0 == Status.Swiping) {
            if (status == status3) {
                interfaceC6547f.m23810d(this);
            } else if (status == status2) {
                interfaceC6547f.m23808b(this);
            }
        }
    }

    /* renamed from: Q */
    public String m23791Q(long bytes) {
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

    /* renamed from: T */
    public boolean m23793T() {
        return this.f20214d.getSsid().equals(BookShelfFragment.f20179q);
    }

    /* renamed from: U */
    public boolean m23794U() {
        return this.f20196D;
    }

    /* renamed from: V */
    public boolean m23795V() {
        return this.f20199G == Status.Open;
    }

    /* renamed from: Z */
    public void m23799Z(boolean isSmooth) {
        int i11 = -this.f20205M;
        if (!isSmooth) {
            m23796W(false);
        } else if (this.f20201I.smoothSlideViewTo(this.f20204L, i11, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        Book book = this.f20214d;
        if (book.completed == 1) {
            return;
        }
        book.completed = 2;
        new C6619i(this.f20212b).updateCompletedFlag(this.f20214d.ssid, 2);
        setProgressColor(true);
    }

    /* renamed from: c0 */
    public void m23804c0() {
        Book book = this.f20214d;
        if (book == null) {
            return;
        }
        if (book.getCompleted() == 0) {
            this.f20210R.sendEmptyMessage(1);
            this.f20235y.setVisibility(0);
            this.f20217g.setVisibility(0);
        } else if (this.f20214d.getCompleted() == 2) {
            this.f20210R.sendEmptyMessage(3);
            this.f20235y.setVisibility(0);
            this.f20217g.setVisibility(0);
        } else if (this.f20214d.getCompleted() == 1) {
            this.f20210R.sendEmptyMessage(2);
            this.f20235y.setVisibility(8);
            this.f20217g.setVisibility(8);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        if (id2.equals(String.valueOf(this.f20214d.ssid))) {
            this.f20214d.downloadTime = System.currentTimeMillis();
            this.f20210R.sendEmptyMessage(2);
            this.f20210R.removeMessages(1);
            this.f20210R.removeMessages(3);
            this.f20210R.removeMessages(4);
            C3170a.m5386c().m5388b(id2);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String id2) {
        this.f20214d.completed = 0;
        this.f20210R.sendEmptyMessage(0);
    }

    /* renamed from: e0 */
    public final Status m23806e0() {
        int left = this.f20204L.getLeft();
        return left == 0 ? Status.Close : left == (-this.f20205M) ? Status.Open : Status.Swiping;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        this.f20210R.sendEmptyMessage(6);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
        if (id2.equals(this.f20214d.ssid)) {
            this.f20194B = totalLength;
            this.f20215e = totalLength == 0 ? 0 : (int) ((existLength * 100) / totalLength);
            this.f20210R.sendEmptyMessage(1);
        }
    }

    public Book getBook() {
        return this.f20214d;
    }

    public C40263a getCoverDrawable() {
        return this.f20216f;
    }

    public View getCoverView() {
        return this.f20218h;
    }

    public ImageView getDeleter() {
        return this.f20232v;
    }

    public View getDividerLine() {
        return this.f20197E;
    }

    public InterfaceC6547f getOnSwipeListener() {
        return this.f20200H;
    }

    public int getProcessLayoutId() {
        return C25727R.layout.book_dl_process;
    }

    public Status getStatus() {
        return this.f20199G;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
        this.f20210R.obtainMessage(5, C33162v.m134752r(getContext(), this.f20214d)).sendToTarget();
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(String id2, Context context, long existLength, long totalLength) {
        this.f20194B = totalLength;
        this.f20215e = totalLength == 0 ? 0 : (int) ((existLength * 100) / totalLength);
        if (C33960f.m137135k(this.f20212b) && C3170a.f3819d == 1 && !C3170a.m5386c().m5389d(id2)) {
            this.f20210R.sendEmptyMessage(3);
        } else {
            this.f20210R.sendEmptyMessage(8);
        }
        return false;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return this.f20227q;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f20226p.isSelected();
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        if (id2.equals(this.f20214d.ssid)) {
            Book book = this.f20214d;
            if (book.completed == 1) {
                return;
            }
            if (error instanceof FileAlreadyExistException) {
                mo23739d(id2);
            } else {
                book.completed = 2;
                this.f20210R.obtainMessage(7, error).sendToTarget();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return this.f20201I.shouldInterceptTouchEvent(ev2);
    }

    public void setAdjustBookCover(boolean isAdjustBookCover) {
        this.f20196D = isAdjustBookCover;
    }

    public void setBook(Book book) {
        this.f20214d = book;
    }

    public void setBookDao(InterfaceC6831d bookDao) {
        this.f20213c = bookDao;
    }

    public void setBookSelected(boolean selected) {
        this.f20226p.setSelected(selected);
        this.f20211a.m24222i(this.f20214d, selected);
    }

    public void setCanSlide(boolean canSlide) {
        this.f20229s = canSlide;
    }

    public void setCoverBackground(int resId) {
        this.f20218h.setBackgroundResource(resId);
    }

    public void setCoverDrawable(C40263a coverDrawable) {
        this.f20216f = coverDrawable;
    }

    public void setDeleter(ImageView deleter) {
        this.f20232v = deleter;
    }

    public void setEventAdapter(InterfaceContextMenuContextMenuInfoC6658k.a eventAdapter) {
        this.f20211a = eventAdapter;
    }

    public void setIvLoading(int in2) {
        this.f20233w.setVisibility(in2);
    }

    public void setOnBookViewLongClickListener(InterfaceContextMenuContextMenuInfoC6658k.c onBookViewLongClickListener) {
        this.f20198F = onBookViewLongClickListener;
    }

    public void setOnSwipeListener(InterfaceC6547f onSwipeListener) {
        this.f20200H = onSwipeListener;
    }

    public void setProgressColor(boolean isError) {
        this.f20210R.sendEmptyMessage(isError ? 3 : 4);
    }

    public void setStatus(Status status) {
        this.f20199G = status;
    }

    public void setSubjectAuthor(String author) {
        this.f20223m.setText(author);
    }

    public void setTvLoadSize(int in2) {
        this.f20234x.setVisibility(in2);
    }

    /* renamed from: R */
    public static final int m23762R(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    /* renamed from: E */
    public final void m23779E(Bitmap bmp) throws Resources.NotFoundException {
        int width = bmp.getWidth();
        int height = bmp.getHeight();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C25727R.dimen.grid_item_width);
        m23782H(dimensionPixelSize, (height * dimensionPixelSize) / width);
    }

    /* renamed from: I */
    public void mo23783I(Book book, Bitmap cover, Bitmap defaultCover) throws Resources.NotFoundException {
        if (book.getSsid().equals(BookShelfFragment.f20179q)) {
            this.f20195C = 8;
            this.f20218h.setBackgroundResource(R.color.transparent);
            m23782H(-1, -1);
            this.f20216f.m163462h(null);
            this.f20218h.setImageDrawable(this.f20216f);
            this.f20219i.setVisibility(0);
            this.f20220j.setVisibility(4);
            this.f20225o.setVisibility(4);
            this.f20223m.setVisibility(4);
            this.f20224n.setVisibility(8);
            return;
        }
        String titleWithoutExt = book.getTitleWithoutExt();
        this.f20220j.setText(titleWithoutExt);
        String author = book.getAuthor();
        this.f20221k.setText(author);
        if (C33960f.m137127c(author)) {
            this.f20221k.setVisibility(8);
            this.f20222l.setVisibility(8);
        } else {
            this.f20221k.setVisibility(0);
            this.f20222l.setVisibility(0);
        }
        String str = book.cover;
        if (!C26117w.m106867s(str)) {
            C26119y.m106940p(this.f20212b, str, this.f20218h);
            this.f20225o.setVisibility(8);
        } else {
            File fileM134744y = C33161u.m134744y(getContext(), book);
            if (fileM134744y != null && fileM134744y.exists()) {
                C26119y.m106940p(this.f20212b, Uri.fromFile(fileM134744y).toString(), this.f20218h);
            } else {
                String[] stringArray = this.f20212b.getResources().getStringArray(C25727R.array.default_book_covers);
                this.f20218h.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeResource(this.f20212b.getResources(), m23762R(this.f20212b, stringArray[Math.abs(book.hashCode()) % stringArray.length])));
                this.f20225o.setText(titleWithoutExt);
                this.f20225o.setVisibility(0);
            }
        }
        this.f20223m.setVisibility(0);
        this.f20195C = 0;
        this.f20219i.setVisibility(4);
        this.f20220j.setVisibility(0);
        setBookDownloadTime(book.downloadTime);
        invalidate();
    }

    /* renamed from: W */
    public final void m23796W(boolean isOpen) {
        Rect rectM23789O = m23789O(isOpen);
        this.f20204L.layout(rectM23789O.left, rectM23789O.top, rectM23789O.right, rectM23789O.bottom);
        Rect rectM23788N = m23788N(rectM23789O);
        this.f20203K.layout(rectM23788N.left, rectM23788N.top, rectM23788N.right, rectM23788N.bottom);
        bringChildToFront(this.f20204L);
    }

    /* renamed from: X */
    public void m23797X(View v11) {
        Book book;
        if (isInEditMode()) {
            if (!m23793T()) {
                m23805d0();
                return;
            }
            return;
        }
        if (!m23793T() && (book = this.f20214d) != null) {
            int i11 = book.book_source;
            if (i11 == 12) {
                int i12 = book.completed;
                if (i12 == 1) {
                    Book book2 = this.f20213c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
                    if (book2 != null) {
                        C6660m.m24253m().m24257D(this.f20212b, book2);
                        return;
                    }
                    return;
                }
                if (i12 == 2) {
                    this.f20211a.m24219f(book.ssid, this);
                    return;
                } else {
                    if (i12 == 0) {
                        this.f20211a.m24221h(book.ssid, this);
                        return;
                    }
                    return;
                }
            }
            if (i11 == 13) {
                int i13 = book.completed;
                if (i13 == 1) {
                    Book book3 = this.f20213c.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER);
                    if (book3 != null) {
                        C6660m.m24253m().m24258E(this.f20212b, book3);
                        return;
                    }
                    return;
                }
                if (i13 == 2) {
                    this.f20211a.m24219f(book.ssid, this);
                    return;
                } else {
                    if (i13 == 0) {
                        this.f20211a.m24221h(book.ssid, this);
                        return;
                    }
                    return;
                }
            }
            int i14 = book.completed;
            if (i14 == 1) {
                this.f20211a.m24217d(book.ssid, this);
            } else if (i14 == 2) {
                this.f20211a.m24219f(book.ssid, this);
            } else if (i14 == 0) {
                this.f20211a.m24221h(book.ssid, this);
            }
        }
    }

    /* renamed from: a0 */
    public String m23801a0(Book book, int exsitBytes, int totalBytes) {
        return m23781G(exsitBytes);
    }

    /* renamed from: b0 */
    public void mo23802b0() {
        getCoverDrawable().m163464j(false);
        getCoverDrawable().m163466l(false);
        this.f20235y.setVisibility(8);
        this.f20217g.setVisibility(8);
        this.f20215e = 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f20201I.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
            postInvalidate();
        }
    }

    /* renamed from: d0 */
    public void m23805d0() {
        setBookSelected(!isSelected());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceContextMenuContextMenuInfoC6658k.a aVar = this.f20211a;
        if (aVar != null) {
            aVar.m24214a(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        m23797X(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceContextMenuContextMenuInfoC6658k.a aVar = this.f20211a;
        if (aVar != null) {
            aVar.m24215b(this);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f20203K = getChildAt(0);
        this.f20204L = getChildAt(1);
        this.f20236z = (LinearLayout) findViewById(C25727R.id.bookViewLayout);
        this.f20219i = (ImageView) findViewById(C25727R.id.booK_add);
        this.f20218h = (ImageView) findViewById(C25727R.id.book_cover);
        this.f20220j = (TextView) findViewById(C25727R.id.book_name);
        this.f20221k = (TextView) findViewById(C25727R.id.tv_author);
        this.f20222l = findViewById(C25727R.id.split_line);
        this.f20225o = (TextView) findViewById(C25727R.id.book_name_on_cover);
        this.f20223m = (TextView) findViewById(C25727R.id.book_read_progress);
        this.f20224n = (TextView) findViewById(C25727R.id.book_download_time);
        this.f20226p = (ImageView) findViewById(C25727R.id.edit_selected);
        this.f20232v = (ImageView) findViewById(C25727R.id.deleter);
        this.f20233w = (ImageView) findViewById(C25727R.id.load_state);
        this.f20234x = (TextView) findViewById(C25727R.id.load_size);
        this.f20235y = (LinearLayout) findViewById(C25727R.id.loading_info_layout);
        ImageView imageView = this.f20232v;
        if (imageView != null) {
            imageView.setTag((BookView) getParent());
        }
        RoundProgressBar roundProgressBar = (RoundProgressBar) findViewById(C25727R.id.book_progressbar);
        this.f20217g = roundProgressBar;
        if (roundProgressBar != null) {
            this.f20233w.setImageResource(C25727R.drawable.ic_book_shlef_progress_pause);
            this.f20233w.setVisibility(0);
            this.f20217g.setVisibility(4);
        }
        this.f20234x.setVisibility(4);
        this.f20197E = findViewById(C25727R.id.divider_line);
        this.f20236z.setOnClickListener(new ViewOnClickListenerC6543b());
        this.f20236z.setOnLongClickListener(new ViewOnLongClickListenerC6544c());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        m23796W(false);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        NBSActionInstrumentation.onLongClickEventEnter(v11);
        if (this.f20214d.ssid.equals(BookShelfFragment.f20179q)) {
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
        if (isInEditMode()) {
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
        this.f20211a.m24216c();
        NBSActionInstrumentation.onLongClickEventExit();
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f20205M = this.f20203K.getMeasuredWidth();
        this.f20206N = getMeasuredWidth();
        this.f20207O = getMeasuredHeight();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && !this.f20227q) {
                    getCoverDrawable().m163463i(false);
                }
            } else {
                if (!this.f20227q) {
                    getCoverDrawable().m163463i(false);
                }
                if (Math.abs(event.getX() - this.f20208P) < 5.0f && Math.abs(event.getY() - this.f20209Q) < 5.0f) {
                    this.f20208P = 0;
                    this.f20209Q = 0;
                    return true;
                }
            }
        } else {
            if (!this.f20227q) {
                getCoverDrawable().m163463i(true);
            }
            this.f20208P = (int) event.getX();
            this.f20209Q = (int) event.getY();
        }
        this.f20201I.processTouchEvent(event);
        return true;
    }

    public BookView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: S */
    public void mo23792S(int position) {
    }

    public BookView(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.bookshelf.InterfaceContextMenuContextMenuInfoC6658k.b
    /* renamed from: a */
    public void mo23800a() {
    }

    @Override // com.chaoxing.bookshelf.InterfaceContextMenuContextMenuInfoC6658k.b
    /* renamed from: c */
    public void mo23803c() {
    }

    public ViewGroup getProcessContainer() {
        return this;
    }
}
