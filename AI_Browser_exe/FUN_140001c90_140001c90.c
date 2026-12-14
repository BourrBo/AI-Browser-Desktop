// FUN_140001c90 @ 140001c90

void FUN_140001c90(longlong *param_1,longlong *param_2)

{
  char cVar1;
  longlong *plVar2;
  longlong *plVar3;
  longlong *plVar4;
  undefined8 *puVar5;
  longlong lVar6;
  longlong lVar7;
  
  puVar5 = FUN_140001db0(param_1,*(undefined8 **)(*param_2 + 8),*param_1);
  *(undefined8 **)(*param_1 + 8) = puVar5;
  plVar2 = (longlong *)*param_1;
  param_1[1] = param_2[1];
  plVar3 = (longlong *)plVar2[1];
  if (*(char *)((longlong)plVar3 + 0x19) == '\0') {
    cVar1 = *(char *)(*plVar3 + 0x19);
    plVar4 = (longlong *)*plVar3;
    while (cVar1 == '\0') {
      cVar1 = *(char *)(*plVar4 + 0x19);
      plVar3 = plVar4;
      plVar4 = (longlong *)*plVar4;
    }
    *plVar2 = (longlong)plVar3;
    lVar6 = *(longlong *)(*param_1 + 8);
    for (lVar7 = *(longlong *)(lVar6 + 0x10); *(char *)(lVar7 + 0x19) == '\0';
        lVar7 = *(longlong *)(lVar7 + 0x10)) {
      lVar6 = lVar7;
    }
    *(longlong *)(*param_1 + 0x10) = lVar6;
  }
  else {
    *plVar2 = (longlong)plVar2;
    *(longlong *)(*param_1 + 0x10) = *param_1;
  }
  return;
}

