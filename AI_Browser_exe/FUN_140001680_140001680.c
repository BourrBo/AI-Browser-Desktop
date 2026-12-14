// FUN_140001680 @ 140001680

undefined8 * FUN_140001680(undefined8 *param_1,longlong *param_2,ulonglong param_3)

{
  ulonglong uVar1;
  longlong *plVar2;
  
  uVar1 = param_2[2];
  if (uVar1 < (ulonglong)param_2[3]) {
    param_2[2] = uVar1 + 1;
    plVar2 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      plVar2 = (longlong *)*param_2;
    }
    *(short *)((longlong)plVar2 + uVar1 * 2) = (short)param_3;
    *(undefined2 *)((longlong)plVar2 + uVar1 * 2 + 2) = 0;
  }
  else {
    FUN_140002980(param_2,1,param_3 & 0xffffffffffffff00,(short)param_3);
  }
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_140027850(param_1,param_2,0x20);
  param_2[2] = 0;
  *(undefined2 *)param_2 = 0;
  param_2[3] = 7;
  return param_1;
}

