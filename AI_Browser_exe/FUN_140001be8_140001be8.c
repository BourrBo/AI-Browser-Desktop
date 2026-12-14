// FUN_140001be8 @ 140001be8

void FUN_140001be8(undefined8 *param_1,ulonglong param_2,undefined8 *param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  ulonglong uVar2;
  
  if (param_2 != 0) {
    puVar1 = (undefined8 *)0x0;
    if (0x7ffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
      FUN_140004dd0();
    }
    uVar2 = param_2 * 0x20;
    if (uVar2 < 0x1000) {
      if (uVar2 != 0) {
        puVar1 = (undefined8 *)FUN_140026798(uVar2);
      }
    }
    else {
      puVar1 = (undefined8 *)FUN_140001794(uVar2);
    }
    *param_1 = puVar1;
    param_1[1] = puVar1;
    param_1[2] = puVar1 + param_2 * 4;
    puVar1 = FUN_140002aec((undefined8 *)*param_3,(undefined8 *)*param_4,puVar1);
    param_1[1] = puVar1;
  }
  return;
}

