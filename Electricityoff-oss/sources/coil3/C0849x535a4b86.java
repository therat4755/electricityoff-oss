package coil3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: private */
/* compiled from: SingletonImageLoader.kt */
@Metadata(m638k = 3, m639mv = {2, 0, 0}, m641xi = 48)
/* renamed from: coil3.SingletonImageLoader$SingletonImageLoader$VolatileWrapper$atomicfu$private */
/* loaded from: classes.dex */
public /* synthetic */ class C0849x535a4b86 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater reference$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C0849x535a4b86.class, Object.class, "reference$volatile");
    private volatile /* synthetic */ Object reference$volatile;

    private C0849x535a4b86() {
    }

    public /* synthetic */ C0849x535a4b86(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final /* synthetic */ Object getReference$volatile() {
        return this.reference$volatile;
    }

    private final /* synthetic */ void setReference$volatile(Object obj) {
        this.reference$volatile = obj;
    }
}
