// FUN_140007d10 @ 140007d10

void FUN_140007d10(longlong *param_1,longlong *param_2,ulonglong param_3)

{
  longlong *plVar1;
  longlong *plVar2;
  ulonglong uVar3;
  longlong *plVar4;
  
  plVar4 = (longlong *)*param_1;
  if ((ulonglong)(param_1[2] - (longlong)plVar4 >> 5) < param_3) {
    FUN_14000a72c(param_1,param_3);
    plVar1 = (longlong *)*param_1;
  }
  else {
    plVar1 = (longlong *)param_1[1];
    uVar3 = (longlong)plVar1 - (longlong)plVar4 >> 5;
    if (param_3 <= uVar3) {
      plVar1 = plVar4 + param_3 * 4;
      for (; param_3 != 0; param_3 = param_3 - 1) {
        if (plVar4 != param_2) {
          plVar2 = param_2;
          if (7 < (ulonglong)param_2[3]) {
            plVar2 = (longlong *)*param_2;
          }
          FID_conflict_assign(plVar4,plVar2,param_2[2]);
        }
        plVar4 = plVar4 + 4;
        param_2 = param_2 + 4;
      }
      plVar4 = (longlong *)param_1[1];
      for (plVar2 = plVar1; plVar2 != plVar4; plVar2 = plVar2 + 4) {
        FID_conflict__Tidy_deallocate(plVar2);
      }
      goto LAB_140007dc4;
    }
    for (; plVar4 != plVar1; plVar4 = plVar4 + 4) {
      if (plVar4 != param_2) {
        plVar1 = param_2;
        if (7 < (ulonglong)param_2[3]) {
          plVar1 = (longlong *)*param_2;
        }
        FID_conflict_assign(plVar4,plVar1,param_2[2]);
      }
      plVar1 = (longlong *)param_1[1];
      param_2 = param_2 + 4;
    }
    param_3 = param_3 - uVar3;
  }
  plVar1 = FUN_140008c64(param_2,param_3,plVar1);
LAB_140007dc4:
  param_1[1] = (longlong)plVar1;
  return;
}

