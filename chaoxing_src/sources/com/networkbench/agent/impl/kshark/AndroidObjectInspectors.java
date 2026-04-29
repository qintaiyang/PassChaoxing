package com.networkbench.agent.impl.kshark;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.kshark.FilteringLeakingObjectFinder;
import com.networkbench.agent.impl.kshark.HeapObject;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36700v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p951t.C40111a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AndroidObjectInspectors implements ObjectInspector {
    private static final /* synthetic */ AndroidObjectInspectors[] $VALUES;
    public static final AndroidObjectInspectors ACTIVITY;
    public static final AndroidObjectInspectors ANDROIDX_FRAGMENT;
    public static final AndroidObjectInspectors APPLICATION;
    public static final AndroidObjectInspectors APPLICATION_PACKAGE_MANAGER;
    public static final AndroidObjectInspectors CONTEXT_FIELD;
    public static final AndroidObjectInspectors CONTEXT_IMPL;
    public static final AndroidObjectInspectors CONTEXT_WRAPPER;
    public static final AndroidObjectInspectors COORDINATOR;

    @NotNull
    public static final Companion Companion;
    public static final AndroidObjectInspectors DIALOG;
    public static final AndroidObjectInspectors EDITOR;
    public static final AndroidObjectInspectors FRAGMENT;
    public static final AndroidObjectInspectors INPUT_METHOD_MANAGER;
    public static final AndroidObjectInspectors MAIN_THREAD;
    public static final AndroidObjectInspectors MESSAGE;
    public static final AndroidObjectInspectors MESSAGE_QUEUE;
    public static final AndroidObjectInspectors MORTAR_PRESENTER;
    public static final AndroidObjectInspectors MORTAR_SCOPE;
    public static final AndroidObjectInspectors SUPPORT_FRAGMENT;
    public static final AndroidObjectInspectors TOAST;
    public static final AndroidObjectInspectors VIEW;
    public static final AndroidObjectInspectors VIEW_ROOT_IMPL;
    public static final AndroidObjectInspectors WINDOW;

    @NotNull
    private static final List<FilteringLeakingObjectFinder.LeakingObjectFilter> appLeakingObjectFilters;

    @NotNull
    private final String ANDROID_SUPPORT_FRAGMENT_CLASS_NAME;

    @Nullable
    private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<FilteringLeakingObjectFinder.LeakingObjectFilter> createLeakingObjectFilters(@NotNull Set<? extends AndroidObjectInspectors> inspectors) {
            C35645f0.m144277q(inspectors, "inspectors");
            ArrayList<InterfaceC39210l> arrayList = new ArrayList();
            Iterator<T> it = inspectors.iterator();
            while (it.hasNext()) {
                InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter$shark = ((AndroidObjectInspectors) it.next()).getLeakingObjectFilter$shark();
                if (leakingObjectFilter$shark != null) {
                    arrayList.add(leakingObjectFilter$shark);
                }
            }
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
            for (final InterfaceC39210l interfaceC39210l : arrayList) {
                arrayList2.add(new FilteringLeakingObjectFinder.LeakingObjectFilter() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$Companion$createLeakingObjectFilters$2$1
                    @Override // com.networkbench.agent.impl.kshark.FilteringLeakingObjectFinder.LeakingObjectFilter
                    public boolean isLeakingObject(@NotNull HeapObject heapObject) {
                        C35645f0.m144277q(heapObject, "heapObject");
                        return ((Boolean) interfaceC39210l.invoke(heapObject)).booleanValue();
                    }
                });
            }
            return arrayList2;
        }

        @NotNull
        public final List<ObjectInspector> getAppDefaults() {
            return C35411r0.m143212L4(ObjectInspectors.Companion.getJdkDefaults(), AndroidObjectInspectors.values());
        }

        @NotNull
        public final List<FilteringLeakingObjectFinder.LeakingObjectFilter> getAppLeakingObjectFilters() {
            return AndroidObjectInspectors.appLeakingObjectFilters;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SUPPORT_FRAGMENT extends AndroidObjectInspectors {

        @NotNull
        private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter;

        public SUPPORT_FRAGMENT(String str, int i11) {
            super(str, i11, null);
            this.leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$SUPPORT_FRAGMENT$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    return heapInstance.instanceOf(this.this$0.getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark()) && AndroidObjectInspectorsKt.getOrThrow(heapInstance, this.this$0.getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark(), "mFragmentManager").getValue().isNullReference();
                }
            };
        }

        @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
        @NotNull
        public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
            return this.leakingObjectFilter;
        }

        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) {
            C35645f0.m144277q(reporter, "reporter");
            reporter.whenInstanceOf(getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark(), new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$SUPPORT_FRAGMENT$inspect$1
                @Override // q50.InterfaceC39214p
                public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                    invoke2(objectReporter, heapInstance);
                    return C35487h2.f133515a;
                }

                {
                    super(2);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                    HeapValue value;
                    C35645f0.m144277q(receiver, "$receiver");
                    C35645f0.m144277q(instance, "instance");
                    HeapField orThrow = AndroidObjectInspectorsKt.getOrThrow(instance, this.this$0.getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark(), "mFragmentManager");
                    if (orThrow.getValue().isNullReference()) {
                        receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, "null"));
                    } else {
                        receiver.getNotLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, "not null"));
                    }
                    HeapField heapField = instance.get(this.this$0.getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark(), "mTag");
                    String asJavaString = (heapField == null || (value = heapField.getValue()) == null) ? null : value.readAsJavaString();
                    if (asJavaString == null || asJavaString.length() == 0) {
                        return;
                    }
                    receiver.getLabels().add("Fragment.mTag=" + asJavaString);
                }
            });
        }
    }

    private AndroidObjectInspectors(String str, int i11) {
        String str2 = "android.support.v4.app.Fragment";
        C35645f0.m144268h(str2, "StringBuilder(\"android.\"…gment\")\n      .toString()");
        this.ANDROID_SUPPORT_FRAGMENT_CLASS_NAME = str2;
    }

    static {
        AndroidObjectInspectors androidObjectInspectors = new AndroidObjectInspectors("VIEW", 0) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.VIEW

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$VIEW$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    HeapValue value;
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (heapObject instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                        if (heapInstance.instanceOf("android.view.View")) {
                            HeapField heapField = heapInstance.get("android.view.View", "mParent");
                            if (heapField == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                            boolean z11 = valueAsInstance == null;
                            boolean z12 = (valueAsInstance == null || valueAsInstance.instanceOf("android.view.View")) ? false : true;
                            if (!z11 && !z12) {
                                return false;
                            }
                            HeapField heapField2 = heapInstance.get("android.view.View", "mContext");
                            if (heapField2 == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject asObject = heapField2.getValue().getAsObject();
                            if (asObject == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance asInstance = asObject.getAsInstance();
                            if (asInstance == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance heapInstanceUnwrapActivityContext = AndroidObjectInspectorsKt.unwrapActivityContext(asInstance);
                            if (heapInstanceUnwrapActivityContext != null) {
                                HeapField heapField3 = heapInstanceUnwrapActivityContext.get("android.app.Activity", "mDestroyed");
                                if (C35645f0.m144267g((heapField3 == null || (value = heapField3.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE)) {
                                    return true;
                                }
                            }
                            HeapField heapField4 = heapInstance.get("android.view.View", "mAttachInfo");
                            if (heapField4 == null) {
                                C35645f0.m144253L();
                            }
                            if (heapField4.getValue().isNullReference()) {
                                HeapField heapField5 = heapInstance.get("android.view.View", "mWindowAttachCount");
                                HeapValue value2 = heapField5 != null ? heapField5.getValue() : null;
                                if (value2 == null) {
                                    C35645f0.m144253L();
                                }
                                Integer asInt = value2.getAsInt();
                                if (asInt == null) {
                                    C35645f0.m144253L();
                                }
                                if (asInt.intValue() > 0 && (z12 || C35645f0.m144267g(heapInstance.getInstanceClassName(), "com.android.internal.policy.DecorView"))) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.view.View", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$VIEW$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x011f  */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        HeapValue value;
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.view.View", "mParent");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                        Boolean asBoolean = null;
                        HeapObject.HeapInstance heapInstance = null;
                        while (valueAsInstance != null && valueAsInstance.instanceOf("android.view.View")) {
                            HeapField heapField2 = valueAsInstance.get("android.view.View", "mParent");
                            if (heapField2 == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance valueAsInstance2 = heapField2.getValueAsInstance();
                            heapInstance = valueAsInstance;
                            valueAsInstance = valueAsInstance2;
                        }
                        boolean z11 = valueAsInstance != null || (heapInstance != null && C35645f0.m144267g(heapInstance.getInstanceClassName(), "com.android.internal.policy.DecorView"));
                        HeapField heapField3 = instance.get("android.view.View", "mWindowAttachCount");
                        HeapValue value2 = heapField3 != null ? heapField3.getValue() : null;
                        if (value2 == null) {
                            C35645f0.m144253L();
                        }
                        Integer asInt = value2.getAsInt();
                        if (asInt == null) {
                            C35645f0.m144253L();
                        }
                        int iIntValue = asInt.intValue();
                        HeapField heapField4 = instance.get("android.view.View", "mAttachInfo");
                        if (heapField4 == null) {
                            C35645f0.m144253L();
                        }
                        boolean zIsNullReference = heapField4.getValue().isNullReference();
                        HeapField heapField5 = instance.get("android.view.View", "mContext");
                        if (heapField5 == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject asObject = heapField5.getValue().getAsObject();
                        if (asObject == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance asInstance = asObject.getAsInstance();
                        if (asInstance == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance heapInstanceUnwrapActivityContext = AndroidObjectInspectorsKt.unwrapActivityContext(asInstance);
                        if (heapInstanceUnwrapActivityContext != null) {
                            HeapField heapField6 = heapInstanceUnwrapActivityContext.get("android.app.Activity", "mDestroyed");
                            if (heapField6 != null && (value = heapField6.getValue()) != null) {
                                asBoolean = value.getAsBoolean();
                            }
                            if (C35645f0.m144267g(asBoolean, Boolean.TRUE)) {
                                receiver.getLeakingReasons().add("View.mContext references a destroyed activity");
                            }
                        } else if (z11 && iIntValue > 0) {
                            if (zIsNullReference) {
                                receiver.getLeakingReasons().add("View detached yet still part of window view hierarchy");
                            } else if (heapInstance == null) {
                                receiver.getNotLeakingReasons().add("View attached");
                            } else {
                                HeapField heapField7 = heapInstance.get("android.view.View", "mAttachInfo");
                                if (heapField7 == null) {
                                    C35645f0.m144253L();
                                }
                                if (heapField7.getValue().isNullReference()) {
                                    receiver.getLeakingReasons().add("View attached but root view " + heapInstance.getInstanceClassName() + " detached (attach disorder)");
                                }
                            }
                        }
                        receiver.getLabels().add(z11 ? "View is part of a window view hierarchy" : "View not part of a window view hierarchy");
                        receiver.getLabels().add(zIsNullReference ? "View.mAttachInfo is null (view detached)" : "View.mAttachInfo is not null (view attached)");
                        AndroidResourceIdNames fromHeap = AndroidResourceIdNames.Companion.readFromHeap(instance.getGraph());
                        if (fromHeap != null) {
                            HeapField heapField8 = instance.get("android.view.View", "mID");
                            if (heapField8 == null) {
                                C35645f0.m144253L();
                            }
                            Integer asInt2 = heapField8.getValue().getAsInt();
                            if (asInt2 == null) {
                                C35645f0.m144253L();
                            }
                            int iIntValue2 = asInt2.intValue();
                            if (iIntValue2 != -1) {
                                String str = fromHeap.get(iIntValue2);
                                receiver.getLabels().add("View.mID = R.id." + str);
                            }
                        }
                        receiver.getLabels().add("View.mWindowAttachCount = " + iIntValue);
                    }
                });
            }
        };
        VIEW = androidObjectInspectors;
        AndroidObjectInspectors androidObjectInspectors2 = new AndroidObjectInspectors("EDITOR", 1) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.EDITOR

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$EDITOR$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    boolean zBooleanValue;
                    HeapValue value;
                    HeapObject asObject;
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (heapObject instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                        if (heapInstance.instanceOf("android.widget.Editor")) {
                            HeapField heapField = heapInstance.get("android.widget.Editor", "mTextView");
                            if (heapField == null || (value = heapField.getValue()) == null || (asObject = value.getAsObject()) == null) {
                                zBooleanValue = false;
                            } else {
                                InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter$shark = AndroidObjectInspectors.VIEW.getLeakingObjectFilter$shark();
                                if (leakingObjectFilter$shark == null) {
                                    C35645f0.m144253L();
                                }
                                zBooleanValue = leakingObjectFilter$shark.invoke(asObject).booleanValue();
                            }
                            if (zBooleanValue) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.widget.Editor", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$EDITOR$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        AndroidObjectInspectorsKt.applyFromField(receiver, AndroidObjectInspectors.VIEW, instance.get("android.widget.Editor", "mTextView"));
                    }
                });
            }
        };
        EDITOR = androidObjectInspectors2;
        AndroidObjectInspectors androidObjectInspectors3 = new AndroidObjectInspectors("ACTIVITY", 2) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.ACTIVITY

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$ACTIVITY$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    HeapValue value;
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("android.app.Activity")) {
                        return false;
                    }
                    HeapField heapField = heapInstance.get("android.app.Activity", "mDestroyed");
                    return C35645f0.m144267g((heapField == null || (value = heapField.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE);
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.Activity", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$ACTIVITY$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.app.Activity", "mDestroyed");
                        if (heapField != null) {
                            Boolean asBoolean = heapField.getValue().getAsBoolean();
                            if (asBoolean == null) {
                                C35645f0.m144253L();
                            }
                            if (asBoolean.booleanValue()) {
                                receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, C40111a.f146200j));
                            } else {
                                receiver.getNotLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "false"));
                            }
                        }
                    }
                });
            }
        };
        ACTIVITY = androidObjectInspectors3;
        AndroidObjectInspectors androidObjectInspectors4 = new AndroidObjectInspectors("CONTEXT_FIELD", 3) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.CONTEXT_FIELD
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                String str;
                String strValueOf;
                HeapValue value;
                Boolean asBoolean;
                C35645f0.m144277q(reporter, "reporter");
                HeapObject heapObject = reporter.getHeapObject();
                if (heapObject instanceof HeapObject.HeapInstance) {
                    for (HeapField heapField : ((HeapObject.HeapInstance) heapObject).readFields()) {
                        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                        if (valueAsInstance != null && valueAsInstance.instanceOf("android.content.Context")) {
                            HeapObject.HeapInstance heapInstanceUnwrapComponentContext = AndroidObjectInspectorsKt.unwrapComponentContext(valueAsInstance);
                            LinkedHashSet<String> labels = reporter.getLabels();
                            if (heapInstanceUnwrapComponentContext == null) {
                                str = heapField.getName() + " instance of " + valueAsInstance.getInstanceClassName();
                            } else if (heapInstanceUnwrapComponentContext.instanceOf("android.app.Activity")) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("with mDestroyed = ");
                                HeapField heapField2 = heapInstanceUnwrapComponentContext.get("android.app.Activity", "mDestroyed");
                                if (heapField2 == null || (value = heapField2.getValue()) == null || (asBoolean = value.getAsBoolean()) == null || (strValueOf = String.valueOf(asBoolean.booleanValue())) == null) {
                                    strValueOf = "UNKNOWN";
                                }
                                sb2.append(strValueOf);
                                String string = sb2.toString();
                                str = C35645f0.m144267g(heapInstanceUnwrapComponentContext, valueAsInstance) ? heapField.getName() + " instance of " + valueAsInstance.getInstanceClassName() + C34207e.f129636e + string : heapField.getName() + " instance of " + valueAsInstance.getInstanceClassName() + ", wrapping activity " + heapInstanceUnwrapComponentContext.getInstanceClassName() + C34207e.f129636e + string;
                            } else if (C35645f0.m144267g(heapInstanceUnwrapComponentContext, valueAsInstance)) {
                                str = heapField.getName() + " instance of " + valueAsInstance.getInstanceClassName();
                            } else {
                                str = heapField.getName() + " instance of " + valueAsInstance.getInstanceClassName() + ", wrapping " + heapInstanceUnwrapComponentContext.getInstanceClassName();
                            }
                            labels.add(str);
                        }
                    }
                }
            }
        };
        CONTEXT_FIELD = androidObjectInspectors4;
        AndroidObjectInspectors androidObjectInspectors5 = new AndroidObjectInspectors("CONTEXT_WRAPPER", 4) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.CONTEXT_WRAPPER

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$CONTEXT_WRAPPER$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    HeapField heapField;
                    HeapValue value;
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstanceUnwrapActivityContext = AndroidObjectInspectorsKt.unwrapActivityContext((HeapObject.HeapInstance) heapObject);
                    return C35645f0.m144267g((heapInstanceUnwrapActivityContext == null || (heapField = heapInstanceUnwrapActivityContext.get("android.app.Activity", "mDestroyed")) == null || (value = heapField.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE);
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                Object next;
                C35645f0.m144277q(reporter, "reporter");
                HeapObject heapObject = reporter.getHeapObject();
                if (heapObject instanceof HeapObject.HeapInstance) {
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    Iterator it = SequencesKt___SequencesKt.m149353N1(heapInstance.getInstanceClass().getClassHierarchy(), new InterfaceC39210l<HeapObject.HeapClass, String>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$CONTEXT_WRAPPER$inspect$matchingClassName$1
                        @Override // q50.InterfaceC39210l
                        @NotNull
                        public final String invoke(@NotNull HeapObject.HeapClass it2) {
                            C35645f0.m144277q(it2, "it");
                            return it2.getName();
                        }
                    }).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str = (String) next;
                            switch (str.hashCode()) {
                                case -880360069:
                                    if (str.equals("android.app.Activity")) {
                                        break;
                                    }
                                case 735120228:
                                    if (str.equals("android.app.Application")) {
                                        break;
                                    }
                                case 762246857:
                                    if (str.equals("android.app.Service")) {
                                        break;
                                    }
                                case 774146168:
                                    if (str.equals("android.content.ContextWrapper")) {
                                        break;
                                    }
                            }
                        } else {
                            next = null;
                        }
                    }
                    if (C35645f0.m144267g((String) next, "android.content.ContextWrapper")) {
                        HeapObject.HeapInstance heapInstanceUnwrapComponentContext = AndroidObjectInspectorsKt.unwrapComponentContext(heapInstance);
                        if (heapInstanceUnwrapComponentContext == null) {
                            reporter.getLabels().add(heapInstance.getInstanceClassSimpleName() + " does not wrap a known Android context");
                            return;
                        }
                        if (!heapInstanceUnwrapComponentContext.instanceOf("android.app.Activity")) {
                            if (heapInstanceUnwrapComponentContext.instanceOf("android.app.Application")) {
                                reporter.getLabels().add(heapInstance.getInstanceClassSimpleName() + " wraps an Application context");
                                return;
                            }
                            reporter.getLabels().add(heapInstance.getInstanceClassSimpleName() + " wraps a Service context");
                            return;
                        }
                        HeapField heapField = heapInstanceUnwrapComponentContext.get("android.app.Activity", "mDestroyed");
                        if (heapField != null) {
                            Boolean asBoolean = heapField.getValue().getAsBoolean();
                            if (asBoolean == null) {
                                C35645f0.m144253L();
                            }
                            if (asBoolean.booleanValue()) {
                                reporter.getLeakingReasons().add(heapInstance.getInstanceClassSimpleName() + " wraps an Activity with Activity.mDestroyed true");
                                return;
                            }
                            reporter.getLabels().add(heapInstance.getInstanceClassSimpleName() + " wraps an Activity with Activity.mDestroyed false");
                        }
                    }
                }
            }
        };
        CONTEXT_WRAPPER = androidObjectInspectors5;
        AndroidObjectInspectors androidObjectInspectors6 = new AndroidObjectInspectors("APPLICATION_PACKAGE_MANAGER", 5) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.APPLICATION_PACKAGE_MANAGER

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$APPLICATION_PACKAGE_MANAGER$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("android.app.ApplicationContextManager")) {
                        return false;
                    }
                    HeapField heapField = heapInstance.get("android.app.ApplicationContextManager", "mContext");
                    if (heapField == null) {
                        C35645f0.m144253L();
                    }
                    HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                    if (valueAsInstance == null) {
                        C35645f0.m144253L();
                    }
                    return AndroidObjectInspectorsKt.outerContextIsLeaking(valueAsInstance);
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.ApplicationContextManager", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$APPLICATION_PACKAGE_MANAGER$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.app.ApplicationContextManager", "mContext");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                        if (valueAsInstance == null) {
                            C35645f0.m144253L();
                        }
                        HeapField heapField2 = valueAsInstance.get("android.app.ContextImpl", "mOuterContext");
                        if (heapField2 == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance2 = heapField2.getValueAsInstance();
                        if (valueAsInstance2 == null) {
                            C35645f0.m144253L();
                        }
                        AndroidObjectInspectorsKt.inspectContextImplOuterContext(receiver, valueAsInstance2, instance, "ApplicationContextManager.mContext");
                    }
                });
            }
        };
        APPLICATION_PACKAGE_MANAGER = androidObjectInspectors6;
        AndroidObjectInspectors androidObjectInspectors7 = new AndroidObjectInspectors("CONTEXT_IMPL", 6) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.CONTEXT_IMPL

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$CONTEXT_IMPL$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    return heapInstance.instanceOf("android.app.ContextImpl") && AndroidObjectInspectorsKt.outerContextIsLeaking(heapInstance);
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.ContextImpl", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$CONTEXT_IMPL$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.app.ContextImpl", "mOuterContext");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                        if (valueAsInstance == null) {
                            C35645f0.m144253L();
                        }
                        AndroidObjectInspectorsKt.inspectContextImplOuterContext$default(receiver, valueAsInstance, instance, null, 4, null);
                    }
                });
            }
        };
        CONTEXT_IMPL = androidObjectInspectors7;
        AndroidObjectInspectors androidObjectInspectors8 = new AndroidObjectInspectors("DIALOG", 7) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.DIALOG
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.Dialog", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$DIALOG$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.app.Dialog", "mDecor");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        receiver.getLabels().add(AndroidObjectInspectorsKt.describedWithValue(heapField, heapField.getValue().isNullReference() ? "null" : "not null"));
                    }
                });
            }
        };
        DIALOG = androidObjectInspectors8;
        AndroidObjectInspectors androidObjectInspectors9 = new AndroidObjectInspectors("APPLICATION", 8) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.APPLICATION
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.Application", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$APPLICATION$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance it) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(it, "it");
                        receiver.getNotLeakingReasons().add("Application is a singleton");
                    }
                });
            }
        };
        APPLICATION = androidObjectInspectors9;
        AndroidObjectInspectors androidObjectInspectors10 = new AndroidObjectInspectors("INPUT_METHOD_MANAGER", 9) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.INPUT_METHOD_MANAGER
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.view.inputmethod.InputMethodManager", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$INPUT_METHOD_MANAGER$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance it) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(it, "it");
                        receiver.getNotLeakingReasons().add("InputMethodManager is a singleton");
                    }
                });
            }
        };
        INPUT_METHOD_MANAGER = androidObjectInspectors10;
        AndroidObjectInspectors androidObjectInspectors11 = new AndroidObjectInspectors("FRAGMENT", 10) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.FRAGMENT

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$FRAGMENT$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("android.app.Fragment")) {
                        return false;
                    }
                    HeapField heapField = heapInstance.get("android.app.Fragment", "mFragmentManager");
                    if (heapField == null) {
                        C35645f0.m144253L();
                    }
                    return heapField.getValue().isNullReference();
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.app.Fragment", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$FRAGMENT$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        HeapValue value;
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.app.Fragment", "mFragmentManager");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        if (heapField.getValue().isNullReference()) {
                            receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "null"));
                        } else {
                            receiver.getNotLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "not null"));
                        }
                        HeapField heapField2 = instance.get("android.app.Fragment", "mTag");
                        String asJavaString = (heapField2 == null || (value = heapField2.getValue()) == null) ? null : value.readAsJavaString();
                        if (asJavaString == null || asJavaString.length() == 0) {
                            return;
                        }
                        receiver.getLabels().add("Fragment.mTag=" + asJavaString);
                    }
                });
            }
        };
        FRAGMENT = androidObjectInspectors11;
        SUPPORT_FRAGMENT support_fragment = new SUPPORT_FRAGMENT("SUPPORT_FRAGMENT", 11);
        SUPPORT_FRAGMENT = support_fragment;
        AndroidObjectInspectors androidObjectInspectors12 = new AndroidObjectInspectors("ANDROIDX_FRAGMENT", 12) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.ANDROIDX_FRAGMENT

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$ANDROIDX_FRAGMENT$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    return heapInstance.instanceOf("androidx.fragment.app.Fragment") && AndroidObjectInspectorsKt.getOrThrow(heapInstance, "androidx.fragment.app.Fragment", "mFragmentManager").getValue().isNullReference();
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("androidx.fragment.app.Fragment", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$ANDROIDX_FRAGMENT$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        HeapValue value;
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField orThrow = AndroidObjectInspectorsKt.getOrThrow(instance, "androidx.fragment.app.Fragment", "mFragmentManager");
                        if (orThrow.getValue().isNullReference()) {
                            receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, "null"));
                        } else {
                            receiver.getNotLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, "not null"));
                        }
                        HeapField heapField = instance.get("androidx.fragment.app.Fragment", "mTag");
                        String asJavaString = (heapField == null || (value = heapField.getValue()) == null) ? null : value.readAsJavaString();
                        if (asJavaString == null || asJavaString.length() == 0) {
                            return;
                        }
                        receiver.getLabels().add("Fragment.mTag=" + asJavaString);
                    }
                });
            }
        };
        ANDROIDX_FRAGMENT = androidObjectInspectors12;
        AndroidObjectInspectors androidObjectInspectors13 = new AndroidObjectInspectors("MESSAGE_QUEUE", 13) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.MESSAGE_QUEUE

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MESSAGE_QUEUE$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("android.os.MessageQueue")) {
                        return false;
                    }
                    HeapField heapField = heapInstance.get("android.os.MessageQueue", "mQuitting");
                    if (heapField == null && (heapField = heapInstance.get("android.os.MessageQueue", "mQuiting")) == null) {
                        C35645f0.m144253L();
                    }
                    Boolean asBoolean = heapField.getValue().getAsBoolean();
                    if (asBoolean == null) {
                        C35645f0.m144253L();
                    }
                    return asBoolean.booleanValue();
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.os.MessageQueue", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MESSAGE_QUEUE$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.os.MessageQueue", "mQuitting");
                        if (heapField == null && (heapField = instance.get("android.os.MessageQueue", "mQuiting")) == null) {
                            C35645f0.m144253L();
                        }
                        Boolean asBoolean = heapField.getValue().getAsBoolean();
                        if (asBoolean == null) {
                            C35645f0.m144253L();
                        }
                        if (asBoolean.booleanValue()) {
                            receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, C40111a.f146200j));
                        } else {
                            receiver.getNotLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "false"));
                        }
                        HeapField heapField2 = instance.get("android.os.MessageQueue", "mMessages");
                        if (heapField2 == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance = heapField2.getValueAsInstance();
                        if (valueAsInstance != null) {
                            HeapField heapField3 = valueAsInstance.get("android.os.Message", "target");
                            if (heapField3 == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance valueAsInstance2 = heapField3.getValueAsInstance();
                            if (valueAsInstance2 != null) {
                                HeapField heapField4 = valueAsInstance2.get("android.os.Handler", "mLooper");
                                if (heapField4 == null) {
                                    C35645f0.m144253L();
                                }
                                HeapObject.HeapInstance valueAsInstance3 = heapField4.getValueAsInstance();
                                if (valueAsInstance3 != null) {
                                    HeapField heapField5 = valueAsInstance3.get("android.os.Looper", "mThread");
                                    if (heapField5 == null) {
                                        C35645f0.m144253L();
                                    }
                                    HeapObject.HeapInstance valueAsInstance4 = heapField5.getValueAsInstance();
                                    if (valueAsInstance4 == null) {
                                        C35645f0.m144253L();
                                    }
                                    HeapField heapField6 = valueAsInstance4.get(C35661n0.m144339d(Thread.class), "name");
                                    if (heapField6 == null) {
                                        C35645f0.m144253L();
                                    }
                                    String asJavaString = heapField6.getValue().readAsJavaString();
                                    receiver.getLabels().add("HandlerThread: \"" + asJavaString + C36700v0.f136558b);
                                }
                            }
                        }
                    }
                });
            }
        };
        MESSAGE_QUEUE = androidObjectInspectors13;
        AndroidObjectInspectors androidObjectInspectors14 = new AndroidObjectInspectors("MORTAR_PRESENTER", 14) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.MORTAR_PRESENTER
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("mortar.Presenter", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MORTAR_PRESENTER$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField orThrow = AndroidObjectInspectorsKt.getOrThrow(instance, "mortar.Presenter", "view");
                        receiver.getLabels().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, orThrow.getValue().isNullReference() ? "null" : "not null"));
                    }
                });
            }
        };
        MORTAR_PRESENTER = androidObjectInspectors14;
        AndroidObjectInspectors androidObjectInspectors15 = new AndroidObjectInspectors("MORTAR_SCOPE", 15) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.MORTAR_SCOPE

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MORTAR_SCOPE$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("mortar.MortarScope")) {
                        return false;
                    }
                    Boolean asBoolean = AndroidObjectInspectorsKt.getOrThrow(heapInstance, "mortar.MortarScope", "dead").getValue().getAsBoolean();
                    if (asBoolean == null) {
                        C35645f0.m144253L();
                    }
                    return asBoolean.booleanValue();
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("mortar.MortarScope", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MORTAR_SCOPE$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        Boolean asBoolean = AndroidObjectInspectorsKt.getOrThrow(instance, "mortar.MortarScope", "dead").getValue().getAsBoolean();
                        if (asBoolean == null) {
                            C35645f0.m144253L();
                        }
                        boolean zBooleanValue = asBoolean.booleanValue();
                        String asJavaString = AndroidObjectInspectorsKt.getOrThrow(instance, "mortar.MortarScope", "name").getValue().readAsJavaString();
                        if (zBooleanValue) {
                            receiver.getLeakingReasons().add("mortar.MortarScope.dead is true for scope " + asJavaString);
                            return;
                        }
                        receiver.getNotLeakingReasons().add("mortar.MortarScope.dead is false for scope " + asJavaString);
                    }
                });
            }
        };
        MORTAR_SCOPE = androidObjectInspectors15;
        AndroidObjectInspectors androidObjectInspectors16 = new AndroidObjectInspectors("COORDINATOR", 16) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.COORDINATOR
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("com.squareup.coordinators.Coordinator", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$COORDINATOR$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField orThrow = AndroidObjectInspectorsKt.getOrThrow(instance, "com.squareup.coordinators.Coordinator", "attached");
                        receiver.getLabels().add(AndroidObjectInspectorsKt.describedWithValue(orThrow, String.valueOf(orThrow.getValue().getAsBoolean())));
                    }
                });
            }
        };
        COORDINATOR = androidObjectInspectors16;
        AndroidObjectInspectors androidObjectInspectors17 = new AndroidObjectInspectors("MAIN_THREAD", 17) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.MAIN_THREAD
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf(C35661n0.m144339d(Thread.class), new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MAIN_THREAD$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get(C35661n0.m144339d(Thread.class), "name");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        if (C35645f0.m144267g(heapField.getValue().readAsJavaString(), "main")) {
                            receiver.getNotLeakingReasons().add("the main thread always runs");
                        }
                    }
                });
            }
        };
        MAIN_THREAD = androidObjectInspectors17;
        AndroidObjectInspectors androidObjectInspectors18 = new AndroidObjectInspectors("VIEW_ROOT_IMPL", 18) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.VIEW_ROOT_IMPL

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$VIEW_ROOT_IMPL$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    HeapValue value;
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (heapObject instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                        if (heapInstance.instanceOf("android.view.ViewRootImpl")) {
                            HeapField heapField = heapInstance.get("android.view.ViewRootImpl", "mView");
                            if (heapField == null) {
                                C35645f0.m144253L();
                            }
                            if (heapField.getValue().isNullReference()) {
                                return true;
                            }
                            HeapField heapField2 = heapInstance.get("android.view.ViewRootImpl", "mContext");
                            if (heapField2 != null) {
                                HeapObject.HeapInstance valueAsInstance = heapField2.getValueAsInstance();
                                if (valueAsInstance == null) {
                                    C35645f0.m144253L();
                                }
                                HeapObject.HeapInstance heapInstanceUnwrapActivityContext = AndroidObjectInspectorsKt.unwrapActivityContext(valueAsInstance);
                                if (heapInstanceUnwrapActivityContext != null) {
                                    HeapField heapField3 = heapInstanceUnwrapActivityContext.get("android.app.Activity", "mDestroyed");
                                    if (C35645f0.m144267g((heapField3 == null || (value = heapField3.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                    return false;
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.view.ViewRootImpl", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$VIEW_ROOT_IMPL$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        HeapValue value;
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.view.ViewRootImpl", "mView");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        if (heapField.getValue().isNullReference()) {
                            receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "null"));
                        } else {
                            HeapField heapField2 = instance.get("android.view.ViewRootImpl", "mContext");
                            if (heapField2 != null) {
                                HeapObject.HeapInstance valueAsInstance = heapField2.getValueAsInstance();
                                if (valueAsInstance == null) {
                                    C35645f0.m144253L();
                                }
                                HeapObject.HeapInstance heapInstanceUnwrapActivityContext = AndroidObjectInspectorsKt.unwrapActivityContext(valueAsInstance);
                                if (heapInstanceUnwrapActivityContext != null) {
                                    HeapField heapField3 = heapInstanceUnwrapActivityContext.get("android.app.Activity", "mDestroyed");
                                    if (C35645f0.m144267g((heapField3 == null || (value = heapField3.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE)) {
                                        receiver.getLeakingReasons().add("ViewRootImpl.mContext references a destroyed activity, did you forget to cancel toasts or dismiss dialogs?");
                                    }
                                }
                            }
                            receiver.getLabels().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "not null"));
                        }
                        HeapField heapField4 = instance.get("android.view.ViewRootImpl", "mWindowAttributes");
                        if (heapField4 == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance2 = heapField4.getValueAsInstance();
                        if (valueAsInstance2 == null) {
                            C35645f0.m144253L();
                        }
                        HeapField heapField5 = valueAsInstance2.get("android.view.WindowManager$LayoutParams", "mTitle");
                        if (heapField5 == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance valueAsInstance3 = heapField5.getValueAsInstance();
                        if (valueAsInstance3 == null) {
                            C35645f0.m144253L();
                        }
                        String asJavaString = valueAsInstance3.readAsJavaString();
                        if (asJavaString == null) {
                            C35645f0.m144253L();
                        }
                        receiver.getLabels().add("mWindowAttributes.mTitle = \"" + asJavaString + C36700v0.f136558b);
                        HeapField heapField6 = valueAsInstance2.get("android.view.WindowManager$LayoutParams", "type");
                        if (heapField6 == null) {
                            C35645f0.m144253L();
                        }
                        Integer asInt = heapField6.getValue().getAsInt();
                        if (asInt == null) {
                            C35645f0.m144253L();
                        }
                        int iIntValue = asInt.intValue();
                        String str = iIntValue == 2005 ? " (Toast)" : "";
                        receiver.getLabels().add("mWindowAttributes.type = " + iIntValue + str);
                    }
                });
            }
        };
        VIEW_ROOT_IMPL = androidObjectInspectors18;
        AndroidObjectInspectors androidObjectInspectors19 = new AndroidObjectInspectors("WINDOW", 19) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.WINDOW

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$WINDOW$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (!(heapObject instanceof HeapObject.HeapInstance)) {
                        return false;
                    }
                    HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                    if (!heapInstance.instanceOf("android.view.Window")) {
                        return false;
                    }
                    HeapField heapField = heapInstance.get("android.view.Window", "mDestroyed");
                    if (heapField == null) {
                        C35645f0.m144253L();
                    }
                    Boolean asBoolean = heapField.getValue().getAsBoolean();
                    if (asBoolean == null) {
                        C35645f0.m144253L();
                    }
                    return asBoolean.booleanValue();
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.view.Window", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$WINDOW$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.view.Window", "mDestroyed");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        Boolean asBoolean = heapField.getValue().getAsBoolean();
                        if (asBoolean == null) {
                            C35645f0.m144253L();
                        }
                        if (asBoolean.booleanValue()) {
                            receiver.getLeakingReasons().add(AndroidObjectInspectorsKt.describedWithValue(heapField, C40111a.f146200j));
                        } else {
                            receiver.getLabels().add(AndroidObjectInspectorsKt.describedWithValue(heapField, "false"));
                        }
                    }
                });
            }
        };
        WINDOW = androidObjectInspectors19;
        AndroidObjectInspectors androidObjectInspectors20 = new AndroidObjectInspectors("MESSAGE", 20) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.MESSAGE
            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.os.Message", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$MESSAGE$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        String str;
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        LinkedHashSet<String> labels = receiver.getLabels();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Message.what = ");
                        HeapField heapField = instance.get("android.os.Message", "what");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        sb2.append(heapField.getValue().getAsInt());
                        labels.add(sb2.toString());
                        Long lHeapDumpUptimeMillis = KeyedWeakReferenceFinder.INSTANCE.heapDumpUptimeMillis(instance.getGraph());
                        HeapField heapField2 = instance.get("android.os.Message", RemoteMessageConst.Notification.WHEN);
                        if (heapField2 == null) {
                            C35645f0.m144253L();
                        }
                        Long asLong = heapField2.getValue().getAsLong();
                        if (asLong == null) {
                            C35645f0.m144253L();
                        }
                        long jLongValue = asLong.longValue();
                        LinkedHashSet<String> labels2 = receiver.getLabels();
                        if (lHeapDumpUptimeMillis != null) {
                            long jLongValue2 = jLongValue - lHeapDumpUptimeMillis.longValue();
                            if (jLongValue2 > 0) {
                                str = "Message.when = " + jLongValue + " (" + jLongValue2 + " ms after heap dump)";
                            } else {
                                str = "Message.when = " + jLongValue + " (" + Math.abs(jLongValue2) + " ms before heap dump)";
                            }
                        } else {
                            str = "Message.when = " + jLongValue;
                        }
                        labels2.add(str);
                        LinkedHashSet<String> labels3 = receiver.getLabels();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Message.obj = ");
                        HeapField heapField3 = instance.get("android.os.Message", MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                        if (heapField3 == null) {
                            C35645f0.m144253L();
                        }
                        sb3.append(heapField3.getValue().getAsObject());
                        labels3.add(sb3.toString());
                        LinkedHashSet<String> labels4 = receiver.getLabels();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Message.callback = ");
                        HeapField heapField4 = instance.get("android.os.Message", "callback");
                        if (heapField4 == null) {
                            C35645f0.m144253L();
                        }
                        sb4.append(heapField4.getValue().getAsObject());
                        labels4.add(sb4.toString());
                    }
                });
            }
        };
        MESSAGE = androidObjectInspectors20;
        AndroidObjectInspectors androidObjectInspectors21 = new AndroidObjectInspectors("TOAST", 21) { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors.TOAST

            @NotNull
            private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$TOAST$leakingObjectFilter$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                    return Boolean.valueOf(invoke2(heapObject));
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(@NotNull HeapObject heapObject) {
                    C35645f0.m144277q(heapObject, "heapObject");
                    if (heapObject instanceof HeapObject.HeapInstance) {
                        HeapObject.HeapInstance heapInstance = (HeapObject.HeapInstance) heapObject;
                        if (heapInstance.instanceOf("android.widget.Toast")) {
                            HeapField heapField = heapInstance.get("android.widget.Toast", "mTN");
                            if (heapField == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject asObject = heapField.getValue().getAsObject();
                            if (asObject == null) {
                                C35645f0.m144253L();
                            }
                            HeapObject.HeapInstance asInstance = asObject.getAsInstance();
                            if (asInstance == null) {
                                C35645f0.m144253L();
                            }
                            HeapField heapField2 = asInstance.get("android.widget.Toast$TN", "mWM");
                            if (heapField2 == null) {
                                C35645f0.m144253L();
                            }
                            if (heapField2.getValue().isNonNullReference()) {
                                HeapField heapField3 = asInstance.get("android.widget.Toast$TN", "mView");
                                if (heapField3 == null) {
                                    C35645f0.m144253L();
                                }
                                if (heapField3.getValue().isNullReference()) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
            };

            {
                DefaultConstructorMarker defaultConstructorMarker = null;
            }

            @Override // com.networkbench.agent.impl.kshark.AndroidObjectInspectors
            @NotNull
            public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
                return this.leakingObjectFilter;
            }

            @Override // com.networkbench.agent.impl.kshark.ObjectInspector
            public void inspect(@NotNull ObjectReporter reporter) {
                C35645f0.m144277q(reporter, "reporter");
                reporter.whenInstanceOf("android.widget.Toast", new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectors$TOAST$inspect$1
                    @Override // q50.InterfaceC39214p
                    public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                        invoke2(objectReporter, heapInstance);
                        return C35487h2.f133515a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance instance) {
                        C35645f0.m144277q(receiver, "$receiver");
                        C35645f0.m144277q(instance, "instance");
                        HeapField heapField = instance.get("android.widget.Toast", "mTN");
                        if (heapField == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject asObject = heapField.getValue().getAsObject();
                        if (asObject == null) {
                            C35645f0.m144253L();
                        }
                        HeapObject.HeapInstance asInstance = asObject.getAsInstance();
                        if (asInstance == null) {
                            C35645f0.m144253L();
                        }
                        HeapField heapField2 = asInstance.get("android.widget.Toast$TN", "mWM");
                        if (heapField2 == null) {
                            C35645f0.m144253L();
                        }
                        if (heapField2.getValue().isNonNullReference()) {
                            HeapField heapField3 = asInstance.get("android.widget.Toast$TN", "mView");
                            if (heapField3 == null) {
                                C35645f0.m144253L();
                            }
                            if (heapField3.getValue().isNullReference()) {
                                receiver.getLeakingReasons().add("This toast is done showing (Toast.mTN.mWM != null && Toast.mTN.mView == null)");
                            } else {
                                receiver.getNotLeakingReasons().add("This toast is showing (Toast.mTN.mWM != null && Toast.mTN.mView != null)");
                            }
                        }
                    }
                });
            }
        };
        TOAST = androidObjectInspectors21;
        $VALUES = new AndroidObjectInspectors[]{androidObjectInspectors, androidObjectInspectors2, androidObjectInspectors3, androidObjectInspectors4, androidObjectInspectors5, androidObjectInspectors6, androidObjectInspectors7, androidObjectInspectors8, androidObjectInspectors9, androidObjectInspectors10, androidObjectInspectors11, support_fragment, androidObjectInspectors12, androidObjectInspectors13, androidObjectInspectors14, androidObjectInspectors15, androidObjectInspectors16, androidObjectInspectors17, androidObjectInspectors18, androidObjectInspectors19, androidObjectInspectors20, androidObjectInspectors21};
        Companion companion = new Companion(null);
        Companion = companion;
        List<FilteringLeakingObjectFinder.LeakingObjectFilter> jdkLeakingObjectFilters = ObjectInspectors.Companion.getJdkLeakingObjectFilters();
        EnumSet enumSetAllOf = EnumSet.allOf(AndroidObjectInspectors.class);
        C35645f0.m144268h(enumSetAllOf, "EnumSet.allOf(AndroidObjectInspectors::class.java)");
        appLeakingObjectFilters = C35411r0.m143197I4(jdkLeakingObjectFilters, companion.createLeakingObjectFilters(enumSetAllOf));
    }

    public static AndroidObjectInspectors valueOf(String str) {
        return (AndroidObjectInspectors) Enum.valueOf(AndroidObjectInspectors.class, str);
    }

    public static AndroidObjectInspectors[] values() {
        return (AndroidObjectInspectors[]) $VALUES.clone();
    }

    @NotNull
    public final String getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark() {
        return this.ANDROID_SUPPORT_FRAGMENT_CLASS_NAME;
    }

    @Nullable
    public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
        return this.leakingObjectFilter;
    }

    public /* synthetic */ AndroidObjectInspectors(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11);
    }

    public static /* synthetic */ void getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark$annotations() {
    }
}
