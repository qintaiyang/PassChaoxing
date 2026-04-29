package p1111y5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.android.log.C6335d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p006a5.C0092b;
import p1146z5.C41874a;
import p1146z5.C41876c;
import p978u5.AbstractC40454m;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41553i {

    /* renamed from: c */
    public static final int f150950c = 10000;

    /* renamed from: d */
    public static final int f150951d = 15;

    /* renamed from: e */
    public static final int f150952e = 20;

    /* renamed from: a */
    public final Map<String, C41876c> f150953a = new HashMap();

    /* renamed from: b */
    public C41876c f150954b;

    /* renamed from: c */
    public final List<C41876c> m168115c(List<AbstractC40454m> messageList) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC40454m> it = messageList.iterator();
        while (it.hasNext()) {
            C41876c c41876c = this.f150953a.get(it.next().m164478j());
            if (c41876c != null) {
                arrayList.add(c41876c);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: d */
    public void m168116d() {
        this.f150953a.clear();
        C41551g.m168108a(new File(C41551g.m168109b(C0092b.m378f().m385g(), C41551g.f150948b)));
    }

    /* renamed from: e */
    public void m168117e(View view, AbstractC40454m message) {
        if (view == null) {
            return;
        }
        C41876c c41876c = new C41876c(message.m164478j(), message.m164470f());
        c41876c.f151978c = view.getMeasuredWidth();
        c41876c.f151979d = view.getMeasuredHeight();
        if (this.f150953a.containsKey(message.m164478j())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d("shotter::", "shot msg:" + message.m164478j());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-657672);
        view.draw(canvas);
        C41550f.m168103j(bitmapCreateBitmap, new File(C41551g.m168109b(view.getContext().getApplicationContext(), C41551g.f150948b), C41551g.m168112e(message.m164478j())));
        this.f150953a.put(message.m164478j(), c41876c);
    }

    /* renamed from: f */
    public void m168118f(View view) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-657672);
            view.draw(canvas);
            C41550f.m168103j(bitmapCreateBitmap, new File(C41551g.m168109b(view.getContext().getApplicationContext(), C41551g.f150948b), C41551g.m168112e("share_tag")));
            C41876c c41876c = new C41876c("share_tag", System.currentTimeMillis());
            this.f150954b = c41876c;
            c41876c.f151978c = bitmapCreateBitmap.getWidth();
            this.f150954b.f151979d = bitmapCreateBitmap.getHeight();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ File m168113a(File file, AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            return file;
        }
        return null;
    }

    /* renamed from: b */
    public LiveData<File> m168114b(Context context, List<AbstractC40454m> messageList) {
        List<C41876c> listM168115c = m168115c(messageList);
        if (listM168115c.isEmpty()) {
            C6335d.m22919d().m23008u().mo22905d("shotter::", "shot failed, no message shot");
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        Context applicationContext = context.getApplicationContext();
        int iM18810a = (int) C5659d.m18810a(applicationContext, 15.0f);
        int iM18810a2 = (int) C5659d.m18810a(applicationContext, 20.0f);
        ArrayList arrayList = new ArrayList();
        int i11 = 10000 - iM18810a2;
        Iterator<C41876c> it = listM168115c.iterator();
        int iMax = 0;
        int i12 = 0;
        while (true) {
            if (it.hasNext()) {
                C41876c next = it.next();
                iMax = Math.max(iMax, next.f151978c);
                int i13 = next.f151979d;
                i12 += i13 + iM18810a2;
                if (i12 < i11) {
                    arrayList.add(next);
                } else if (i11 - ((i12 - i13) - iM18810a2) > 0) {
                    arrayList.add(next);
                }
            } else {
                i11 = i12;
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(listM168115c.get(0));
        }
        C41876c c41876c = this.f150954b;
        if (c41876c != null) {
            arrayList.add(c41876c);
            i11 = i11 + iM18810a2 + this.f150954b.f151979d + (iM18810a2 * 2);
        }
        C41874a c41874a = new C41874a(iMax + (iM18810a * 2), i11);
        c41874a.m169312e(iM18810a);
        c41874a.m169313f(iM18810a2);
        final File file = new File(C41551g.m168109b(applicationContext, null), C41551g.m168110c());
        return Transformations.map(C41550f.m168099f(context, arrayList, c41874a, file), new InterfaceC39210l() { // from class: y5.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41553i.m168113a(file, (AiCallData) obj);
            }
        });
    }
}
