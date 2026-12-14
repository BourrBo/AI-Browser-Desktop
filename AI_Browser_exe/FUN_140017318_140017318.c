// FUN_140017318 @ 140017318

undefined8 *
FUN_140017318(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 *param_4,
             longlong param_5,undefined8 *param_6,longlong param_7)

{
  ulonglong uVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  
  puVar3 = (undefined8 *)0x0;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  uVar2 = 7;
  param_1[3] = 0;
  uVar1 = param_5 + param_7;
  puVar5 = param_1;
  if (uVar1 < 8) goto LAB_1400173d7;
  uVar2 = uVar1 | 7;
  if (uVar2 < 0x7fffffffffffffff) {
    if (uVar2 < 10) {
      uVar2 = 10;
    }
    if (0x7fffffffffffffff < uVar2 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar4 = (uVar2 + 1) * 2;
    if (0xfff < uVar4) goto LAB_1400173bb;
    if (uVar4 != 0) {
      puVar3 = (undefined8 *)FUN_140026798(uVar4);
    }
  }
  else {
    uVar4 = 0xfffffffffffffffe;
    uVar2 = 0x7ffffffffffffffe;
LAB_1400173bb:
    puVar3 = (undefined8 *)FUN_140001794(uVar4);
  }
  *param_1 = puVar3;
  puVar5 = puVar3;
LAB_1400173d7:
  param_1[3] = uVar2;
  param_1[2] = uVar1;
  FUN_140027850(puVar5,param_4,param_5 * 2);
  FUN_140027850((undefined8 *)(param_5 * 2 + (longlong)puVar5),param_6,param_7 * 2);
  *(undefined2 *)((longlong)puVar5 + uVar1 * 2) = 0;
  return param_1;
}

