// FUN_140024134 @ 140024134

undefined8 * FUN_140024134(undefined8 *param_1,ulonglong param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  
  uVar1 = param_1[2];
  if (param_2 <= uVar1) {
    if (uVar1 - param_2 < param_3) {
      param_3 = uVar1 - param_2;
    }
    puVar2 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar2 = (undefined8 *)*param_1;
    }
    puVar2 = (undefined8 *)((longlong)puVar2 + param_2 * 2);
    FUN_140027850(puVar2,(undefined8 *)((longlong)puVar2 + param_3 * 2),
                  ((uVar1 - param_3) - param_2) * 2 + 2);
    param_1[2] = uVar1 - param_3;
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14000ea34();
}

