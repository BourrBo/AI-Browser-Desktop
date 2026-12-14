// FUN_1400080e8 @ 1400080e8

void FUN_1400080e8(undefined8 *param_1,undefined2 param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined2 *puVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined2 *puVar5;
  
  if (0x7ffffffffffffffe < param_3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  puVar2 = (undefined2 *)0x0;
  param_1[3] = 7;
  if (param_3 < 8) {
    param_1[2] = param_3;
    uVar1 = param_3;
    puVar4 = param_1;
    if (param_3 != 0) {
      for (; uVar1 != 0; uVar1 = uVar1 - 1) {
        *(undefined2 *)puVar4 = param_2;
        puVar4 = (undefined8 *)((longlong)puVar4 + 2);
      }
    }
    *(undefined2 *)((longlong)param_1 + param_3 * 2) = 0;
    return;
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
    if (uVar3 < 0x1000) {
      if (uVar3 != 0) {
        puVar2 = (undefined2 *)FUN_140026798(uVar3);
      }
      goto LAB_1400081ad;
    }
  }
  else {
    uVar3 = 0xfffffffffffffffe;
    uVar1 = 0x7ffffffffffffffe;
  }
  puVar2 = (undefined2 *)FUN_140001794(uVar3);
LAB_1400081ad:
  param_1[3] = uVar1;
  *param_1 = puVar2;
  param_1[2] = param_3;
  puVar5 = puVar2;
  for (uVar1 = param_3; uVar1 != 0; uVar1 = uVar1 - 1) {
    *puVar5 = param_2;
    puVar5 = puVar5 + 1;
  }
  puVar2[param_3] = 0;
  return;
}

