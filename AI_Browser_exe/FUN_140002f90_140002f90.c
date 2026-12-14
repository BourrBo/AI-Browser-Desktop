// FUN_140002f90 @ 140002f90

undefined8 * FUN_140002f90(undefined8 *param_1,undefined8 *param_2)

{
  longlong *plVar1;
  longlong lVar2;
  
  *param_1 = *param_2;
  plVar1 = param_1 + 1;
  *plVar1 = 0;
  param_1[2] = 0;
  lVar2 = FUN_140026798(0x40);
  *(longlong *)lVar2 = lVar2;
  *(longlong *)(lVar2 + 8) = lVar2;
  *(longlong *)(lVar2 + 0x10) = lVar2;
  *(undefined2 *)(lVar2 + 0x18) = 0x101;
  *plVar1 = lVar2;
  FUN_140001c90(plVar1,param_2 + 1);
  return param_1;
}

