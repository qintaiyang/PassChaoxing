package com.chaoxing.mobile;

import ae.C0133a;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import bi.C2980e;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDetailsActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.reader.CReaderCallback;
import com.chaoxing.reader.InterfaceC23720h;
import com.chaoxing.reader.epub.InterfaceC23677r1;
import com.chaoxing.reader.epub.MarkNote;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.phone.C23864a;
import com.chaoxing.reader.util.C23875a0;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.widget.readerex.JobBookEvent2;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import junit.framework.C35212b;
import l30.C37317b;
import mm.C37784b;
import org.greenrobot.eventbus.EventBus;
import p010a9.C0112b;
import p584ft.AbstractC33148h;
import p584ft.C33159s;
import p584ft.C33162v;
import p878q9.C39258a;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p997ur.C40560a;
import tr.C40346d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C19747o implements CReaderCallback {

    /* renamed from: b */
    public static final String f72586b = "https://app.chaoxing.com/t";

    /* renamed from: c */
    public static final String f72587c = "lib_reader_share_";

    /* renamed from: d */
    public static final String f72588d = ".jpg";

    /* renamed from: e */
    public static final int f72589e = 4;

    /* renamed from: a */
    public Application f72590a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.o$a */
    public class a implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ Activity f72591a;

        /* renamed from: b */
        public final /* synthetic */ PageMark f72592b;

        public a(final Activity val$activity, final PageMark val$mark) {
            this.f72591a = val$activity;
            this.f72592b = val$mark;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17337i.m67293t(this.f72591a).m67306Q(this.f72592b.getNoteCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.o$b */
    public class b implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ Activity f72594a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC23677r1 f72595b;

        /* renamed from: c */
        public final /* synthetic */ PageMark f72596c;

        public b(final Activity val$activity, final InterfaceC23677r1 val$noteLoaderCallback, final PageMark val$pageMark) {
            this.f72594a = val$activity;
            this.f72595b = val$noteLoaderCallback;
            this.f72596c = val$pageMark;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            InterfaceC23677r1 interfaceC23677r1;
            if (C26119y.m106919e0(this.f72594a) || (interfaceC23677r1 = this.f72595b) == null) {
                return;
            }
            interfaceC23677r1.mo94982a(C19747o.this.m77747c(note, this.f72596c.getUuid()));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.o$c */
    public class c implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Activity f72598a;

        /* renamed from: b */
        public final /* synthetic */ PageMark f72599b;

        public c(final Activity val$activity, final PageMark val$pageMark) {
            this.f72598a = val$activity;
            this.f72599b = val$pageMark;
        }

        /* renamed from: a */
        public Note m77751a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = C17337i.m67293t(this.f72598a.getApplicationContext()).m67335w(this.f72599b.getNoteCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67335w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM77751a = m77751a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM77751a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.o$d */
    public class d implements InterfaceC40499d<List<MarkNote>> {

        /* renamed from: a */
        public final /* synthetic */ Activity f72601a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC23677r1 f72602b;

        public d(final Activity val$activity, final InterfaceC23677r1 val$noteLoaderCallback) {
            this.f72601a = val$activity;
            this.f72602b = val$noteLoaderCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MarkNote> markNotes) {
            InterfaceC23677r1 interfaceC23677r1;
            if (C26119y.m106919e0(this.f72601a) || (interfaceC23677r1 = this.f72602b) == null) {
                return;
            }
            interfaceC23677r1.mo94983b(markNotes);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.o$e */
    public class e implements InterfaceC40498c<List<MarkNote>> {

        /* renamed from: a */
        public final /* synthetic */ Activity f72604a;

        /* renamed from: b */
        public final /* synthetic */ List f72605b;

        public e(final Activity val$activity, final List val$list) {
            this.f72604a = val$activity;
            this.f72605b = val$list;
        }

        /* renamed from: a */
        public List<MarkNote> m77753a() {
            Note noteM67335w;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            C17337i c17337iM67293t = C17337i.m67293t(this.f72604a);
            for (PageMark pageMark : this.f72605b) {
                if (!TextUtils.isEmpty(pageMark.getNoteCid()) && (noteM67335w = c17337iM67293t.m67335w(pageMark.getNoteCid())) != null) {
                    arrayList.add(C19747o.this.m77747c(noteM67335w, pageMark.getUuid()));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MarkNote> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MarkNote> listM77753a = m77753a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM77753a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.o$f */
    public class f implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f72607a;

        public f(final Context val$appContext) {
            this.f72607a = val$appContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer state) {
            if (state == null) {
                return;
            }
            if (state.intValue() == 1) {
                C6518a.m23606k(this.f72607a, "添加成功").m23623s();
            } else if (state.intValue() == 2) {
                C6518a.m23606k(this.f72607a, "已经加为常用了").m23623s();
            }
        }
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void share(Activity activity, CBook cBook) {
        String extras = cBook.getExtras();
        if (extras != null) {
            try {
                CloudDetailsActivity.m40072e8(activity, (CloudDiskFile1) C0133a.m637b(extras, CloudDiskFile1.class));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public final String m77746b(ScrollView scrollView) {
        String absolutePath = "";
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(scrollView.getWidth(), scrollView.getHeight(), Bitmap.Config.ARGB_4444);
        scrollView.draw(new Canvas(bitmapCreateBitmap));
        try {
            try {
                File file = new File(C39258a.m159705g(scrollView.getContext(), C39258a.f142641e, new String[0]).getDirectory(), f72587c + System.currentTimeMillis() + f72588d);
                if (!file.exists()) {
                    file.createNewFile();
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                absolutePath = file.getAbsolutePath();
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (!bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                return absolutePath;
            } catch (IOException e11) {
                C6335d.m22919d().mo22908e("ReaderCallBackImpl", (String) null, e11);
                if (!bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                return absolutePath;
            }
        } catch (Throwable th2) {
            if (!bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public final MarkNote m77747c(Note note, String markId) {
        MarkNote markNote = new MarkNote();
        if (note != null) {
            markNote.setTitle(note.getTitle());
            markNote.setMarkId(markId);
            markNote.setId(note.getCid());
            markNote.setContent(note.getContent());
        }
        return markNote;
    }

    /* renamed from: d */
    public final String m77748d(PageMark mark) {
        return mark.getFileId() + "," + mark.getContentId() + "," + mark.getOffset() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + mark.getFileId2() + "," + mark.getContentId2() + "," + mark.getOffset2();
    }

    /* renamed from: e */
    public final void m77749e(Activity activity, CBook book, String content, int requestCode) {
        View viewInflate = LayoutInflater.from(activity).inflate(C8207R.layout.lib_epub_share_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.shareContentTv);
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(C8207R.id.shareRoot);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_divider);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.shareBottomLayout);
        scrollView.setDrawingCacheEnabled(true);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C8207R.id.shareBookQrCodeIv);
        scrollView.setDrawingCacheQuality(1048576);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.shareAuthor);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.shareBookAuthor);
        TextView textView4 = (TextView) viewInflate.findViewById(C8207R.id.shareTime);
        TextView textView5 = (TextView) viewInflate.findViewById(C8207R.id.shareBookName);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C8207R.id.shareBookCover);
        textView.setText(content);
        String name = AccountManager.m97946E().m97969F().getName();
        if (!TextUtils.isEmpty(name)) {
            if (name.length() > 4) {
                name = name.substring(0, 4) + C35212b.f133044f;
            }
            textView2.setText(name);
        }
        textView4.setText(new SimpleDateFormat(C37317b.f137893b).format(new Date()));
        if (!TextUtils.isEmpty(book.getSsid())) {
            File fileM134753s = C33162v.m134753s(activity, book.getSsid());
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 1;
            imageView3.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeFile(fileM134753s.getAbsolutePath(), options));
        }
        textView5.setText(String.format(activity.getResources().getString(C8207R.string.lib_epub_share_extracted_from), book.getTitle()));
        if (!TextUtils.isEmpty(book.getAuthor())) {
            textView2.setVisibility(0);
            textView3.setText(book.getAuthor());
        }
        if (TextUtils.isEmpty(book.getPageUrl())) {
            imageView.setVisibility(4);
            linearLayout.setVisibility(8);
            imageView2.setImageBitmap(C2980e.m4419f("https://app.chaoxing.com/t", (int) C6514d.m23592a(activity, 60.0f), (int) C6514d.m23592a(activity, 60.0f)));
        } else {
            imageView.setVisibility(0);
            linearLayout.setVisibility(0);
            imageView2.setImageBitmap(C2980e.m4419f(book.getPageUrl(), (int) C6514d.m23592a(activity, 60.0f), (int) C6514d.m23592a(activity, 60.0f)));
        }
        scrollView.measure(View.MeasureSpec.makeMeasureSpec(C23881f.m97046e(activity), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        scrollView.layout(0, 0, C23881f.m97046e(activity), scrollView.getMeasuredHeight());
        scrollView.buildDrawingCache(true);
        C13449m.m51834X(activity, m77746b(scrollView), "", requestCode);
        scrollView.setDrawingCacheEnabled(false);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void editNote(Activity activity, CBook cBook, PageMark mark, int requestCode) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(39);
        AttBook attBook = new AttBook();
        attBook.setBookAuthor(cBook.getAuthor());
        attBook.setBookContent(mark.getContent());
        attBook.setBookDetailUrl(cBook.getPageUrl());
        attBook.setBookUrl(cBook.getPageUrl());
        attBook.setBookDownUrl(cBook.getDownloadUrl());
        attBook.setBookDXId(cBook.getDxid());
        attBook.setBookType(C40560a.m165030a(cBook.getFormat()));
        attBook.setBookCoverUrl(TextUtils.isEmpty(cBook.getCoverUrl()) ? cBook.getCoverPath() : cBook.getCoverUrl());
        attBook.setBookISBN(cBook.getIsbn());
        attBook.setBookPublishDate(cBook.getPublishDate());
        attBook.setBookPublisher(cBook.getPublisher());
        attBook.setBookTitle(cBook.getTitle());
        attBook.setBookSSId(cBook.getSsid());
        attBook.setBookSubject(cBook.getTitle());
        attBook.setBookChapter(mark.getChapterTitle());
        attBook.setBookExtract(mark.getContent());
        attBook.setBookMark(m77748d(mark));
        attachment.setAtt_book(attBook);
        arrayList.add(attachment);
        String id2 = cBook.getId();
        String title = cBook.getTitle();
        if (TextUtils.isEmpty(cBook.getPageUrl())) {
            arrayList = null;
        }
        C18599q.m73205I(activity, null, id2, title, null, 1, arrayList, false, true, false, false, false, null, true, requestCode, "", mark, cBook, mark.getNoteCid());
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public C40346d getCReaderConfig() {
        C40346d c40346d = new C40346d();
        c40346d.m163802f(C0112b.m560a());
        c40346d.m163801e(C6606a.m24016a(this.f72590a).getDirectory());
        c40346d.m163803g(AbstractC33148h.f127434e);
        c40346d.m163804h(C37784b.m155440f());
        return c40346d;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public Uri getUriForFile(Context context, File file) {
        return FileProvider.getUriForFile(context, C0112b.m560a() + ".appFileProvider", file);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean isShowNote() {
        return C39327a.f143003I;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean isSupportAnalysis(String s11) {
        return "epub".equalsIgnoreCase(s11) || "pdg".equalsIgnoreCase(s11) || "txt".equalsIgnoreCase(s11) || "pdf".equalsIgnoreCase(s11);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void openNote(Activity activity, CBook cBook, PageMark pageMark, int requestCode) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        if (pageMark.getCount() <= 0 || TextUtils.isEmpty(pageMark.getNoteCids())) {
            Intent intent = new Intent(activity, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", pageMark.getNoteCid());
            activity.startActivityForResult(intent, requestCode);
        } else {
            Intent intent2 = new Intent(activity, (Class<?>) EpubSharedNoteActivity.class);
            intent2.putExtra(EpubSharedNoteActivity.f26865a, pageMark.getNoteCids());
            activity.startActivity(intent2);
        }
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void sendReadBookJob(String ssid, int curPageNo, int curPageType, int pages) {
        JobBookEvent2.JobBook jobBook = new JobBookEvent2.JobBook();
        jobBook.setSsid(ssid);
        jobBook.setCurPageNo(curPageNo);
        jobBook.setCurPageType(curPageType);
        jobBook.setPages(pages);
        EventBus.getDefault().post(new JobBookEvent2(jobBook));
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void statisticalAnalysis() {
        MobclickAgent.onEvent(this.f72590a, "openBook");
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void takeNotes(Activity activity, CBook cBook, PageMark mark, int requestCode) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(39);
        AttBook attBook = new AttBook();
        attBook.setBookAuthor(cBook.getAuthor());
        attBook.setBookContent(mark.getContent());
        attBook.setBookDetailUrl(cBook.getPageUrl());
        attBook.setBookUrl(cBook.getPageUrl());
        attBook.setBookDownUrl(cBook.getDownloadUrl());
        attBook.setBookDXId(cBook.getDxid());
        attBook.setBookType(C40560a.m165030a(cBook.getFormat()));
        attBook.setBookCoverUrl(TextUtils.isEmpty(cBook.getCoverUrl()) ? cBook.getCoverPath() : cBook.getCoverUrl());
        attBook.setBookISBN(cBook.getIsbn());
        attBook.setBookPublishDate(cBook.getPublishDate());
        attBook.setBookPublisher(cBook.getPublisher());
        attBook.setBookTitle(cBook.getTitle());
        attBook.setBookSSId(cBook.getSsid());
        attBook.setBookSubject(cBook.getTitle());
        attBook.setBookChapter(mark.getChapterTitle());
        attBook.setBookExtract(mark.getContent());
        attBook.setBookMark(m77748d(mark));
        attachment.setAtt_book(attBook);
        arrayList.add(attachment);
        if (TextUtils.isEmpty(cBook.getPageUrl())) {
            C18599q.m73203G(activity, null, cBook.getId(), cBook.getTitle(), null, 1, null, false, true, false, false, false, null, true, requestCode, mark.getContent(), mark, cBook, "{\"type\":11,\"desc\":\"\"}");
        } else {
            C18599q.m73203G(activity, null, cBook.getId(), cBook.getTitle(), null, 1, arrayList, false, true, false, false, false, null, true, requestCode, "", mark, cBook, "{\"type\":11,\"desc\":\"\"}");
        }
    }

    public C19747o(Application application) {
        this.f72590a = application;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void addCommonRecord(AppCompatActivity activity, CBook cBook) {
        String extras = cBook.getExtras();
        if (C33960f.m137127c(extras)) {
            return;
        }
        Resource resourceM39500q = C10355f0.m39500q((CloudDiskFile1) C0133a.m637b(extras, CloudDiskFile1.class), AccountManager.m97946E().m97969F());
        Context applicationContext = activity.getApplicationContext();
        C20740h.m82046l().m82056j(applicationContext, resourceM39500q).observe(activity, new f(applicationContext));
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void closeCReaderUserDB() {
        C33159s.m134698a();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void deleteNote(Activity activity, CBook cBook, PageMark mark, InterfaceC23720h callback) {
        C40496a.m164886b().mo31222a(new a(activity, mark)).execute();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderBindingInfo(String username, String uniqueId) {
        return C23875a0.m96863f(username, uniqueId);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderCurUserName() {
        return C23875a0.m96865h();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderCurUserRootDir() {
        return C23875a0.m96866i();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderPublicDir() {
        return C23875a0.m96867j();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public SQLiteDatabase getCReaderUserDB() {
        return C33159s.m134700c();
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserId(String username, String uniqueId) {
        return C23875a0.m96872o(username, uniqueId);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserLibInfo(String username, String uniqueId) {
        return C23875a0.m96873p(username, uniqueId);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getCReaderUserNameAll(String username, String uniqueId) {
        return C23875a0.m96874q(username, uniqueId);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public String getUserId() {
        String puid;
        if (!AccountManager.m97946E().m98012c0()) {
            puid = AccountManager.m97946E().m97969F().getPuid();
        } else {
            puid = null;
        }
        if (puid == null) {
            return "";
        }
        return puid;
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void loadNote(Activity activity, CBook cBook, PageMark pageMark, InterfaceC23677r1 noteLoaderCallback) {
        if (!TextUtils.isEmpty(pageMark.getNoteCid())) {
            C40496a.m164886b().mo31222a(new c(activity, pageMark)).mo31205b(new b(activity, noteLoaderCallback, pageMark));
        }
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void loadNotes(Activity activity, CBook cBook, List<PageMark> list, InterfaceC23677r1 noteLoaderCallback) {
        C40496a.m164886b().mo31222a(new e(activity, list)).mo31205b(new d(activity, noteLoaderCallback));
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void setCReaderUserName(String userName) {
        C23875a0.m96853A(!TextUtils.isEmpty(userName));
        C23875a0.m96854B(userName);
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public boolean unzipPdzx(Application application, File pdzx, File output) throws Throwable {
        return C23864a.m96773c(application, pdzx, output, C37784b.m155439e());
    }

    @Override // com.chaoxing.reader.CReaderCallback
    public void share(Activity activity, CBook cBook, String content, int requestCode) {
        m77749e(activity, cBook, content, requestCode);
    }
}
