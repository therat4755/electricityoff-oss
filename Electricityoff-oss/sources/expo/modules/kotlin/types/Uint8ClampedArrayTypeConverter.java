package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.typedarray.Uint8ClampedArray;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypedArrayTypeConverter.kt */
@Metadata(m636d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m637d2 = {"Lexpo/modules/kotlin/types/Uint8ClampedArrayTypeConverter;", "Lexpo/modules/kotlin/types/BaseTypeArrayConverter;", "Lexpo/modules/kotlin/typedarray/Uint8ClampedArray;", "<init>", "()V", "expo-modules-core_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class Uint8ClampedArrayTypeConverter extends BaseTypeArrayConverter<Uint8ClampedArray> {

    /* compiled from: TypedArrayTypeConverter.kt */
    @Metadata(m638k = 3, m639mv = {2, 1, 0}, m641xi = 48)
    /* renamed from: expo.modules.kotlin.types.Uint8ClampedArrayTypeConverter$1 */
    /* synthetic */ class C26801 extends FunctionReferenceImpl implements Function1<JavaScriptTypedArray, Uint8ClampedArray> {
        public static final C26801 INSTANCE = new C26801();

        C26801() {
            super(1, Uint8ClampedArray.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Uint8ClampedArray invoke(JavaScriptTypedArray p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new Uint8ClampedArray(p0);
        }
    }

    public Uint8ClampedArrayTypeConverter() {
        super(C26801.INSTANCE);
    }
}
