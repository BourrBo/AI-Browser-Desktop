// FUN_14002c674 @ 14002c674

int FUN_14002c674(longlong *param_1,int param_2,longlong param_3,int param_4,longlong *param_5)

{
  ulonglong uVar1;
  longlong lVar2;
  ulonglong uStack_10;
  
  uVar1 = param_5[1];
  if ((*(ulonglong *)(param_3 + 8) < uVar1) || (uVar1 < (ulonglong)param_1[1])) {
    param_2 = -1;
  }
  else if ((longlong)(uVar1 - param_1[1]) < (longlong)(*(longlong *)(param_3 + 8) - uVar1)) {
    lVar2 = *param_1;
    uStack_10 = param_1[1];
    if ((ulonglong)param_1[1] < uVar1) {
      do {
        FUN_14002c4ec(lVar2,(longlong *)&uStack_10);
        param_2 = param_2 + 1;
      } while (uStack_10 < (ulonglong)param_5[1]);
    }
  }
  else {
    lVar2 = *param_5;
    uStack_10 = param_5[1];
    param_2 = param_4;
    if (uVar1 < *(ulonglong *)(param_3 + 8)) {
      do {
        FUN_14002c4ec(lVar2,(longlong *)&uStack_10);
        param_4 = param_4 + -1;
        param_2 = param_4;
      } while (uStack_10 < *(ulonglong *)(param_3 + 8));
    }
  }
  return param_2;
}

