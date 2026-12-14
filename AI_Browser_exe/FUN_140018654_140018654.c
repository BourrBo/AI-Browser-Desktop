// FUN_140018654 @ 140018654

undefined8 *
FUN_140018654(undefined8 *param_1,ulonglong param_2,undefined8 param_3,longlong param_4,
             undefined2 param_5)

{
  ulonglong uVar1;
  longlong lVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  longlong lVar6;
  ulonglong uVar7;
  undefined8 *puVar8;
  ulonglong uVar9;
  undefined2 *puVar10;
  
  lVar2 = param_1[2];
  uVar9 = 0x7ffffffffffffffe;
  if (0x7ffffffffffffffeU - lVar2 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar3 = param_1[3];
  puVar5 = (undefined8 *)0x0;
  uVar7 = lVar2 + param_2 | 7;
  if ((uVar7 < 0x7fffffffffffffff) && (uVar3 <= 0x7ffffffffffffffe - (uVar3 >> 1))) {
    uVar1 = (uVar3 >> 1) + uVar3;
    uVar9 = uVar7;
    if (uVar7 < uVar1) {
      uVar9 = uVar1;
    }
    if (0x7fffffffffffffff < uVar9 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar7 = (uVar9 + 1) * 2;
    if (uVar7 < 0x1000) {
      if (uVar7 != 0) {
        puVar5 = (undefined8 *)FUN_140026798(uVar7);
      }
      goto LAB_140018715;
    }
  }
  else {
    uVar7 = 0xfffffffffffffffe;
  }
  puVar5 = (undefined8 *)FUN_140001794(uVar7);
LAB_140018715:
  param_1[3] = uVar9;
  uVar9 = lVar2 * 2;
  param_1[2] = lVar2 + param_2;
  puVar10 = (undefined2 *)(uVar9 + (longlong)puVar5);
  if (uVar3 < 8) {
    FUN_140027850(puVar5,param_1,uVar9);
    lVar6 = param_4;
    if (param_4 != 0) {
      for (; lVar6 != 0; lVar6 = lVar6 + -1) {
        *puVar10 = param_5;
        puVar10 = puVar10 + 1;
      }
    }
    *(undefined2 *)((longlong)puVar5 + (lVar2 + param_4) * 2) = 0;
  }
  else {
    puVar4 = (undefined8 *)*param_1;
    FUN_140027850(puVar5,puVar4,uVar9);
    lVar6 = param_4;
    if (param_4 != 0) {
      for (; lVar6 != 0; lVar6 = lVar6 + -1) {
        *puVar10 = param_5;
        puVar10 = puVar10 + 1;
      }
    }
    *(undefined2 *)((longlong)puVar5 + (lVar2 + param_4) * 2) = 0;
    puVar8 = puVar4;
    if ((0xfff < uVar3 * 2 + 2) &&
       (puVar8 = (undefined8 *)puVar4[-1],
       0x1f < (ulonglong)((longlong)puVar4 + (-8 - (longlong)puVar8)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(puVar8);
  }
  *param_1 = puVar5;
  return param_1;
}

