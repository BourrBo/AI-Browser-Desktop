// FUN_140001a3c @ 140001a3c

void FUN_140001a3c(undefined8 *param_1,undefined8 *param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  
  if (0x7fffffffffffffff < param_3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  uVar3 = 0x10;
  param_1[3] = 0xf;
  if (param_3 < 0x10) {
    param_1[2] = param_3;
    puVar2 = param_1;
    goto LAB_140001ae1;
  }
  uVar1 = param_3 | 0xf;
  if (uVar1 < 0x8000000000000000) {
    if (uVar1 < 0x16) {
      uVar1 = 0x16;
    }
    uVar3 = uVar1 + 1;
    if (0xfff < uVar3) goto LAB_140001ab9;
    puVar2 = (undefined8 *)0x0;
    if (uVar3 != 0) {
      puVar2 = (undefined8 *)FUN_140026798(uVar3);
    }
  }
  else {
    uVar3 = 0x8000000000000000;
    uVar1 = 0x7fffffffffffffff;
LAB_140001ab9:
    puVar2 = (undefined8 *)FUN_140001794(uVar3);
  }
  *param_1 = puVar2;
  uVar3 = param_3 + 1;
  param_1[2] = param_3;
  param_1[3] = uVar1;
LAB_140001ae1:
  FUN_140027850(puVar2,param_2,uVar3);
  return;
}

