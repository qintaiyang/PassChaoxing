package com.chaoxing.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.chaoxing.CloudService;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.document.CloudSetsEx;
import com.chaoxing.reader.bookreader.C23508a;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23515h;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.note.C23760b;
import com.chaoxing.reader.note.NoteContainer;
import com.chaoxing.reader.note.NotePopViewContainer;
import com.chaoxing.reader.note.NoteView;
import com.chaoxing.reader.note.PdfNoteView;
import com.chaoxing.reader.util.C23875a0;
import com.chaoxing.reader.util.C23889n;
import com.chaoxing.reader.util.C23891p;
import com.chaoxing.util.Security;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.w3c.dom.DOMException;
import p1059wq.C41225c;
import p584ft.C33156p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadNoteManager implements InterfaceC23515h {
    private List<Map<String, Object>> lineSizeList;
    private InterfaceC23517j mActionListener;
    private C23512e mBookReaderInfo;
    private Context mContext;
    public NoteContainer mNoteContainer;
    public NotePopViewContainer mNotePopViewContainer;
    public NoteView mNoteView;
    public C23889n mNoteXmlParser;
    public PdfNoteView mPdfNoteView;
    public C23891p mPdfNoteXmlParser;
    public ReadNoteListManager mReadNoteListManager;
    public String nowUserNotePath;
    public String nowUserPdfNotePath;
    private List<Map<String, Object>> oldNoteList;
    public String openBookNoteMd5;
    public String openBookOldNoteMd5;
    public CloudNotifyReceiver rnfReceiver;
    private int share_note = 0;
    private boolean isMyNote = true;
    private boolean mViewNote = true;
    private String queryUserName = "";
    private int[] lineSizes = {2, 5, 10};
    private Handler noteHandler = new Handler(new NoteHandler());
    private View.OnClickListener mNoteListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteManager.2
        @Override // android.view.View.OnClickListener
        public void onClick(View btn) {
            NBSActionInstrumentation.onClickEventEnter(btn);
            if (btn.getId() == C25727R.id.go_note_button) {
                if (!ReadNoteManager.this.isMyNote) {
                    C6518a.m23605j(ReadNoteManager.this.mContext, C25727R.string.switch_note_tip).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else if (!ReadNoteManager.this.mViewNote) {
                    C6518a.m23605j(ReadNoteManager.this.mContext, C25727R.string.view_note_tip).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    ReadNoteManager.this.showNoteView(true);
                    ReadNoteManager.this.mNoteView.m95975t();
                    ReadNoteManager.this.setNoteConfig();
                    ReadNoteManager.this.mNoteContainer.setVisibility(0);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CloudNotifyReceiver extends BroadcastReceiver {
        public CloudNotifyReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            Bundle extras = intent.getExtras();
            int i11 = extras.getInt("cloud_notify_type", 0);
            if (i11 != 1) {
                if (i11 == 2) {
                    String string = extras.getString("share_list");
                    if (string != null && string.length() > 0) {
                        ReadNoteManager.this.mReadNoteListManager.setUserList(string);
                        return;
                    }
                    return;
                }
                if (i11 != 3 && i11 != 4) {
                    if (i11 == 5) {
                        ReadNoteManager.this.share_note = extras.getInt("share_status", 0);
                        return;
                    }
                    String string2 = extras.getString("note_file");
                    int i12 = extras.getInt("dshare", 0);
                    if (string2 != null && string2.length() > 0) {
                        if ((ReadNoteManager.this.isMyNote && i12 == 0) || (!ReadNoteManager.this.isMyNote && i12 == 1)) {
                            if (ReadNoteManager.this.mBookReaderInfo.m94704D()) {
                                String string3 = extras.getString("note_ex_file");
                                if (string2.length() > 0) {
                                    ReadNoteManager.this.reloadNoteFile(string3);
                                }
                                ReadNoteManager.this.reloadPdfNoteFile(string2);
                            } else {
                                ReadNoteManager.this.reloadNoteFile(string2);
                            }
                        }
                        ReadNoteManager.this.mReadNoteListManager.refreshNoteList();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NoteHandler implements Handler.Callback {
        public NoteHandler() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) throws Throwable {
            int i11 = msg.what;
            if (i11 == 0) {
                ReadNoteManager.this.shareMyNote(msg.arg1);
            } else if (i11 == 1) {
                ReadNoteManager.this.mActionListener.m94801a(new PageInfo(msg.arg1, msg.arg2));
            } else if (i11 == 2) {
                ReadNoteManager.this.isMyNote = false;
                ReadNoteManager readNoteManager = ReadNoteManager.this;
                PdfNoteView pdfNoteView = readNoteManager.mPdfNoteView;
                if (pdfNoteView != null) {
                    pdfNoteView.setMyNote(readNoteManager.isMyNote);
                }
                ReadNoteManager.this.getUserSharedNote((String) msg.obj);
            } else if (i11 != 3) {
                if (i11 == 4) {
                    ReadNoteManager.this.isMyNote = false;
                    ReadNoteManager readNoteManager2 = ReadNoteManager.this;
                    PdfNoteView pdfNoteView2 = readNoteManager2.mPdfNoteView;
                    if (pdfNoteView2 != null) {
                        pdfNoteView2.setMyNote(readNoteManager2.isMyNote);
                    }
                    ReadNoteManager.this.cloudUserData(4);
                    String str = (String) msg.obj;
                    if (str != null && str.length() > 0) {
                        ReadNoteManager.this.getShareNoteFromCloud(str);
                    }
                    ReadNoteManager.this.mReadNoteListManager.notifyDataSetChanged();
                }
            } else if (!ReadNoteManager.this.isMyNote) {
                ReadNoteManager.this.isMyNote = true;
                ReadNoteManager readNoteManager3 = ReadNoteManager.this;
                PdfNoteView pdfNoteView3 = readNoteManager3.mPdfNoteView;
                if (pdfNoteView3 != null) {
                    pdfNoteView3.setMyNote(readNoteManager3.isMyNote);
                }
                if (ReadNoteManager.this.mBookReaderInfo.m94704D()) {
                    ReadNoteManager readNoteManager4 = ReadNoteManager.this;
                    readNoteManager4.reloadPdfNoteFile(readNoteManager4.nowUserPdfNotePath);
                }
                ReadNoteManager readNoteManager5 = ReadNoteManager.this;
                readNoteManager5.reloadNoteFile(readNoteManager5.nowUserNotePath);
                ReadNoteManager.this.mReadNoteListManager.refreshNoteList();
            }
            return true;
        }
    }

    private void noteCompleted() {
        showNoteView(false);
        this.mNoteView.m95976u();
        NoteView noteView = this.mNoteView;
        noteView.f88627b = 0;
        noteView.m95974s();
        this.mNotePopViewContainer.setSelectedNote(null);
        this.mNoteXmlParser.m97132e(0);
    }

    private void viewNote(boolean vis) {
        if (vis) {
            NoteContainer noteContainer = this.mNoteContainer;
            noteContainer.f88504u = true;
            noteContainer.setVisibility(0);
            this.mPdfNoteView.setVisibility(0);
            return;
        }
        NoteContainer noteContainer2 = this.mNoteContainer;
        noteContainer2.f88504u = false;
        noteContainer2.setVisibility(8);
        this.mPdfNoteView.setVisibility(8);
    }

    private void clearPdfNoteList() {
        PdfNoteView pdfNoteView;
        if (this.mBookReaderInfo.m94704D() && (pdfNoteView = this.mPdfNoteView) != null) {
            pdfNoteView.m96051V();
        }
    }

    private String getFileMd5(String filePath) throws IOException {
        String str;
        FileInputStream fileInputStream;
        String str2 = "";
        try {
            fileInputStream = new FileInputStream(filePath);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            str = new String(bArr, StandardCharsets.US_ASCII);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            str2 = str;
            e.printStackTrace();
            str = str2;
            return new Security().MakeAuthCodeV1(str);
        }
        return new Security().MakeAuthCodeV1(str);
    }

    private int getNoteColor() {
        return this.mBookReaderInfo.f87402S.m94675b("noteColor", 0);
    }

    private int getNoteLineSize() {
        return this.mBookReaderInfo.f87402S.m94675b("noteLineSize", 0);
    }

    private int getNoteStyle() {
        return this.mBookReaderInfo.f87402S.m94675b("noteStyle", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserSharedNote(String userName) throws Throwable {
        C33156p.m134655F(this.mContext);
        getShareNoteFromCloud(userName);
        File file = new File(C23875a0.m96876s() + "/share");
        File file2 = new File(file, this.mBookReaderInfo.f87412j + "_" + userName + C41225c.f149684w);
        File file3 = new File(file, this.mBookReaderInfo.f87412j + "_" + userName + "_txt.ann");
        if (file2.exists()) {
            if (this.mBookReaderInfo.m94704D()) {
                reloadNoteFile(file2.getAbsolutePath());
                if (file3.exists()) {
                    reloadPdfNoteFile(file3.getAbsolutePath());
                }
            } else {
                reloadNoteFile(file2.getAbsolutePath());
            }
        }
        this.mReadNoteListManager.refreshNoteList();
    }

    private void noteColorBluSelected() {
        NoteView noteView = this.mNoteView;
        noteView.f88626a = -2147483393;
        noteView.f88629d.setColor(-2147483393);
        saveNoteColor(-2147483393);
    }

    private void noteDefaultLineSize() {
        this.mNoteView.m95970L(this.lineSizes[1]);
        saveNoteLineSize(this.lineSizes[1]);
    }

    private void notifyNotePageChanged(int pageType, int pageNum) {
        NoteContainer noteContainer = this.mNoteContainer;
        if (noteContainer != null) {
            noteContainer.m95891i(pageNum, pageType, this.mBookReaderInfo.f87402S.m94680g());
        }
        PdfNoteView pdfNoteView = this.mPdfNoteView;
        if (pdfNoteView != null) {
            pdfNoteView.m96062a1(pageType, pageNum);
        }
    }

    private void saveNoteColor(int noteColor) {
        this.mBookReaderInfo.f87402S.m94687n("noteColor", noteColor);
    }

    private void saveNoteLineSize(int noteLineSize) {
        this.mBookReaderInfo.f87402S.m94687n("noteLineSize", noteLineSize);
    }

    private void saveNoteStyle(int notStyle) {
        this.mBookReaderInfo.f87402S.m94687n("noteStyle", notStyle);
    }

    private void setNoteColorSelected(int color) {
        NoteView noteView = this.mNoteView;
        noteView.f88626a = color;
        noteView.f88629d.setColor(color);
    }

    private void setNoteLineSize(int size) {
        this.mNoteView.m95970L(size);
        int[] iArr = this.lineSizes;
        if (size == iArr[0]) {
            return;
        }
        int i11 = iArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareMyNote(int share) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C33156p.m134665P(this.mContext);
        this.share_note = share;
        cloudUserData(5);
    }

    private void showNoteColorPopup(View v11) {
        NoteColorPopupWindow noteColorPopupWindow = new NoteColorPopupWindow(this.mContext, v11, ((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(C25727R.layout.note_color_dlg, (ViewGroup) null));
        noteColorPopupWindow.changeBackground(this.mBookReaderInfo.f87402S.m94681h());
        noteColorPopupWindow.setReadMode(this.mBookReaderInfo.f87402S.m94681h());
        noteColorPopupWindow.initViews();
        noteColorPopupWindow.show();
    }

    private void showNoteLineSizePopup(View v11) {
        View viewInflate = ((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(C25727R.layout.note_line_size_dlg, (ViewGroup) null);
        this.lineSizeList = new ArrayList();
        for (int i11 = 0; i11 < this.lineSizes.length; i11++) {
            HashMap map = new HashMap();
            map.put("lineSize", Integer.valueOf(this.lineSizes[i11]));
            this.lineSizeList.add(map);
        }
        C23760b c23760b = new C23760b(this.mContext, this.lineSizeList);
        NoteLineSizePopupWindow noteLineSizePopupWindow = new NoteLineSizePopupWindow(this.mContext, v11, viewInflate);
        noteLineSizePopupWindow.setNoteLineSizeAdapter(c23760b);
        noteLineSizePopupWindow.changeBackground(this.mBookReaderInfo.f87402S.m94681h());
        noteLineSizePopupWindow.setReadMode(this.mBookReaderInfo.f87402S.m94681h());
        noteLineSizePopupWindow.initViews();
        noteLineSizePopupWindow.show();
    }

    private void updatePdfNoteView(int pageType, int pageNum, boolean isClear) {
        PdfNoteView pdfNoteView;
        if (isClear) {
            clearPdfNoteList();
        }
        if (this.mBookReaderInfo.m94704D() && (pdfNoteView = this.mPdfNoteView) != null) {
            pdfNoteView.m96090o1(pageType, pageNum);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void cloudUserData(int operation) throws IOException {
        String str;
        int i11;
        String fileMd5;
        int i12;
        boolean z11;
        String str2 = this.mBookReaderInfo.f87412j;
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        String strM96865h = C23875a0.m96865h();
        String strM96866i = C23875a0.m96866i();
        String strM96876s = C23875a0.m96876s();
        if (operation == 4) {
            Intent intent = new Intent(this.mContext, (Class<?>) CloudService.class);
            intent.putExtra("ssid", this.mBookReaderInfo.f87412j);
            intent.putExtra("book_type", this.mBookReaderInfo.f87410h);
            intent.putExtra("operation", operation);
            boolean z12 = this.mBookReaderInfo.f87406d;
            if (z12) {
                intent.putExtra("extra_read", z12);
                intent.putExtra("extra_user_name", this.mBookReaderInfo.f87404b);
                intent.putExtra("extra_cloud_svr", this.mBookReaderInfo.f87405c);
            }
            this.mContext.startService(intent);
            return;
        }
        if (operation == 6) {
            File file = new File(strM96876s + "/share");
            if (!file.exists()) {
                file.mkdirs();
            }
            Intent intent2 = new Intent(this.mContext, (Class<?>) CloudService.class);
            intent2.putExtra("ssid", this.mBookReaderInfo.f87412j);
            intent2.putExtra("book_type", this.mBookReaderInfo.f87410h);
            intent2.putExtra("operation", operation);
            intent2.putExtra("user_name", strM96865h);
            intent2.putExtra("query_user_name", this.queryUserName);
            intent2.putExtra("share_dir", file.getAbsolutePath());
            boolean z13 = this.mBookReaderInfo.f87406d;
            if (z13) {
                intent2.putExtra("extra_read", z13);
                intent2.putExtra("extra_user_name", this.mBookReaderInfo.f87404b);
                intent2.putExtra("extra_cloud_svr", this.mBookReaderInfo.f87405c);
            }
            this.mContext.startService(intent2);
            return;
        }
        if ((CloudSetsEx.get().autoCloud == 0 && !this.mBookReaderInfo.f87406d) || strM96866i.endsWith("/public") || strM96865h.equalsIgnoreCase("unRegister")) {
            return;
        }
        if (operation == 5) {
            Intent intent3 = new Intent(this.mContext, (Class<?>) CloudService.class);
            intent3.putExtra("user_name", strM96865h);
            intent3.putExtra("ssid", this.mBookReaderInfo.f87412j);
            intent3.putExtra("book_type", this.mBookReaderInfo.f87410h);
            intent3.putExtra("operation", operation);
            intent3.putExtra("share", this.share_note);
            boolean z14 = this.mBookReaderInfo.f87406d;
            if (z14) {
                intent3.putExtra("extra_read", z14);
                intent3.putExtra("extra_user_name", this.mBookReaderInfo.f87404b);
                intent3.putExtra("extra_cloud_svr", this.mBookReaderInfo.f87405c);
            }
            this.mContext.startService(intent3);
            return;
        }
        if (operation == 7) {
            Intent intent4 = new Intent(this.mContext, (Class<?>) CloudService.class);
            intent4.putExtra("user_name", strM96865h);
            intent4.putExtra("ssid", this.mBookReaderInfo.f87412j);
            intent4.putExtra("book_type", this.mBookReaderInfo.f87410h);
            intent4.putExtra("operation", operation);
            boolean z15 = this.mBookReaderInfo.f87406d;
            if (z15) {
                intent4.putExtra("extra_read", z15);
                intent4.putExtra("extra_user_name", this.mBookReaderInfo.f87404b);
                intent4.putExtra("extra_cloud_svr", this.mBookReaderInfo.f87405c);
            }
            this.mContext.startService(intent4);
            return;
        }
        String str3 = strM96866i + "/note/" + this.mBookReaderInfo.f87412j + C41225c.f149684w;
        if (this.mBookReaderInfo.m94704D()) {
            str = strM96866i + "/note/" + this.mBookReaderInfo.f87412j + "_txt.ann";
        } else {
            str = str3;
        }
        File file2 = new File(str);
        File file3 = new File(str3);
        if (operation != 1) {
            if (operation == 3 || operation == 2) {
                String fileMd52 = getFileMd5(file2.getAbsolutePath());
                i11 = (fileMd52 == null || !fileMd52.equalsIgnoreCase(this.openBookNoteMd5)) ? 1 : 0;
                if (this.mBookReaderInfo.m94704D() && (fileMd5 = getFileMd5(file3.getAbsolutePath())) != null && fileMd5.equalsIgnoreCase(this.openBookOldNoteMd5)) {
                    i12 = 0;
                }
                Intent intent5 = new Intent(this.mContext, (Class<?>) CloudService.class);
                intent5.putExtra("user_name", strM96865h);
                intent5.putExtra("ssid", this.mBookReaderInfo.f87412j);
                intent5.putExtra("book_type", this.mBookReaderInfo.f87410h);
                intent5.putExtra("user_root_dir", strM96866i);
                intent5.putExtra("operation", operation);
                intent5.putExtra("up_note", i11);
                intent5.putExtra("up_bookmark", 1);
                z11 = this.mBookReaderInfo.f87406d;
                if (z11) {
                    intent5.putExtra("extra_read", z11);
                    intent5.putExtra("extra_user_name", this.mBookReaderInfo.f87404b);
                    intent5.putExtra("extra_cloud_svr", this.mBookReaderInfo.f87405c);
                }
                if (this.mBookReaderInfo.m94704D()) {
                    intent5.putExtra("up_oldnote", i12);
                }
                this.mContext.startService(intent5);
            }
            i12 = 1;
            Intent intent52 = new Intent(this.mContext, (Class<?>) CloudService.class);
            intent52.putExtra("user_name", strM96865h);
            intent52.putExtra("ssid", this.mBookReaderInfo.f87412j);
            intent52.putExtra("book_type", this.mBookReaderInfo.f87410h);
            intent52.putExtra("user_root_dir", strM96866i);
            intent52.putExtra("operation", operation);
            intent52.putExtra("up_note", i11);
            intent52.putExtra("up_bookmark", 1);
            z11 = this.mBookReaderInfo.f87406d;
            if (z11) {
            }
            if (this.mBookReaderInfo.m94704D()) {
            }
            this.mContext.startService(intent52);
        }
        if (this.mBookReaderInfo.m94704D() && file3.exists()) {
            this.openBookOldNoteMd5 = getFileMd5(file3.getAbsolutePath());
        }
        if (file2.exists()) {
            this.openBookNoteMd5 = getFileMd5(file2.getAbsolutePath());
        }
        i11 = 1;
        i12 = 1;
        Intent intent522 = new Intent(this.mContext, (Class<?>) CloudService.class);
        intent522.putExtra("user_name", strM96865h);
        intent522.putExtra("ssid", this.mBookReaderInfo.f87412j);
        intent522.putExtra("book_type", this.mBookReaderInfo.f87410h);
        intent522.putExtra("user_root_dir", strM96866i);
        intent522.putExtra("operation", operation);
        intent522.putExtra("up_note", i11);
        intent522.putExtra("up_bookmark", 1);
        z11 = this.mBookReaderInfo.f87406d;
        if (z11) {
        }
        if (this.mBookReaderInfo.m94704D()) {
        }
        this.mContext.startService(intent522);
    }

    @Override // com.chaoxing.reader.bookreader.InterfaceC23515h
    public void drawCurPageNote(C23508a bookPageInfo) {
        PdfNoteView pdfNoteView;
        RectF rectF = bookPageInfo.f87325f;
        this.mNoteContainer.m95899q((int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height(), 1.0f);
        if (!this.mBookReaderInfo.m94704D() || (pdfNoteView = this.mPdfNoteView) == null) {
            return;
        }
        pdfNoteView.m96064b1((int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height(), bookPageInfo.f87324e);
    }

    public View getReadNoteListView() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (this.mReadNoteListManager == null) {
            ReadNoteListManager readNoteListManager = new ReadNoteListManager(this.mContext, C25727R.layout.pdg_book_note_list_popup, this.noteHandler, this.mNoteXmlParser);
            this.mReadNoteListManager = readNoteListManager;
            readNoteListManager.setPdfNoteXmlParser(this.mPdfNoteXmlParser);
            this.mReadNoteListManager.setNoteShared(this.share_note == 1);
            this.mReadNoteListManager.setBookType(this.mBookReaderInfo.f87410h);
            this.mReadNoteListManager.setPdfNoteView(this.mPdfNoteView);
            this.mReadNoteListManager.setReadNoteManager(this);
            ArrayList arrayList = new ArrayList();
            this.oldNoteList = arrayList;
            this.mNoteXmlParser.m97146s(arrayList, null);
        }
        this.mReadNoteListManager.setViewNote(this.mViewNote);
        C33156p.m134680k(this.mContext);
        cloudUserData(4);
        String strM96865h = C23875a0.m96865h();
        this.mReadNoteListManager.setUserName(strM96865h);
        if (strM96865h == null || strM96865h.length() <= 0 || strM96865h.equalsIgnoreCase("unRegister")) {
            this.mReadNoteListManager.showShareMyNoteButton(8);
        } else {
            this.mReadNoteListManager.showShareMyNoteButton(0);
        }
        return this.mReadNoteListManager.getRootView();
    }

    public void getShareNoteFromCloud(String userName) throws IOException {
        this.queryUserName = userName;
        cloudUserData(6);
    }

    public void initCurPageNote() {
        C23512e c23512e = this.mBookReaderInfo;
        PageInfo pageInfo = c23512e.f87428z;
        this.mNoteContainer.setmPageWidth(Math.min(c23512e.f87399P, c23512e.f87400Q));
        NoteContainer noteContainer = this.mNoteContainer;
        C23512e c23512e2 = this.mBookReaderInfo;
        noteContainer.setmPageHeight(Math.max(c23512e2.f87399P, c23512e2.f87400Q));
        this.mNoteContainer.m95891i(pageInfo.pageNo, pageInfo.pageType, this.mBookReaderInfo.f87402S.m94680g());
        this.mNoteContainer.setVisibility(0);
    }

    public boolean onBackPressed() {
        if (this.mNoteView.f88627b != 0) {
            noteCompleted();
            return true;
        }
        PdfNoteView pdfNoteView = this.mPdfNoteView;
        if (pdfNoteView == null || (pdfNoteView.getMode() == 0 && !this.mPdfNoteView.m96030B0())) {
            return false;
        }
        this.mPdfNoteView.setMode(0);
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.InterfaceC23515h
    public void onLongPress(MotionEvent e11) {
        if (this.mBookReaderInfo.m94702B() || this.mNoteView.f88627b == 0) {
            if (this.mActionListener == null || !this.mBookReaderInfo.m94702B()) {
                showTextNote(e11.getX(), e11.getY());
            } else {
                this.mActionListener.onLongPress(e11);
            }
        }
    }

    @Override // com.chaoxing.reader.bookreader.InterfaceC23515h
    public void onLongPressMove(MotionEvent e11) {
        PdfNoteView pdfNoteView;
        if (this.mNoteView.f88627b != 0) {
            return;
        }
        PdfNoteView pdfNoteView2 = this.mPdfNoteView;
        if ((pdfNoteView2 != null && pdfNoteView2.getMode() == 1 && this.mPdfNoteView.m96032D0(e11.getX(), e11.getY())) || (pdfNoteView = this.mPdfNoteView) == null || pdfNoteView.getMode() != 0) {
            return;
        }
        this.mPdfNoteView.m96035G0(e11);
    }

    @Override // com.chaoxing.reader.bookreader.InterfaceC23515h
    public void onLongPressUp(MotionEvent e11) throws DOMException {
        PdfNoteView pdfNoteView;
        if (this.mNoteView.f88627b == 0 && (pdfNoteView = this.mPdfNoteView) != null) {
            if (pdfNoteView.getMode() == 1) {
                PdfNoteView pdfNoteView2 = this.mPdfNoteView;
                if (!pdfNoteView2.f88700U1) {
                    pdfNoteView2.m96034F0(e11);
                    return;
                }
            }
            PdfNoteView pdfNoteView3 = this.mPdfNoteView;
            if (pdfNoteView3.f88700U1) {
                pdfNoteView3.m96080j1(e11);
            }
        }
    }

    public void onNoteColorChange(int colorValue) {
        NoteView noteView = this.mNoteView;
        noteView.f88626a = colorValue;
        noteView.f88629d.setColor(colorValue);
        saveNoteColor(colorValue);
        this.mNoteView.m95966H();
    }

    public void onNoteLineSizeChange(int lineSizeValue) {
        this.mNoteView.m95970L(this.lineSizes[lineSizeValue]);
        saveNoteLineSize(this.lineSizes[lineSizeValue]);
        this.mNoteView.m95966H();
    }

    public void onNotifyMessage(Message msg) {
        NoteContainer noteContainer;
        int i11 = msg.what;
        if (i11 == 1) {
            int i12 = msg.arg1;
            if (i12 == 0) {
                this.mViewNote = false;
            } else if (i12 == 1) {
                this.mViewNote = true;
            }
            viewNote(this.mViewNote);
            return;
        }
        if (i11 == 2 && !this.mBookReaderInfo.m94702B()) {
            int iIntValue = ((Integer) msg.obj).intValue();
            if (iIntValue == 0) {
                clearPdfNoteList();
                notifyNotePageChanged(msg.arg2, msg.arg1);
            } else if (iIntValue == 1) {
                updatePdfNoteView(msg.arg2, msg.arg1, false);
            } else {
                if (iIntValue != 2 || (noteContainer = this.mNoteContainer) == null) {
                    return;
                }
                noteContainer.m95891i(msg.arg1, msg.arg2, this.mBookReaderInfo.f87402S.m94680g());
            }
        }
    }

    public void onSaveComplete(boolean saved, int sleepNum) throws InterruptedException, IOException {
        if (saved) {
            cloudUserData(3);
            return;
        }
        if (sleepNum < 5) {
            try {
                Thread.sleep(100L);
                this.mNoteXmlParser.m97132e(sleepNum + 1);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.reader.bookreader.InterfaceC23515h
    public void onSaveNoteComplete(boolean saved, int sleepNum) throws InterruptedException, IOException {
        if (saved) {
            cloudUserData(3);
            return;
        }
        if (sleepNum < 5) {
            try {
                Thread.sleep(100L);
                this.mNoteXmlParser.m97132e(sleepNum + 1);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    public void reloadNoteFile(String notePath) throws Throwable {
        C23889n c23889n = new C23889n(this.mContext, this.mNoteView, this.mNoteContainer, this.mNotePopViewContainer, this.mBookReaderInfo.f87412j);
        this.mNoteXmlParser = c23889n;
        c23889n.m97124I(this);
        ReadNoteListManager readNoteListManager = this.mReadNoteListManager;
        if (readNoteListManager != null) {
            readNoteListManager.setmNoteXmlParser(this.mNoteXmlParser);
        }
        this.mNoteXmlParser.m97121F(this.mBookReaderInfo.f87417o);
        this.mNoteXmlParser.m97126K(C23875a0.m96867j());
        this.mNoteXmlParser.m97151x(notePath);
        NoteContainer noteContainer = this.mNoteContainer;
        noteContainer.f88501r = this.mNoteXmlParser;
        noteContainer.setIsLoaded(false);
        this.mNoteContainer.m95897o();
    }

    public void reloadPdfNoteFile(String notePath) throws Throwable {
        C23891p c23891p = new C23891p(this.mContext, this.mPdfNoteView, this.mBookReaderInfo.f87412j);
        this.mPdfNoteXmlParser = c23891p;
        c23891p.m97216v(this.mBookReaderInfo.f87417o);
        this.mPdfNoteXmlParser.m97218x(C23875a0.m96867j());
        ReadNoteListManager readNoteListManager = this.mReadNoteListManager;
        if (readNoteListManager != null) {
            readNoteListManager.setPdfNoteXmlParser(this.mPdfNoteXmlParser);
        }
        this.mPdfNoteXmlParser.m97209o(notePath);
        PageInfo pageInfo = this.mBookReaderInfo.f87428z;
        this.mPdfNoteView.m96090o1(pageInfo.pageType, pageInfo.pageNo);
        this.mPdfNoteView.m96096r1();
    }

    public void setNoteContainer(NoteContainer mNoteContainer) {
        this.mNoteContainer = mNoteContainer;
    }

    public void setNotePopViewContainer(NotePopViewContainer mNotePopViewContainer) {
        this.mNotePopViewContainer = mNotePopViewContainer;
    }

    public void setPdfNoteView(PdfNoteView mPdfNoteView) {
        this.mPdfNoteView = mPdfNoteView;
    }

    public void showNoteBottomBar() {
        if (!this.isMyNote) {
            C6518a.m23605j(this.mContext, C25727R.string.switch_note_tip).m23623s();
            return;
        }
        if (!this.mViewNote) {
            C6518a.m23605j(this.mContext, C25727R.string.view_note_tip).m23623s();
            return;
        }
        showNoteView(true);
        this.mNoteView.m95975t();
        setNoteConfig();
        this.mNoteContainer.setVisibility(0);
    }

    public void showNoteView(boolean isShow) {
        if (isShow) {
            this.mNoteView.setVisibility(0);
            this.mActionListener.m94807g(8, 0);
            return;
        }
        this.mNoteView.setVisibility(8);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(400L);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.chaoxing.widget.ReadNoteManager.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.mActionListener.m94807g(0, 0);
    }

    public boolean showTextNote(float x11, float y11) {
        PdfNoteView pdfNoteView;
        if (!this.mBookReaderInfo.m94704D() || (pdfNoteView = this.mPdfNoteView) == null) {
            return false;
        }
        if (!this.isMyNote) {
            C6518a.m23605j(this.mContext, C25727R.string.switch_note_tip).m23623s();
            return true;
        }
        if (!this.mViewNote) {
            C6518a.m23605j(this.mContext, C25727R.string.view_note_tip).m23623s();
            return true;
        }
        float f11 = (int) x11;
        pdfNoteView.f88710Y1 = f11;
        float f12 = (int) y11;
        pdfNoteView.f88712Z1 = f12;
        pdfNoteView.f88716a2 = f11;
        pdfNoteView.f88720b2 = f12;
        if (pdfNoteView.m96046R0(x11, y11)) {
            PdfNoteView pdfNoteView2 = this.mPdfNoteView;
            pdfNoteView2.f88700U1 = false;
            pdfNoteView2.setMode(1);
        } else {
            this.mPdfNoteView.getbmp();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadNoteManager(NoteView mNoteView) {
        Context context = mNoteView.getContext();
        this.mContext = context;
        this.mNoteView = mNoteView;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) context;
        this.mActionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
        this.rnfReceiver = new CloudNotifyReceiver();
        CloudSetsEx.get();
        mNoteView.setmNoteHandler(this.noteHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteConfig() {
        int noteStyle = getNoteStyle();
        if (noteStyle != 0) {
            switch (noteStyle) {
                case 1:
                    noteHighLtSelected();
                    break;
                case 2:
                    noteTagSelected();
                    break;
                case 3:
                    noteLineBtnSelected();
                    break;
                case 4:
                    noteRectSelected();
                    break;
                case 5:
                    noteLiberalLineSelected();
                    break;
                case 6:
                    noteLinkSelected();
                    break;
            }
        } else {
            noteLineBtnSelected();
        }
        int noteColor = getNoteColor();
        if (noteColor != 0) {
            setNoteColorSelected(noteColor);
        } else {
            noteColorBluSelected();
        }
        int noteLineSize = getNoteLineSize();
        if (noteLineSize != 0) {
            setNoteLineSize(noteLineSize);
        } else {
            noteDefaultLineSize();
        }
    }

    public void initNoteXmlParser() throws Throwable {
        String strM96866i = C23875a0.m96866i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM96866i);
        String str = File.separator;
        sb2.append(str);
        sb2.append("note");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        C23889n c23889n = this.mNoteXmlParser;
        if (c23889n == null || !c23889n.m97150w()) {
            String strM106658d = this.mBookReaderInfo.f87412j;
            if (strM106658d == null) {
                strM106658d = C26104j.m106658d(this.mNoteContainer.f88488e);
            }
            String str2 = strM106658d;
            C23889n c23889n2 = new C23889n(this.mContext, this.mNoteView, this.mNoteContainer, this.mNotePopViewContainer, str2);
            this.mNoteXmlParser = c23889n2;
            c23889n2.m97124I(this);
            ReadNoteListManager readNoteListManager = this.mReadNoteListManager;
            if (readNoteListManager != null) {
                readNoteListManager.setmNoteXmlParser(this.mNoteXmlParser);
            }
            this.mNoteXmlParser.m97121F(this.mBookReaderInfo.f87417o);
            this.mNoteXmlParser.m97126K(C23875a0.m96867j());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(str);
            sb3.append(str2);
            Objects.requireNonNull(this.mNoteXmlParser);
            sb3.append(C41225c.f149684w);
            String string2 = sb3.toString();
            this.nowUserNotePath = string2;
            this.isMyNote = true;
            this.mNoteXmlParser.m97151x(string2);
            this.mNoteContainer.f88501r = this.mNoteXmlParser;
            String str3 = this.openBookNoteMd5;
            if (str3 == null || str3.length() <= 0) {
                String strM96865h = C23875a0.m96865h();
                if (!strM96866i.endsWith("/public") && !strM96865h.equalsIgnoreCase("unRegister")) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(string);
                    sb4.append(str);
                    sb4.append(str2);
                    Objects.requireNonNull(this.mNoteXmlParser);
                    sb4.append(C41225c.f149684w);
                    this.openBookNoteMd5 = getFileMd5(sb4.toString());
                }
            }
        }
    }

    public void initPdfNoteXmlParser() throws Throwable {
        String strM96866i = C23875a0.m96866i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM96866i);
        String str = File.separator;
        sb2.append(str);
        sb2.append("note");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        C23891p c23891p = this.mPdfNoteXmlParser;
        if (c23891p == null || !c23891p.m97208n()) {
            C23512e c23512e = this.mBookReaderInfo;
            String strM106658d = c23512e.f87412j;
            if (strM106658d == null) {
                strM106658d = C26104j.m106658d(c23512e.f87411i);
            }
            C23891p c23891p2 = new C23891p(this.mContext, this.mPdfNoteView, strM106658d);
            this.mPdfNoteXmlParser = c23891p2;
            c23891p2.m97216v(this.mBookReaderInfo.f87417o);
            this.mPdfNoteXmlParser.m97218x(C23875a0.m96867j());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(str);
            sb3.append(strM106658d);
            Objects.requireNonNull(this.mPdfNoteXmlParser);
            sb3.append("_txt.ann");
            this.nowUserPdfNotePath = sb3.toString();
            ReadNoteListManager readNoteListManager = this.mReadNoteListManager;
            if (readNoteListManager != null) {
                readNoteListManager.setPdfNoteXmlParser(this.mPdfNoteXmlParser);
            }
            this.isMyNote = true;
            PdfNoteView pdfNoteView = this.mPdfNoteView;
            if (pdfNoteView != null) {
                pdfNoteView.setMyNote(true);
            }
            this.mPdfNoteXmlParser.m97209o(this.nowUserPdfNotePath);
            String str2 = this.openBookNoteMd5;
            if (str2 == null || str2.length() <= 0) {
                String strM96865h = C23875a0.m96865h();
                if (!strM96866i.endsWith("/public") && !strM96865h.equalsIgnoreCase("unRegister")) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(string);
                    sb4.append(str);
                    sb4.append(strM106658d);
                    Objects.requireNonNull(this.mPdfNoteXmlParser);
                    sb4.append("_txt.ann");
                    this.openBookNoteMd5 = getFileMd5(sb4.toString());
                }
            }
        }
    }

    private void noteHighLtSelected() {
    }

    private void noteLiberalLineSelected() {
    }

    private void noteLineBtnSelected() {
    }

    private void noteLinkSelected() {
    }

    private void noteRectSelected() {
    }

    private void noteTagSelected() {
    }
}
