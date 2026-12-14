// FUN_140003e28 @ 140003e28

longlong * FUN_140003e28(longlong *param_1,longlong *param_2,undefined8 param_3,undefined8 param_4)

{
  longlong lVar1;
  longlong *plVar2;
  
  if (param_1 != param_2) {
    lVar1 = *param_1;
    plVar2 = *(longlong **)(lVar1 + 8);
    FUN_140002124(param_1,param_1,plVar2);
    *(longlong *)(lVar1 + 8) = lVar1;
    *(longlong *)lVar1 = lVar1;
    *(longlong *)(lVar1 + 0x10) = lVar1;
    param_1[1] = 0;
    FUN_140001d20(param_1,param_2,plVar2,param_4);
  }
  plVar2 = param_1 + 2;
  if (plVar2 != param_2 + 2) {
    lVar1 = *plVar2;
    FUN_1400020b8(plVar2,plVar2,*(longlong **)(lVar1 + 8));
    *(longlong *)(lVar1 + 8) = lVar1;
    *(longlong *)lVar1 = lVar1;
    *(longlong *)(lVar1 + 0x10) = lVar1;
    param_1[3] = 0;
    FUN_140001c90(plVar2,param_2 + 2);
  }
  return param_1;
}

