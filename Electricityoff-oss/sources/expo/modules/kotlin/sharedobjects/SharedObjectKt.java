package expo.modules.kotlin.sharedobjects;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: SharedObject.kt */
@Metadata(m636d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002¨\u0006\u0003"}, m637d2 = {"isSharedObjectClass", "", "Lkotlin/reflect/KClass;", "expo-modules-core_release"}, m638k = 2, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class SharedObjectKt {
    public static final boolean isSharedObjectClass(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return SharedObject.class.isAssignableFrom(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }
}
