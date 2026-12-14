// FUN_140001d20 @ 140001d20

void FUN_140001d20(longlong *param_1,longlong *param_2,undefined8 param_3,undefined8 param_4)

{
  char cVar1;
  longlong *plVar2;
  longlong *plVar3;
  longlong *plVar4;
  longlong lVar5;
  longlong lVar6;
  
  plVar4 = FUN_140001e3c(param_1,*(undefined8 **)(*param_2 + 8),*param_1,param_4);
  *(longlong **)(*param_1 + 8) = plVar4;
  plVar4 = (longlong *)*param_1;
  param_1[1] = param_2[1];
  plVar2 = (longlong *)plVar4[1];
  if (*(char *)((longlong)plVar2 + 0x19) == '\0') {
    cVar1 = *(char *)(*plVar2 + 0x19);
    plVar3 = (longlong *)*plVar2;
    while (cVar1 == '\0') {
      cVar1 = *(char *)(*plVar3 + 0x19);
      plVar2 = plVar3;
      plVar3 = (longlong *)*plVar3;
    }
    *plVar4 = (longlong)plVar2;
    lVar5 = *(longlong *)(*param_1 + 8);
    for (lVar6 = *(longlong *)(lVar5 + 0x10); *(char *)(lVar6 + 0x19) == '\0';
        lVar6 = *(longlong *)(lVar6 + 0x10)) {
      lVar5 = lVar6;
    }
    *(longlong *)(*param_1 + 0x10) = lVar5;
  }
  else {
    *plVar4 = (longlong)plVar4;
    *(longlong *)(*param_1 + 0x10) = *param_1;
  }
  return;
}

