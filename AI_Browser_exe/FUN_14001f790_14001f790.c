// FUN_14001f790 @ 14001f790

longlong *
FUN_14001f790(longlong *param_1,undefined8 param_2,undefined8 *param_3,undefined8 *param_4)

{
  ulonglong uVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  longlong *plVar4;
  ulonglong uVar5;
  undefined8 *puVar6;
  ulonglong uVar7;
  
  puVar6 = (undefined8 *)0x0;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  uVar2 = param_3[2];
  uVar3 = param_4[2];
  uVar1 = uVar3 + uVar2;
  if ((uVar3 <= param_3[3] - uVar2) && ((ulonglong)param_4[3] <= (ulonglong)param_3[3])) {
    FUN_140027850(param_1,param_3,0x20);
    param_3[2] = 0;
    param_3[3] = 7;
    *(undefined2 *)param_3 = 0;
    plVar4 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      plVar4 = (longlong *)*param_1;
    }
    param_3 = param_4;
    if (7 < (ulonglong)param_4[3]) {
      param_3 = (undefined8 *)*param_4;
    }
    uVar5 = uVar3 * 2 + 2;
    puVar6 = (undefined8 *)((longlong)plVar4 + uVar2 * 2);
LAB_14001f82b:
    FUN_140027850(puVar6,param_3,uVar5);
    param_1[2] = uVar1;
    return param_1;
  }
  if (uVar2 <= param_4[3] - uVar3) {
    FUN_140027850(param_1,param_4,0x20);
    param_4[2] = 0;
    param_4[3] = 7;
    uVar5 = uVar2 * 2;
    *(undefined2 *)param_4 = 0;
    puVar6 = (undefined8 *)*param_1;
    FUN_140027850((undefined8 *)(uVar5 + (longlong)puVar6),puVar6,uVar3 * 2 + 2);
    if (7 < (ulonglong)param_3[3]) {
      param_3 = (undefined8 *)*param_3;
    }
    goto LAB_14001f82b;
  }
  if (0x7ffffffffffffffe - uVar2 < uVar3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar5 = uVar1 | 7;
  if (uVar5 < 0x7fffffffffffffff) {
    if (uVar5 < 10) {
      uVar5 = 10;
    }
    if (0x7fffffffffffffff < uVar5 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar7 = (uVar5 + 1) * 2;
    if (uVar7 < 0x1000) {
      if (uVar7 != 0) {
        puVar6 = (undefined8 *)FUN_140026798(uVar7);
      }
      goto LAB_14001f90b;
    }
  }
  else {
    uVar7 = 0xfffffffffffffffe;
    uVar5 = 0x7ffffffffffffffe;
  }
  puVar6 = (undefined8 *)FUN_140001794(uVar7);
LAB_14001f90b:
  *param_1 = (longlong)puVar6;
  param_1[2] = uVar1;
  param_1[3] = uVar5;
  if (7 < (ulonglong)param_3[3]) {
    param_3 = (undefined8 *)*param_3;
  }
  FUN_140027850(puVar6,param_3,uVar2 * 2);
  if (7 < (ulonglong)param_4[3]) {
    param_4 = (undefined8 *)*param_4;
  }
  FUN_140027850((undefined8 *)(uVar2 * 2 + (longlong)puVar6),param_4,uVar3 * 2 + 2);
  return param_1;
}

