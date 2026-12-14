// FUN_1400132f8 @ 1400132f8

longlong * FUN_1400132f8(longlong *param_1,ulonglong param_2,undefined8 param_3,undefined8 *param_4)

{
  ulonglong uVar1;
  ulonglong uVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  LPVOID pvVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  
  uVar7 = 0x7fffffffffffffff;
  if (0x7fffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar2 = param_1[3];
  uVar6 = param_2 | 0xf;
  if ((uVar6 < 0x8000000000000000) && (uVar2 <= 0x7fffffffffffffff - (uVar2 >> 1))) {
    uVar1 = (uVar2 >> 1) + uVar2;
    uVar7 = uVar6;
    if (uVar6 < uVar1) {
      uVar7 = uVar1;
    }
    uVar6 = uVar7 + 1;
    if (uVar6 < 0x1000) {
      if (uVar6 == 0) {
        puVar4 = (undefined8 *)0x0;
      }
      else {
        puVar4 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_140013389;
    }
  }
  else {
    uVar6 = 0x8000000000000000;
  }
  puVar4 = (undefined8 *)FUN_140001794(uVar6);
LAB_140013389:
  param_1[2] = param_2;
  param_1[3] = uVar7;
  FUN_140027850(puVar4,param_4,param_2);
  *(undefined1 *)((longlong)puVar4 + param_2) = 0;
  if (0xf < uVar2) {
    pvVar3 = (LPVOID)*param_1;
    pvVar5 = pvVar3;
    if ((0xfff < uVar2 + 1) &&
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

