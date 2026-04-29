package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.FilteringLeakingObjectFinder;
import com.networkbench.agent.impl.kshark.HeapObject;
import com.networkbench.agent.impl.kshark.internal.KeyedWeakReferenceMirror;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35340a0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum ObjectInspectors implements ObjectInspector {
    KEYED_WEAK_REFERENCE { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors.KEYED_WEAK_REFERENCE

        @NotNull
        private final InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter = new InterfaceC39210l<HeapObject, Boolean>() { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors$KEYED_WEAK_REFERENCE$leakingObjectFilter$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Boolean invoke(HeapObject heapObject) {
                return Boolean.valueOf(invoke2(heapObject));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@NotNull HeapObject heapObject) {
                C35645f0.m144277q(heapObject, "heapObject");
                List<KeyedWeakReferenceMirror> listFindKeyedWeakReferences$shark = KeyedWeakReferenceFinder.INSTANCE.findKeyedWeakReferences$shark(heapObject.getGraph());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listFindKeyedWeakReferences$shark) {
                    KeyedWeakReferenceMirror keyedWeakReferenceMirror = (KeyedWeakReferenceMirror) obj;
                    if (keyedWeakReferenceMirror.getHasReferent() && keyedWeakReferenceMirror.isRetained()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return false;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((KeyedWeakReferenceMirror) it.next()).getReferent().getValue() == heapObject.getObjectId()) {
                        return true;
                    }
                }
                return false;
            }
        };

        @Override // com.networkbench.agent.impl.kshark.ObjectInspectors
        @NotNull
        public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
            return this.leakingObjectFilter;
        }

        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) {
            C35645f0.m144277q(reporter, "reporter");
            List<KeyedWeakReferenceMirror> listFindKeyedWeakReferences$shark = KeyedWeakReferenceFinder.INSTANCE.findKeyedWeakReferences$shark(reporter.getHeapObject().getGraph());
            long objectId = reporter.getHeapObject().getObjectId();
            for (KeyedWeakReferenceMirror keyedWeakReferenceMirror : listFindKeyedWeakReferences$shark) {
                if (keyedWeakReferenceMirror.getReferent().getValue() == objectId) {
                    reporter.getLeakingReasons().add(keyedWeakReferenceMirror.getDescription().length() > 0 ? "ObjectWatcher was watching this because " + keyedWeakReferenceMirror.getDescription() : "ObjectWatcher was watching this");
                    reporter.getLabels().add("key = " + keyedWeakReferenceMirror.getKey());
                    if (keyedWeakReferenceMirror.getWatchDurationMillis() != null) {
                        reporter.getLabels().add("watchDurationMillis = " + keyedWeakReferenceMirror.getWatchDurationMillis());
                    }
                    if (keyedWeakReferenceMirror.getRetainedDurationMillis() != null) {
                        reporter.getLabels().add("retainedDurationMillis = " + keyedWeakReferenceMirror.getRetainedDurationMillis());
                    }
                }
            }
        }
    },
    CLASSLOADER { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors.CLASSLOADER
        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) {
            C35645f0.m144277q(reporter, "reporter");
            reporter.whenInstanceOf(C35661n0.m144339d(ClassLoader.class), new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors$CLASSLOADER$inspect$1
                @Override // q50.InterfaceC39214p
                public /* bridge */ /* synthetic */ C35487h2 invoke(ObjectReporter objectReporter, HeapObject.HeapInstance heapInstance) {
                    invoke2(objectReporter, heapInstance);
                    return C35487h2.f133515a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ObjectReporter receiver, @NotNull HeapObject.HeapInstance it) {
                    C35645f0.m144277q(receiver, "$receiver");
                    C35645f0.m144277q(it, "it");
                    receiver.getNotLeakingReasons().add("A ClassLoader is never leaking");
                }
            });
        }
    },
    CLASS { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors.CLASS
        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) {
            C35645f0.m144277q(reporter, "reporter");
            if (reporter.getHeapObject() instanceof HeapObject.HeapClass) {
                reporter.getNotLeakingReasons().add("a class is never leaking");
            }
        }
    },
    ANONYMOUS_CLASS { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors.ANONYMOUS_CLASS
        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) throws ClassNotFoundException {
            String string;
            C35645f0.m144277q(reporter, "reporter");
            HeapObject heapObject = reporter.getHeapObject();
            if (heapObject instanceof HeapObject.HeapInstance) {
                HeapObject.HeapClass instanceClass = ((HeapObject.HeapInstance) heapObject).getInstanceClass();
                if (ObjectInspectors.ANONYMOUS_CLASS_NAME_PATTERN_REGEX.matches(instanceClass.getName())) {
                    HeapObject.HeapClass superclass = instanceClass.getSuperclass();
                    if (superclass == null) {
                        C35645f0.m144253L();
                    }
                    if (!C35645f0.m144267g(superclass.getName(), "java.lang.Object")) {
                        reporter.getLabels().add("Anonymous subclass of " + superclass.getName());
                        return;
                    }
                    try {
                        Class<?> actualClass = Class.forName(instanceClass.getName());
                        C35645f0.m144268h(actualClass, "actualClass");
                        Class<?>[] interfaces = actualClass.getInterfaces();
                        LinkedHashSet<String> labels = reporter.getLabels();
                        C35645f0.m144268h(interfaces, "interfaces");
                        if (interfaces.length == 0) {
                            string = "Anonymous subclass of java.lang.Object";
                        } else {
                            Class<?> implementedInterface = interfaces[0];
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Anonymous class implementing ");
                            C35645f0.m144268h(implementedInterface, "implementedInterface");
                            sb2.append(implementedInterface.getName());
                            string = sb2.toString();
                        }
                        labels.add(string);
                    } catch (ClassNotFoundException unused) {
                    }
                }
            }
        }
    },
    THREAD { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors.THREAD
        @Override // com.networkbench.agent.impl.kshark.ObjectInspector
        public void inspect(@NotNull ObjectReporter reporter) {
            C35645f0.m144277q(reporter, "reporter");
            reporter.whenInstanceOf(C35661n0.m144339d(Thread.class), new InterfaceC39214p<ObjectReporter, HeapObject.HeapInstance, C35487h2>() { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors$THREAD$inspect$1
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
                    String asJavaString = heapField.getValue().readAsJavaString();
                    receiver.getLabels().add("Thread name: '" + asJavaString + '\'');
                }
            });
        }
    };

    private static final String ANONYMOUS_CLASS_NAME_PATTERN = "^.+\\$\\d+$";
    private static final Regex ANONYMOUS_CLASS_NAME_PATTERN_REGEX;

    @NotNull
    public static final Companion Companion;

    @NotNull
    private static final List<FilteringLeakingObjectFinder.LeakingObjectFilter> jdkLeakingObjectFilters;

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
        public final List<FilteringLeakingObjectFinder.LeakingObjectFilter> createLeakingObjectFilters(@NotNull Set<? extends ObjectInspectors> inspectors) {
            C35645f0.m144277q(inspectors, "inspectors");
            ArrayList<InterfaceC39210l> arrayList = new ArrayList();
            Iterator<T> it = inspectors.iterator();
            while (it.hasNext()) {
                InterfaceC39210l<HeapObject, Boolean> leakingObjectFilter$shark = ((ObjectInspectors) it.next()).getLeakingObjectFilter$shark();
                if (leakingObjectFilter$shark != null) {
                    arrayList.add(leakingObjectFilter$shark);
                }
            }
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
            for (final InterfaceC39210l interfaceC39210l : arrayList) {
                arrayList2.add(new FilteringLeakingObjectFinder.LeakingObjectFilter() { // from class: com.networkbench.agent.impl.kshark.ObjectInspectors$Companion$createLeakingObjectFilters$2$1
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
        public final List<ObjectInspector> getJdkDefaults() {
            return C35340a0.m141414Uy(ObjectInspectors.values());
        }

        @NotNull
        public final List<FilteringLeakingObjectFinder.LeakingObjectFilter> getJdkLeakingObjectFilters() {
            return ObjectInspectors.jdkLeakingObjectFilters;
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        ANONYMOUS_CLASS_NAME_PATTERN_REGEX = new Regex(ANONYMOUS_CLASS_NAME_PATTERN);
        EnumSet enumSetAllOf = EnumSet.allOf(ObjectInspectors.class);
        C35645f0.m144268h(enumSetAllOf, "EnumSet.allOf(ObjectInspectors::class.java)");
        jdkLeakingObjectFilters = companion.createLeakingObjectFilters(enumSetAllOf);
    }

    /* synthetic */ ObjectInspectors(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public InterfaceC39210l<HeapObject, Boolean> getLeakingObjectFilter$shark() {
        return this.leakingObjectFilter;
    }
}
