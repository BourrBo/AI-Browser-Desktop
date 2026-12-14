// FUN_140011160 @ 140011160

longlong * FUN_140011160(longlong *param_1,ulonglong param_2,ulonglong param_3,undefined2 param_4)

{
  ulonglong uVar1;
  longlong *plVar2;
  undefined8 *puVar3;
  
  uVar1 = param_1[2];
  if (uVar1 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_14000ea34();
  }
  if (param_1[3] - uVar1 < param_3) {
    param_1 = FUN_140008798(param_1,param_3,0,param_2,param_3,param_4);
  }
  else {
    param_1[2] = uVar1 + param_3;
    plVar2 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      plVar2 = (longlong *)*param_1;
    }
    puVar3 = (undefined8 *)((longlong)plVar2 + param_2 * 2);
    FUN_140027850((undefined8 *)((longlong)puVar3 + param_3 * 2),puVar3,(uVar1 - param_2) * 2 + 2);
    if (param_3 != 0) {
      for (; param_3 != 0; param_3 = param_3 - 1) {
        *(undefined2 *)puVar3 = param_4;
        puVar3 = (undefined8 *)((longlong)puVar3 + 2);
      }
    }
  }
  return param_1;
}

