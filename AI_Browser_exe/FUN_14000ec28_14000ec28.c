// FUN_14000ec28 @ 14000ec28

undefined8 * FUN_14000ec28(undefined8 *param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 *puVar2;
  
  lVar1 = *(longlong *)(param_2 + 0x10);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  puVar2 = (undefined8 *)(lVar1 + -0x20);
  param_1[3] = 0;
  if (7 < *(ulonglong *)(lVar1 + -8)) {
    puVar2 = *(undefined8 **)(lVar1 + -0x20);
  }
  FUN_140001b00(param_1,puVar2,*(ulonglong *)(lVar1 + -0x10));
  return param_1;
}

