// FUN_1400027f4 @ 1400027f4

undefined8 *
FUN_1400027f4(undefined8 *param_1,ulonglong param_2,undefined8 param_3,undefined8 *param_4,
             longlong param_5)

{
  ulonglong uVar1;
  longlong lVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  undefined8 *puVar8;
  
  lVar2 = param_1[2];
  uVar7 = 0x7ffffffffffffffe;
  if (0x7ffffffffffffffeU - lVar2 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar3 = param_1[3];
  puVar5 = (undefined8 *)0x0;
  uVar6 = lVar2 + param_2 | 7;
  if ((uVar6 < 0x7fffffffffffffff) && (uVar3 <= 0x7ffffffffffffffe - (uVar3 >> 1))) {
    uVar1 = (uVar3 >> 1) + uVar3;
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
        puVar5 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_1400028b5;
    }
  }
  else {
    uVar6 = 0xfffffffffffffffe;
  }
  puVar5 = (undefined8 *)FUN_140001794(uVar6);
LAB_1400028b5:
  uVar6 = lVar2 * 2;
  param_1[2] = lVar2 + param_2;
  param_1[3] = uVar7;
  if (uVar3 < 8) {
    FUN_140027850(puVar5,param_1,uVar6);
    FUN_140027850((undefined8 *)(uVar6 + (longlong)puVar5),param_4,param_5 * 2);
    *(undefined2 *)((longlong)puVar5 + (lVar2 + param_5) * 2) = 0;
  }
  else {
    puVar4 = (undefined8 *)*param_1;
    FUN_140027850(puVar5,puVar4,uVar6);
    FUN_140027850((undefined8 *)(uVar6 + (longlong)puVar5),param_4,param_5 * 2);
    *(undefined2 *)((longlong)puVar5 + (lVar2 + param_5) * 2) = 0;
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

