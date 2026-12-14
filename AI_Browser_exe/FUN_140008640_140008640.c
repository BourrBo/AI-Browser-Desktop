// FUN_140008640 @ 140008640

undefined8 *
FUN_140008640(undefined8 *param_1,ulonglong param_2,undefined8 param_3,ulonglong param_4,
             byte param_5)

{
  ulonglong uVar1;
  undefined1 (*pauVar2) [32];
  ulonglong uVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  undefined8 *puVar9;
  
  uVar3 = param_1[2];
  uVar8 = 0x7fffffffffffffff;
  if (0x7fffffffffffffff - uVar3 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar4 = param_1[3];
  uVar7 = uVar3 + param_2 | 0xf;
  if ((uVar7 < 0x8000000000000000) && (uVar4 <= 0x7fffffffffffffff - (uVar4 >> 1))) {
    uVar1 = (uVar4 >> 1) + uVar4;
    uVar8 = uVar7;
    if (uVar7 < uVar1) {
      uVar8 = uVar1;
    }
    uVar7 = uVar8 + 1;
    if (uVar7 < 0x1000) {
      if (uVar7 == 0) {
        puVar6 = (undefined8 *)0x0;
      }
      else {
        puVar6 = (undefined8 *)FUN_140026798(uVar7);
      }
      goto LAB_1400086e3;
    }
  }
  else {
    uVar7 = 0x8000000000000000;
  }
  puVar6 = (undefined8 *)FUN_140001794(uVar7);
LAB_1400086e3:
  param_1[2] = uVar3 + param_2;
  pauVar2 = (undefined1 (*) [32])((longlong)puVar6 + uVar3);
  param_1[3] = uVar8;
  if (uVar4 < 0x10) {
    FUN_140027850(puVar6,param_1,uVar3);
    FUN_140028d10(pauVar2,param_5,param_4);
    (*pauVar2)[param_4] = 0;
  }
  else {
    puVar5 = (undefined8 *)*param_1;
    FUN_140027850(puVar6,puVar5,uVar3);
    FUN_140028d10(pauVar2,param_5,param_4);
    (*pauVar2)[param_4] = 0;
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

