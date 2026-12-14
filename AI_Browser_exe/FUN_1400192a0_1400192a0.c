// FUN_1400192a0 @ 1400192a0

undefined8 * FUN_1400192a0(undefined8 *param_1,undefined8 *param_2)

{
  ulonglong *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  ulonglong uVar5;
  
  puVar1 = param_2 + 2;
  if (*puVar1 == 0) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    if (7 < (ulonglong)param_2[3]) {
      param_2 = (undefined8 *)*param_2;
    }
    FUN_140001b00(param_1,param_2,*puVar1);
  }
  else {
    puVar3 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar3 = (undefined8 *)*param_2;
    }
    puVar3 = (undefined8 *)((longlong)puVar3 + *puVar1 * 2);
    puVar4 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar4 = (undefined8 *)*param_2;
    }
    do {
      puVar2 = puVar3;
      if (puVar2 == puVar4) break;
      puVar3 = (undefined8 *)((longlong)puVar2 + -2);
    } while ((*(short *)((longlong)puVar2 + -2) == 0x5c) ||
            (*(short *)((longlong)puVar2 + -2) == 0x2f));
    *param_1 = 0;
    param_1[1] = 0;
    uVar5 = (longlong)puVar2 - (longlong)puVar4 >> 1;
    param_1[2] = 0;
    param_1[3] = 0;
    if (*puVar1 < uVar5) {
      uVar5 = *puVar1;
    }
    if (7 < (ulonglong)param_2[3]) {
      param_2 = (undefined8 *)*param_2;
    }
    FUN_140001934(param_1,param_2,uVar5);
  }
  return param_1;
}

