package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.typedarray.Uint8Array;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypedArrayTypeConverter.kt */
@Metadata(m636d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m637d2 = {"Lexpo/modules/kotlin/types/Uint8ArrayTypeConverter;", "Lexpo/modules/kotlin/types/BaseTypeArrayConverter;", "Lexpo/modules/kotlin/typedarray/Uint8Array;", "<init>", "()V", "expo-modules-core_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class Uint8ArrayTypeConverter extends BaseTypeArrayConverter<Uint8Array> {

    /* compiled from: TypedArrayTypeConverter.kt */
    @Metadata(m638k = 3, m639mv = {2, 1, 0}, m641xi = 48)
    /* renamed from: expo.modules.kotlin.types.Uint8ArrayTypeConverter$1 */
    /* synthetic */ class C26791 extends FunctionReferenceImpl implements Function1<JavaScriptTypedArray, Uint8Array> {
        public static final C26791 INSTANCE = new C26791();

        C26791() {
            super(1, Uint8Array.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Uint8Array invoke(JavaScriptTypedArray p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new Uint8Array(p0);
        }
    }

    public Uint8ArrayTypeConverter() {
        super(C26791.INSTANCE);
    }
}
