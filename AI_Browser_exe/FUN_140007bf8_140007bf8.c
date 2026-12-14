// FUN_140007bf8 @ 140007bf8

undefined8 *
FUN_140007bf8(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
             undefined8 *param_5)

{
  longlong lVar1;
  longlong lVar2;
  
  *param_1 = param_2;
  param_1[1] = 0;
  param_1[1] = 0;
  lVar1 = FUN_140026798(0x38);
  param_1[1] = lVar1;
  *(undefined8 *)(lVar1 + 0x20) = *(undefined8 *)*param_5;
  *(longlong *)(lVar1 + 0x28) = 0;
  *(undefined8 *)(lVar1 + 0x30) = 0;
  lVar2 = FUN_140026798(0x40);
  *(longlong *)lVar2 = lVar2;
  *(longlong *)(lVar2 + 8) = lVar2;
  *(longlong *)(lVar2 + 0x10) = lVar2;
  *(undefined2 *)(lVar2 + 0x18) = 0x101;
  *(longlong *)(lVar1 + 0x28) = lVar2;
  *(undefined8 *)param_1[1] = param_3;
  *(undefined8 *)(param_1[1] + 8) = param_3;
  *(undefined8 *)(param_1[1] + 0x10) = param_3;
  lVar1 = 0;
  do {
    *(undefined1 *)(param_1[1] + 0x18 + lVar1) = 0;
    lVar1 = lVar1 + 1;
  } while (lVar1 < 2);
  return param_1;
}

