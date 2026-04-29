package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.widget.ContentImageViewNew;
import com.chaoxing.mobile.note.widget.ContentTextViewNew;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18516h extends BaseAdapter implements ContentTextViewNew.InterfaceC18766h {

    /* renamed from: a */
    public ContentItems f66851a;

    /* renamed from: b */
    public Context f66852b;

    /* renamed from: e */
    public C17328d f66855e;

    /* renamed from: g */
    public ListView f66857g;

    /* renamed from: k */
    public k f66861k;

    /* renamed from: c */
    public boolean f66853c = false;

    /* renamed from: d */
    public boolean f66854d = true;

    /* renamed from: f */
    public Handler f66856f = new Handler();

    /* renamed from: h */
    public int f66858h = 0;

    /* renamed from: i */
    public int f66859i = 0;

    /* renamed from: j */
    public boolean f66860j = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.h$a */
    public class a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f66862a;

        /* renamed from: b */
        public final /* synthetic */ ContentTextViewNew f66863b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.h$a$a, reason: collision with other inner class name */
        public class RunnableC42117a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42117a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                C18516h.this.f66859i = aVar.f66863b.f68317b.getSelectionStart();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final int val$position, final ContentTextViewNew val$contentTextView) {
            this.f66862a = val$position;
            this.f66863b = val$contentTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            C18516h.this.f66860j = false;
            if (C18516h.this.f66861k != null) {
                C18516h.this.f66861k.m72716a();
            }
            C18516h.this.f66858h = this.f66862a;
            C18516h.this.f66856f.postDelayed(new RunnableC42117a(), 10L);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$finalPosition;

        public b(final int val$finalPosition) {
            this.val$finalPosition = val$finalPosition;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C18516h.this.f66854d) {
                C18516h.this.m72712w(this.val$finalPosition, true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$pos;

        public c(final int val$pos) {
            this.val$pos = val$pos;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C18516h.this.f66853c) {
                C18516h.this.m72712w(this.val$pos - 2, true);
                C18516h.this.f66853c = false;
            } else {
                C18516h.this.m72712w(this.val$pos, false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cur;
        final /* synthetic */ int val$position;

        public d(final int val$position, final int val$cur) {
            this.val$position = val$position;
            this.val$cur = val$cur;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h.this.m72711v(this.val$position - 1, this.val$cur);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h c18516h = C18516h.this;
            c18516h.m72712w(c18516h.getCount() - 1, true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$cursorToEnd;
        final /* synthetic */ int val$finalFocusPos;
        final /* synthetic */ boolean val$force;

        public f(final int val$finalFocusPos, final boolean val$cursorToEnd, final boolean val$force) {
            this.val$finalFocusPos = val$finalFocusPos;
            this.val$cursorToEnd = val$cursorToEnd;
            this.val$force = val$force;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h.this.m72714y(this.val$finalFocusPos, this.val$cursorToEnd, this.val$force);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cur;
        final /* synthetic */ int val$finalFocusPos;

        public g(final int val$finalFocusPos, final int val$cur) {
            this.val$finalFocusPos = val$finalFocusPos;
            this.val$cur = val$cur;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h.this.m72711v(this.val$finalFocusPos, this.val$cur);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$action;
        final /* synthetic */ boolean val$cursorToEnd;
        final /* synthetic */ int val$finalFocusPos;
        final /* synthetic */ boolean val$force;

        public h(final int val$finalFocusPos, final boolean val$cursorToEnd, final boolean val$force, final String val$action) {
            this.val$finalFocusPos = val$finalFocusPos;
            this.val$cursorToEnd = val$cursorToEnd;
            this.val$force = val$force;
            this.val$action = val$action;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h.this.m72715z(this.val$finalFocusPos, this.val$cursorToEnd, this.val$force, this.val$action);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$finalFocusPos;

        public i(final int val$finalFocusPos) {
            this.val$finalFocusPos = val$finalFocusPos;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C18516h c18516h = C18516h.this;
            c18516h.m72711v(this.val$finalFocusPos, c18516h.f66859i);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C18516h.this.f66854d) {
                C18516h c18516h = C18516h.this;
                c18516h.m72712w(c18516h.getCount() - 1, true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.h$k */
    public interface k {
        /* renamed from: a */
        void m72716a();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: w */
    public void m72712w(int focusPos, boolean cursorToEnd) {
        m72714y(focusPos, cursorToEnd, false);
    }

    /* renamed from: x */
    public void m72713x(int focusPos, boolean cursorToEnd, String action) {
        m72715z(focusPos, cursorToEnd, false, action);
    }

    /* renamed from: A */
    public void m72694A(boolean headerHasFocus) {
        this.f66860j = headerHasFocus;
    }

    /* renamed from: B */
    public void m72695B(ListView listView) {
        this.f66857g = listView;
    }

    /* renamed from: C */
    public void m72696C(k onClearHeaderFocusListener) {
        this.f66861k = onClearHeaderFocusListener;
    }

    @Override // com.chaoxing.mobile.note.widget.ContentTextViewNew.InterfaceC18766h
    /* renamed from: a */
    public void mo72699a(String s11, int position) {
        ((NoteText) this.f66851a.get(position)).setText(s11);
        this.f66859i = s11.length();
        this.f66851a.updateItems();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ContentItems contentItems = this.f66851a;
        if (contentItems == null) {
            return 0;
        }
        return contentItems.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        ContentItems contentItems = this.f66851a;
        if (contentItems == null) {
            return null;
        }
        return contentItems.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (this.f66851a.getContentType(position) != 1) {
            if (convertView == null || !(convertView instanceof ContentImageViewNew)) {
                convertView = new ContentImageViewNew(this.f66852b);
            }
            ContentImageViewNew contentImageViewNew = (ContentImageViewNew) convertView;
            NoteImage noteImage = (NoteImage) this.f66851a.get(position);
            contentImageViewNew.setEditMode(this.f66854d);
            if (noteImage != null) {
                contentImageViewNew.setNoteImage(noteImage);
            }
            contentImageViewNew.setPosition(position);
            contentImageViewNew.setContentItemListener(this.f66855e);
            return convertView;
        }
        ContentTextViewNew contentTextViewNew = new ContentTextViewNew(this.f66852b);
        NoteText noteText = (NoteText) this.f66851a.get(position);
        contentTextViewNew.setPosition(position);
        contentTextViewNew.setEditMode(this.f66854d);
        if (noteText != null) {
            contentTextViewNew.setNoteText(noteText);
        }
        if (this.f66860j || position != this.f66858h) {
            contentTextViewNew.f68317b.clearFocus();
        } else {
            if (this.f66859i > noteText.getText().length()) {
                this.f66859i = noteText.getText().length();
            }
            contentTextViewNew.f68317b.requestFocus();
            contentTextViewNew.f68317b.setSelection(this.f66859i);
        }
        contentTextViewNew.f68317b.setOnTouchListener(new a(position, contentTextViewNew));
        contentTextViewNew.setContentItemListener(this.f66855e);
        contentTextViewNew.setOnTextContentChangedListener(this);
        return contentTextViewNew;
    }

    /* renamed from: k */
    public void m72700k(NoteImage... noteImages) {
        int i11 = this.f66858h;
        NoteText noteText = (NoteText) this.f66851a.get(i11);
        String text = noteText.getText();
        text.getClass();
        int i12 = this.f66859i;
        StringBuilder sb2 = new StringBuilder();
        for (NoteImage noteImage : noteImages) {
            sb2.append(noteImage.getString());
            i11 += 2;
        }
        if (i12 > 0) {
            int i13 = i12 - 1;
            if (text.charAt(i13) == '\n') {
                text = text.substring(0, i13).concat(text.substring(i12, text.length()));
                i12--;
            }
        }
        noteText.setText(i12 == 0 ? sb2.toString().concat(text.substring(i12, text.length())) : text.substring(0, i12).concat(sb2.toString()).concat(text.substring(i12, text.length())));
        this.f66851a.updateItems();
        notifyDataSetChanged();
        C17328d c17328d = this.f66855e;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
        this.f66856f.postDelayed(new c(i11), 100L);
    }

    /* renamed from: m */
    public ContentItems m72702m() {
        return this.f66851a;
    }

    /* renamed from: n */
    public int m72703n() {
        return this.f66858h;
    }

    /* renamed from: o */
    public boolean m72704o() {
        return this.f66860j;
    }

    /* renamed from: p */
    public void m72705p(boolean addRecentImage) {
        this.f66853c = addRecentImage;
    }

    /* renamed from: q */
    public void m72706q(C17328d contentItemListener) {
        this.f66855e = contentItemListener;
    }

    /* renamed from: r */
    public void m72707r(ContentItems contentItems) {
        this.f66851a = contentItems;
    }

    /* renamed from: s */
    public void m72708s() {
        if (C26119y.m106919e0(this.f66852b) || this.f66860j) {
            return;
        }
        if (this.f66858h < 0) {
            this.f66858h = getCount() - 1;
        }
        if (this.f66858h < 0) {
            return;
        }
        this.f66860j = false;
        k kVar = this.f66861k;
        if (kVar != null) {
            kVar.m72716a();
        }
        ListView listView = this.f66857g;
        View childAt = listView.getChildAt((this.f66858h - listView.getFirstVisiblePosition()) + 1);
        if (childAt == null) {
            this.f66857g.setSelection(this.f66858h + 1);
            this.f66856f.postDelayed(new i(this.f66858h), 100L);
        } else if (childAt instanceof ContentTextViewNew) {
            ((ContentTextViewNew) childAt).m74085l(this.f66859i);
        }
    }

    /* renamed from: t */
    public void m72709t(boolean edit) {
        this.f66854d = edit;
        notifyDataSetChanged();
        this.f66856f.postDelayed(new j(), 100L);
    }

    /* renamed from: u */
    public void m72710u(boolean edit, int position) {
        this.f66854d = edit;
        notifyDataSetChanged();
        if (position < 0) {
            position = getCount() - 1;
        }
        this.f66856f.postDelayed(new b(position), 100L);
    }

    /* renamed from: v */
    public void m72711v(int focusPos, final int cur) {
        if (C26119y.m106919e0(this.f66852b)) {
            return;
        }
        if (focusPos < 0) {
            focusPos = getCount() - 1;
        }
        if (focusPos < 0) {
            return;
        }
        this.f66860j = false;
        k kVar = this.f66861k;
        if (kVar != null) {
            kVar.m72716a();
        }
        this.f66858h = focusPos;
        ListView listView = this.f66857g;
        View childAt = listView.getChildAt((focusPos - listView.getFirstVisiblePosition()) + 1);
        if (childAt == null) {
            this.f66857g.setSelection(focusPos + 1);
            this.f66856f.postDelayed(new g(focusPos, cur), 100L);
        } else if (childAt instanceof ContentTextViewNew) {
            ((ContentTextViewNew) childAt).m74085l(cur);
            this.f66859i = cur;
        }
    }

    /* renamed from: y */
    public void m72714y(int focusPos, final boolean cursorToEnd, final boolean force) {
        if (C26119y.m106919e0(this.f66852b)) {
            return;
        }
        if (focusPos < 0) {
            focusPos = getCount() - 1;
        }
        if (focusPos < 0) {
            return;
        }
        this.f66860j = false;
        k kVar = this.f66861k;
        if (kVar != null) {
            kVar.m72716a();
        }
        this.f66858h = focusPos;
        ListView listView = this.f66857g;
        int i11 = focusPos + 1;
        View childAt = listView.getChildAt(i11 - listView.getFirstVisiblePosition());
        if (childAt == null) {
            this.f66857g.setSelection(i11);
            this.f66856f.postDelayed(new f(focusPos, cursorToEnd, force), 100L);
        } else if (childAt instanceof ContentTextViewNew) {
            ContentTextViewNew contentTextViewNew = (ContentTextViewNew) childAt;
            contentTextViewNew.m74087n(cursorToEnd, force);
            if (cursorToEnd) {
                this.f66859i = contentTextViewNew.f68317b.getText().length();
            } else {
                this.f66859i = contentTextViewNew.f68317b.getSelectionStart();
            }
        }
    }

    /* renamed from: z */
    public void m72715z(int focusPos, final boolean cursorToEnd, final boolean force, final String action) {
        if (!C26119y.m106919e0(this.f66852b)) {
            if (focusPos < 0) {
                focusPos = getCount() - 1;
            }
            int i11 = focusPos;
            if (i11 >= 0) {
                this.f66860j = false;
                k kVar = this.f66861k;
                if (kVar != null) {
                    kVar.m72716a();
                }
                this.f66858h = i11;
                ListView listView = this.f66857g;
                View childAt = listView.getChildAt((i11 - listView.getFirstVisiblePosition()) + 1);
                if (childAt == null) {
                    this.f66857g.setSelection(i11 + 1);
                    this.f66856f.postDelayed(new h(i11, cursorToEnd, force, action), 100L);
                } else if (childAt instanceof ContentTextViewNew) {
                    ContentTextViewNew contentTextViewNew = (ContentTextViewNew) childAt;
                    contentTextViewNew.m74088o(cursorToEnd, force, action);
                    if (cursorToEnd) {
                        this.f66859i = contentTextViewNew.f68317b.getText().length();
                    } else {
                        this.f66859i = contentTextViewNew.f68317b.getSelectionStart();
                    }
                }
            }
        }
    }

    public C18516h(Context context) {
        this.f66852b = context;
    }

    /* renamed from: D */
    public void m72697D(int pos, NoteImage noteImage) {
        ArrayList<NoteImage> noteImages = m72702m().getNoteImages();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < noteImages.size(); i12++) {
            NoteImage noteImage2 = noteImages.get(i12);
            noteImage2.setPosition(i12);
            String localPath = noteImage.getLocalPath();
            String localPath2 = noteImage2.getLocalPath();
            if (!TextUtils.isEmpty(localPath)) {
                if (!TextUtils.isEmpty(localPath2) && localPath.equals(localPath2)) {
                    i11 = i12;
                }
                arrayList.add(localPath2);
            } else {
                String imgUrl = noteImage.getImgUrl();
                String imgUrl2 = noteImage2.getImgUrl();
                if (!TextUtils.isEmpty(imgUrl)) {
                    if (!TextUtils.isEmpty(imgUrl2) && imgUrl.equals(imgUrl2)) {
                        i11 = i12;
                    }
                    arrayList.add(imgUrl2);
                }
            }
        }
        if (pos < 0) {
            pos = i11;
        }
        TopicImageViewerActivity.m60133E5(this.f66852b, arrayList, pos, true);
    }

    /* renamed from: E */
    public void m72698E(List<AlbumItem> list_noteImages) {
        ContentItems contentItemsM72702m = m72702m();
        ArrayList<NoteImage> noteImages = contentItemsM72702m.getNoteImages();
        for (int size = noteImages.size() - 1; size >= 0; size--) {
            NoteImage noteImage = noteImages.get(size);
            Iterator<AlbumItem> it = list_noteImages.iterator();
            while (true) {
                if (it.hasNext()) {
                    AlbumItem next = it.next();
                    if ((TextUtils.isEmpty(next.getMediaPath()) || !TextUtils.equals(next.getMediaPath(), noteImage.getLocalPath())) && (TextUtils.isEmpty(next.getMediaUrl()) || !TextUtils.equals(next.getMediaUrl(), noteImage.getImgUrl()))) {
                    }
                } else {
                    contentItemsM72702m.remove(noteImages.get(size));
                    break;
                }
            }
        }
        contentItemsM72702m.updateItems();
        m72707r(contentItemsM72702m);
        notifyDataSetChanged();
        C17328d c17328d = this.f66855e;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
        this.f66856f.postDelayed(new e(), 100L);
    }

    /* renamed from: l */
    public void m72701l(final int position) {
        NoteText noteText;
        int length;
        ContentItems contentItemsM72702m = m72702m();
        if (position <= 0 || (noteText = (NoteText) contentItemsM72702m.get(position - 1)) == null || TextUtils.isEmpty(noteText.getText())) {
            length = 0;
        } else {
            length = noteText.getText().length();
        }
        contentItemsM72702m.remove(position);
        contentItemsM72702m.updateItems();
        m72707r(contentItemsM72702m);
        notifyDataSetChanged();
        this.f66860j = false;
        C17328d c17328d = this.f66855e;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
        this.f66856f.postDelayed(new d(position, length), 100L);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
