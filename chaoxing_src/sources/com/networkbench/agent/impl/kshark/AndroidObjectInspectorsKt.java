package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HeapObject;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AndroidObjectInspectorsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyFromField(ObjectReporter objectReporter, ObjectInspector objectInspector, HeapField heapField) {
        if (heapField == null || heapField.getValue().isNullReference()) {
            return;
        }
        HeapObject asObject = heapField.getValue().getAsObject();
        if (asObject == null) {
            C35645f0.m144253L();
        }
        ObjectReporter objectReporter2 = new ObjectReporter(asObject);
        objectInspector.inspect(objectReporter2);
        String str = heapField.getDeclaringClass().getSimpleName() + '#' + heapField.getName() + ':';
        LinkedHashSet<String> labels = objectReporter.getLabels();
        LinkedHashSet<String> labels2 = objectReporter2.getLabels();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(labels2, 10));
        Iterator<T> it = labels2.iterator();
        while (it.hasNext()) {
            arrayList.add(str + C34207e.f129636e + ((String) it.next()));
        }
        C35396m0.m142729s0(labels, arrayList);
        Set<String> leakingReasons = objectReporter.getLeakingReasons();
        Set<String> leakingReasons2 = objectReporter2.getLeakingReasons();
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(leakingReasons2, 10));
        Iterator<T> it2 = leakingReasons2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(str + C34207e.f129636e + ((String) it2.next()));
        }
        C35396m0.m142729s0(leakingReasons, arrayList2);
        Set<String> notLeakingReasons = objectReporter.getNotLeakingReasons();
        Set<String> notLeakingReasons2 = objectReporter2.getNotLeakingReasons();
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(notLeakingReasons2, 10));
        Iterator<T> it3 = notLeakingReasons2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(str + C34207e.f129636e + ((String) it3.next()));
        }
        C35396m0.m142729s0(notLeakingReasons, arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String describedWithValue(HeapField heapField, String str) {
        return heapField.getDeclaringClass().getSimpleName() + '#' + heapField.getName() + " is " + str;
    }

    @NotNull
    public static final HeapField getOrThrow(@NotNull HeapObject.HeapInstance getOrThrow, @NotNull String declaringClassName, @NotNull String fieldName) {
        C35645f0.m144277q(getOrThrow, "$this$getOrThrow");
        C35645f0.m144277q(declaringClassName, "declaringClassName");
        C35645f0.m144277q(fieldName, "fieldName");
        HeapField heapField = getOrThrow.get(declaringClassName, fieldName);
        if (heapField != null) {
            return heapField;
        }
        throw new IllegalStateException('\n' + getOrThrow.getInstanceClassName() + " is expected to have a " + declaringClassName + '.' + fieldName + " field which cannot be found. \nThis might be due to the app code being obfuscated. If that's the case, then the heap analysis \nis unable to proceed without a mapping file to deobfuscate class names. \nYou can run LeakCanary on obfuscated builds by following the instructions at \nhttps://square.github.io/leakcanary/recipes/#using-leakcanary-with-obfuscated-apps\n      ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inspectContextImplOuterContext(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance, HeapObject.HeapInstance heapInstance2, String str) {
        HeapValue value;
        if (!heapInstance.instanceOf("android.app.Activity")) {
            if (heapInstance.instanceOf("android.app.Application")) {
                objectReporter.getNotLeakingReasons().add(str + ".mOuterContext is an instance of" + C34207e.f129636e + heapInstance.getInstanceClassName() + " which extends android.app.Application");
                return;
            }
            if (heapInstance.getObjectId() == heapInstance2.getObjectId()) {
                objectReporter.getLabels().add(str + ".mOuterContext == ContextImpl.this: not tied to any particular lifecycle");
                return;
            }
            objectReporter.getLabels().add(str + ".mOuterContext is an instance of " + heapInstance.getInstanceClassName());
            return;
        }
        HeapField heapField = heapInstance.get("android.app.Activity", "mDestroyed");
        Boolean asBoolean = (heapField == null || (value = heapField.getValue()) == null) ? null : value.getAsBoolean();
        if (asBoolean == null) {
            objectReporter.getLabels().add(str + ".mOuterContext is an instance of " + heapInstance.getInstanceClassName());
            return;
        }
        if (!asBoolean.booleanValue()) {
            objectReporter.getNotLeakingReasons().add(str + ".mOuterContext is an instance of " + heapInstance.getInstanceClassName() + " with Activity.mDestroyed false");
            return;
        }
        objectReporter.getLeakingReasons().add(str + ".mOuterContext is an instance of" + C34207e.f129636e + heapInstance.getInstanceClassName() + " with Activity.mDestroyed true");
    }

    public static /* synthetic */ void inspectContextImplOuterContext$default(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance, HeapObject.HeapInstance heapInstance2, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "ContextImpl";
        }
        inspectContextImplOuterContext(objectReporter, heapInstance, heapInstance2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean outerContextIsLeaking(HeapObject.HeapInstance heapInstance) {
        HeapValue value;
        HeapField heapField = heapInstance.get("android.app.ContextImpl", "mOuterContext");
        if (heapField == null) {
            C35645f0.m144253L();
        }
        HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
        if (valueAsInstance == null) {
            C35645f0.m144253L();
        }
        if (!valueAsInstance.instanceOf("android.app.Activity")) {
            return false;
        }
        HeapField heapField2 = valueAsInstance.get("android.app.Activity", "mDestroyed");
        return C35645f0.m144267g((heapField2 == null || (value = heapField2.getValue()) == null) ? null : value.getAsBoolean(), Boolean.TRUE);
    }

    @Nullable
    public static final HeapObject.HeapInstance unwrapActivityContext(@NotNull HeapObject.HeapInstance unwrapActivityContext) {
        C35645f0.m144277q(unwrapActivityContext, "$this$unwrapActivityContext");
        HeapObject.HeapInstance heapInstanceUnwrapComponentContext = unwrapComponentContext(unwrapActivityContext);
        if (heapInstanceUnwrapComponentContext == null || !heapInstanceUnwrapComponentContext.instanceOf("android.app.Activity")) {
            return null;
        }
        return heapInstanceUnwrapComponentContext;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Nullable
    public static final HeapObject.HeapInstance unwrapComponentContext(@NotNull HeapObject.HeapInstance unwrapComponentContext) {
        Object next;
        HeapObject.HeapInstance asInstance;
        Object next2;
        HeapField heapField;
        C35645f0.m144277q(unwrapComponentContext, "$this$unwrapComponentContext");
        Iterator it = SequencesKt___SequencesKt.m149353N1(unwrapComponentContext.getInstanceClass().getClassHierarchy(), new InterfaceC39210l<HeapObject.HeapClass, String>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectorsKt$unwrapComponentContext$matchingClassName$1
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
        String str2 = (String) next;
        if (str2 != null) {
            if (!C35645f0.m144267g(str2, "android.content.ContextWrapper")) {
                return unwrapComponentContext;
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                for (boolean z11 = true; z11; z11 = false) {
                    arrayList.add(Long.valueOf(unwrapComponentContext.getObjectId()));
                    HeapField heapField2 = unwrapComponentContext.get("android.content.ContextWrapper", "mBase");
                    if (heapField2 == null) {
                        C35645f0.m144253L();
                    }
                    HeapValue value = heapField2.getValue();
                    if (value.isNonNullReference()) {
                        HeapObject asObject = value.getAsObject();
                        if (asObject == null) {
                            C35645f0.m144253L();
                        }
                        asInstance = asObject.getAsInstance();
                        if (asInstance == null) {
                            C35645f0.m144253L();
                        }
                        Iterator it2 = SequencesKt___SequencesKt.m149353N1(asInstance.getInstanceClass().getClassHierarchy(), new InterfaceC39210l<HeapObject.HeapClass, String>() { // from class: com.networkbench.agent.impl.kshark.AndroidObjectInspectorsKt$unwrapComponentContext$contextMatchingClassName$1
                            @Override // q50.InterfaceC39210l
                            @NotNull
                            public final String invoke(@NotNull HeapObject.HeapClass it3) {
                                C35645f0.m144277q(it3, "it");
                                return it3.getName();
                            }
                        }).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                String str3 = (String) next2;
                                switch (str3.hashCode()) {
                                    case -880360069:
                                        if (str3.equals("android.app.Activity")) {
                                            break;
                                        }
                                    case 735120228:
                                        if (str3.equals("android.app.Application")) {
                                            break;
                                        }
                                    case 762246857:
                                        if (str3.equals("android.app.Service")) {
                                            break;
                                        }
                                    case 774146168:
                                        if (str3.equals("android.content.ContextWrapper")) {
                                            break;
                                        }
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        String str4 = (String) next2;
                        boolean zM144267g = C35645f0.m144267g(str4, "android.content.ContextWrapper");
                        if (C35645f0.m144267g(str4, "android.app.Activity")) {
                            return asInstance;
                        }
                        if (unwrapComponentContext.instanceOf("com.android.internal.policy.DecorContext") && (heapField = unwrapComponentContext.get("com.android.internal.policy.DecorContext", "mPhoneWindow")) != null) {
                            HeapObject.HeapInstance valueAsInstance = heapField.getValueAsInstance();
                            if (valueAsInstance == null) {
                                C35645f0.m144253L();
                            }
                            HeapField heapField3 = valueAsInstance.get("android.view.Window", "mContext");
                            if (heapField3 == null) {
                                C35645f0.m144253L();
                            }
                            asInstance = heapField3.getValueAsInstance();
                            if (asInstance == null) {
                                C35645f0.m144253L();
                            }
                            if (asInstance.instanceOf("android.app.Activity")) {
                                return asInstance;
                            }
                            zM144267g = asInstance.instanceOf("android.content.ContextWrapper");
                        }
                        if (!C35645f0.m144267g(str4, "android.app.Service") && !C35645f0.m144267g(str4, "android.app.Application")) {
                            if (!zM144267g || arrayList.contains(Long.valueOf(asInstance.getObjectId()))) {
                                unwrapComponentContext = asInstance;
                            }
                        }
                    }
                }
                unwrapComponentContext = asInstance;
            }
            return asInstance;
        }
        return null;
    }
}
