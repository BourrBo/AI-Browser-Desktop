// FUN_14000ed04 @ 14000ed04

undefined8 * FUN_14000ed04(longlong param_1,undefined8 *param_2)

{
  undefined1 (*pauVar1) [32];
  ulonglong uVar2;
  
  pauVar1 = *(undefined1 (**) [32])(param_1 + 0x20);
  *param_2 = 0;
  param_2[1] = 0;
  param_2[2] = 0;
  param_2[3] = 0;
  uVar2 = FUN_14002d22c(pauVar1);
  FUN_140001934(param_2,(undefined8 *)pauVar1,uVar2);
  return param_2;
}

