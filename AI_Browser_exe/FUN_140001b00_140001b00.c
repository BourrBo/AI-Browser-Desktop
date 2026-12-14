// FUN_140001b00 @ 140001b00

void FUN_140001b00(undefined8 *param_1,undefined8 *param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  
  if (0x7ffffffffffffffe < param_3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  param_1[3] = 7;
  if (param_3 < 8) {
    param_1[2] = param_3;
    uVar3 = 0x10;
    puVar2 = param_1;
    goto LAB_140001bc0;
  }
  uVar1 = param_3 | 7;
  if (uVar1 < 0x7fffffffffffffff) {
    if (uVar1 < 10) {
      uVar1 = 10;
    }
    if (0x7fffffffffffffff < uVar1 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar3 = (uVar1 + 1) * 2;
    if (0xfff < uVar3) goto LAB_140001b94;
    puVar2 = (undefined8 *)0x0;
    if (uVar3 != 0) {
      puVar2 = (undefined8 *)FUN_140026798(uVar3);
    }
  }
  else {
    uVar3 = 0xfffffffffffffffe;
    uVar1 = 0x7ffffffffffffffe;
LAB_140001b94:
    puVar2 = (undefined8 *)FUN_140001794(uVar3);
  }
  *param_1 = puVar2;
  uVar3 = param_3 * 2 + 2;
  param_1[2] = param_3;
  param_1[3] = uVar1;
LAB_140001bc0:
  FUN_140027850(puVar2,param_2,uVar3);
  return;
}

