// FUN_140008900 @ 140008900

undefined8 *
FUN_140008900(undefined8 *param_1,ulonglong param_2,undefined8 param_3,undefined1 param_4)

{
  ulonglong uVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  undefined8 *puVar8;
  
  uVar2 = param_1[2];
  uVar7 = 0x7fffffffffffffff;
  if (0x7fffffffffffffff - uVar2 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar3 = param_1[3];
  uVar6 = uVar2 + param_2 | 0xf;
  if ((uVar6 < 0x8000000000000000) && (uVar3 <= 0x7fffffffffffffff - (uVar3 >> 1))) {
    uVar1 = (uVar3 >> 1) + uVar3;
    uVar7 = uVar6;
    if (uVar6 < uVar1) {
      uVar7 = uVar1;
    }
    uVar6 = uVar7 + 1;
    if (uVar6 < 0x1000) {
      if (uVar6 == 0) {
        puVar5 = (undefined8 *)0x0;
      }
      else {
        puVar5 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_1400089a4;
    }
  }
  else {
    uVar6 = 0x8000000000000000;
  }
  puVar5 = (undefined8 *)FUN_140001794(uVar6);
LAB_1400089a4:
  param_1[2] = uVar2 + param_2;
  param_1[3] = uVar7;
  if (uVar3 < 0x10) {
    FUN_140027850(puVar5,param_1,uVar2);
    *(undefined1 *)((longlong)puVar5 + uVar2) = param_4;
    *(undefined1 *)((longlong)puVar5 + uVar2 + 1) = 0;
  }
  else {
    puVar4 = (undefined8 *)*param_1;
    FUN_140027850(puVar5,puVar4,uVar2);
    *(undefined1 *)((longlong)puVar5 + uVar2) = param_4;
    *(undefined1 *)((longlong)puVar5 + uVar2 + 1) = 0;
    puVar8 = puVar4;
    if ((0xfff < uVar3 + 1) &&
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

