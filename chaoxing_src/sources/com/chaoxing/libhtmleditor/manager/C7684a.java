package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.dao.C7680b;
import com.chaoxing.libhtmleditor.dao.C7681c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.old.C24100a;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26110p;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.greenrobot.eventbus.EventBus;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import p005a4.InterfaceC0070f;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p1144z3.AbstractC41861n;
import p810od.C38137d;
import p810od.C38138e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.libhtmleditor.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7684a extends C10880b {

    /* renamed from: c */
    public static C7684a f24898c;

    /* renamed from: d */
    public static Executor f24899d = C10881c.m41487g();

    /* renamed from: b */
    public Handler f24900b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.a$a */
    public class a implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ Elements f24901a;

        /* renamed from: b */
        public final /* synthetic */ List f24902b;

        /* renamed from: c */
        public final /* synthetic */ List f24903c;

        /* renamed from: d */
        public final /* synthetic */ Document f24904d;

        /* renamed from: e */
        public final /* synthetic */ d f24905e;

        public a(Elements elements, List list, List list2, Document document, d dVar) {
            this.f24901a = elements;
            this.f24902b = list;
            this.f24903c = list2;
            this.f24904d = document;
            this.f24905e = dVar;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String str) {
            C26110p.m106690a(C7684a.this.f36805a, "---CommonHtmlEditorManager----onUploadFail=====errorMsg===" + str);
            this.f24905e.mo29112b();
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> list) {
            C26110p.m106690a(C7684a.this.f36805a, "---CommonHtmlEditorManager----onUploadSuccess=====");
            boolean z11 = true;
            for (int i11 = 0; i11 < this.f24901a.size(); i11++) {
                Element element = this.f24901a.get(i11);
                String imgUrl = ((NoteImage) this.f24902b.get(i11)).getImgUrl();
                C26110p.m106690a(C7684a.this.f36805a, "---CommonHtmlEditorManager----onUploadSuccess=====url===" + imgUrl);
                if (C26117w.m106867s(imgUrl)) {
                    z11 = false;
                } else {
                    element.attr(MapBundleKey.MapObjKey.OBJ_SRC, imgUrl);
                    if (element.hasAttr("_src")) {
                        element.attr("_src", imgUrl);
                    }
                    List list2 = this.f24903c;
                    if (list2 != null) {
                        list2.add(imgUrl);
                    }
                }
            }
            C26110p.m106690a(C7684a.this.f36805a, "---CommonHtmlEditorManager----onUploadSuccess=====isSuccess===" + z11);
            if (!z11) {
                this.f24905e.mo29112b();
                return;
            }
            this.f24904d.outputSettings().prettyPrint(false).escapeMode();
            this.f24905e.mo29111a(this.f24904d.toString(), this.f24903c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$finalI;
        final /* synthetic */ NoteImage val$finalNoteImage;
        final /* synthetic */ String val$imgUrl;
        final /* synthetic */ String val$path;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.manager.a$b$a */
        public class a extends AbstractC41861n<File> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.libhtmleditor.manager.a$b$a$a, reason: collision with other inner class name */
            public class RunnableC42064a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ File val$resource;

                public RunnableC42064a(File file) {
                    this.val$resource = file;
                }

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C26099e.m106603a(this.val$resource, new File(b.this.val$path));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // p1144z3.InterfaceC41863p
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo5112b(File file, InterfaceC0070f<? super File> interfaceC0070f) {
                C7684a.f24899d.execute(new RunnableC42064a(file));
            }

            @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
            /* renamed from: o */
            public void mo5114o(@Nullable Drawable drawable) {
                super.mo5114o(drawable);
                if (!C26117w.m106867s(b.this.val$imgUrl) && (b.this.val$imgUrl.contains(C24100a.f90677c) || b.this.val$imgUrl.contains("p.cldisk.com"))) {
                    return;
                }
                b bVar = b.this;
                C7684a.this.m29106u(bVar.val$finalNoteImage);
                EventBus eventBus = EventBus.getDefault();
                b bVar2 = b.this;
                eventBus.post(new C38138e(bVar2.val$finalNoteImage, bVar2.val$finalI));
            }
        }

        public b(String str, String str2, NoteImage noteImage, int i11) {
            this.val$imgUrl = str;
            this.val$path = str2;
            this.val$finalNoteImage = noteImage;
            this.val$finalI = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ComponentCallbacks2C5403c.m17354E(C7684a.this.f36805a).mo17594v().load(this.val$imgUrl).m17544j1(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.a$c */
    public class c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f24908a;

        public c(NoteImage noteImage) {
            this.f24908a = noteImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImage = this.f24908a;
            if (noteImage != null && !C26117w.m106867s(noteImage.getCode())) {
                C40302u.m163653k(C7684a.this.f36805a).m163656A(this.f24908a.getCode());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.a$d */
    public interface d {
        /* renamed from: a */
        void mo29111a(String str, List<String> list);

        /* renamed from: b */
        void mo29112b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.a$e */
    public interface e {
        /* renamed from: a */
        void mo29113a(List<NoteImage> list);
    }

    /* renamed from: n */
    public final Bitmap m29100n(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return NBSBitmapFactoryInstrumentation.decodeStream(this.f36805a.getContentResolver().openInputStream(uri));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22908e("Exception", e11.getMessage(), e11);
            return null;
        }
    }

    /* renamed from: o */
    public static C7684a m29093o(Context context) {
        if (f24898c == null) {
            f24898c = new C7684a(context.getApplicationContext());
        }
        return f24898c;
    }

    /* renamed from: h */
    public String m29094h(EditorData editorData, String str) {
        Document bodyFragment;
        boolean z11;
        if (C26117w.m106867s(str)) {
            return null;
        }
        try {
            if (str.contains("<hidden>")) {
                bodyFragment = Jsoup.parse(str, Parser.xmlParser());
                z11 = true;
            } else {
                bodyFragment = Jsoup.parseBodyFragment(str);
                z11 = false;
            }
            Elements elementsSelect = bodyFragment.select(SocialConstants.PARAM_IMG_URL);
            if (elementsSelect == null || elementsSelect.isEmpty()) {
                elementsSelect = bodyFragment.select("image");
            }
            ArrayList<String> arrayList = new ArrayList<>();
            if (elementsSelect == null || elementsSelect.size() <= 0) {
                return str;
            }
            Iterator<Element> it = elementsSelect.iterator();
            while (it.hasNext()) {
                Element next = it.next();
                String strAttr = next.attr(MapBundleKey.MapObjKey.OBJ_SRC);
                if (!C26117w.m106867s(strAttr)) {
                    if (strAttr.startsWith(CommonUtility.PREFIX_URI)) {
                        Uri uri = Uri.parse(strAttr);
                        if (uri != null) {
                            try {
                                Bitmap bitmapM29100n = m29100n(uri);
                                if (bitmapM29100n != null) {
                                    String strM91542g = C22802x.m91542g(bitmapM29100n, "");
                                    if (!C26117w.m106867s(strM91542g)) {
                                        next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM91542g);
                                    }
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    } else {
                        Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            String strSubstring = strAttr.substring(matcher.end());
                            String strM4696e = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                            if (!C26117w.m106867s(strM4696e) && new File(strM4696e).exists()) {
                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                            } else if (C22802x.m91539d(strSubstring, strM4696e)) {
                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                            }
                        }
                    }
                }
            }
            if (editorData != null) {
                editorData.setImgList(arrayList);
            }
            bodyFragment.outputSettings().prettyPrint(false);
            return z11 ? bodyFragment.toString() : bodyFragment.body().html();
        } catch (Exception e12) {
            e12.printStackTrace();
            return str;
        }
    }

    /* renamed from: i */
    public String m29095i(EditorData editorData, String str, e eVar) {
        Document bodyFragment;
        boolean z11;
        Document document;
        boolean z12;
        if (C26117w.m106867s(str)) {
            return null;
        }
        try {
            if (str.contains("<hidden>")) {
                bodyFragment = Jsoup.parse(str, Parser.xmlParser());
                z11 = true;
            } else {
                bodyFragment = Jsoup.parseBodyFragment(str);
                z11 = false;
            }
            Document document2 = bodyFragment;
            Elements elementsSelect = document2.select(SocialConstants.PARAM_IMG_URL);
            if (elementsSelect == null || elementsSelect.isEmpty()) {
                elementsSelect = document2.select("image");
            }
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            if (elementsSelect == null || elementsSelect.size() <= 0) {
                return str;
            }
            Iterator<Element> it = elementsSelect.iterator();
            while (it.hasNext()) {
                Element next = it.next();
                String strAttr = next.attr(MapBundleKey.MapObjKey.OBJ_SRC);
                String strAttr2 = next.attr("_src");
                boolean zM106867s = C26117w.m106867s(strAttr2);
                if (!zM106867s) {
                    strAttr = strAttr2;
                }
                if (!C26117w.m106867s(strAttr)) {
                    if (strAttr.startsWith(CommonUtility.PREFIX_URI)) {
                        Uri uri = Uri.parse(strAttr);
                        if (uri != null) {
                            try {
                                Bitmap bitmapM29100n = m29100n(uri);
                                if (bitmapM29100n != null) {
                                    String strM91542g = C22802x.m91542g(bitmapM29100n, "");
                                    if (!C26117w.m106867s(strM91542g)) {
                                        next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM91542g);
                                        if (!zM106867s) {
                                            next.attr("_src", strM91542g);
                                        }
                                        String strAttr3 = next.attr("objectid");
                                        NoteImage noteImageM29101p = m29101p(strAttr3, "", strM91542g);
                                        if (noteImageM29101p == null) {
                                            NoteImage noteImage = new NoteImage();
                                            noteImage.setImgUrl("");
                                            noteImage.setCode(strAttr3);
                                            if (C26117w.m106865q(noteImage.getCode())) {
                                                noteImage.setCode(UUID.randomUUID().toString());
                                            }
                                            noteImage.setLocalPath(strM91542g);
                                            arrayList2.add(noteImage);
                                            C40302u.m163653k(this.f36805a).m163676y(noteImage);
                                            if (C26117w.m106865q(strAttr3)) {
                                                next.attr("objectid", noteImage.getCode());
                                            }
                                        } else if (C26117w.m106867s(noteImageM29101p.getImgUrl())) {
                                            arrayList2.add(noteImageM29101p);
                                        }
                                    }
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    } else if (strAttr.startsWith("http")) {
                        String strM98171b = ImageUrlBuilder.m98169l(strAttr).m98176g().m98171b();
                        arrayList.add(strM98171b);
                        String strAttr4 = next.attr("objectid");
                        NoteImage noteImageM29101p2 = m29101p(strAttr4, strM98171b, null);
                        if (noteImageM29101p2 == null) {
                            String strM4697f = C3030c.m4697f(strM98171b);
                            if (noteImageM29101p2 == null) {
                                noteImageM29101p2 = new NoteImage();
                                noteImageM29101p2.setImgUrl(strM98171b);
                                noteImageM29101p2.setCode(strAttr4);
                            }
                            if (C26117w.m106865q(noteImageM29101p2.getCode())) {
                                noteImageM29101p2.setCode(UUID.randomUUID().toString());
                            }
                            noteImageM29101p2.setLocalPath(strM4697f);
                            C40302u.m163653k(this.f36805a).m163676y(noteImageM29101p2);
                            if (C26117w.m106865q(strAttr4)) {
                                next.attr("objectid", noteImageM29101p2.getCode());
                            }
                        }
                    } else {
                        Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                        String strAttr5 = next.attr("objectid");
                        if (matcher.find()) {
                            document = document2;
                            z12 = z11;
                            String strGroup = matcher.group(1);
                            String strSubstring = strAttr.substring(matcher.end());
                            String strM4696e = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                            if (!C26117w.m106867s(strM4696e) && new File(strM4696e).exists()) {
                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                                if (!zM106867s) {
                                    next.attr("_src", strM4696e);
                                }
                                NoteImage noteImageM29101p3 = m29101p(strAttr5, "", strM4696e);
                                if (noteImageM29101p3 == null) {
                                    if (noteImageM29101p3 == null) {
                                        noteImageM29101p3 = new NoteImage();
                                        noteImageM29101p3.setImgUrl("");
                                        noteImageM29101p3.setLocalPath(strM4696e);
                                        noteImageM29101p3.setCode(strAttr5);
                                    }
                                    if (C26117w.m106865q(noteImageM29101p3.getCode())) {
                                        noteImageM29101p3.setCode(UUID.randomUUID().toString());
                                    }
                                    noteImageM29101p3.setLocalPath(strM4696e);
                                    arrayList2.add(noteImageM29101p3);
                                    C40302u.m163653k(this.f36805a).m163676y(noteImageM29101p3);
                                    if (C26117w.m106865q(strAttr5)) {
                                        next.attr("objectid", noteImageM29101p3.getCode());
                                    }
                                } else if (C26117w.m106867s(noteImageM29101p3.getImgUrl())) {
                                    arrayList2.add(noteImageM29101p3);
                                }
                            } else if (C22802x.m91539d(strSubstring, strM4696e)) {
                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                                if (!zM106867s) {
                                    next.attr("_src", strM4696e);
                                }
                                NoteImage noteImageM29101p4 = m29101p(strAttr5, "", strM4696e);
                                if (noteImageM29101p4 == null) {
                                    if (noteImageM29101p4 == null) {
                                        noteImageM29101p4 = new NoteImage();
                                        noteImageM29101p4.setImgUrl("");
                                        noteImageM29101p4.setLocalPath(strM4696e);
                                        noteImageM29101p4.setCode(strAttr5);
                                    }
                                    if (C26117w.m106865q(noteImageM29101p4.getCode())) {
                                        noteImageM29101p4.setCode(UUID.randomUUID().toString());
                                    }
                                    noteImageM29101p4.setLocalPath(strM4696e);
                                    arrayList2.add(noteImageM29101p4);
                                    C40302u.m163653k(this.f36805a).m163676y(noteImageM29101p4);
                                    if (C26117w.m106865q(strAttr5)) {
                                        next.attr("objectid", noteImageM29101p4.getCode());
                                    }
                                } else if (C26117w.m106867s(noteImageM29101p4.getImgUrl())) {
                                    arrayList2.add(noteImageM29101p4);
                                }
                            }
                        }
                        z11 = z12;
                        document2 = document;
                    }
                }
                document = document2;
                z12 = z11;
                z11 = z12;
                document2 = document;
            }
            Document document3 = document2;
            boolean z13 = z11;
            if (editorData != null) {
                editorData.setImgList(arrayList);
            }
            document3.outputSettings().prettyPrint(false);
            String string = z13 ? document3.toString() : document3.body().html();
            if (eVar != null) {
                eVar.mo29113a(arrayList2);
            }
            return string;
        } catch (Exception e12) {
            e12.printStackTrace();
            return str;
        }
    }

    /* renamed from: j */
    public String m29096j(EditorData editorData) {
        if (editorData == null || C26117w.m106867s(editorData.getContent())) {
            return null;
        }
        return m29097k(editorData, editorData.getContent());
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m29097k(EditorData editorData, String str) throws Throwable {
        Document bodyFragment;
        boolean z11;
        ArrayList<String> arrayList;
        Object obj;
        ArrayList<String> arrayList2;
        C7684a c7684a = this;
        if (C26117w.m106867s(str)) {
            return null;
        }
        try {
            int i11 = 1;
            if (str.contains("<hidden>")) {
                bodyFragment = Jsoup.parse(str, Parser.xmlParser());
                z11 = true;
            } else {
                bodyFragment = Jsoup.parseBodyFragment(str);
                z11 = false;
            }
            Document document = bodyFragment;
            Elements elementsSelect = document.select(SocialConstants.PARAM_IMG_URL);
            if (elementsSelect == null || elementsSelect.isEmpty()) {
                elementsSelect = document.select("image");
            }
            Elements elements = elementsSelect;
            ArrayList<String> arrayList3 = new ArrayList<>();
            if (elements == null || elements.size() <= 0) {
                return str;
            }
            int i12 = 0;
            while (i12 < elements.size()) {
                Element element = elements.get(i12);
                String strAttr = element.attr(MapBundleKey.MapObjKey.OBJ_SRC);
                if (!C26117w.m106867s(strAttr)) {
                    Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                    if (matcher.find()) {
                        String strGroup = matcher.group(i11);
                        String strSubstring = strAttr.substring(matcher.end());
                        String strM4696e = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                        if (!C26117w.m106867s(strM4696e) && (new File(strM4696e).exists() || C22802x.m91539d(strSubstring, strM4696e))) {
                            element.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                            strAttr = strM4696e;
                        }
                    }
                }
                if (C26117w.m106867s(strAttr) || !strAttr.startsWith("http")) {
                    arrayList = arrayList3;
                    if (C26117w.m106867s(strAttr) || (!strAttr.startsWith("file://") && !strAttr.startsWith("/"))) {
                        obj = null;
                        EventBus.getDefault().post(new C38138e(null, i12));
                    }
                    i12++;
                    c7684a = this;
                    arrayList3 = arrayList;
                    i11 = 1;
                } else {
                    String strM98171b = ImageUrlBuilder.m98169l(strAttr).m98176g().m98171b();
                    arrayList3.add(strM98171b);
                    String strAttr2 = element.attr("objectid");
                    NoteImage noteImageM29101p = c7684a.m29101p(strAttr2, strM98171b, null);
                    if (noteImageM29101p != null) {
                        String localPath = noteImageM29101p.getLocalPath();
                        if (C26117w.m106865q(localPath) || C26117w.m106865q(localPath)) {
                            arrayList2 = arrayList3;
                        } else {
                            arrayList2 = arrayList3;
                            String strM166803e = C41244e.m166803e(localPath);
                            if (!C26117w.m106867s(strM166803e) && !C26117w.m106852d(strM166803e, localPath)) {
                                noteImageM29101p.setLocalPath(strM166803e);
                                c7684a.m29107v(noteImageM29101p);
                            }
                            File file = new File(strM166803e);
                            if (file.isFile()) {
                                element.attr(MapBundleKey.MapObjKey.OBJ_SRC, "file://" + file.getAbsolutePath());
                                if (C26117w.m106865q(strAttr2) && !C26117w.m106865q(noteImageM29101p.getCode())) {
                                    element.attr("objectid", noteImageM29101p.getCode());
                                    EventBus.getDefault().post(new C38137d(noteImageM29101p));
                                }
                            }
                            arrayList = arrayList2;
                        }
                        String strM4697f = C3030c.m4697f(strM98171b);
                        if (noteImageM29101p == null) {
                            noteImageM29101p = new NoteImage();
                            noteImageM29101p.setImgUrl(strM98171b);
                            noteImageM29101p.setCode(strAttr2);
                        }
                        if (C26117w.m106865q(noteImageM29101p.getCode())) {
                            noteImageM29101p.setCode(UUID.randomUUID().toString());
                        }
                        noteImageM29101p.setLocalPath(strM4697f);
                        C40302u.m163653k(c7684a.f36805a).m163676y(noteImageM29101p);
                        if (C26117w.m106865q(strAttr2)) {
                            element.attr("objectid", noteImageM29101p.getCode());
                            EventBus.getDefault().post(new C38137d(noteImageM29101p));
                        }
                        if (C26117w.m106867s(strM4697f) || new File(strM4697f).isFile()) {
                            arrayList = arrayList2;
                        } else {
                            arrayList = arrayList2;
                            c7684a.f24900b.post(c7684a.new b(strM98171b, strM4697f, noteImageM29101p, i12));
                        }
                    }
                    i12++;
                    c7684a = this;
                    arrayList3 = arrayList;
                    i11 = 1;
                }
                obj = null;
                i12++;
                c7684a = this;
                arrayList3 = arrayList;
                i11 = 1;
            }
            ArrayList<String> arrayList4 = arrayList3;
            if (editorData != null) {
                editorData.setImgList(arrayList4);
            }
            document.outputSettings().prettyPrint(false);
            return z11 ? document.toString() : document.body().html();
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01f6  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m29098l(String str, d dVar) {
        Document bodyFragment;
        boolean z11;
        NoteImage noteImageM29101p;
        if (C26117w.m106867s(str) || dVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        if (str.contains("<hidden>")) {
            bodyFragment = Jsoup.parse(str, Parser.xmlParser());
            z11 = true;
        } else {
            bodyFragment = Jsoup.parseBodyFragment(str);
            z11 = false;
        }
        Elements elementsSelect = bodyFragment.select(SocialConstants.PARAM_IMG_URL);
        if (elementsSelect == null || elementsSelect.isEmpty()) {
            elementsSelect = bodyFragment.select("image");
        }
        if (elementsSelect == null || elementsSelect.size() <= 0) {
            dVar.mo29111a(str, arrayList);
            return;
        }
        Document document = bodyFragment;
        Elements elements = new Elements();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Element> it = elementsSelect.iterator();
        while (it.hasNext()) {
            Element next = it.next();
            String strAttr = next.attr(MapBundleKey.MapObjKey.OBJ_SRC);
            C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path1=====" + strAttr);
            if (!C26117w.m106867s(strAttr)) {
                if (!C26117w.m106867s(strAttr)) {
                    Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                    if (matcher.find()) {
                        String strGroup = matcher.group(i11);
                        String strSubstring = strAttr.substring(matcher.end());
                        String strM4696e = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                        if (!C26117w.m106867s(strM4696e) && (new File(strM4696e).exists() || C22802x.m91539d(strSubstring, strM4696e))) {
                            next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM4696e);
                            strAttr = strM4696e;
                        }
                    }
                }
                C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path2=====" + strAttr);
                String strAttr2 = next.attr("objectid");
                C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----code=====" + strAttr2);
                if (strAttr.startsWith("http") && !m29103r(strAttr) && (noteImageM29101p = m29101p(strAttr2, strAttr, null)) != null && !C26117w.m106865q(noteImageM29101p.getLocalPath())) {
                    strAttr = noteImageM29101p.getLocalPath();
                }
                if (strAttr.startsWith("file") || strAttr.startsWith("/")) {
                    C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path3=====" + strAttr);
                    String encodedPath = Uri.parse(strAttr).getEncodedPath();
                    C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path4=====" + encodedPath);
                    if (!C26117w.m106865q(encodedPath)) {
                        String strDecode = Uri.decode(encodedPath);
                        C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path5=====" + strDecode);
                        File file = new File(strDecode);
                        NoteImage noteImageM29101p2 = m29101p(strAttr2, null, strDecode);
                        if (noteImageM29101p2 != null) {
                            String imgUrl = noteImageM29101p2.getImgUrl();
                            if (!C26117w.m106867s(imgUrl) && m29103r(imgUrl)) {
                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, imgUrl);
                                if (next.hasAttr("_src")) {
                                    next.attr("_src", imgUrl);
                                }
                                arrayList.add(imgUrl);
                                if (!C26117w.m106865q(noteImageM29101p2.getCode())) {
                                    next.attr("objectid", noteImageM29101p2.getCode());
                                }
                            } else if (file.isFile()) {
                                if (noteImageM29101p2 == null) {
                                    noteImageM29101p2 = new NoteImage();
                                    noteImageM29101p2.setLocalPath(file.getAbsolutePath());
                                }
                                if (!C26117w.m106865q(strAttr2)) {
                                    noteImageM29101p2.setCode(strAttr2);
                                }
                                elements.add(next);
                                arrayList2.add(noteImageM29101p2);
                            } else {
                                C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----!file.isFile()=====");
                            }
                        }
                    }
                    i11 = 1;
                } else {
                    arrayList.add(strAttr);
                    i11 = 1;
                }
            }
        }
        if (arrayList2.size() > 0) {
            C22798v.m91500q(this.f36805a, arrayList2, new a(elements, arrayList2, arrayList, document, dVar));
            return;
        }
        document.outputSettings().prettyPrint(false);
        if (z11) {
            dVar.mo29111a(document.toString(), arrayList);
        } else {
            dVar.mo29111a(document.body().html(), arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x025e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0263  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m29099m(String str) {
        Document bodyFragment;
        boolean z11;
        Document document;
        String encodedPath;
        if (C26117w.m106867s(str)) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        if (str.contains("<hidden>")) {
            bodyFragment = Jsoup.parse(str, Parser.xmlParser());
            z11 = true;
        } else {
            bodyFragment = Jsoup.parseBodyFragment(str);
            z11 = false;
        }
        Elements elementsSelect = bodyFragment.select(SocialConstants.PARAM_IMG_URL);
        if (elementsSelect == null || elementsSelect.isEmpty()) {
            elementsSelect = bodyFragment.select("image");
        }
        if (elementsSelect == null || elementsSelect.size() <= 0) {
            return str;
        }
        Iterator<Element> it = elementsSelect.iterator();
        String strHtml = str;
        boolean z12 = true;
        while (it.hasNext()) {
            Element next = it.next();
            String strAttr = next.attr(MapBundleKey.MapObjKey.OBJ_SRC);
            C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path1=====" + strAttr);
            if (C26117w.m106867s(strAttr)) {
                document = bodyFragment;
            } else if (!C26117w.m106867s(strAttr)) {
                Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                if (matcher.find()) {
                    String strGroup = matcher.group(i11);
                    String strSubstring = strAttr.substring(matcher.end());
                    String localPath = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                    if (C26117w.m106867s(localPath) || !(new File(localPath).exists() || C22802x.m91539d(strSubstring, localPath))) {
                        localPath = strAttr;
                    } else {
                        next.attr(MapBundleKey.MapObjKey.OBJ_SRC, localPath);
                    }
                    C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path2=====" + localPath);
                    String strAttr2 = next.attr("objectid");
                    C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----code=====" + strAttr2);
                    if (localPath.startsWith("http")) {
                        NoteImage noteImageM29101p = m29101p(strAttr2, localPath, null);
                        if (m29103r(localPath)) {
                            if (noteImageM29101p == null) {
                                NoteImage noteImage = new NoteImage();
                                if (C26117w.m106865q(strAttr2)) {
                                    noteImage.setCode(UUID.randomUUID().toString());
                                    next.attr("objectid", noteImage.getCode());
                                } else {
                                    noteImage.setCode(strAttr2);
                                }
                                try {
                                    Uri uri = Uri.parse(localPath);
                                    String queryParameter = uri.getQueryParameter("rw");
                                    document = bodyFragment;
                                    try {
                                        String queryParameter2 = uri.getQueryParameter("rh");
                                        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
                                            int i12 = Integer.parseInt(queryParameter);
                                            int i13 = Integer.parseInt(queryParameter2);
                                            if (i12 > 0) {
                                                noteImage.setWidth(i12);
                                            }
                                            if (i13 > 0) {
                                                noteImage.setHeight(i13);
                                            }
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        e.printStackTrace();
                                        noteImage.setImgUrl(localPath);
                                        C40302u.m163653k(this.f36805a).m163676y(noteImage);
                                        if (localPath.startsWith("file")) {
                                        }
                                        bodyFragment = document;
                                        i11 = 1;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    document = bodyFragment;
                                }
                                noteImage.setImgUrl(localPath);
                                C40302u.m163653k(this.f36805a).m163676y(noteImage);
                            }
                            if (!localPath.startsWith("file") || localPath.startsWith("/")) {
                                C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path3=====" + localPath);
                                encodedPath = Uri.parse(localPath).getEncodedPath();
                                C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path4=====" + encodedPath);
                                if (C26117w.m106865q(encodedPath)) {
                                    String strDecode = Uri.decode(encodedPath);
                                    C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path5=====" + strDecode);
                                    File file = new File(strDecode);
                                    NoteImage noteImageM29101p2 = m29101p(strAttr2, null, strDecode);
                                    if (noteImageM29101p2 != null) {
                                        String imgUrl = noteImageM29101p2.getImgUrl();
                                        if (!C26117w.m106867s(imgUrl) && m29103r(imgUrl)) {
                                            next.attr(MapBundleKey.MapObjKey.OBJ_SRC, imgUrl);
                                            if (next.hasAttr("_src")) {
                                                next.attr("_src", imgUrl);
                                            }
                                            if (z11) {
                                                strHtml = strHtml.replaceAll(strAttr, imgUrl);
                                            }
                                            arrayList.add(imgUrl);
                                            if (!C26117w.m106865q(noteImageM29101p2.getCode())) {
                                                next.attr("objectid", noteImageM29101p2.getCode());
                                            }
                                        } else if (file.isFile()) {
                                            if (noteImageM29101p2 == null) {
                                                noteImageM29101p2 = new NoteImage();
                                                noteImageM29101p2.setLocalPath(file.getAbsolutePath());
                                            }
                                            if (C26117w.m106865q(strAttr2)) {
                                                noteImageM29101p2.setCode(UUID.randomUUID().toString());
                                                next.attr("objectid", noteImageM29101p2.getCode());
                                            } else {
                                                noteImageM29101p2.setCode(strAttr2);
                                            }
                                            String strM91501r = C22798v.m91501r(this.f36805a, noteImageM29101p2, null);
                                            if (C26117w.m106867s(strM91501r)) {
                                                z12 = false;
                                            } else {
                                                next.attr(MapBundleKey.MapObjKey.OBJ_SRC, strM91501r);
                                                if (next.hasAttr("_src")) {
                                                    next.attr("_src", strM91501r);
                                                }
                                                if (z11) {
                                                    strHtml = strHtml.replaceAll(strAttr, strM91501r);
                                                }
                                            }
                                        } else {
                                            C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----!file.isFile()=====");
                                        }
                                    }
                                }
                            } else {
                                arrayList.add(localPath);
                            }
                        } else if (noteImageM29101p != null && !C26117w.m106865q(noteImageM29101p.getLocalPath())) {
                            localPath = noteImageM29101p.getLocalPath();
                        }
                        document = bodyFragment;
                        if (localPath.startsWith("file")) {
                            C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path3=====" + localPath);
                            encodedPath = Uri.parse(localPath).getEncodedPath();
                            C26110p.m106690a(this.f36805a, "---CommonHtmlEditorManager----path4=====" + encodedPath);
                            if (C26117w.m106865q(encodedPath)) {
                            }
                        }
                    } else {
                        document = bodyFragment;
                        if (localPath.startsWith("file")) {
                        }
                    }
                }
            }
            bodyFragment = document;
            i11 = 1;
        }
        Document document2 = bodyFragment;
        document2.outputSettings().prettyPrint(false);
        if (!z11) {
            strHtml = document2.body().html();
        }
        if (z12) {
            return strHtml;
        }
        return null;
    }

    /* renamed from: p */
    public final NoteImage m29101p(String str, String str2, String str3) {
        C40302u c40302uM163653k = C40302u.m163653k(this.f36805a);
        if (!C26117w.m106865q(str)) {
            return c40302uM163653k.m163666m(str);
        }
        if (!C26117w.m106865q(str2)) {
            return c40302uM163653k.m163671r(str2);
        }
        if (C26117w.m106865q(str3)) {
            return null;
        }
        return c40302uM163653k.m163669p(str3);
    }

    /* renamed from: q */
    public List<NoteImage> m29102q(String str) {
        Elements elementsSelect;
        NoteImage noteImage;
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106867s(str) && (elementsSelect = Jsoup.parseBodyFragment(str).select(SocialConstants.PARAM_IMG_URL)) != null && elementsSelect.size() > 0) {
            Iterator<Element> it = elementsSelect.iterator();
            while (it.hasNext()) {
                Element next = it.next();
                String strAttr = next.attr(MapBundleKey.MapObjKey.OBJ_SRC);
                if (!C26117w.m106867s(strAttr)) {
                    String strAttr2 = next.attr("objectid");
                    if (!strAttr.startsWith("http") || m29103r(strAttr)) {
                        noteImage = null;
                    } else {
                        noteImage = m29101p(strAttr2, strAttr, null);
                        if (noteImage != null && !C26117w.m106865q(noteImage.getLocalPath())) {
                            strAttr = noteImage.getLocalPath();
                        }
                    }
                    if (strAttr.startsWith("file") || strAttr.startsWith("/")) {
                        String path = Uri.parse(strAttr).getPath();
                        if (!C26117w.m106865q(path)) {
                            File file = new File(path);
                            NoteImage noteImageM29101p = m29101p(strAttr2, null, path);
                            if (noteImageM29101p != null) {
                                String imgUrl = noteImageM29101p.getImgUrl();
                                if (!C26117w.m106867s(imgUrl) && m29103r(imgUrl)) {
                                    next.attr(MapBundleKey.MapObjKey.OBJ_SRC, imgUrl);
                                    arrayList.add(noteImageM29101p);
                                    if (!C26117w.m106865q(noteImageM29101p.getCode())) {
                                        next.attr("objectid", noteImageM29101p.getCode());
                                    }
                                }
                            }
                            if (file.isFile()) {
                                if (noteImageM29101p == null) {
                                    noteImageM29101p = new NoteImage();
                                    noteImageM29101p.setLocalPath(file.getAbsolutePath());
                                }
                                if (!C26117w.m106865q(strAttr2)) {
                                    noteImageM29101p.setCode(strAttr2);
                                }
                                arrayList.add(noteImageM29101p);
                            }
                        }
                    } else {
                        if (noteImage == null) {
                            noteImage = new NoteImage();
                            noteImage.setImgUrl(strAttr);
                        }
                        arrayList.add(noteImage);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public final boolean m29103r(String str) {
        return str.contains(".chaoxing.com/") || str.contains("p.cldisk.com");
    }

    /* renamed from: s */
    public EditorData m29104s(String str, Attachment attachment) {
        Document bodyFragment;
        boolean z11;
        String strM107913D;
        EditorData editorDataM29068j = C7680b.m29062k(this.f36805a).m29068j(str);
        if (editorDataM29068j == null) {
            return null;
        }
        String content = editorDataM29068j.getContent();
        if (!C26117w.m106867s(content) && attachment != null) {
            String cid = attachment.getCid();
            int i11 = 0;
            if (content.contains("<hidden>")) {
                bodyFragment = Jsoup.parse(content, Parser.xmlParser());
                z11 = true;
            } else {
                bodyFragment = Jsoup.parseBodyFragment(content);
                z11 = false;
            }
            Elements elementsByAttributeValue = bodyFragment.getElementsByAttributeValue("cid", cid);
            if (elementsByAttributeValue != null && !elementsByAttributeValue.isEmpty()) {
                AttVideo att_video = attachment.getAtt_video();
                if (att_video != null) {
                    att_video.setFile_path(null);
                } else {
                    AttVoice att_voice = attachment.getAtt_voice();
                    if (att_voice != null) {
                        att_voice.setLocal_Path(null);
                    }
                }
                Iterator<Element> it = elementsByAttributeValue.iterator();
                while (it.hasNext()) {
                    Element next = it.next();
                    try {
                        strM107913D = C41243d.m166798a().m107913D(attachment);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        strM107913D = "";
                    }
                    if (!C26117w.m106867s(strM107913D)) {
                        next.attr("id", attachment.getCid());
                        next.attr("name", strM107913D);
                    }
                }
                bodyFragment.outputSettings().prettyPrint(false);
                if (z11) {
                    editorDataM29068j.setContent(bodyFragment.toString());
                } else {
                    editorDataM29068j.setContent(bodyFragment.body().html());
                }
                ArrayList<Attachment> attachmentList = editorDataM29068j.getAttachmentList();
                while (true) {
                    if (i11 >= attachmentList.size()) {
                        break;
                    }
                    if (C26117w.m106852d(cid, attachmentList.get(i11).getCid())) {
                        attachmentList.remove(i11);
                        attachmentList.add(i11, attachment);
                        break;
                    }
                    i11++;
                }
                editorDataM29068j.setAttachmentList(attachmentList);
            }
        }
        return editorDataM29068j;
    }

    /* renamed from: t */
    public EditorData m29105t(String str, Attachment attachment) {
        Document bodyFragment;
        boolean z11;
        String strM107913D;
        EditorData editorDataM29080j = C7681c.m29075k(this.f36805a).m29080j(str);
        if (editorDataM29080j == null) {
            return null;
        }
        String content = editorDataM29080j.getContent();
        if (!C26117w.m106867s(content) && attachment != null) {
            String cid = attachment.getCid();
            int i11 = 0;
            if (content.contains("<hidden>")) {
                bodyFragment = Jsoup.parse(content, Parser.xmlParser());
                z11 = true;
            } else {
                bodyFragment = Jsoup.parseBodyFragment(content);
                z11 = false;
            }
            Elements elementsByAttributeValue = bodyFragment.getElementsByAttributeValue("cid", cid);
            if (elementsByAttributeValue != null && !elementsByAttributeValue.isEmpty()) {
                AttVideo att_video = attachment.getAtt_video();
                if (att_video != null) {
                    att_video.setFile_path(null);
                } else {
                    AttVoice att_voice = attachment.getAtt_voice();
                    if (att_voice != null) {
                        att_voice.setLocal_Path(null);
                    }
                }
                Iterator<Element> it = elementsByAttributeValue.iterator();
                while (it.hasNext()) {
                    Element next = it.next();
                    try {
                        strM107913D = C41243d.m166798a().m107913D(attachment);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        strM107913D = "";
                    }
                    if (!C26117w.m106867s(strM107913D)) {
                        next.attr("id", attachment.getCid());
                        next.attr("name", strM107913D);
                    }
                }
                bodyFragment.outputSettings().prettyPrint(false);
                if (z11) {
                    editorDataM29080j.setContent(bodyFragment.toString());
                } else {
                    editorDataM29080j.setContent(bodyFragment.body().html());
                }
                ArrayList<Attachment> attachmentList = editorDataM29080j.getAttachmentList();
                while (true) {
                    if (i11 >= attachmentList.size()) {
                        break;
                    }
                    if (C26117w.m106852d(cid, attachmentList.get(i11).getCid())) {
                        attachmentList.remove(i11);
                        attachmentList.add(i11, attachment);
                        break;
                    }
                    i11++;
                }
                editorDataM29080j.setAttachmentList(attachmentList);
            }
        }
        return editorDataM29080j;
    }

    public C7684a(Context context) {
        super(context);
        this.f24900b = new Handler(Looper.getMainLooper());
    }

    /* renamed from: u */
    public void m29106u(NoteImage noteImage) {
        C40496a.m164886b().mo31222a(new c(noteImage)).execute();
    }

    /* renamed from: v */
    public final void m29107v(NoteImage noteImage) {
        if (C26117w.m106865q(noteImage.getCode())) {
            noteImage.setCode(UUID.randomUUID().toString());
        }
        C40302u.m163653k(this.f36805a).m163676y(noteImage);
    }
}
