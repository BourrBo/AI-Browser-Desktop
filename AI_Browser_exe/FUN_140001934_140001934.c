// FUN_140001934 @ 140001934

void FUN_140001934(undefined8 *param_1,undefined8 *param_2,ulonglong param_3)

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
    FUN_140027850(param_1,param_2,param_3 * 2);
    *(undefined2 *)(param_3 * 2 + (longlong)param_1) = 0;
    return;
  }
  puVar2 = (undefined8 *)0x0;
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
    if (uVar3 < 0x1000) {
      if (uVar3 != 0) {
        puVar2 = (undefined8 *)FUN_140026798(uVar3);
      }
      goto LAB_1400019f5;
    }
  }
  else {
    uVar3 = 0xfffffffffffffffe;
    uVar1 = 0x7ffffffffffffffe;
  }
  puVar2 = (undefined8 *)FUN_140001794(uVar3);
LAB_1400019f5:
  param_1[2] = param_3;
  *param_1 = puVar2;
  param_1[3] = uVar1;
  FUN_140027850(puVar2,param_2,param_3 * 2);
  *(undefined2 *)(param_3 * 2 + (longlong)puVar2) = 0;
  return;
}

