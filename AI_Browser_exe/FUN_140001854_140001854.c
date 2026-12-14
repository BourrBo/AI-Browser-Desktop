// FUN_140001854 @ 140001854

void FUN_140001854(undefined8 *param_1,undefined8 *param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  
  if (0x7fffffffffffffff < param_3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  param_1[3] = 0xf;
  if (param_3 < 0x10) {
    param_1[2] = param_3;
    FUN_140027850(param_1,param_2,param_3);
    *(undefined1 *)(param_3 + (longlong)param_1) = 0;
    return;
  }
  uVar1 = param_3 | 0xf;
  if (uVar1 < 0x8000000000000000) {
    if (uVar1 < 0x16) {
      uVar1 = 0x16;
    }
    uVar3 = uVar1 + 1;
    if (uVar3 < 0x1000) {
      if (uVar3 == 0) {
        puVar2 = (undefined8 *)0x0;
      }
      else {
        puVar2 = (undefined8 *)FUN_140026798(uVar3);
      }
      goto LAB_1400018f3;
    }
  }
  else {
    uVar3 = 0x8000000000000000;
    uVar1 = 0x7fffffffffffffff;
  }
  puVar2 = (undefined8 *)FUN_140001794(uVar3);
LAB_1400018f3:
  *param_1 = puVar2;
  param_1[2] = param_3;
  param_1[3] = uVar1;
  FUN_140027850(puVar2,param_2,param_3);
  *(undefined1 *)((longlong)puVar2 + param_3) = 0;
  return;
}

