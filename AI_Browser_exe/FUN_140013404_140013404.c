// FUN_140013404 @ 140013404

undefined8 *
FUN_140013404(undefined8 *param_1,ulonglong param_2,undefined8 param_3,ulonglong param_4,
             ulonglong param_5,byte param_6)

{
  ulonglong uVar1;
  undefined1 (*pauVar2) [32];
  longlong lVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  undefined8 *puVar9;
  
  lVar3 = param_1[2];
  uVar8 = 0x7fffffffffffffff;
  if (0x7fffffffffffffffU - lVar3 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar4 = param_1[3];
  uVar7 = lVar3 + param_2 | 0xf;
  if ((uVar7 < 0x8000000000000000) && (uVar4 <= 0x7fffffffffffffff - (uVar4 >> 1))) {
    uVar1 = (uVar4 >> 1) + uVar4;
    uVar8 = uVar7;
    if (uVar7 < uVar1) {
      uVar8 = uVar1;
    }
    uVar7 = uVar8 + 1;
    if (uVar7 < 0x1000) {
      puVar6 = (undefined8 *)0x0;
      if (uVar7 != 0) {
        puVar6 = (undefined8 *)FUN_140026798(uVar7);
      }
      goto LAB_1400134a5;
    }
  }
  else {
    uVar7 = 0x8000000000000000;
  }
  puVar6 = (undefined8 *)FUN_140001794(uVar7);
LAB_1400134a5:
  param_1[3] = uVar8;
  param_1[2] = lVar3 + param_2;
  pauVar2 = (undefined1 (*) [32])((longlong)puVar6 + param_4);
  uVar8 = (lVar3 - param_4) + 1;
  if (uVar4 < 0x10) {
    FUN_140027850(puVar6,param_1,param_4);
    FUN_140028d10(pauVar2,param_6,param_5);
    FUN_140027850((undefined8 *)(*pauVar2 + param_5),(undefined8 *)(param_4 + (longlong)param_1),
                  uVar8);
  }
  else {
    puVar5 = (undefined8 *)*param_1;
    FUN_140027850(puVar6,puVar5,param_4);
    FUN_140028d10(pauVar2,param_6,param_5);
    FUN_140027850((undefined8 *)(*pauVar2 + param_5),(undefined8 *)((longlong)puVar5 + param_4),
                  uVar8);
    puVar9 = puVar5;
    if ((0xfff < uVar4 + 1) &&
       (puVar9 = (undefined8 *)puVar5[-1],
       0x1f < (ulonglong)((longlong)puVar5 + (-8 - (longlong)puVar9)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(puVar9);
  }
  *param_1 = puVar6;
  return param_1;
}

