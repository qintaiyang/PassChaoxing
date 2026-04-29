package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.widget.ContentTextView;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewResult;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentView extends LinearLayout {

    /* renamed from: a */
    public ContentItems f68335a;

    /* renamed from: b */
    public boolean f68336b;

    /* renamed from: c */
    public int f68337c;

    /* renamed from: d */
    public Handler f68338d;

    /* renamed from: e */
    public boolean f68339e;

    /* renamed from: f */
    public List<ContentImageView> f68340f;

    /* renamed from: g */
    public List<ContentTextView> f68341g;

    /* renamed from: h */
    public C17328d f68342h;

    /* renamed from: i */
    public int f68343i;

    /* renamed from: j */
    public boolean f68344j;

    /* renamed from: k */
    public int f68345k;

    /* renamed from: l */
    public ContentTextView.InterfaceC18757h f68346l;

    /* renamed from: m */
    public C40302u f68347m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentView$a */
    public class ViewOnLongClickListenerC18768a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18768a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ContentView.this.f68342h != null) {
                boolean zMo67102u = ContentView.this.f68342h.mo67102u();
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo67102u;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentView$b */
    public class ViewOnClickListenerC18769b implements View.OnClickListener {
        public ViewOnClickListenerC18769b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ContentView.this.f68342h != null) {
                ContentView.this.f68342h.mo67092k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentView$c */
    public class RunnableC18770c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$pos;

        public RunnableC18770c(final int val$pos) {
            this.val$pos = val$pos;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ContentView.this.f68339e) {
                ContentView.this.m74107n(this.val$pos - 2, true);
                ContentView.this.f68339e = false;
            } else {
                ContentView.this.m74107n(this.val$pos, false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentView$d */
    public class C18771d implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f68350a;

        public C18771d(final NoteImage val$noteImage) {
            this.f68350a = val$noteImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImage = this.f68350a;
            if (noteImage != null && !TextUtils.isEmpty(noteImage.code)) {
                C40302u.m163653k(ContentView.this.getContext().getApplicationContext()).m163673v(this.f68350a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentView$e */
    public class RunnableC18772e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cur;
        final /* synthetic */ int val$position;

        public RunnableC18772e(final int val$position, final int val$cur) {
            this.val$position = val$position;
            this.val$cur = val$cur;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentView.this.m74106m(this.val$position - 1, this.val$cur);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ContentView(Context context) {
        super(context);
        this.f68336b = false;
        this.f68337c = 0;
        this.f68338d = new Handler();
        this.f68339e = false;
        this.f68340f = new ArrayList();
        this.f68341g = new LinkedList();
        this.f68343i = 0;
        this.f68344j = true;
        this.f68345k = 0;
        m74102i();
    }

    /* renamed from: d */
    public void m74097d(NoteImage... noteImages) {
        ContentTextView contentTextView = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= getChildCount()) {
                i11 = i12;
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt instanceof ContentTextView) {
                contentTextView = (ContentTextView) childAt;
                if (contentTextView.isFocused()) {
                    break;
                } else {
                    i12 = i11;
                }
            }
            i11++;
        }
        if (contentTextView == null) {
            return;
        }
        EditText editText = contentTextView.getEditText();
        String string = editText.getText().toString();
        int length = string.length();
        if (editText.isFocused()) {
            length = editText.getSelectionStart();
        }
        Editable text = editText.getText();
        StringBuilder sb2 = new StringBuilder();
        for (NoteImage noteImage : noteImages) {
            sb2.append(noteImage.getString());
            i11 += 2;
        }
        if (length > 0) {
            int i13 = length - 1;
            if (string.charAt(i13) == '\n') {
                text.delete(i13, length);
                length--;
            }
        }
        text.insert(length, sb2.toString());
        m74116w();
        C17328d c17328d = this.f68342h;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
        this.f68338d.postDelayed(new RunnableC18770c(i11), 100L);
    }

    /* renamed from: i */
    public final void m74102i() {
        setOrientation(1);
        this.f68347m = C40302u.m163653k(getContext());
        setOnLongClickListener(new ViewOnLongClickListenerC18768a());
        setOnClickListener(new ViewOnClickListenerC18769b());
    }

    /* renamed from: n */
    public void m74107n(int focusPos, boolean cursorToEnd) {
        m74109p(focusPos, cursorToEnd, false);
    }

    /* renamed from: o */
    public void m74108o(int focusPos, boolean cursorToEnd, String action) {
        m74110q(focusPos, cursorToEnd, false, action);
    }

    public void setContentItems(ContentItems contentItems) {
        m74105l(contentItems, 0);
    }

    /* renamed from: x */
    public void m74117x() {
        m74118y(0);
    }

    /* renamed from: e */
    public final void m74098e(final NoteImage noteImage) {
        if (noteImage == null) {
            return;
        }
        ContentImageView contentImageViewM74101h = m74101h(noteImage);
        if (contentImageViewM74101h == null) {
            contentImageViewM74101h = new ContentImageView(getContext());
            contentImageViewM74101h.setNoteImage(noteImage);
            contentImageViewM74101h.setEditMode(this.f68336b);
        }
        contentImageViewM74101h.setPosition(getChildCount());
        addView(contentImageViewM74101h, new LinearLayout.LayoutParams(-1, -2));
    }

    /* renamed from: f */
    public final void m74099f(NoteText noteText, int minHeight) {
        ContentTextView contentTextView;
        if (noteText == null) {
            return;
        }
        if (this.f68341g.isEmpty()) {
            contentTextView = new ContentTextView(getContext());
            contentTextView.setEditMode(this.f68336b);
        } else {
            contentTextView = this.f68341g.remove(0);
        }
        contentTextView.setNoteText(noteText);
        contentTextView.setPosition(getChildCount());
        contentTextView.setMinHeight(minHeight);
        addView(contentTextView, new LinearLayout.LayoutParams(-1, -2));
    }

    public ContentItems getContentItems() {
        if (this.f68336b) {
            ContentTextView contentTextView = null;
            for (int i11 = 0; i11 < this.f68335a.size(); i11++) {
                if (this.f68335a.getContentType(i11) == 1) {
                    NoteText noteText = (NoteText) this.f68335a.get(i11);
                    ContentTextView contentTextView2 = (ContentTextView) getChildAt(i11);
                    if (contentTextView2 == null) {
                        continue;
                    } else {
                        if (contentTextView == contentTextView2) {
                            return this.f68335a;
                        }
                        noteText.setText(contentTextView2.getText());
                        contentTextView = contentTextView2;
                    }
                }
            }
        }
        return this.f68335a;
    }

    /* renamed from: h */
    public final ContentImageView m74101h(NoteImage noteImage) {
        for (ContentImageView contentImageView : this.f68340f) {
            if (noteImage.equals(contentImageView.getNoteImage()) && contentImageView.getParent() == null) {
                return contentImageView;
            }
        }
        return null;
    }

    /* renamed from: k */
    public boolean m74104k() {
        return this.f68336b;
    }

    /* renamed from: l */
    public void m74105l(ContentItems contentItems, int attachmentCount) {
        this.f68335a = contentItems;
        m74118y(attachmentCount);
    }

    /* renamed from: r */
    public void m74111r(boolean isEdit, String action) {
        if (this.f68336b != isEdit) {
            this.f68336b = isEdit;
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).setEditMode(isEdit);
                }
                if (childAt instanceof ContentImageView) {
                    ((ContentImageView) childAt).setEditMode(isEdit);
                }
            }
            if (isEdit) {
                m74108o(getChildCount() - 1, true, action);
            }
        }
    }

    /* renamed from: s */
    public void m74112s(boolean isEdit, String action, boolean curToStart) {
        if (this.f68336b != isEdit) {
            this.f68336b = isEdit;
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).setEditMode(isEdit);
                }
                if (childAt instanceof ContentImageView) {
                    ((ContentImageView) childAt).setEditMode(isEdit);
                }
            }
            if (isEdit) {
                if (curToStart) {
                    m74108o(0, false, action);
                } else {
                    m74108o(getChildCount() - 1, true, action);
                }
            }
        }
    }

    public void setAddRecentImage(boolean addRecentImage) {
        this.f68339e = addRecentImage;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.f68337c = color;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            getChildAt(i11).setBackgroundColor(this.f68337c);
        }
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f68342h = contentItemListener;
    }

    public void setIsEdit(boolean isEdit) {
        if (this.f68336b != isEdit) {
            this.f68336b = isEdit;
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).setEditMode(isEdit);
                }
                if (childAt instanceof ContentImageView) {
                    ((ContentImageView) childAt).setEditMode(isEdit);
                }
            }
            if (isEdit) {
                int i12 = this.f68345k;
                if (i12 != 0) {
                    m74106m(this.f68343i, i12);
                } else {
                    m74107n(getChildCount() - 1, true);
                }
            }
        }
    }

    public void setOnContentTouchListener(ContentTextView.InterfaceC18757h onContentTouchListener) {
        this.f68346l = onContentTouchListener;
    }

    @Override // android.view.View
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            sb2.append(getChildAt(i11).toString());
            sb2.append(";");
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public final void m74114u() {
        this.f68340f.clear();
        this.f68341g.clear();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ContentImageView) {
                this.f68340f.add((ContentImageView) childAt);
            } else if (childAt instanceof ContentTextView) {
                this.f68341g.add((ContentTextView) childAt);
            }
        }
    }

    /* renamed from: g */
    public void m74100g(final int position) {
        NoteText noteText;
        ContentItems contentItems = getContentItems();
        int length = 0;
        if (position > 0 && (noteText = (NoteText) contentItems.get(position - 1)) != null && !TextUtils.isEmpty(noteText.getText())) {
            length = noteText.getText().length();
        }
        contentItems.remove(position);
        contentItems.updateItems();
        setContentItems(contentItems);
        C17328d c17328d = this.f68342h;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
        this.f68338d.postDelayed(new RunnableC18772e(position, length), 100L);
    }

    /* renamed from: j */
    public void m74103j(NoteImage noteImage) {
        C40496a.m164886b().mo31222a(new C18771d(noteImage)).execute();
    }

    /* renamed from: m */
    public void m74106m(int focusPos, int cur) {
        View childAt;
        if (!C26119y.m106919e0(getContext())) {
            if (focusPos < 0) {
                focusPos = getChildCount() - 1;
            }
            if (focusPos >= 0 && (childAt = getChildAt(focusPos)) != null) {
                this.f68343i = focusPos;
                this.f68345k = cur;
                this.f68344j = false;
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).m74068i(cur);
                }
            }
        }
    }

    /* renamed from: p */
    public void m74109p(int focusPos, boolean cursorToEnd, boolean force) {
        View childAt;
        if (!C26119y.m106919e0(getContext())) {
            if (focusPos < 0) {
                focusPos = getChildCount() - 1;
            }
            if (focusPos >= 0 && (childAt = getChildAt(focusPos)) != null) {
                this.f68343i = focusPos;
                this.f68344j = cursorToEnd;
                this.f68345k = 0;
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).m74070k(cursorToEnd, force);
                }
            }
        }
    }

    /* renamed from: q */
    public void m74110q(int focusPos, boolean cursorToEnd, boolean force, String action) {
        View childAt;
        if (!C26119y.m106919e0(getContext())) {
            if (focusPos < 0) {
                focusPos = getChildCount() - 1;
            }
            if (focusPos >= 0 && (childAt = getChildAt(focusPos)) != null) {
                this.f68343i = focusPos;
                this.f68344j = cursorToEnd;
                this.f68345k = 0;
                if (childAt instanceof ContentTextView) {
                    ((ContentTextView) childAt).m74071l(cursorToEnd, force, action);
                }
            }
        }
    }

    public void setAttachmentCount(int attachmentCount) {
        m74118y(attachmentCount);
    }

    /* renamed from: t */
    public void m74113t(int pos, NoteImage noteImage) {
        ArrayList<NoteImage> noteImages = getContentItems().getNoteImages();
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
                if (!new File(localPath2).exists()) {
                    if (!TextUtils.isEmpty(noteImage2.getImgUrl())) {
                        arrayList.add(noteImage2.getImgUrl());
                    } else {
                        arrayList.add(localPath2);
                    }
                } else {
                    arrayList.add(localPath2);
                }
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
        TopicImageViewerActivity.m60133E5(getContext(), arrayList, pos, true);
    }

    /* renamed from: v */
    public void m74115v(List<AlbumItem> list_noteImages) {
        ContentItems contentItems = getContentItems();
        int size = contentItems.getNoteImages().size();
        for (int size2 = contentItems.size() - 1; size2 >= 0; size2--) {
            Parcelable parcelable = contentItems.get(size2);
            if (parcelable instanceof NoteImage) {
                size--;
                NoteImage noteImage = (NoteImage) parcelable;
                Iterator<AlbumItem> it = list_noteImages.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AlbumItem next = it.next();
                    PreviewResult result = next.getResult();
                    if (result == null) {
                        if ((TextUtils.isEmpty(next.getMediaPath()) || !TextUtils.equals(next.getMediaPath(), noteImage.getLocalPath())) && (TextUtils.isEmpty(next.getMediaUrl()) || !TextUtils.equals(next.getMediaUrl(), noteImage.getImgUrl()))) {
                        }
                    } else if (result.getPosition() != size) {
                        continue;
                    } else if (result.getOpt() == 0) {
                        if ((TextUtils.isEmpty(next.getMediaPath()) || !TextUtils.equals(next.getMediaPath(), noteImage.getLocalPath())) && (TextUtils.isEmpty(next.getMediaUrl()) || !TextUtils.equals(next.getMediaUrl(), noteImage.getImgUrl()))) {
                        }
                    } else if (!TextUtils.isEmpty(result.getImagePath()) && TextUtils.equals(result.getImagePath(), noteImage.getLocalPath())) {
                        if (result.getOpt() != 1) {
                            if (result.getOpt() == 2) {
                                contentItems.remove(size2);
                                String mediaPath = next.getMediaPath();
                                NoteImage noteImage2 = new NoteImage();
                                noteImage2.setLocalPath(mediaPath);
                                noteImage2.setUploadOriginal(next.isUploadOriginal());
                                noteImage2.setCode(UUID.randomUUID().toString());
                                noteImage2.setImgUrl("");
                                m74103j(noteImage2);
                                contentItems.add(size2, noteImage2);
                            }
                        }
                    } else if (!TextUtils.isEmpty(result.getUrl()) && TextUtils.equals(result.getUrl(), noteImage.getImgUrl())) {
                        if (result.getOpt() != 1) {
                            if (result.getOpt() == 2) {
                                contentItems.remove(size2);
                                String mediaPath2 = next.getMediaPath();
                                NoteImage noteImage3 = new NoteImage();
                                noteImage3.setLocalPath(mediaPath2);
                                noteImage3.setUploadOriginal(next.isUploadOriginal());
                                noteImage3.setCode(UUID.randomUUID().toString());
                                noteImage3.setImgUrl("");
                                m74103j(noteImage3);
                                contentItems.add(size2, noteImage3);
                            }
                        }
                    }
                }
                contentItems.remove(size2);
            }
        }
        contentItems.updateItems();
        setContentItems(contentItems);
        C17328d c17328d = this.f68342h;
        if (c17328d != null) {
            c17328d.mo67103v();
        }
    }

    /* renamed from: w */
    public void m74116w() {
        ContentItems contentItems = getContentItems();
        contentItems.updateItems();
        setContentItems(contentItems);
    }

    /* renamed from: y */
    public void m74118y(int attachmentCount) {
        int i11;
        float fM23592a;
        if (!C26119y.m106919e0(getContext())) {
            m74114u();
            removeAllViews();
            if (this.f68335a != null) {
                for (int i12 = 0; i12 < this.f68335a.size(); i12++) {
                    int contentType = this.f68335a.getContentType(i12);
                    if (contentType == 1) {
                        NoteText noteText = (NoteText) this.f68335a.get(i12);
                        if (this.f68335a.size() == 1) {
                            if (attachmentCount != 0) {
                                fM23592a = C6514d.m23592a(getContext(), 100.0f);
                            } else {
                                fM23592a = C6514d.m23592a(getContext(), 140.0f);
                            }
                            i11 = (int) fM23592a;
                        } else {
                            i11 = 0;
                        }
                        m74099f(noteText, i11);
                    } else if (contentType == 2) {
                        m74098e((NoteImage) this.f68335a.get(i12));
                    }
                }
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt instanceof ContentTextView) {
                        ContentTextView contentTextView = (ContentTextView) childAt;
                        contentTextView.setContentItemListener(this.f68342h);
                        contentTextView.setOnContentTouchListener(this.f68346l);
                    }
                    if (childAt instanceof ContentImageView) {
                        ((ContentImageView) childAt).setContentItemListener(this.f68342h);
                    }
                }
            }
        }
    }

    /* renamed from: z */
    public void m74119z(int height, int attachmentCount) {
        if (!C26119y.m106919e0(getContext()) && this.f68335a != null) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if ((childAt instanceof ContentTextView) && this.f68335a.size() == 1 && i11 == 0) {
                    ContentTextView contentTextView = (ContentTextView) childAt;
                    if (attachmentCount != 0) {
                        height = (int) C6514d.m23592a(getContext(), 100.0f);
                    }
                    contentTextView.setMinHeight(height);
                    return;
                }
            }
        }
    }

    public ContentView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68336b = false;
        this.f68337c = 0;
        this.f68338d = new Handler();
        this.f68339e = false;
        this.f68340f = new ArrayList();
        this.f68341g = new LinkedList();
        this.f68343i = 0;
        this.f68344j = true;
        this.f68345k = 0;
        m74102i();
    }
}
