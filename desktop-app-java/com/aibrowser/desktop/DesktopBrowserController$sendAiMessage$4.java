package com.aibrowser.desktop;

import com.aibrowser.desktop.ai.DesktopAiPromptComposer;
import com.aibrowser.desktop.ai.DesktopAiRequestBudget;
import com.aibrowser.desktop.ai.DesktopPageContentAnswer;
import com.aibrowser.desktop.model.DesktopAiMessage;
import com.aibrowser.desktop.model.DesktopAiRole;
import com.aibrowser.desktop.model.DesktopAiRuntimeState;
import com.aibrowser.desktop.model.DesktopBrowserState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {2346}, nl = {2361}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$sendAiMessage$4", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$sendAiMessage$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$1;
  
  private int label;
  
  DesktopBrowserController$sendAiMessage$4(DesktopBrowserState paramDesktopBrowserState, String paramString1, String paramString2, String paramString3, Continuation<? super DesktopBrowserController$sendAiMessage$4> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    DesktopBrowserController desktopBrowserController1;
    String str1;
    DesktopBrowserState desktopBrowserState1;
    String str2;
    DesktopBrowserController desktopBrowserController2;
    String str4;
    String str3;
    String str5;
    DesktopBrowserState desktopBrowserState3;
    CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = coroutineScope;
        desktopBrowserController1 = DesktopBrowserController.this;
        desktopBrowserState1 = this.$snapshot;
        str4 = this.$prompt;
        str5 = this.$assistantId;
        try {
          paramObject = paramObject;
          this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
          this.L$1 = SpillingKt.nullOutSpilledVariable(paramObject);
          this.label = 1;
          if (DesktopBrowserController.access$getAiRuntime$p(desktopBrowserController1).stream(DesktopAiPromptComposer.systemInstruction(desktopBrowserState1.getAiOperation()), DesktopAiRequestBudget.history(desktopBrowserState1.getAiMessages()), str4).collect(new DesktopBrowserController$sendAiMessage$4$1$1(str5), (Continuation)this) == object)
            return object; 
          paramObject = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
          paramObject = Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        paramObject = paramObject;
        desktopBrowserController1 = DesktopBrowserController.this;
        str2 = this.$normalized;
        desktopBrowserState2 = this.$snapshot;
        str5 = this.$assistantId;
        if (Result.exceptionOrNull-impl(paramObject) != null) {
          Object object2;
          Object object1 = paramObject = Result.exceptionOrNull-impl(paramObject);
          DesktopBrowserController.access$getCrashReporter$p(desktopBrowserController1).record("ai-generation", (Throwable)object1);
          paramObject = DesktopPageContentAnswer.INSTANCE.fallback(str2, desktopBrowserState2.getAiPageContextText());
          MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController1);
          do {
            List list2 = desktopBrowserState.getAiMessages();
            DesktopBrowserState desktopBrowserState = (DesktopBrowserState)(object2 = mutableStateFlow.getValue());
            List list1 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (DesktopBrowserState desktopBrowserState2 : list1) {
              DesktopAiMessage desktopAiMessage = (DesktopAiMessage)desktopBrowserState2;
              object = arrayList;
              if (paramObject == null);
              object.add((Intrinsics.areEqual(desktopAiMessage.getId(), str5) && StringsKt.isBlank(desktopAiMessage.getContent())) ? DesktopAiMessage.copy$default$1cbf09ff(null, null, (DesktopAiRole)paramObject, "The offline model could not complete this response.", 0L, 11) : desktopAiMessage);
            } 
            object = arrayList;
            object1 = DesktopBrowserState.copy$default$3f3e82bd((DesktopBrowserState)object1, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, (List)object, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -131073, 524287);
          } while (!mutableStateFlow.compareAndSet(object2, object1));
        } else {
          Result.exceptionOrNull-impl(paramObject);
        } 
        paramObject = DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this);
        str1 = this.$assistantId;
        desktopBrowserController2 = DesktopBrowserController.this;
        str3 = this.$normalized;
        desktopBrowserState3 = this.$snapshot;
        while (true) {
          Object object1;
          List list2 = list1 = (object = object1 = paramObject.getValue()).getAiMessages();
          ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1, 10));
          for (List list1 : list2) {
            DesktopAiMessage desktopAiMessage = (DesktopAiMessage)list1;
            list2 = arrayList;
            String str7 = DesktopBrowserController.access$sanitizeAiOutput(desktopBrowserController2, desktopAiMessage.getContent());
            String str8 = DesktopPageContentAnswer.INSTANCE.recoverUnsupportedAnswer(str3, desktopBrowserState3.getAiPageContextText(), str7);
            if (str8 == null) {
              null;
              str6 = null;
              str7 = "The offline model could not complete this response.";
            } 
            String str6;
            list2.add(Intrinsics.areEqual(desktopAiMessage.getId(), str1) ? DesktopAiMessage.copy$default$1cbf09ff((DesktopAiMessage)str6, null, null, StringsKt.isBlank(str6 = str7) ? str7 : str6, 0L, 11) : str6);
          } 
          list1 = arrayList;
          object = DesktopBrowserState.copy$default$3f3e82bd((DesktopBrowserState)object, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, list1, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -393217, 524287);
          if (paramObject.compareAndSet(object1, object)) {
            DesktopBrowserController.access$persistAiConversation(DesktopBrowserController.this);
            return Unit.INSTANCE;
          } 
        } 
      case 1:
        (CoroutineScope)this.L$1;
        ResultKt.throwOnFailure(paramObject);
        paramObject = Result.constructor-impl(Unit.INSTANCE);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$sendAiMessage$4 desktopBrowserController$sendAiMessage$4;
    (desktopBrowserController$sendAiMessage$4 = new DesktopBrowserController$sendAiMessage$4(this.$snapshot, this.$prompt, this.$assistantId, this.$normalized, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$sendAiMessage$4;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$sendAiMessage$4.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */