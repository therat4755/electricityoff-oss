package kotlinx.coroutines.channels;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BufferedChannel.kt */
@Metadata(m638k = 3, m639mv = {2, 0, 0}, m641xi = 48)
@DebugMetadata(m662c = "kotlinx.coroutines.channels.BufferedChannel", m663f = "BufferedChannel.kt", m664i = {0, 0, 0, 0}, m665l = {3117}, m666m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", m667n = {"this", "segment", FirebaseAnalytics.Param.INDEX, "r"}, m668s = {"L$0", "L$1", "I$0", "J$0"})
/* loaded from: classes3.dex */
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM3023receiveCatchingOnNoWaiterSuspendGKJJFZk = this.this$0.m3023receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
        return objM3023receiveCatchingOnNoWaiterSuspendGKJJFZk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3023receiveCatchingOnNoWaiterSuspendGKJJFZk : ChannelResult.m3032boximpl(objM3023receiveCatchingOnNoWaiterSuspendGKJJFZk);
    }
}
