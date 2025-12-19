package expo.modules.kotlin.types;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.typedarray.BigInt64Array;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypedArrayTypeConverter.kt */
@Metadata(m636d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m637d2 = {"Lexpo/modules/kotlin/types/BigInt64ArrayTypeConverter;", "Lexpo/modules/kotlin/types/BaseTypeArrayConverter;", "Lexpo/modules/kotlin/typedarray/BigInt64Array;", "<init>", "()V", "expo-modules-core_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class BigInt64ArrayTypeConverter extends BaseTypeArrayConverter<BigInt64Array> {

    /* compiled from: TypedArrayTypeConverter.kt */
    @Metadata(m638k = 3, m639mv = {2, 1, 0}, m641xi = 48)
    /* renamed from: expo.modules.kotlin.types.BigInt64ArrayTypeConverter$1 */
    /* synthetic */ class C26521 extends FunctionReferenceImpl implements Function1<JavaScriptTypedArray, BigInt64Array> {
        public static final C26521 INSTANCE = new C26521();

        C26521() {
            super(1, BigInt64Array.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final BigInt64Array invoke(JavaScriptTypedArray p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new BigInt64Array(p0);
        }
    }

    public BigInt64ArrayTypeConverter() {
        super(C26521.INSTANCE);
    }
}
