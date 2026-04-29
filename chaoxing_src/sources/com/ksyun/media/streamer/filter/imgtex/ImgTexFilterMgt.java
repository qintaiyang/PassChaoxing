package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksyun.media.streamer.filter.imgtex.ImgFilterBase;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.gles.GLRender;
import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexFilterMgt {
    public static final int KSY_FILTER_BEAUTY_DENOISE = 19;
    public static final int KSY_FILTER_BEAUTY_DISABLE = 0;
    public static final int KSY_FILTER_BEAUTY_ILLUSION = 18;
    public static final int KSY_FILTER_BEAUTY_PRO = 23;
    public static final int KSY_FILTER_BEAUTY_PRO1 = 24;
    public static final int KSY_FILTER_BEAUTY_PRO2 = 25;
    public static final int KSY_FILTER_BEAUTY_PRO3 = 26;
    public static final int KSY_FILTER_BEAUTY_PRO4 = 27;
    public static final int KSY_FILTER_BEAUTY_SKINWHITEN = 17;
    public static final int KSY_FILTER_BEAUTY_SMOOTH = 20;
    public static final int KSY_FILTER_BEAUTY_SOFT = 16;
    public static final int KSY_FILTER_BEAUTY_SOFT_EXT = 21;
    public static final int KSY_FILTER_BEAUTY_SOFT_SHARPEN = 22;

    /* renamed from: a */
    private static final String f107784a = "ImgTexFilterMgt";

    /* renamed from: b */
    private static final boolean f107785b = false;

    /* renamed from: c */
    private Context f107786c;

    /* renamed from: e */
    private PinAdapter<ImgTexFrame> f107788e;

    /* renamed from: f */
    private LinkedList<ImgFilterBase> f107789f;

    /* renamed from: g */
    private LinkedList<ImgFilterBase> f107790g;

    /* renamed from: i */
    private ImgFilterBase.OnErrorListener f107792i;

    /* renamed from: h */
    private final Object f107791h = new Object();

    /* renamed from: d */
    private PinAdapter<ImgTexFrame> f107787d = new PinAdapter<>();

    public synchronized List<ImgFilterBase> getFilter() {
        return this.f107789f;
    }

    public void replaceFilter(@NonNull ImgFilterBase imgFilterBase, @Nullable ImgFilterBase imgFilterBase2) {
        replaceFilter(imgFilterBase, imgFilterBase2, true);
    }

    public void setExtraFilter(ImgFilterBase imgFilterBase, boolean z11) {
        LinkedList linkedList;
        if (imgFilterBase != null) {
            linkedList = new LinkedList();
            linkedList.add(imgFilterBase);
        } else {
            linkedList = null;
        }
        setExtraFilter(linkedList, z11);
    }

    public void setFilter(GLRender gLRender, int i11) {
        ImgFilterBase imgBeautySoftFilter;
        ImgFilterBase imgFilterBase;
        switch (i11) {
            case 16:
                imgBeautySoftFilter = new ImgBeautySoftFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 17:
                imgBeautySoftFilter = new ImgBeautySkinWhitenFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 18:
                imgBeautySoftFilter = new ImgBeautyIllusionFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 19:
                imgBeautySoftFilter = new ImgBeautyDenoiseFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 20:
                imgBeautySoftFilter = new ImgBeautySmoothFilter(gLRender, this.f107786c);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 21:
                imgBeautySoftFilter = new ImgBeautySoftExtFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 22:
                imgBeautySoftFilter = new ImgBeautySoftSharpenFilter(gLRender);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 23:
                imgBeautySoftFilter = new ImgBeautyProFilter(gLRender, this.f107786c);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 24:
                imgBeautySoftFilter = new ImgBeautyProFilter(gLRender, this.f107786c, 1);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 25:
                imgBeautySoftFilter = new ImgBeautyProFilter(gLRender, this.f107786c, 2);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 26:
                imgBeautySoftFilter = new ImgBeautyProFilter(gLRender, this.f107786c, 3);
                imgFilterBase = imgBeautySoftFilter;
                break;
            case 27:
                imgBeautySoftFilter = new ImgBeautyProFilter(gLRender, this.f107786c, 4);
                imgFilterBase = imgBeautySoftFilter;
                break;
            default:
                imgFilterBase = null;
                break;
        }
        setFilter(imgFilterBase);
    }

    /* renamed from: a */
    private void m114306a(List<? extends ImgFilterBase> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11) != null) {
                if (list.get(i11) instanceof ImgBeautySpecialEffectsFilter) {
                    ImgBeautySpecialEffectsFilter imgBeautySpecialEffectsFilter = (ImgBeautySpecialEffectsFilter) list.get(i11);
                    imgBeautySpecialEffectsFilter.setTakeEffect(true);
                    StatsLogReport.getInstance().updateBeautyType(list.get(i11).getClass().getSimpleName(), imgBeautySpecialEffectsFilter.getSpecialName());
                } else {
                    StatsLogReport.getInstance().updateBeautyType(list.get(i11).getClass().getSimpleName());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addFilter(ImgFilterBase imgFilterBase) {
        if (imgFilterBase == null) {
            return;
        }
        ImgFilterBase.OnErrorListener onErrorListener = this.f107792i;
        if (onErrorListener != null) {
            imgFilterBase.setOnErrorListener(onErrorListener);
        }
        synchronized (this.f107791h) {
            try {
                SrcPin srcPin = this.f107789f.isEmpty() ? this.f107787d.mSrcPin : this.f107789f.getLast().getSrcPin();
                SinkPin sinkPin = this.f107790g.isEmpty() ? this.f107788e.mSinkPin : this.f107790g.get(0).getSinkPin();
                srcPin.disconnect(false);
                srcPin.connect(imgFilterBase.getSinkPin());
                imgFilterBase.getSrcPin().connect(sinkPin);
                this.f107789f.add(imgFilterBase);
                m114306a(this.f107789f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addFilterAfter(@NonNull ImgFilterBase imgFilterBase, ImgFilterBase imgFilterBase2) {
        if (imgFilterBase2 == null) {
            return;
        }
        synchronized (this.f107791h) {
            try {
                if (this.f107789f.isEmpty() || !this.f107789f.contains(imgFilterBase)) {
                    throw new InvalidParameterException("The filter specified not found!");
                }
                ImgFilterBase.OnErrorListener onErrorListener = this.f107792i;
                if (onErrorListener != null) {
                    imgFilterBase2.setOnErrorListener(onErrorListener);
                }
                int iIndexOf = this.f107789f.indexOf(imgFilterBase);
                SinkPin sinkPin = iIndexOf == this.f107789f.size() + (-1) ? this.f107790g.isEmpty() ? this.f107788e.mSinkPin : this.f107790g.get(0).getSinkPin() : this.f107789f.get(iIndexOf + 1).getSinkPin();
                imgFilterBase.getSrcPin().disconnect(false);
                imgFilterBase.getSrcPin().connect(imgFilterBase2.getSinkPin());
                imgFilterBase2.getSrcPin().connect(sinkPin);
                this.f107789f.add(iIndexOf + 1, imgFilterBase2);
                m114306a(this.f107789f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addFilterBefore(@NonNull ImgFilterBase imgFilterBase, ImgFilterBase imgFilterBase2) {
        if (imgFilterBase2 == null) {
            return;
        }
        synchronized (this.f107791h) {
            try {
                if (this.f107789f.isEmpty() || !this.f107789f.contains(imgFilterBase)) {
                    throw new InvalidParameterException("The filter specified not found!");
                }
                ImgFilterBase.OnErrorListener onErrorListener = this.f107792i;
                if (onErrorListener != null) {
                    imgFilterBase2.setOnErrorListener(onErrorListener);
                }
                int iIndexOf = this.f107789f.indexOf(imgFilterBase);
                SrcPin srcPin = iIndexOf == 0 ? this.f107787d.mSrcPin : this.f107789f.get(iIndexOf - 1).getSrcPin();
                srcPin.disconnect(false);
                srcPin.connect(imgFilterBase2.getSinkPin());
                imgFilterBase2.getSrcPin().connect(imgFilterBase.getSinkPin());
                this.f107789f.add(iIndexOf, imgFilterBase2);
                m114306a(this.f107789f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List<ImgFilterBase> getExtraFilters() {
        return this.f107790g;
    }

    public SinkPin<ImgTexFrame> getSinkPin() {
        return this.f107787d.mSinkPin;
    }

    public SrcPin<ImgTexFrame> getSrcPin() {
        return this.f107788e.mSrcPin;
    }

    public void release() {
        synchronized (this.f107791h) {
            this.f107787d.mSrcPin.disconnect(true);
            this.f107789f.clear();
            this.f107790g.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void replaceFilter(@NonNull ImgFilterBase imgFilterBase, @Nullable ImgFilterBase imgFilterBase2, boolean z11) {
        synchronized (this.f107791h) {
            try {
                if (this.f107789f.isEmpty() || !this.f107789f.contains(imgFilterBase)) {
                    throw new InvalidParameterException("The filter to be replaced not found!");
                }
                ImgFilterBase.OnErrorListener onErrorListener = this.f107792i;
                if (onErrorListener != null && imgFilterBase2 != null) {
                    imgFilterBase2.setOnErrorListener(onErrorListener);
                }
                int iIndexOf = this.f107789f.indexOf(imgFilterBase);
                SrcPin srcPin = iIndexOf == 0 ? this.f107787d.mSrcPin : this.f107789f.get(iIndexOf - 1).getSrcPin();
                SinkPin sinkPin = iIndexOf == this.f107789f.size() + (-1) ? this.f107790g.isEmpty() ? this.f107788e.mSinkPin : this.f107790g.get(0).getSinkPin() : this.f107789f.get(iIndexOf + 1).getSinkPin();
                imgFilterBase.getSrcPin().disconnect(false);
                srcPin.disconnect(z11);
                if (imgFilterBase2 != null) {
                    srcPin.connect(imgFilterBase2.getSinkPin());
                    imgFilterBase2.getSrcPin().connect(sinkPin);
                    this.f107789f.set(iIndexOf, imgFilterBase2);
                } else {
                    srcPin.connect(sinkPin);
                    this.f107789f.remove(iIndexOf);
                }
                m114306a(this.f107789f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setOnErrorListener(ImgFilterBase.OnErrorListener onErrorListener) {
        LinkedList<ImgFilterBase> linkedList;
        this.f107792i = onErrorListener;
        synchronized (this.f107791h) {
            try {
                if (this.f107792i != null && (linkedList = this.f107789f) != null && !linkedList.isEmpty()) {
                    Iterator<ImgFilterBase> it = this.f107789f.iterator();
                    while (it.hasNext()) {
                        it.next().setOnErrorListener(this.f107792i);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ImgTexFilterMgt(Context context) {
        this.f107786c = context;
        PinAdapter<ImgTexFrame> pinAdapter = new PinAdapter<>();
        this.f107788e = pinAdapter;
        this.f107787d.mSrcPin.connect(pinAdapter.mSinkPin);
        this.f107789f = new LinkedList<>();
        this.f107790g = new LinkedList<>();
    }

    public void setExtraFilter(ImgFilterBase imgFilterBase) {
        LinkedList linkedList;
        if (imgFilterBase != null) {
            linkedList = new LinkedList();
            linkedList.add(imgFilterBase);
        } else {
            linkedList = null;
        }
        setExtraFilter(linkedList);
    }

    public void setExtraFilter(List<? extends ImgFilterBase> list, boolean z11) {
        synchronized (this.f107791h) {
            try {
                if (!this.f107790g.isEmpty()) {
                    LinkedList<ImgFilterBase> linkedList = this.f107790g;
                    linkedList.get(linkedList.size() - 1).getSrcPin().disconnect(false);
                    if (this.f107789f.isEmpty()) {
                        this.f107787d.mSrcPin.disconnect(z11);
                    } else {
                        LinkedList<ImgFilterBase> linkedList2 = this.f107789f;
                        linkedList2.get(linkedList2.size() - 1).getSrcPin().disconnect(true);
                    }
                    this.f107790g.clear();
                } else if (list != null && !list.isEmpty()) {
                    if (this.f107789f.isEmpty()) {
                        this.f107787d.mSrcPin.disconnect(false);
                    } else {
                        LinkedList<ImgFilterBase> linkedList3 = this.f107789f;
                        linkedList3.get(linkedList3.size() - 1).getSrcPin().disconnect(false);
                    }
                }
                if (list != null && !list.isEmpty()) {
                    if (this.f107789f.isEmpty()) {
                        this.f107787d.mSrcPin.connect(list.get(0).getSinkPin());
                    } else {
                        LinkedList<ImgFilterBase> linkedList4 = this.f107789f;
                        linkedList4.get(linkedList4.size() - 1).getSrcPin().connect(list.get(0).getSinkPin());
                    }
                    for (int i11 = 1; i11 < list.size(); i11++) {
                        list.get(i11 - 1).getSrcPin().connect(list.get(i11).getSinkPin());
                    }
                    list.get(list.size() - 1).getSrcPin().connect(this.f107788e.mSinkPin);
                    this.f107790g.addAll(list);
                } else if (this.f107789f.isEmpty()) {
                    this.f107787d.mSrcPin.connect(this.f107788e.mSinkPin);
                } else {
                    LinkedList<ImgFilterBase> linkedList5 = this.f107789f;
                    linkedList5.get(linkedList5.size() - 1).getSrcPin().connect(this.f107788e.mSinkPin);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m114306a(list);
    }

    public void setFilter(ImgFilterBase imgFilterBase, boolean z11) {
        LinkedList linkedList;
        if (imgFilterBase != null) {
            linkedList = new LinkedList();
            linkedList.add(imgFilterBase);
        } else {
            linkedList = null;
        }
        setFilter(linkedList, z11);
    }

    public void setFilter(ImgFilterBase imgFilterBase) {
        LinkedList linkedList;
        if (imgFilterBase != null) {
            linkedList = new LinkedList();
            linkedList.add(imgFilterBase);
        } else {
            linkedList = null;
        }
        setFilter(linkedList);
    }

    public void setFilter(ImgFilterBase[] imgFilterBaseArr) {
        LinkedList linkedList;
        if (imgFilterBaseArr == null || imgFilterBaseArr.length <= 0) {
            linkedList = null;
        } else {
            linkedList = new LinkedList();
            Collections.addAll(linkedList, imgFilterBaseArr);
        }
        setFilter(linkedList);
    }

    public void setFilter(List<? extends ImgFilterBase> list, boolean z11) {
        if (list == null) {
            StatsLogReport.getInstance().updateBeautyType("KSY_FILTER_BEAUTY_DISABLE");
        }
        if (this.f107792i != null && list != null && !list.isEmpty()) {
            Iterator<? extends ImgFilterBase> it = list.iterator();
            while (it.hasNext()) {
                it.next().setOnErrorListener(this.f107792i);
            }
        }
        synchronized (this.f107791h) {
            try {
                if (!this.f107789f.isEmpty()) {
                    LinkedList<ImgFilterBase> linkedList = this.f107789f;
                    linkedList.get(linkedList.size() - 1).getSrcPin().disconnect(false);
                    this.f107787d.mSrcPin.disconnect(z11);
                    this.f107789f.clear();
                } else if (list != null && !list.isEmpty()) {
                    this.f107787d.mSrcPin.disconnect(false);
                }
                if (list != null && !list.isEmpty()) {
                    this.f107787d.mSrcPin.connect(list.get(0).getSinkPin());
                    for (int i11 = 1; i11 < list.size(); i11++) {
                        list.get(i11 - 1).getSrcPin().connect(list.get(i11).getSinkPin());
                    }
                    if (this.f107790g.isEmpty()) {
                        list.get(list.size() - 1).getSrcPin().connect(this.f107788e.mSinkPin);
                    } else {
                        list.get(list.size() - 1).getSrcPin().connect(this.f107790g.get(0).getSinkPin());
                    }
                    this.f107789f.addAll(list);
                } else if (this.f107790g.isEmpty()) {
                    this.f107787d.mSrcPin.connect(this.f107788e.mSinkPin);
                } else {
                    this.f107787d.mSrcPin.connect(this.f107790g.get(0).getSinkPin());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m114306a(list);
    }

    public void setExtraFilter(List<? extends ImgFilterBase> list) {
        setExtraFilter(list, true);
    }

    public void setFilter(List<? extends ImgFilterBase> list) {
        setFilter(list, true);
    }
}
