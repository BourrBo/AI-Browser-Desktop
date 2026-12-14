// FUN_14001cebc @ 14001cebc

void FUN_14001cebc(longlong *param_1,ulonglong param_2)

{
  undefined1 (*pauVar1) [32];
  longlong lVar2;
  ulonglong uVar3;
  
  pauVar1 = (undefined1 (*) [32])param_1[1];
  lVar2 = *param_1;
  uVar3 = (longlong)pauVar1 - lVar2 >> 1;
  if (param_2 < uVar3) {
    lVar2 = lVar2 + param_2 * 2;
  }
  else {
    if (param_2 <= uVar3) {
      return;
    }
    if ((ulonglong)(param_1[2] - lVar2 >> 1) < param_2) {
      FUN_14001cf30(param_1,param_2);
      return;
    }
    uVar3 = (param_2 - uVar3) * 2;
    FUN_140028d10(pauVar1,0,uVar3);
    lVar2 = uVar3 + (longlong)pauVar1;
  }
  param_1[1] = lVar2;
  return;
}

