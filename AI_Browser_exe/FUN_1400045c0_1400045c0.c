// FUN_1400045c0 @ 1400045c0

longlong * FUN_1400045c0(longlong param_1,longlong *param_2)

{
  ulonglong uVar1;
  longlong lVar2;
  int *piVar3;
  ulonglong uVar4;
  longlong lVar5;
  
  *param_2 = 0;
  param_2[1] = 0;
  param_2[2] = 0;
  if ((((byte)*(undefined4 *)(param_1 + 0x70) & 0x22) == 2) ||
     (uVar1 = **(ulonglong **)(param_1 + 0x40), uVar1 == 0)) {
    if (((*(byte *)(param_1 + 0x70) & 4) == 0) &&
       (lVar5 = **(longlong **)(param_1 + 0x38), lVar5 != 0)) {
      lVar2 = **(longlong **)(param_1 + 0x18);
      piVar3 = *(int **)(param_1 + 0x50);
      *param_2 = lVar2;
      lVar5 = ((longlong)*piVar3 * 2 - lVar2) + lVar5 >> 1;
      param_2[1] = lVar5;
      param_2[2] = lVar5;
    }
  }
  else {
    lVar5 = **(longlong **)(param_1 + 0x20);
    uVar4 = uVar1;
    if (uVar1 < *(ulonglong *)(param_1 + 0x68)) {
      uVar4 = *(ulonglong *)(param_1 + 0x68);
    }
    *param_2 = lVar5;
    param_2[1] = (longlong)(uVar4 - lVar5) >> 1;
    param_2[2] = (longlong)(((longlong)**(int **)(param_1 + 0x58) * 2 - lVar5) + uVar1) >> 1;
  }
  return param_2;
}

