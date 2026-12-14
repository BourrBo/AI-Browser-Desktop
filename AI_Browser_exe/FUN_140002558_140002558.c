// FUN_140002558 @ 140002558

longlong * FUN_140002558(longlong *param_1,ulonglong param_2,undefined8 param_3,undefined8 *param_4)

{
  ulonglong uVar1;
  ulonglong uVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  LPVOID pvVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  
  uVar7 = 0x7ffffffffffffffe;
  if (0x7ffffffffffffffe < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar2 = param_1[3];
  uVar6 = param_2 | 7;
  puVar4 = (undefined8 *)0x0;
  if ((uVar6 < 0x7fffffffffffffff) && (uVar2 <= 0x7ffffffffffffffe - (uVar2 >> 1))) {
    uVar1 = (uVar2 >> 1) + uVar2;
    uVar7 = uVar6;
    if (uVar6 < uVar1) {
      uVar7 = uVar1;
    }
    if (0x7fffffffffffffff < uVar7 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar6 = (uVar7 + 1) * 2;
    if (uVar6 < 0x1000) {
      if (uVar6 != 0) {
        puVar4 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_14000260c;
    }
  }
  else {
    uVar6 = 0xfffffffffffffffe;
  }
  puVar4 = (undefined8 *)FUN_140001794(uVar6);
LAB_14000260c:
  param_1[3] = uVar7;
  param_1[2] = param_2;
  FUN_140027850(puVar4,param_4,param_2 * 2);
  *(undefined2 *)(param_2 * 2 + (longlong)puVar4) = 0;
  if (7 < uVar2) {
    pvVar3 = (LPVOID)*param_1;
    pvVar5 = pvVar3;
    if ((0xfff < uVar2 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)pvVar3 + -8),
       0x1f < (ulonglong)((longlong)pvVar3 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  *param_1 = (longlong)puVar4;
  return param_1;
}

