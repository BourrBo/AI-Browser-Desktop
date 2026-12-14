// FUN_140009964 @ 140009964

longlong * FUN_140009964(longlong *param_1,longlong *param_2,undefined8 param_3,undefined8 param_4)

{
  longlong *plVar1;
  longlong lVar2;
  
  *param_1 = 0;
  param_1[1] = 0;
  lVar2 = FUN_140026798(0x38);
  *(longlong *)lVar2 = lVar2;
  *(longlong *)(lVar2 + 8) = lVar2;
  *(longlong *)(lVar2 + 0x10) = lVar2;
  *(undefined2 *)(lVar2 + 0x18) = 0x101;
  *param_1 = lVar2;
  FUN_140001d20(param_1,param_2,param_3,param_4);
  plVar1 = param_1 + 2;
  *plVar1 = 0;
  param_1[3] = 0;
  lVar2 = FUN_140026798(0x40);
  *(longlong *)lVar2 = lVar2;
  *(longlong *)(lVar2 + 8) = lVar2;
  *(longlong *)(lVar2 + 0x10) = lVar2;
  *(undefined2 *)(lVar2 + 0x18) = 0x101;
  *plVar1 = lVar2;
  FUN_140001c90(plVar1,param_2 + 2);
  return param_1;
}

