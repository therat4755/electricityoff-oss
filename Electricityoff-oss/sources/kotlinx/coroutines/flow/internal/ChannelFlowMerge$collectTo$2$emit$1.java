package kotlinx.coroutines.flow.internal;

import com.facebook.soloader.Elf64;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;

/* compiled from: Merge.kt */
@Metadata(m638k = 3, m639mv = {2, 0, 0}, m641xi = 48)
@DebugMetadata(m662c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", m663f = "Merge.kt", m664i = {0, 0}, m665l = {Elf64.Ehdr.E_SHSTRNDX}, m666m = "emit", m667n = {"this", "inner"}, m668s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class ChannelFlowMerge$collectTo$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChannelFlowMerge.C33262<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelFlowMerge$collectTo$2$emit$1(ChannelFlowMerge.C33262<? super T> c33262, Continuation<? super ChannelFlowMerge$collectTo$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c33262;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Flow) null, (Continuation<? super Unit>) this);
    }
}
