package com.networkbench.agent.impl.session.screen;

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.floatbtnmanager.C29355c;
import com.networkbench.agent.impl.fragmentadapt.C29375f;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSScreenRecordControl implements ScreenRecordInterface {
    private static final String TAG = "NBSAgent.NBSScreenRecordControl";
    private Set<Class<?>> ignoreClasses;
    private Set<String> ignoreConfigPageName;
    private Set<String> ignoreConfigViewsTags;
    private Set<String> ignorePagesName;
    private Set<Integer> ignoreViewsIds;
    private Set<String> ignoreViewsTags;
    private Set<Class<?>> ignoreWebViewClasses;
    private boolean maskImageEnabled;
    private boolean maskInputEnabled;
    private boolean maskTextEnabled;
    private List<Rect> rects;
    private List<WeakReference<View>> views;

    private NBSMaskViewRect getIgnoreViewRect(View view, boolean z11, NBSMaskViewType nBSMaskViewType) {
        boolean z12;
        Rect visibleRect;
        NBSMaskViewRect nBSMaskViewRect = null;
        if (view != null) {
            if (this.maskTextEnabled && (view instanceof TextView) && !(view instanceof EditText)) {
                return calcTextViewRect(view);
            }
            if (this.maskImageEnabled && ((view instanceof ImageView) || (view instanceof ImageButton))) {
                nBSMaskViewType = NBSMaskViewType.IMAGE;
                z12 = true;
            } else {
                z12 = false;
            }
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                Logger.debug(TAG, "inputType:" + editText.getInputType());
                if ((editText.getInputType() & 16) > 0 || (editText.getInputType() & 128) > 0 || (editText.getInputType() & 144) > 0 || (editText.getInputType() & 224) > 0) {
                    Logger.debug(TAG, "find password inputType");
                    z12 = true;
                }
                if (this.maskInputEnabled) {
                    z12 = true;
                }
            }
            if (!(z11 ? true : z12) || (visibleRect = NBSViewHelper.getVisibleRect(view)) == null) {
                return null;
            }
            nBSMaskViewRect = new NBSMaskViewRect(visibleRect, nBSMaskViewType, view.getClass().getName());
            if (nBSMaskViewType == NBSMaskViewType.WEB_VIEW) {
                Object tag = view.getTag(C29104R.string.webview_uuid_tag);
                if (tag != null && (tag instanceof String)) {
                    nBSMaskViewRect.setViewId((String) tag);
                    return nBSMaskViewRect;
                }
                String string = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString();
                view.setTag(C29104R.string.webview_uuid_tag, string);
                nBSMaskViewRect.setViewId(string);
            }
        }
        return nBSMaskViewRect;
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void maskSensitiveRegion(float f11, float f12) {
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void unMaskSensitiveRegion(View view) {
        for (WeakReference<View> weakReference : this.views) {
            if (weakReference.get() != null && weakReference.get().equals(view)) {
                this.views.remove(weakReference);
                Logger.debug(TAG, "NBSScreenRecordTimer unMaskSensitiveRegion views : " + this.views.size());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NBSScreenRecordHolder {
        public static NBSScreenRecordControl resource = new NBSScreenRecordControl();

        private NBSScreenRecordHolder() {
        }
    }

    private NBSScreenRecordControl() {
        this.views = new CopyOnWriteArrayList();
        this.ignoreViewsIds = new CopyOnWriteArraySet();
        this.ignoreViewsTags = new CopyOnWriteArraySet();
        this.ignoreConfigViewsTags = new CopyOnWriteArraySet();
        this.ignoreClasses = new CopyOnWriteArraySet();
        this.ignoreWebViewClasses = new CopyOnWriteArraySet();
        this.ignorePagesName = new CopyOnWriteArraySet();
        this.ignoreConfigPageName = new CopyOnWriteArraySet();
        this.maskInputEnabled = false;
        this.maskTextEnabled = false;
        this.maskImageEnabled = false;
        this.rects = new CopyOnWriteArrayList();
        defaultWebviewIgnore();
    }

    private NBSMaskViewRect calcTextViewRect(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if ((textView.getText() != null && textView.getText().length() != 0) || (textView.getHint() != null && textView.getHint().length() != 0)) {
                Logger.debug(TAG, "text content is:" + ((Object) textView.getText()) + ", hint is:" + ((Object) textView.getHint()));
                Rect visibleRect = NBSViewHelper.getVisibleRect(view);
                if (visibleRect != null) {
                    int paddingTop = view.getPaddingTop();
                    int paddingBottom = view.getPaddingBottom();
                    int paddingLeft = view.getPaddingLeft();
                    int paddingRight = view.getPaddingRight();
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    if (visibleRect.height() < view.getHeight()) {
                        if (iArr[1] < visibleRect.top) {
                            paddingTop = 0;
                        } else {
                            paddingBottom = 0;
                        }
                    }
                    if (visibleRect.width() < view.getWidth()) {
                        if (iArr[0] < visibleRect.left) {
                            paddingLeft = 0;
                        } else {
                            paddingRight = 0;
                        }
                    }
                    return new NBSMaskViewRect(new Rect(visibleRect.left + paddingLeft, visibleRect.top + paddingTop, visibleRect.right - paddingRight, visibleRect.bottom - paddingBottom), NBSMaskViewType.OTHERS, view.getClass().getName());
                }
            }
        }
        return null;
    }

    private void defaultWebviewIgnore() {
        this.ignoreWebViewClasses.add(WebView.class);
        Class<?> clsM119667j = C29682ag.m119667j("com.tencent.smtt.sdk.WebView");
        if (clsM119667j != null) {
            this.ignoreWebViewClasses.add(clsM119667j);
        }
        Class<?> clsM119667j2 = C29682ag.m119667j("com.uc.webview.export.WebView");
        if (clsM119667j2 != null) {
            this.ignoreWebViewClasses.add(clsM119667j2);
        }
    }

    private Set<String> getAllIgnorePageName() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.ignorePagesName);
        hashSet.addAll(this.ignoreConfigPageName);
        return hashSet;
    }

    private Set<String> getAllIgnoreViewsTags() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.ignoreViewsTags);
        hashSet.addAll(this.ignoreConfigViewsTags);
        return hashSet;
    }

    private ArrayList<NBSMaskViewRect> getIgnoreRectFromRoot(View view) {
        ArrayList<NBSMaskViewRect> arrayList = new ArrayList<>();
        if (view != null) {
            if (view.getVisibility() != 0 || !view.getGlobalVisibleRect(new Rect())) {
                Logger.debug(TAG, "view is not visible, skip");
                return arrayList;
            }
            HashSet hashSet = new HashSet();
            hashSet.addAll(this.ignoreClasses);
            if (this.maskInputEnabled) {
                hashSet.add(EditText.class);
            }
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator<Class<?>> it2 = this.ignoreWebViewClasses.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (it2.next().isInstance(view)) {
                            NBSMaskViewRect ignoreViewRect = getIgnoreViewRect(view, true, NBSMaskViewType.WEB_VIEW);
                            if (ignoreViewRect != null) {
                                arrayList.add(ignoreViewRect);
                            }
                        }
                    }
                    if (this.ignoreViewsIds.contains(Integer.valueOf(view.getId())) || getAllIgnoreViewsTags().contains(view.getTag(C29104R.string.view_attached_id))) {
                        NBSMaskViewRect ignoreViewRect2 = getIgnoreViewRect(view, true, NBSMaskViewType.OTHERS);
                        if (ignoreViewRect2 != null) {
                            arrayList.add(ignoreViewRect2);
                        }
                    } else {
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                                arrayList.addAll(getIgnoreRectFromRoot(viewGroup.getChildAt(i11)));
                            }
                        } else {
                            NBSMaskViewRect ignoreViewRect3 = getIgnoreViewRect(view, false, NBSMaskViewType.OTHERS);
                            if (ignoreViewRect3 != null) {
                                arrayList.add(ignoreViewRect3);
                                return arrayList;
                            }
                        }
                    }
                } else if (((Class) it.next()).isInstance(view)) {
                    NBSMaskViewRect ignoreViewRect4 = getIgnoreViewRect(view, true, NBSMaskViewType.OTHERS);
                    if (ignoreViewRect4 != null) {
                        arrayList.add(ignoreViewRect4);
                        return arrayList;
                    }
                }
            }
        }
        return arrayList;
    }

    public static NBSScreenRecordControl getInstance() {
        return NBSScreenRecordHolder.resource;
    }

    private Rect getTextContextPositon(View view) {
        String string;
        if (view == null || !(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Layout layout = textView.getLayout();
        if (layout == null) {
            return null;
        }
        Rect rect = new Rect();
        layout.getLineBounds(layout.getLineForOffset(0), rect);
        Logger.debug(TAG, "yAxisTop: " + rect.top + ", xAxisLeft:" + layout.getPrimaryHorizontal(0));
        int primaryHorizontal = (int) layout.getPrimaryHorizontal(0);
        int secondaryHorizontal = (int) layout.getSecondaryHorizontal(textView.length());
        if (textView.getText() != null && textView.getText().length() != 0) {
            string = textView.getText().toString();
        } else if (textView.getHint() == null || textView.getHint().length() <= 0) {
            string = "";
        } else {
            string = textView.getHint().toString();
            Logger.debug(TAG, "hint is:" + textView.getHint().toString());
        }
        Logger.debug(TAG, "text is:" + string);
        TextPaint paint = textView.getPaint();
        paint.setTextSize(textView.getTextSize());
        int width = secondaryHorizontal - primaryHorizontal;
        if (!isSingleLine(textView)) {
            width = (textView.getWidth() - textView.getPaddingRight()) - textView.getPaddingLeft();
        }
        Logger.debug(TAG, "get textSize:" + textView.getTextSize());
        Rect rect2 = new Rect();
        paint.getTextBounds(string.toString(), 0, string.length(), rect2);
        int height = layout.getHeight();
        int paddingStart = textView.getPaddingStart();
        Logger.debug(TAG, "startPadding:" + paddingStart + ", topPadding:" + textView.getPaddingTop() + ", totalpadding:" + textView.getTotalPaddingTop());
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Logger.debug(TAG, "height0:" + height + ", height1:" + (fontMetrics.descent - fontMetrics.ascent) + ", heighit2:" + ((fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading));
        Rect rect3 = new Rect();
        view.getGlobalVisibleRect(rect3);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f11 = (float) paddingStart;
        Rect rect4 = new Rect((int) (f11 + layout.getPrimaryHorizontal(0)), (int) (((float) (rect.top + textView.getTotalPaddingTop())) + fontMetrics.leading), (int) (f11 + layout.getPrimaryHorizontal(0) + ((float) width)), (int) (((float) (rect.top + textView.getTotalPaddingTop())) + fontMetrics.leading + ((float) height)));
        Logger.debug(TAG, "finalResult:" + rect4.toString() + ", content:" + string + ", " + rect4.left + ", " + rect4.top + ", " + rect4.right + ", " + rect4.bottom + ", " + rect4.width() + ", " + rect4.height() + ", textWidth:" + width + ", measureWidth:" + textView.getMeasuredWidth() + ", textBound.wdith:" + rect2.width());
        rect4.offset(rect3.left, rect3.top);
        if (rect3.height() < view.getHeight()) {
            int i11 = iArr[1];
            int i12 = rect3.top;
            if (i11 < i12) {
                rect4.top = i12;
                rect4.bottom = rect3.bottom - view.getPaddingBottom();
            } else {
                rect4.top = i12 + view.getPaddingTop();
                rect4.bottom = rect3.bottom;
            }
        }
        if (rect3.width() < view.getWidth()) {
            int i13 = iArr[0];
            int i14 = rect3.left;
            if (i13 < i14) {
                rect4.left = i14;
                rect4.right = rect3.right - view.getPaddingRight();
                return rect4;
            }
            rect4.left = i14 + view.getPaddingLeft();
            rect4.right = rect3.right;
        }
        return rect4;
    }

    public List<NBSMaskViewRect> getIgnoreFragmentRect() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = getAllIgnorePageName().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            stringBuffer.append(";");
        }
        Logger.debug(TAG, "getIgnoreFragmentRect fragmentNames: " + stringBuffer.toString());
        return C29375f.f110985a.m118271a(stringBuffer.toString(), this.ignoreClasses);
    }

    public ArrayList<NBSMaskViewRect> getIgnoredRects() {
        Rect visibleRect;
        List<WeakReference<View>> list = this.views;
        List<Rect> list2 = this.rects;
        ArrayList<NBSMaskViewRect> arrayList = new ArrayList<>();
        if (list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                View view = list.get(i11).get();
                if (view != null && (visibleRect = NBSViewHelper.getVisibleRect(view)) != null) {
                    arrayList.add(new NBSMaskViewRect(visibleRect, NBSMaskViewType.OTHERS, view.getClass().getName()));
                }
            }
        }
        if (list2.size() > 0) {
            for (int i12 = 0; i12 < list2.size(); i12++) {
                NBSMaskViewRect nBSMaskViewRect = new NBSMaskViewRect(list2.get(i12), NBSMaskViewType.OTHERS, "");
                arrayList.add(nBSMaskViewRect);
                Logger.error(TAG, "NBSScreenRecordTimer  getIgnoredViews  rects add  : " + nBSMaskViewRect);
            }
        }
        return arrayList;
    }

    public void maskConfigurePageName(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        try {
            JsonArray jsonArray = (JsonArray) new Gson().fromJson(str, JsonArray.class);
            this.ignoreConfigPageName.clear();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                Logger.debug(TAG, "ignore page name:" + next.getAsString());
                this.ignoreConfigPageName.add(next.getAsString());
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error parse maskPageBlacklist", th2);
        }
    }

    public void maskConfigureViewIdList(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        try {
            JsonArray jsonArray = (JsonArray) new Gson().fromJson(str, JsonArray.class);
            this.ignoreConfigViewsTags.clear();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                Logger.debug(TAG, "ignore view tag name:" + next.getAsString());
                this.ignoreConfigViewsTags.add(next.getAsString());
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error parse maskConfigureViewIdList", th2);
        }
    }

    public void maskConfiguredView(boolean z11, boolean z12, boolean z13) {
        this.maskInputEnabled = z11;
        this.maskTextEnabled = z12;
        this.maskImageEnabled = z13;
        Logger.debug(TAG, "maskConfiguredView maskInputEnabled:" + z11 + ", maskTextEnabled:" + z12 + ", maskImageEnabled:" + z13);
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void maskSensitiveRegion(View view) {
        for (WeakReference<View> weakReference : this.views) {
            if (weakReference.get() != null && weakReference.get().equals(view)) {
                Logger.error(TAG, "NBSScreenRecordTimer  maskSensitiveRegion error ");
                return;
            }
        }
        this.views.add(new WeakReference<>(view));
        Logger.debug(TAG, "NBSScreenRecordTimer maskSensitiveRegion views : " + this.views.size());
    }

    public void maskViewByClass(Class cls) {
        if (cls == null) {
            return;
        }
        Logger.debug(TAG, "maskViewByClass className:" + cls.getName());
        this.ignoreClasses.add(cls);
    }

    public void maskViewById(int i11) {
        if (i11 <= 0) {
            return;
        }
        this.ignoreViewsIds.add(Integer.valueOf(i11));
    }

    public void unMaskViewByClass(Class cls) {
        if (cls == null) {
            return;
        }
        Logger.debug(TAG, "unMaskViewByClass className:" + cls.getName());
        this.ignoreClasses.remove(cls);
    }

    public void unMaskViewById(int i11) {
        if (i11 <= 0) {
            return;
        }
        this.ignoreViewsIds.remove(Integer.valueOf(i11));
    }

    private boolean isSingleLine(TextView textView) {
        if (textView.getLineCount() == 1) {
            return true;
        }
        return false;
    }

    public NBSMaskViewRect getCurrentActivityMaskRect(int i11, int i12) {
        String name;
        WeakReference<Activity> weakReferenceM118158d = C29355c.m118140a().m118158d();
        if (weakReferenceM118158d != null && weakReferenceM118158d.get() != null) {
            name = weakReferenceM118158d.get().getClass().getName();
        } else {
            name = "";
        }
        NBSMaskViewRect nBSMaskViewRect = new NBSMaskViewRect(new Rect(0, 0, i11, i12), NBSMaskViewType.ACTIVITY, name);
        Logger.error(TAG, "activity ignore rects add  : " + nBSMaskViewRect);
        return nBSMaskViewRect;
    }

    public ArrayList<NBSMaskViewRect> getIgnoreViewsRectFromRoot(View view) {
        return getIgnoreRectFromRoot(view);
    }

    public boolean isActivityInIgnore() {
        WeakReference<Activity> weakReferenceM118158d = C29355c.m118140a().m118158d();
        if (weakReferenceM118158d != null && weakReferenceM118158d.get() != null) {
            if (getAllIgnorePageName().contains(weakReferenceM118158d.get().getClass().getName())) {
                Logger.debug(TAG, "find activity to ignore:" + weakReferenceM118158d.getClass().getName());
                return true;
            }
            Iterator<Class<?>> it = this.ignoreClasses.iterator();
            while (it.hasNext()) {
                if (it.next().isInstance(weakReferenceM118158d.get())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void maskPageByName(String str) {
        if (!C29713x.m120074c(str)) {
            Logger.debug(TAG, "maskPageByName:" + str);
            if (this.ignorePagesName.size() < 100) {
                this.ignorePagesName.add(str);
            }
        }
    }

    public void maskViewByTag(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        this.ignoreViewsTags.add(str);
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void pauseScreenRecord() {
        NBSBitmapBeansControl.getInstance().getBitmapBeans().pauseVideo();
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void resumeScreenRecord() {
        NBSBitmapBeansControl.getInstance().getBitmapBeans().resumeVideo();
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void startScreenRecord() {
        NBSBitmapBeansControl.getInstance().getBitmapBeans().startVideo();
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void stopScreenRecord() {
        NBSBitmapBeansControl.getInstance().getBitmapBeans().stopVideo();
    }

    public void unMaskPageByName(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        Logger.debug(TAG, "unMaskPageByName:" + str);
        this.ignorePagesName.remove(str);
    }

    public void unMaskViewByTag(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        this.ignoreViewsTags.remove(str);
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void unMaskSensitiveRegion(Rect rect) {
        this.rects.remove(rect);
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void maskSensitiveRegion(Rect rect) {
        if (this.rects.contains(rect)) {
            return;
        }
        this.rects.add(rect);
        Logger.error(TAG, "NBSScreenRecordTimer maskSensitiveRegion Rect : " + this.rects.size());
    }

    @Override // com.networkbench.agent.impl.session.screen.ScreenRecordInterface
    public void unmaskSensitiveRegion(float f11, float f12) {
    }
}
